import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

class Server implements Runnable{
    private ArrayList<ConnectionHandler> connections;
    
    public Server(){
        connections = new ArrayList<>();
    }
    @Override
    public void run(){
        try{

        ServerSocket server = new ServerSocket(1234);
        Socket Client = server.accept();
        ConnectionHandler handler = new ConnectionHandler(Client);
        connections.add(handler);
        } catch(IOException e){
            //TODO: handl it
        }
    }

    class ConnectionHandler implements Runnable{
        private Socket client;
        private BufferedReader in;
        private PrintWriter out;
        private String nickname;

        ConnectionHandler(Socket client){
            this.client = client;
        }
        
        public void brodcast(String message){
            for (ConnectionHandler connection : connections) {
                if(connection != null){
                    connection.sendMessage(message);
                }
            }
        }
        @Override
        public void run(){
            try {
                out = new PrintWriter(client.getOutputStream(), true);
                in = new BufferedReader(new InputStreamReader(client.getInputStream()));
                out.println("enter a nickname: ");
                nickname = in.readLine();
                out.println((nickname + "connected."));
                brodcast(nickname + "joined the chat!");

                String message;
                while ((message = in.readLine()) != null) {
                    if(message.startsWith("/nick ")){
                        String[] nicknameStrings = message.split(" ", 2);
                        if(nicknameStrings.length == 2){
                            System.out.println("name changed occur from" + nickname);
                            nickname = nicknameStrings[1];
                            brodcast(nickname + "chage his name to " + nicknameStrings[1]);
                            out.println("Succssusfuy changed");
                        }else{
                            out.println("no nick name was provieded");
                        }
                    }else if(message.startsWith("/quit ")){

                    }else{
                        brodcast(message);
                    }
                }

            } catch (Exception e) {
                // TODO: handle exception
            }
        }
        public void sendMessage(String message){
            out.println(message);
        }
    }
}
