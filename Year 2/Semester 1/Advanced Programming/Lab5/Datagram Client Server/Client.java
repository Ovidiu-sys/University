import java.net.*;
import java.io.*;

public class Client {
    public static void main(String[] args) {
        int port = 8200;
        DatagramSocket socket = null;
        DatagramPacket packet = null;
        byte[] buf;

        try {
            InetAddress adresa = InetAddress.getByName("127.0.0.1");

            socket = new DatagramSocket();

            buf = "Craiova".getBytes();
            packet = new DatagramPacket(buf, buf.length, adresa, port);
            socket.send(packet);

            buf = new byte[256];
            packet = new DatagramPacket(buf, buf.length);
            socket.receive(packet);

            // Afisam raspunsul ("Hai Craiova!")
            System.out.println(new String(packet.getData(), 0, packet.getLength()));

        } catch (UnknownHostException e) {
            System.err.println("Eroare: Adresa IP / host-ul serverului nu a fost gasit: " + e.getMessage());
        } catch (SocketException e) {
            System.err.println("Eroare la deschiderea socket-ului client: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Eroare de intrare/iesire in timpul comunicarii: " + e.getMessage());
        } finally {
            if (socket != null) {
                socket.close();
            }
        }
    }
}
