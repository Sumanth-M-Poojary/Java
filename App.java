import java.util.Scanner;

enum Numbers{
    ZERO(0),
    ONE(1),
    TWO(2), 
    THREE(3),
    FOUR(4),
    FIVE(5),
    SIX(6),
    SEVEN(7),
    EIGHT(8),
    NINE(9),
    TEN(10),
    ELEVEN(11),
    TWELVE(12),
    THIRTEEN(13),
    FOURTEEN(14),
    FIFTEEN(15),
    SIXTEEN(16),
    SEVENTEEN(17),
    EIGHTEEN(18),
    NINETEEN(19),
    TWENTY(20),
    THIRTY(30),
    FORTY(40),
    FIFTY(50),
    SIXTY(60),
    SEVENTY(70),
    EIGHTY(80),
    NINETY(90),
    HUNDRED(100),
    THOUSAND(1000);

    public int number;

    private Numbers(int num){
        this.number=num;
    }

    public static String Getword(int n){
        return Numbers.values()[n].toString();
    }

    public String Convert(int n){

        if(n<0)
            return " Negative " +Convert(-n);

        if(n==0)
            return Getword(n);
        if (n>99999)
            return "OUT oF RAnge ";

        String res="";

        if(n>20000){
            res+=Getword(18+(n/10000))+" ";
            n%=10000;
        }
        if(n>1000){
            res+=Getword(n/1000)+" THOUSAND ";
            n%=1000;
        }
        if(n>100){
            res+=Getword(n/100)+" HUNDRED ";
            n%=100;
        }
        if(n>20)
            res+=Getword(18+(n/10))+" ";
            n%=10;
        if(n>0){
            res+=Getword(n);
        }
        return res.trim();
    }
}
 
public class App {

    public static void main(String[] args) {
        Numbers num=Numbers.EIGHTEEN;
        Scanner Sc= new Scanner(System.in);

        System.out.println("Enter number");
        int n =Sc.nextInt();

        System.out.println(num.Convert(n));
    }
}