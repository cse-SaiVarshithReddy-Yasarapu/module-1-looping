class AutoBiographicalNumber {
	public static void main(String[] args) {
		// SUM OF THE DIGITS == COUNT OF THE DIGITS
			int a=1120;
			int sum=0;
			int count=0;
			while(a>0){
				int temp = a%10;
				count++;
				sum+=temp;
				a=a/10;
			}

			if(sum==count){
				System.out.println("It is AutoBiographicalNumber");
			}
			else{
				System.out.println("Not a AutoBiographicalNumber");
			}
	}
}