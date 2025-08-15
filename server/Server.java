package bearAndHoneyBees.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import bearAndHoneyBees.common.BHBInterface;
import bearAndHoneyBees.common.BHBMonitor;

public class Server implements Runnable {
	
	private ServerSocket serverSocket;
	private ExecutorService pool;
	private volatile boolean terminated = false;
	private int port;
	private BHBInterface bhbI;
	
	//final static int poolSize =20;
	
	private void start(int port, int numBees, int beeHiveCap,int poolSize) throws IOException {
		
		try {
			this.serverSocket = new ServerSocket(port);
			pool = Executors.newFixedThreadPool(poolSize);
			pool.submit(this); //pokretanje servera
			bhbI = new BHBMonitor(numBees, beeHiveCap);
			
			
		} catch (IOException e) {
			
			throw new IOException("Server can not be created on port " + port);
		}
		
	}
	
	private void shutdown() throws IOException {
		
		try {
			this.terminated = true;
			serverSocket.close();
		} catch (IOException e) {
			
			throw new IOException("Shut down failed! ServerSocket can't be closed! ");
		}
	}
	
	public static void safeShutdown(ExecutorService pool) {
		pool.shutdown();
		try {
			if(!pool.awaitTermination(60, TimeUnit.SECONDS)) {
				pool.shutdownNow();
				if(!pool.awaitTermination(60, TimeUnit.SECONDS)) {
					System.err.println("Service did not terminate! ");
				}
			}
		} catch (InterruptedException e) {
			
			pool.shutdownNow();
			Thread.currentThread().interrupt();
		}
	}

	@Override
	public void run() {
		while(!terminated) {
			try {
				Socket client = serverSocket.accept();
				protocolMethod(client);
			} catch (IOException e) {
				System.out.println(bhbI.beeHiveState());
				e.printStackTrace();
			}
			
		}
	}

	private void protocolMethod(Socket client) {
		Future<Void> future = pool.submit(new Callable<Void>() {

			@Override
			public Void call() throws Exception {
				RequestHandler rh = new RequestHandler(client,bhbI);
				rh.run();
				return null;
			}
		});
	}

	public static void main(String[] args) {
		Server s = new Server();
		
		try {
			s.start(4001, 25, 50, 20);
			System.out.println("Server started. Press enter to terminate server!");
			System.in.read(); // waiting for enter
			
			s.shutdown();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		

	}

}
