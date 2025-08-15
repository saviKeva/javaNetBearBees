package bearAndHoneyBees.client;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;

import bearAndHoneyBees.common.BHBInterface;

public class ClientService implements BHBInterface {

	private String host;
	private int port;

	public ClientService(String host, int port) {
		this.host = host;
		this.port = port;
	}

	@Override
	public void honeybee(int id, int numP) {
		try (Socket server = new Socket(host, port);
				PrintWriter pw = new PrintWriter(new OutputStreamWriter(server.getOutputStream()), true);
				BufferedReader br = new BufferedReader(new InputStreamReader(server.getInputStream()))) {
			pw.println("BEE");
			pw.println(id + "#" + numP);
			String answer = br.readLine();
			System.out.println(answer);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void bear() {
		try (Socket server = new Socket(host, port);
				PrintWriter pw = new PrintWriter(new OutputStreamWriter(server.getOutputStream()), true);
				BufferedReader br = new BufferedReader(new InputStreamReader(server.getInputStream()))) {
			pw.println("BEAR");
			String answer = br.readLine();
			System.out.println(answer);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public int beeHiveState() {
		
		return 0;
	}

}
