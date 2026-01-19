package programs;

public class Occuranceofcharinstring {
	
	public static void occofcharinstring() {
		String str ="maya maya maya";
		char []s = str.toCharArray();
		
		for(int i=0;i<s.length;i++) {
			char ch = s[i];
			int count =0;
			if(ch=='*') {
				continue;
			}
			
			for(int j=0;j<s.length;j++) {
				if(s[j]==ch) {
					count++;
					s[j]='*';
				}
			}
			System.out.println("occurance of "+ ch +" is "+count);
		}
	}

	public static void main(String[] args) {
		occofcharinstring();
	}

}
