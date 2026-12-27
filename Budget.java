import java.util.*;

class Main{
	
	int count = 0;
	Saving s[] = new Saving[50];
	String m[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
	int mt = 3;
	int y = 2026;
	Scanner sc = new Scanner(System.in);
	
	void main(){


		
		for(int i=0; i<50; i++){
			
			s[i] = new Saving();
		}
		double salary = 0;
		double unalSal = 0;

		System.out.println("Enter your monthly salary");
		salary = sc.nextDouble();

		System.out.println("Your salary is Rs "+salary+" /-");

		while(true){

		System.out.println("================================== =\n"+
						   "< View Savings > ---------> Press 1 \n"+
						   "< Update salary > --------> Press 2 \n"+
						   "< Add Goal > -------------> Press 3 \n"+
						   "< Remove Goal > ----------> Press 4 \n"+
						   "< Move to next Month> ----> Press 5 \n"+
						   "< Close > ----------------> Press 6 \n"+
						   "================================== =");
		int ch = sc.nextInt();

			switch(ch){

				case 1:
					System.out.print("Salary : "+salary+" ");
					svin_display();
					bar_display((int)(salary/10));
					break;
				case 2:
					System.out.println("Enter new salary : ");
					salary = sc.nextDouble();
					break;
				case 3:
					addSav();
					break;
				case 4:
					System.out.println("Which goal do you want to remove?");
					int d = sc.nextInt();
					ripdel(d);
					break;
				case 5:
					mt++;
					if(mt == 12){
						mt = 0;
						y++;
					}
					System.out.println("Current Month : "+m[mt]);
					System.out.println("Current Year  : "+y);

					break;
				case 6:
					return;
				default:
					System.out.println("Wrong choice");

			}

		}


	}

	void bar_display(int l){
		
		for(int i=0; i<l; i++)
			System.out.print("=");
		System.out.println("\n");
	}

	void svin_display(){
		
		for(int j=0; j<count; j++){	
			
			String svin = "\n ____"+
						  "\n|____|"+" Goal : "+s[j].goal+
						  "\n|_<>_|"+" Cost : "+s[j].goalAmt+
						  "\n";
			
			System.out.println(svin+"\n\n");
			
		}
	}
	void ripdel(int d){
		
		for(int i=d; i<count; i++){
			
			s[i-1].goal = s[i].goal;
			s[i-1].goalAmt = s[i].goalAmt;
			s[i-1].currAmt = s[i].currAmt;
			s[i-1].time = s[i].time;
		}
		count--;
	}
	void addSav(){
		
		System.out.println("Enter your goal : ");
		sc.nextLine();
		s[count].goal = sc.nextLine();
		
		System.out.println("Enter the price : ");
		s[count].goalAmt = sc.nextFloat();
		
		//System.out.println("How much percent of your salary do you want to save?");
		

		/*if(unalSal<goalAmt && unalSal>0){
			s[count].time = goalAmt/unalSal;
		}*/
		count++;
		
	}
}

class Saving{
	
	String goal;
	float goalAmt;
	float currAmt;
	float time;
	
	Saving(){

		goal = "HUH";
		goalAmt = 0.0F;
		currAmt = 0.0F;
		time = 0.0F;
	}

	void main(){
	}


}
