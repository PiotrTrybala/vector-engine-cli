package pl.piotrtrybala;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pl.piotrtrybala.cli.Entrypoint;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Main {

    private static final Logger LOGGER = LogManager.getLogger(Main.class.getName());

    static void main(String[] args) {
        Entrypoint.initialize(args);
        Entrypoint.getInstance().run();

//        String address = null;
//        int port = 0;
//
//        try {
//            address = args[0].trim();
//            port = Integer.parseInt(args[1].trim());
//        } catch (Exception e) {
//            address = "127.0.0.1";
//            port = 15575;
//        }
//
//        Socket clientSocket = null;
//        try {
//            clientSocket = new Socket(address, port);
//            clientSocket.setKeepAlive(false);
//        } catch (UnknownHostException e) {
//            LOGGER.error("unknown host: {}", address);
//            System.exit(2);
//        } catch (IOException e) {
//            LOGGER.error("io error: {}", e.getMessage());
//            System.exit(3);
//        }
//
//        try (
//                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
//                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
//                Scanner scanner = new Scanner(System.in);
//        ) {
//            System.out.println("type .help for help, .exit for quit");
//            System.out.print("> ");
//            while(scanner.hasNextLine()) {
//                String command = scanner.nextLine();
//
//                if (command.equals(".exit")) {
//                    break;
//                }
//                out.println(command);
//                try {
//                    char[] response = new char[16384];
//                    int size = in.read(response);
//                    if (size != -1) {
//                        String output = new String(response).trim();
//                        System.out.println(output);
//                    }
//                } catch (IOException e) {
//                    System.out.println("failed to read response: " + e.getMessage());
//                    break;
//                }
//                System.out.print("> ");
//            }
//        } catch(SocketException e) {
//            LOGGER.error("connection lost with server");
//            System.exit(4);
//        } catch(IOException e) {
//            LOGGER.error("io error: {}", e.getMessage());
//        } finally {
//            try {
//                if (!clientSocket.isClosed()) {
//                    clientSocket.close();
//                }
//            } catch (IOException e) {
//                LOGGER.error("failed to close socket: {}", e.getMessage());
//            }
//        }

    }
}
