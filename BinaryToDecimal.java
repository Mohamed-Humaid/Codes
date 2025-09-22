public class BinaryToDecimal {
    public static void BinToDec(int num){
        int pow = 0;
        int dec = 0;
        while(num>0){
            int ld = num%10;
            dec = dec + (ld * (int)Math.pow(2,pow));
            pow++;
            num = num/10;
        }
        System.out.printf("Decimal : %d",dec);
    }
    public static void main(String args[]){
        BinToDec(101);
    }
}
