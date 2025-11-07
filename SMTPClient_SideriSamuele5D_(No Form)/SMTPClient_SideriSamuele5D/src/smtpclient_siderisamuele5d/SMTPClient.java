/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smtpclient_siderisamuele5d;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.net.UnknownHostException;


/**
 *
 * @author sideri.samuele
 */
public class SMTPClient {
    private BufferedReader reader;
    private BufferedWriter writer;
    private Socket socket;
    private SMTPResponse lastResponse;
    
    public SMTPClient(String server) throws UnknownHostException, IOException {
        int port = 25;
        this.socket = new Socket(server, port);
        this.reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        this.writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        String initialResponse = readServerResponse();
        this.lastResponse = SMTPResponseParse.parse(initialResponse);
        if (!lastResponse.isSuccess()) {
            throw new IOException("Connessione rifiutata: " + lastResponse.getMessage());
        }
    }
    
    private String readServerResponse() throws IOException {
        String response = "";
        String line;
        
        do {
            line = reader.readLine();
            if (line == null) {
                throw new IOException("Connessione chiusa");
            }
            response += line;
        } while (line.length() > 3 && line.charAt(3) == '-');
        return response.trim();
    }
    
    private SMTPResponse sendCommand(String command) throws IOException {
        writer.write(command + "\r\n");
        writer.flush();
        
        String rawResponse = readServerResponse();
        this.lastResponse = SMTPResponseParse.parse(rawResponse);
        return this.lastResponse;
    }
    public SMTPResponse helo(String server) throws IOException {
        return sendCommand("HELO " + server);
    }

    public SMTPResponse from(String from) throws IOException {
        return sendCommand("MAIL FROM:<" + from + ">");
    }

    public SMTPResponse to(String to) throws IOException {
        return sendCommand("RCPT TO:<" + to + ">");
    }

    public SMTPResponse data(String subject, String message) throws IOException {
        SMTPResponse dataResponse = sendCommand("DATA");
        if (!dataResponse.isIntermediate()) {
            return dataResponse;
        }
        writer.write("Subject: " + subject + "\r\n");
        writer.write("\r\n");
        writer.write(message + "\r\n");
        return sendCommand(".");
    }

    public SMTPResponse quit() throws IOException {
        SMTPResponse quitResponse = sendCommand("QUIT");
        closeConnection();
        return quitResponse;
    }

    private void closeConnection() throws IOException {
        if (reader != null) reader.close();
        if (writer != null) writer.close();
        if (socket != null) socket.close();
    }

    public SMTPResponse getLastResponse() {
        return lastResponse;
    }
}
