class BeautifulNumber {
	public static void main(String[] args) {
		
		// EVEN DIGIT COUNT === ODD DIGIT COUNT
			int a=1234;
			int even=0;
			int odd=0;
			while(a!=0){
				int temp=a%10;
				if(temp%2==0){
					even++;
				}
				else{
					odd++;
				}
				a=a/10;
			}
			if(even==odd){
				System.out.println("It is a BeautifulNumber");
			}
			else{
				System.out.println("It is Not a BeautifulNumber");
			}


		
	}
}