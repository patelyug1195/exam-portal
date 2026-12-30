/*package com.exam.system.service.impl;

import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl {

	public void sendEmail(String subject, String message, String to) {

		String from = "tanvibenpatel19@gnu.ac.in";

		String host = "smtp.gmail.com";

		// get the system properties
		Properties properties = System.getProperties();
		System.out.println("PROPERTIES " + properties);

		// host set

		properties.put("mail.smtp.host", host);
		properties.put("mail.smtp.port", "465");
		properties.put("mail.smtp.ssl.enable", "true");
		properties.put("mail.smtp.auth", "true");

		// 1. to get the session object

		Session session = Session.getInstance(properties, new Authenticator() {

			@Override
			protected PasswordAuthentication getPasswordAuthentication() {

				return new PasswordAuthentication(from, "tanu#2001");
			}
		});

		session.setDebug(true);
		// 2. compose the message(text,file)

		MimeMessage mimeMsg = new MimeMessage(session);

		try {
			// from email
			mimeMsg.setFrom(from);

			// adding recipient to
			mimeMsg.addRecipient(Message.RecipientType.TO, new InternetAddress(to));

			// adding subject
			mimeMsg.setSubject(subject);

			// adding text to msg
//			mimeMsg.setText(message);
			mimeMsg.setContent(message, "text/html");

			// 3. send the message using transport class
			Transport.send(mimeMsg);

			System.out.println("Send done..");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
} 


//mimeMsg.setContent(message,"text/html");
 
*/
package com.exam.system.service.impl;

import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl {

	@Value("${spring.mail.username}")
	private String from;

	@Value("${spring.mail.password}")
	private String appPassword;

	public void sendEmail(String subject, String message, String to) {

		String host = "smtp.gmail.com";

		Properties properties = System.getProperties();

		properties.put("mail.smtp.host", host);
		properties.put("mail.smtp.port", "465");
		properties.put("mail.smtp.ssl.enable", "true");
		properties.put("mail.smtp.auth", "true");

		Session session = Session.getInstance(properties, new Authenticator() {

			@Override
			protected PasswordAuthentication getPasswordAuthentication() {

				return new PasswordAuthentication(from, appPassword);
			}
		});

		session.setDebug(true);

		MimeMessage mimeMsg = new MimeMessage(session);

		try {
			mimeMsg.setFrom(from);
			mimeMsg.addRecipient(Message.RecipientType.TO, new InternetAddress(to));
			mimeMsg.setSubject(subject);
			mimeMsg.setContent(message, "text/html");

			Transport.send(mimeMsg);

			System.out.println("Send done..");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}/// email service impl
