package student.io;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;
import java.util.Map;
class Students1{
	int rollno;
	String name;
	int marks ;
	String department;
	
	public Students1(int rollno, String name, int marks , String department) {
		this.rollno = rollno;
		this.name = name;
		this.marks = marks;
		this.department = department;
	}
	@Override
	public String toString(){
		return "RollNo: "+rollno+ " Name : "+name+" marks: "+marks+ " Department: "+department;
	}
}
public class StudentRankingSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Students1> list = new ArrayList<>();
		
		list.add(new Students1(101,"Vikas",111,"CSE"));
		list.add(new Students1(102,"Nive",59,"IT"));
		list.add(new Students1(103,"Oli",61,"Mechanical"));
		list.add(new Students1(104,"Subha",101,"Civil"));
		list.add(new Students1(105,"Sharmi",88,"ECE"));
		list.add(new Students1(106,"Sree",100,"EEE"));
		list.add(new Students1(107,"Nivetha",60,"Agri"));
		list.add(new Students1(108,"Vishnu",112,"CSE"));
		list.add(new Students1(109,"Jobika",54,"IT"));
		list.add(new Students1(110,"Moni",68,"Mechanical"));
		list.add(new Students1(111,"Sabari",70,"Civil"));
		list.add(new Students1(112,"aditi",81,"ECE"));
		list.add(new Students1(113,"Shreela",102,"EEE"));
		list.add(new Students1(114,"Dharu",90,"Agri"));
		
		Collections.sort(list ,(s1,s2) -> s2.marks - s1.marks);
		System.out.println("-----------------Student stored by mark--------------------");
		for(Students1 s : list) {
			System.out.println(s);
		}
		Collections.sort(list,(s1,s2) -> s1.name.compareTo(s2.name));
		System.out.println("----------------Student stored by name-----------------------");
		for(Students1 s : list) {
			System.out.println(s);
		}
		Collections.sort(list,(s1,s2) -> s2.rollno - s1.rollno);
		System.out.println("----------------Student stored by Rollno-------------------------");
		for(Students1 s : list) {
			System.out.println(s);
		}
		Collections.sort(list ,(s1,s2) -> s2.marks - s1.marks);
		System.out.println("---------------------Top 5 Students----------------------");
		for(int i=0;i<5;i++) {
			System.out.println(list.get(i));
		}
		HashMap<String, Students1> topper = new HashMap<>();

        for (Students1 s : list) {

            if (!topper.containsKey(s.department) || s.marks > topper.get(s.department).marks) {

                topper.put(s.department, s);
            }
        }

        System.out.println("\n---------------Department Wise Topper -----------------");

        for (Map.Entry<String, Students1> entry : topper.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // Count Students Above 80
        int count = 0;

        for (Students1 s : list) {
            if (s.marks > 80) {
                count++;
            }
        }

        System.out.println("\nStudents Scoring Above 80 = " + count);
		
		
	}
}
