package es.uvigo.disa.pai.carControl;

import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.server.WebSocketServer;
import java.net.InetSocketAddress;
public class MainControl extends WebSocketServer {
    public MainControl(InetSocketAddress address) {
        super(address);
    }
    @Override
    public void onMessage(WebSocket conn, String message) {
        System.out.println("received " + conn.getRemoteSocketAddress() + ": " + message);
        //42["telemetry",{"steering_angle":"0.43","throttle":"0.10","speed":"8.97","cte":"5.95“..
        double MAX_ERROR = 5.0;
        double error, steer_angle, throttle;
        int start, end;
        start = message.indexOf("cte");
        if (start > 0) {
            start = start + 6;
            end = message.indexOf('\"', start);
            String errorS = message.substring(start, end);
            System.out.println("ERROR= " + errorS);
            error = Double.parseDouble(errorS);
            if (error > MAX_ERROR) {
                error = MAX_ERROR;
            }
            if (error < -MAX_ERROR) {
                error = -MAX_ERROR;
            }
            error = error / MAX_ERROR;
            steer_angle = -error;
            throttle = (1 - Math.abs(error)) * 0.2;
            String nuevoMsg = "42[\"steer\",{\"steering_angle\":" + steer_angle + ",\"throttle\":" + throttle + "}]";
            conn.send(nuevoMsg);

        }
    }
    @Override
    public void onOpen(WebSocket conn, ClientHandshake handshake) {
        System.out.println("new connection to " + conn.getRemoteSocketAddress());
    }
    @Override
    public void onClose(WebSocket conn, int code, String reason, boolean remote) {
        System.out.println("closed " + conn.getRemoteSocketAddress() + " with exit code " +
                code + " additional info: " + reason);
    }
    @Override
    public void onError(WebSocket conn, Exception ex) {
        System.err.println("Error occurred on " + conn.getRemoteSocketAddress()+ ":" + ex);
    }
    @Override
    public void onStart() {
        System.out.println("server started successfully");
    }
    public static void main(String[] args) {
        String host = "localhost";
        int port = 4567;
        WebSocketServer server = new MainControl(new InetSocketAddress(host, port));
        server.run();
    }
}
