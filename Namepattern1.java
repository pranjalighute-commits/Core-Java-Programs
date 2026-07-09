import java.util.*;
public class Namepattern1 {
 public static void main(String[] args) {
	String spaceBetweenLetters = "  ";
	int n = 5;

    String pp = "Name";
     for(int a = 0; a < args.length; a++) {
	if(args.length > 0) {
        pp = args[a];
	}
    
    
 
    for(int i = 0; i < n; i++) {
      for(int k = 0; k < pp.length(); k++) {
	char ch = Character.toUpperCase(pp.charAt(k));
	for(int j = 0; j <n; j++) {
            if(getConditionForLetters(ch,i,j,n)) {
                System.out.print("*");
            } else {
                System.out.print(" ");
            }
        }
     
        System.out.print(spaceBetweenLetters);
      }
       
	System.out.println();
    }
	System.out.println();
   
  }
}

	private static boolean getConditionForLetters(char p, int i, int j, int n) {
	 boolean ret = false;

	switch(p) {
	     case'A':
		ret = getConditionForA(i,j,n);
		break;

	     case'B':
 		ret =  getConditionForB(i,j,n); 
		break;

	     case'C':
 		ret =  getConditionForC(i,j,n); 
		break;

	     case'D':
 		ret =  getConditionForD(i,j,n); 
		break;

	     case'E':
 		ret =  getConditionForE(i,j,n); 
		break;

	     case'F':
 		ret =  getConditionForF(i,j,n); 
		break;

	     case'G':
 		ret =  getConditionForG(i,j,n); 
		break;
	 
	    case'H':
 		ret =  getConditionForH(i,j,n); 
		break;

	    case'I':
 		ret =  getConditionForI(i,j,n); 
		break;

	    case'J':
 		ret =  getConditionForJ(i,j,n); 
		break;

	    case'K':
 		ret =  getConditionForK(i,j,n); 
		break;

	    case'L':
 		ret =  getConditionForL(i,j,n); 
		break;

	    case'M':
 		ret =  getConditionForM(i,j,n); 
		break;

	    case'N':
 		ret =  getConditionForN(i,j,n); 
		break;

	    case'O':
 		ret =  getConditionForO(i,j,n); 
		break;

	    case'P':
 		ret =  getConditionForP(i,j,n); 
		break;

	    case'Q':
 		ret =  getConditionForQ(i,j,n); 
		break;

	    case'R':
 		ret =  getConditionForR(i,j,n); 
		break;

	    case'S':
 		ret =  getConditionForS(i,j,n); 
		break;

	    case'T':
 		ret =  getConditionForT(i,j,n); 
		break;

	    case'U':
 		ret =  getConditionForU(i,j,n); 
		break;

	    case'V':
 		ret =  getConditionForV(i,j,n); 
		break;

	    case'W':
 		ret =  getConditionForW(i,j,n); 
		break;

	    case'X':
 		ret =  getConditionForX(i,j,n); 
		break;

	    case'Y':
 		ret =  getConditionForY(i,j,n); 
		break;

	    case'Z':
 		ret =  getConditionForZ(i,j,n); 
		break;
	    }
	return ret;
	}


	private static boolean getConditionForA(int i, int j, int n) {
	return (i+j==n/2 || j-i==n/2 || i==n/2 || ((j==0 || j==n-1) && i>n/2) );
	}

	private static boolean getConditionForB(int i, int j, int n) {
	return (j == 0 || (i == 0 && j < n-1) ||            
       		(i == n/2 && j < n-1) ||          
       		(i == n-1 && j < n-1) ||          
       		(j == n-1 && i > 0 && i < n/2) || 
       		(j == n-1 && i > n/2 && i < n-1));
	}

	private static boolean getConditionForC(int i, int j, int n) {
	return ((i == 0 && j > 0) || (i == n-1 && j > 0) ||(j == 0 && i > 0 && i < n-1) );
	}

	private static boolean getConditionForD(int i, int j, int n) {
	return (j == 0 ||
       		((i == 0 || i == n - 1) && j < n - 1) ||
       		(j == n - 1 && i > 0 && i < n - 1));
	}

	private static boolean getConditionForE(int i, int j, int n) {
	return (j == 0 || i == 0 || (i == n/2 && j<=n/2) || i == n-1);
	}

	private static boolean getConditionForF(int i, int j, int n) {
	return (j == 0 || i == 0 || (i==n/2 && j<=n/2));
	}

	private static boolean getConditionForG(int i, int j, int n) {
	return ((j == 0 && i!=0 && i!=n-1)||
   		(i == 0 && j!=0 && j!=n-1)||
   		(i == n-1 && j!=0 && j!=n-1)||
   		(j == n-1 && (i >= n/2 || (i<n/4 && i>0)) && i!=0 && i!=n-1) ||
   		(i == n/2 && j >= n/2));
	}

	private static boolean getConditionForH(int i, int j, int n) {
	return (j==0 || j==n-1 || i==n/2);
	}

	private static boolean getConditionForI(int i, int j, int n) {
	return (i==0 || i==n-1 || j==n/2);
	}

	private static boolean getConditionForJ(int i, int j, int n) {
	return (i==0) || (j==n/2 && i!=n-1) || (j==0 && i>3*n/4 && i<n-1) || (i==n-1  && j<n/2 && j>0);
	}

	private static boolean getConditionForK(int i, int j, int n) {
	return (j==0 || (i+j==n-1  && j>n/2) || (i==j && j>=n/2) || (i==n/2 && j<n/2));
	}

	private static boolean getConditionForL(int i, int j, int n) {
	return (j==0 || i==n-1);
	}

	private static boolean getConditionForM(int i, int j, int n) {
	return (j==0 || j==n-1 || i==j && i<=n/2 && j<=n/2 || i+j==n-1 && i<=n/2 && j>=n/2 || i==n/2 && j==n/2 );
	}

	private static boolean getConditionForN(int i, int j, int n) {
	return (j==0 || j==n-1 || i==j );
	}

	private static boolean getConditionForO(int i, int j, int n) {
	return (i==0 && j>0 && j<n-1 || i==n-1 && j>0 && j<n-1 || 
	       j==0 && i>0 && i<n-1 || j==n-1 && i>0 && i<n-1);
	}

	private static boolean getConditionForP(int i, int j, int n) {
	return (j==0 || i==0 && j<n-1 || i==n/2 && j<n-1 || j==n-1 && i>0 && i<n/2 );
	}

	private static boolean getConditionForQ(int i, int j, int n) {
	return (i==0 && j>0 && j<n-1 || i==n-1 && j>0 && j<n-1 || 
	       j==0 && i>0 && i<n-1 || j==n-1 && i>0 && i<n-1 ||
	       i==j && i>=n/2 && j>=n/2 );
	}

	private static boolean getConditionForR(int i, int j, int n) {
	return (j==0 || i==0 && j<n-1 || i==n/2 && j<n-1 || j==n-1 && i>0 && i<n/2 ||
	       i==j && i>=n/2 && j>=n/2 );
	}

	private static boolean getConditionForS(int i, int j, int n) {
	return (i==0 && j>0  ||
	       i==n-1 && j<n-1 ||
	       j==0 && i>0 && i<n/2 ||
	       i==n/2 && j>0 && j<n-1 ||
	       j==n-1 && i>n/2 && i<n-1);
	}
	
	private static boolean getConditionForT(int i, int j, int n) {
	return (i==0 || j==n/2);
	}

	private static boolean getConditionForU(int i, int j, int n) {
	return (j==0 && i<n-1 ||
	       j==n-1 && i<n-1 ||
	       i==n-1 && j>0 && j<n-1);
	}

	private static boolean getConditionForV(int i, int j, int n) {
	return (j==i && i<n/2 ||
	       i+j==n-1 && i<n/2 ||
 	       i==n/2 && j==n/2);
	}

	private static boolean getConditionForW(int i, int j, int n) {
	return (j==0 || j==n-1 || 
	       i+j==n-1 && i>n/2 && j<n/2 ||
	       i==j && i>n/2 && j>n/2);
	}

	private static boolean getConditionForX(int i, int j, int n) {
	return (i==j || i+j==n-1);
	}

	private static boolean getConditionForY(int i, int j, int n) {
	return (i==j && i<n/2 && j<n/2 ||
	       i+j==n-1 && i<n/2 && j>n/2 ||
	       j==n/2 && i>=n/2);
	}

	private static boolean getConditionForZ(int i, int j, int n) {
	return (i==0 || i==n-1 || i+j==n-1);
	}

}