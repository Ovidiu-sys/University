// 2. Implementati clasele Client si Server folosind datagrame si tratati exceptiile corespunzatoare.


import java.net.*;
import java.io.*;

public class Server {
    public static final int PORT = 8200;
    private DatagramSocket socket = null;
    DatagramPacket cerere, raspuns = null;

    public void start() {
        try {
            socket = new DatagramSocket(PORT);

            while (true) {

                byte[] buf = new byte[256];
                cerere = new DatagramPacket(buf, buf.length);
                System.out.println("Asteptam un pachet...");
                socket.receive(cerere);

                InetAddress adresa = cerere.getAddress();
                int port = cerere.getPort();

                String mesajPrimit = new String(cerere.getData(), 0, cerere.getLength());
                String mesaj = "Hai " + mesajPrimit + "!";
                buf = mesaj.getBytes();

                raspuns = new DatagramPacket(buf, buf.length, adresa, port);
                socket.send(raspuns);
            }
        } catch (SocketException e) {
            System.err.println("Eroare la crearea sau utilizarea socket-ului (portul " + PORT + " este ocupat?): " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Eroare de intrare/iesire la primirea sau trimiterea pachetului: " + e.getMessage());
        } finally {
            if (socket != null) {
                socket.close();
            }
        }
    }

    public static void main(String[] args) {
        new Server().start();
    }
}
