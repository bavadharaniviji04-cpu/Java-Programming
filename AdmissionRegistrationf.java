import java.util.Scanner;
public class AdmissionRegistrationf{
public static void main(Stringl] args){
Scanner sc = new Scanner(System.in);
int choice;
do{
System.out.println(" COLLEGE COURSE REGISTRSTION ");
System.out.printn("1. Enroll Student");
System.out.println("2. Exit");
System.out.printin("Entcr choice:");
choice=sc.nextInt();
sc.nextLine();
if(choice == 1){
System.out.println("Enter Student Name:");
String name = sc.nextLine();
System.out.println("Enter Course Name:");
String course = sc.nexLine();

System.out.println(" ENROLLMENT DETAILS");
System.out. println("Student:" + name);
System.out. println("Course:" + course);
System.out.println("ENROLLMENT SUCCESSFULLY”);
}
}
while(choice!=2);
System.out.println("EXITED");sc.close();
}
}