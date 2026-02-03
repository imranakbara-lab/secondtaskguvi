package quvitaskfor;

class voter1 {
	
	int voterid;
	String name;
	int age;
	
	
	
	voter1(int voterid, String name, int age){
		
		if( age < 18) {
			
			throw new IllegalArgumentException("Invaid  For Voter :"+ name +", (Age "+ age +")");
			}
		
		   this.voterid = voterid;
		   this.name = name;
		   this.age = age;
		
		
	}
	
}


public class voter {
	public static void main(String[] agrs) {
		
	
		try {
		
		voter1 v1 = new voter1(100, "Imran", 40);
		System.out.println("Voter Created Sucessfully : " + v1 . name);
		
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
			
		}
		
		try {
		
		voter1 v2 = new voter1 (101, "akbar", 16);
		System.out.println("Ineligiable For Vote     : " + v2 . name);
		
		}catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
		
	}

}
