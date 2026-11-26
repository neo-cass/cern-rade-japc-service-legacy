package cern.servicetools;

import java.util.Properties;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class EmailSender {
	private static Properties mailServerConfig = new Properties();

	public static void sendEmail(String fromAddress, String toAddress,
			String subject, String text) throws MessagingException {
		Session session = Session.getDefaultInstance(mailServerConfig, null);
		MimeMessage message = new MimeMessage(session);
		InternetAddress internetToAddress = new InternetAddress(toAddress);
		InternetAddress internetFromAddress = new InternetAddress(fromAddress);
		message.setFrom(internetFromAddress);
		message.addRecipient(Message.RecipientType.CC, internetToAddress);
		message.setSubject(subject);
		message.setText(text);
		Transport.send(message);
	}

	public static void main(String[] args) {
		try {
			EmailSender.sendEmail("vit1307@yandex.ru", "vshaipov@cern.ch",
					"java mail test", "hello world");
		} catch (MessagingException e) {
			e.printStackTrace();
		}
	}
}
