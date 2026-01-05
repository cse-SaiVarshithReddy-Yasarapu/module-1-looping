class SpyNumber{
	public static void main(String[] args) {
		int a=132;
		int b=a;
		int sum=0;
		int prod=1;
		while(a>0){
			int temp=a%10;
			sum+=temp;
			prod*=temp;
			a=a/10;
		}

		if(sum==prod){
			System.out.println("Spy Number");;
		}
		else{
			System.out.println("Not a Spy Number");
		}
	}
}