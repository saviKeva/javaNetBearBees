package bearAndHoneyBees.client;

public class Test {
	
	static Bee honeybees[];
	static Bear bear;
	
	public static void main(String[] args) {
		//int port = Integer.parseInt(args[0]);
		int numBee = 25;
		ClientService cs = new ClientService("localhost", 4001);
		
		honeybees = new Bee[numBee];
		bear = new Bear(cs);
		
		for(int i=0;i<numBee;i++) {
			honeybees[i] = new Bee(i, 1, cs);
		}
		
		bear.start();
		for(int i=0;i<numBee;i++) {
			honeybees[i].start();;
		}
		
		
	}

}
