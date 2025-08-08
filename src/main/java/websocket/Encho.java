package websocket;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import jakarta.websocket.OnClose;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;

@ServerEndpoint("/app")
public class Encho {
	private static List<Session>session=new CopyOnWriteArrayList<>();
	@OnOpen
	public void open(Session s) {
		session.add(s);
		System.out.println("conn establshed " + s.getId());
	}

	@OnMessage
	public void message(String msg, Session s) throws IOException {
		for(Session ses:session) {
			if(ses.isOpen()&&!s.getId().equals(ses.getId()))
				ses.getBasicRemote().sendText(msg);	
		}
		
	}



	@OnClose
	public void close(Session s) {
		System.out.println("the user with session id" + s.getId() + "has terminted the connection");
	}

}
