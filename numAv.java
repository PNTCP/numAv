import java.util.Scanner;

public class numAv{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        double average = 0;
        int count = 0;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int evenCount = 0 ;
        int oddCount = 0 ;

        System.out.println("กรอกตัวเลขไปเรื่อยๆ และพิมพ์ -1 เพื่อหยุด"); 

        while(true){
            int num = sc.nextInt();

            if (num == -1){
                break;
            }
            sum += num;
            count++;
            average = sum / count;

            if (num > max){
                max = num;
            }
            if(num < min){
                min = num;
            }

            if (num % 2 == 0){
                evenCount++;

            } else {
                oddCount++;
            }
        }
        System.out.println("ผลรวมได้ : " +sum); 
        System.out.println("ตัวเลขมีทั้งหมด : " +count +" ตัว");
        System.out.println("ได้ค่าเฉลี่ย : " +average); 
        System.out.println("เลขที่มากที่่สุด : " +max); 
        System.out.println("เลขที่น้อยที่สุด : " +min); 
        System.out.println("เลขคู่มี : " +evenCount); 
        System.out.println("เลขคี่มี : " +oddCount); 

    }
}