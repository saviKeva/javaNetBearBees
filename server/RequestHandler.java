package bearAndHoneyBees.server;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;

import bearAndHoneyBees.common.BHBInterface;

public class RequestHandler extends Thread {

	private Socket clientSocket;
	private BHBInterface bhbIH;

	public RequestHandler(Socket clientSocket, BHBInterface bhbIH) {
		super();
		this.clientSocket = clientSocket;
		this.bhbIH = bhbIH;
	}

	@Override
	public void run() {
		try (Socket client = this.clientSocket;
				PrintWriter pw = new PrintWriter(new OutputStreamWriter(client.getOutputStream()), true);
				BufferedReader br = new BufferedReader(new InputStreamReader(client.getInputStream()))) {
			String in = br.readLine();

			if (in.equalsIgnoreCase("BEE")) {
				String din = br.readLine();
				String[] arguments = din.split("#");
				int id = Integer.parseInt(arguments[0]);
				int numP = Integer.parseInt(arguments[1]);

				bhbIH.honeybee(id, numP);

				pw.println("ACK - bee " + id + " put " + numP + " portions in beeHive in time: "
						+ System.currentTimeMillis());

			} else if (in.equalsIgnoreCase("BEAR")) {

				bhbIH.bear();
				pw.println("ACK - bear ate all portions from beeHive in time: " + System.currentTimeMillis());
			} else {
				throw new IllegalArgumentException("Unexpected operation code: " + in);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
