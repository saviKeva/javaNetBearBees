package bearAndHoneyBees.client;

public class Bee extends Thread {
	
	private int id;
	private int numP;
	private ClientService cs;
	
	

	public Bee(int id, int numP, ClientService cs) {
		super();
		this.id = id;
		this.numP = numP;
		this.cs = cs;
	}


	@Override
	public void run() {
		for(int i=0;i<2;i++) {
			try {
				sleep((int) (Math.random()*1000));
				//skupljanje meda
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			cs.honeybee(id, numP);
			//System.out.println("ACK - bee " + id + " put " + numP + " portions in beeHive in time: " + System.currentTimeMillis());
		}
		}
		

	public static void main(String[] args) {

	}

}
