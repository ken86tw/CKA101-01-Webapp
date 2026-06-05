package com.member.model;

import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class MailService {

	//上傳GIT先把 Gmail 資訊改掉，不然老師的信箱可能被盜用
    private final String myGmail = "my@Gmail";
    private final String myGmailPassword = "myGmailPassword";

    public void sendVerificationMail(String to, String memberName, String verifyLink) {

        String subject = "The Star Hotel 會員信箱驗證";

        String messageText =
                memberName + " 您好：\n\n"
                + "請點選以下連結完成會員信箱驗證：\n"
                + verifyLink + "\n\n"
                + "此驗證連結將於 10 分鐘後失效。\n\n"
                + "The Star Hotel";

        sendMail(to, subject, messageText);
    }

    public void sendMail(String to, String subject, String messageText) {

        try {
            Properties props = new Properties();
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "465");
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.ssl.enable", "true");

            Session session = Session.getInstance(props, new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(myGmail, myGmailPassword);
                }
            });

            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(myGmail));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));

            message.setSubject(subject, "UTF-8");
            message.setText(messageText, "UTF-8");

            Transport.send(message);
            System.out.println("驗證信傳送成功：" + to);

        } catch (MessagingException e) {
            System.out.println("驗證信傳送失敗：" + to);
            e.printStackTrace();
        }
    }
}