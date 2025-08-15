package bearAndHoneyBees.client;

public class Bear extends Thread {
	
	private ClientService cs;
	
	

	public Bear(ClientService cs) {
		super();
		
		this.cs = cs;
	}


	@Override
	public void run() {
		for(int i=0;i<1;i++) {
			try {
				sleep((int) (Math.random()*1000));
				//skupljanje meda
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			cs.bear();

			//System.out.println("ACK - bear ate all portions from beeHive in time: " +  System.currentTimeMillis());
//			try {
//				sleep((int) (Math.random()*1000));
//				//skupljanje meda
//			} catch (InterruptedException e) {
//				
//				e.printStackTrace();
//			}
		}
		
	}

	public static void main(String[] args) {

	}

}
