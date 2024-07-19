import java.io.BufferedReader;
import java.io.PrintWriter;
import java.net.Socket;

class TestClient implements Runnable {
    private Socket client;
    private BufferedReader in;
    private PrintWriter out;
    private String nickname;
    @Override
    public void run(){
        try {
            Socket socket = new Socket("localhost", 1234);
            out = new PrintWriter(client.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(client.getInputStream()));
        } catch (Exception e) {
            // TODO: handle exception
        }

    }
}
