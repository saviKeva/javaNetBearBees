package bearAndHoneyBees.common;

import java.util.concurrent.Semaphore;

public class BHBMonitor implements BHBInterface {
	
	private int NUM_BEES=0;
	private int NUM_PORCIONS=0;
	
	private int beehive =0;
	Semaphore mutex;
	Semaphore bearS;
	
	

	public BHBMonitor(int nUM_BEES, int nUM_PORCIONS) {
		super();
		NUM_BEES = nUM_BEES;
		NUM_PORCIONS = nUM_PORCIONS;
		this.beehive = 0;
		mutex = new Semaphore(1);
		bearS = new Semaphore(0);
	}
	
	

	@Override
	public void honeybee(int id,int numP) {
		mutex.acquireUninterruptibly();
		beehive+=numP;
		if(beehive == NUM_PORCIONS) {
			bearS.release();
		}
		else {
			mutex.release();
		}
		
	}

	@Override
	public void bear() {
		bearS.acquireUninterruptibly();
		beehive = 0;
		mutex.release();
		
	}



	@Override
	public int beeHiveState() {
		
		return beehive;
	}

}
