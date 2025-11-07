/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package smtpclient_siderisamuele5d;

import java.io.IOException;

/**
 *
 * @author sideri.samuele
 */
public class SMTPClient_SideriSamuele5D {
    public static void main(String[] args) {
        String server = "127.0.0.1";
        String nomeClient = "mio-server-java";
        String mittente = "server@franchettisalviani.net";
        String destinatario = "sideri.samuele@franchettisalviani.net";
        String oggetto = "Prova SMTP";
        String messaggio = "Messaggio di prova";

        try {
            System.out.println("Connesso " + server);
            SMTPClient client = new SMTPClient(server);
            System.out.println("SERVER: " + client.getLastResponse());
            SMTPResponse heloRes = client.helo(nomeClient);
            System.out.println("CLIENT: " + heloRes);
            if (!heloRes.isSuccess()) throw new IOException();
            SMTPResponse fromRes = client.from(mittente);
            System.out.println("CLIENT: " + fromRes);
            if (!fromRes.isSuccess()) throw new IOException();
            SMTPResponse toRes = client.to(destinatario);
            System.out.println("CLIENT: " + toRes);
            if (!toRes.isSuccess()) throw new IOException();
            SMTPResponse dataRes = client.data(oggetto, messaggio);
            System.out.println("CLIENT: " + dataRes);
            if (!dataRes.isSuccess()) throw new IOException();
            SMTPResponse quitRes = client.quit();
            System.out.println("CLIENT: " + quitRes);
            System.out.println("Email inviata");
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
