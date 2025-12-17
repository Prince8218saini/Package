package University;
import Com.College.Student;
import Com.College.Teacher;

public class Infomation
{
   Student s1;
   Teacher t1;
   public void show() {
	   System.out.println("=====Information======");
	   s1.detailStudent();
	   t1.detailTeacher();
   }
   public static void main(String[] args) {
	Infomation infomation = new Infomation();
	infomation.show();
}
}
