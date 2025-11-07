/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smtpclient_siderisamuele5d;

/**
 *
 * @author sideri.samuele
 */
public class SMTPResponseParse {
    public static SMTPResponse parse(String rawResponse) throws IllegalArgumentException {
        String rispostaAggiustata = rawResponse.trim();
        String ultimaLinea = rispostaAggiustata;
        int code;
        String messaggio;
        
        if (rawResponse == null) {
            throw new IllegalArgumentException("La risposta è vuota.");
        }
        int lastNewlineIndex = rispostaAggiustata.lastIndexOf('\n');
        if (lastNewlineIndex != -1) {
            ultimaLinea = rispostaAggiustata.substring(lastNewlineIndex + 1);
        }
        ultimaLinea = ultimaLinea.trim();
        if (ultimaLinea.length() < 3) {
            throw new IllegalArgumentException();
        }
        try {
            String codeStr = ultimaLinea.substring(0, 3);
            code = Integer.parseInt(codeStr);
        } catch (Exception e) {
            throw new IllegalArgumentException();
        }
        if (ultimaLinea.length() > 4) {
            messaggio = ultimaLinea.substring(4);
        } else {
            messaggio = "";
        }
        return new SMTPResponse(code, messaggio, rawResponse);
    }
}