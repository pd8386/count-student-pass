import java.util.Scanner;

public class Student {

	public static void main(String[] args) {
		int size;
		 int[] a;
		 Scanner sc = new Scanner(System.in);
		 do {
		     System.out.print("Nhap kich thuoc:");
		     size = sc.nextInt();
		     if (size > 30)
		         System.out.println("Kich thuoc mang khong vuot qua 30");
		 } while (size > 30);
		 
		 a = new int[size];
		 int i = 0;
		 while (i < a.length) {
		     System.out.print("Nhap diem cua sinh vien " + (i + 1) + ": ");
		     a[i] = sc.nextInt();
		     i++;
		 }
		 
		 int count = 0;
		 System.out.print("Danh sach diem sinh vien: ");
		  for (int j = 0; j < a.length; j++) {
		      System.out.print(a[j] + "\t");
		      if (a[j] >= 5 && a[j] <= 10)
		          count++;
		  }
		  System.out.print("\n So luong sinh vien pass " + count);
	}

}
