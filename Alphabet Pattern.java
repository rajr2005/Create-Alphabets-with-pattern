package stringtask;import java.util.Scanner;

public class patternkeerthi {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String:");
		String name=sc.nextLine();
		int l=9;
		int s=name.length();
		for(int i=0;i<l;i++) {
		for(int k=0;k<s;k++) {
			char ch=name.charAt(k);
		switch (ch){
		case 'K'|'k':			
				for(int j=0;j<l;j++) {
					if(j == 0 || i + j == l/2 || i - j == l/2) {
						System.out.print("#");
					}else {
						System.out.print(" ");
					}
					
			}
			break;
		case 'E'|'e':
				for(int j=0;j<l;j++) {
					if(j==0||i==0||i==l-1||i==l/2) {
						System.out.print("#");
					}else {
						System.out.print(" ");
					}
				}
				break;
		case 'R'|'r':
			for(int j=0;j<l;j++) {
				if(j==0||(i==0&&j!=l-1)||(i==l/2&&j!=l-1)||i-j==l/2||(j==l-1&&i<l/2)) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}
				
			break;
		case 'T'|'t':
			for (int j=0;j<l;j++) {
				if(i==0||j==l/2) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'I'|'i':
			for (int j=0;j<l;j++) {
				if(i==0||i==l-1||j==l/2) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'H'|'h':
			for(int j=0;j<l;j++) {
				if(j==0||j==l-1||i==l/2) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'A'|'a':
			for(int j=0;j<l;j++) {
				if(j==0||j==l-1||i==0||i==l/2) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'B'|'b':
			for(int j=0;j<l;j++) {
				if(j==0||(i==0&&j!=l-1)||(i==l/2&&j!=l-1)||(i==l-1&&j!=l-1)||(j==l-1&&i!=0&&i!=l/2&&i!=l-1)) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'C'|'c':
			for(int j=0;j<l;j++) {
				if(j==0||i==l-1||i==0) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'D'|'d':
			for(int j=0;j<l;j++) {
				if(j==0||(j==l-1&&i!=0&&i!=l-1)||(i==0&&j!=l-1)||(i==l-1&&j!=l-1)) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'F'|'f':
			for(int j=0;j<l;j++) {
				if(j==0||i==0||i==l/2) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'G'|'g':
			for(int j=0;j<l;j++) {
				if(j==0||i==0||i==l-1||(j==l-1&&i>=l/2)||(i==l/2&&j>=l/2)) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'J'|'j':
			for(int j=0;j<l;j++){
				if(i==0||j==l/2||(i==l-1&&j<=l/2)||(j==0&&i>l/2)) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'L'|'l':
			for(int j=0;j<l;j++) {
				if(i==l-1||j==0) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'M'|'m':
			for(int j=0;j<l;j++) {
				if(j==0||j==l-1||(i==j&&i<=l/2)||(j==l-(i+1)&&i<=l/2)) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'N'|'n':
			for(int j=0;j<l;j++) {
				if(j==0||j==l-1||i==j) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'O'|'o':
			for(int j=0;j<l;j++) {
				if(i==0||i==l-1||j==0||j==l-1) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'p'|'P':
			for(int j=0;j<l;j++) {
				if(j==0||(j==l-1&&i<=l/2)||i==l/2||i==0) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'Q'|'q':
			for(int j=0;j<l;j++) {
				if(j==0||j==l-1||i==0||i==l-1||(i==j&&i>=l/2)) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 's'|'S':
			for(int j=0;j<l;j++) {
				if(i==0||i==l/2||i==l-1||(j==0&&i<=l/2)||(j==l-1&&i>=l/2)) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'u'|'U':
			for(int j=0;j<l;j++) {
				if((j==0&&i!=l-1)||(j==l-1&&i!=l-1)||(i==l-1&&j!=0&&j!=l-1)) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'v'|'V':
			for (int j=0;j<2*l-1;j++) {
				if(j==i||j==(2*l-2-i)) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}
			break;
		case 'w'|'W':
			for(int j=0;j<l;j++) {
				if(j==0||j==l-1||(i==j&&i>=l/2)||(i+j==l-1&&i>l/2)){
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'x'|'X':
			for(int j=0;j<l;j++) {
				if(i==j||i==(l-1)-j) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'y'|'Y':
			for(int j=0;j<l;j++) {
				if((i==j&&i<=l/2)||(i==(l-1)-j&&i<=l/2)||(j==l/2&&i>=l/2)) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case 'z'|'Z':
			for(int j=0;j<l;j++) {
				if(i==0||i==l-1||i==(l-1)-j) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case '1':
			for(int j=0;j<l;j++) {
				if(j==l/2) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case '2':
			for (int j=0;j<l;j++) {
				if(i==0||i==l/2||i==l-1||(j==0&&i>l/2)||(j==l-1&&i<=l/2)) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case '3':
			for(int j=0;j<l;j++) {
				if(j==l-1||i==0||i==l/2||i==l-1) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case '4':
			for(int j=0;j<l;j++) {
				if(i==l/2||j==l-1||(j==0&&i<=l/2)) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case '5':
			for(int j=0;j<l;j++) {
				if(i==0||i==l/2||i==l-1||(j==0&&i<=l/2)||(j==l-1&&i>l/2)) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case '6':
			for(int j=0;j<l;j++) {
				if(i==0||i==l/2||i==l-1||j==0||(j==l-1&&i>=l/2)) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case '7':
			for(int j=0;j<l;j++) {
				if(i==0||i==(l-1)-j) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case '8':
			for(int j=0;j<l;j++) {
				if((i==0&&j!=0&&j!=l-1)||(i==l/2&&j!=0&&j!=l-1)||(i==l-1&&j!=0&&j!=l-1)||(j==0&&i!=0&&i!=l/2&&i!=l-1)||(j==l-1&&i!=0&&i!=l/2&&i!=l-1)) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case '9':
			for(int j=0;j<l;j++) {
				if(i==0||i==l/2||i==l-1||j==l-1||(j==0&&i<=l/2)) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
		case '0':
			for(int j=0;j<l;j++) {
				if((i==0&&j!=0&&j!=l-1)||(i==l-1&&j!=0&&j!=l-1)||(j==0&&i!=0&&i!=l-1)||(j==l-1&&i!=0&&i!=l-1)) {
					System.out.print("#");
				}else {
					System.out.print(" ");
				}
			}break;
			default:
				for(int j=0;j<l;j++) {
					System.out.print(" ");
				}
		}
		System.out.print(" ");
		}
		
		System.out.println();	
		}
	}
}