package Bai5_SendMail;

import java.io.IOException;
import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/bai5")
public class SendEmail extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	req.getRequestDispatcher("/views/Bai5/Form.jsp").forward(req, resp);
}
@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	resp.setContentType("text/html,charset=utf-8");
	resp.setCharacterEncoding("UTF-8");
	req.setCharacterEncoding("UTF-8");
	String to = req.getParameter("to");
	String subject = req.getParameter("subject");
	String boby = req.getParameter("body");
	final String usename = req.getParameter("form");
	final String password = "zehjufczkzsdlich";

	Properties props = new Properties();
	props.put("mail.smtp.auth", "true");
	props.put("mail.smtp.starttls.enable", "true"); // Thêm dòng này để bật TLS
	props.put("mail.smtp.host", "smtp.gmail.com");
	props.put("mail.smtp.port", "587");


	Session session = Session.getInstance(props, new Authenticator() {
		@Override
		protected PasswordAuthentication getPasswordAuthentication() {
			return new PasswordAuthentication(usename, password);
		}
	});

	try {
		MimeMessage message = new MimeMessage(session);
		message.setFrom(new InternetAddress(usename));
		message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
		message.setSubject(subject);
		message.setText(boby);

		Transport.send(message);
		req.setAttribute("message", "Gửi mail thành công");
	} catch (Exception e) {
		req.setAttribute("message", "Gửi mail thất bại: " + e.getMessage());
		throw new RuntimeException(e);
	}req.getRequestDispatcher("/views/Bai5/Form.jsp").forward(req, resp);
	}
}
