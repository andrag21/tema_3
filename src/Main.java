import java.util.*;

public class Main{
    public static void main(String[] args){

//        //Create an ArrayList<String> of student names
//        ArrayList<String> students= new ArrayList<>();
//
//        //Add at least 5 names
//        students.add("ana");
//        students.add("maria");
//        students.add("ioana");
//        students.add("ion");
//        students.add("andrei");
//
//        //Print all names
//        for(var name: students)
//        {
//            System.out.println(name);
//        }
//
//        //Remove the 3rd name
//        students.remove(2);
//
//        //verificare
//        System.out.println("after removing: ");
//        for(var name: students)
//        {
//            System.out.println(name);
//        }
//
//        //Create a List<Integer>
//        List<Integer> list=new ArrayList<>();
//
//        //Add 10 numbers
//        list.add(10);
//        list.add(20);
//        list.add(30);
//        list.add(40);
//        list.add(50);
//        list.add(60);
//        list.add(70);
//        list.add(80);
//        list.add(90);
//        list.add(100);
//
//        //Calculate the sum and average
//        var suma=0;
//        for(var i:list)
//        {
//            suma+=i;
//        }
//
//        double average=(double) suma/list.size();
//
//        System.out.println("\n======================\n");
//        System.out.println("suma="+suma);
//        System.out.println("average="+average);
//        System.out.println("\n======================\n");
//
//        //Given a list of integers, reverse it manually
//        List<Integer> numbers= Arrays.asList(1,2,3,4,5);
//        System.out.println("list:");
//        for(var i:numbers)
//        {
//            System.out.print(i+" ");
//        }
//        System.out.println();
//        System.out.println("after reverse: ");
//        for(var i=numbers.size()-1;i>=0;i--)
//        {
//            System.out.print(numbers.get(i)+" ");
//        }
//
//        //Given a sentence, split it into words
//        String s="ana maria ana ion ana andrei";
//        String[] bucati=s.split(" ");
//
//        //Store them in a Set<String>
//        Set<String > set=new HashSet<>();
//        for(var i:bucati)
//        {
//            set.add(i);
//        }
//
//        //Print unique words and their count
//        System.out.println();
//        System.out.println("unique words: ");
//        for(var i:set)
//        {
//            System.out.println(i);
//        }
//        //System.out.println();
//        System.out.println("count: "+set.size());
//
//        //ex 5.
//        //Input: "apple banana apple orange banana apple"
//        String text="apple banana apple orange banana apple";
//        String[] buc=text.split(" ");
//
//        //Use a Map<String, Integer>
//        Map<String, Integer> nr=new HashMap<>();
//
//        //Count how many times each word appears
//        for(var i:buc)
//        {
//           if(nr.containsKey(i))
//           {
//               nr.put(i, nr.get(i)+1);
//           }
//           else {
//               nr.put(i,1);
//           }
//        }
//        System.out.println(nr);
//
//        //Create a Map<String, String> (name → phone)
//        Map<String,String> phoneBook=new HashMap<>();
//        //Add entries
//        phoneBook.put("ana", "0711111111");
//        phoneBook.put("maria", "0722222222");
//        phoneBook.put("ion", "0733333333");
//        //Search by name
//        System.out.println(phoneBook.get("maria"));
//        //Print all entries
//        System.out.println();
//        for(var nume:phoneBook.keySet())
//        {
//            System.out.println(nume+", "+phoneBook.get(nume));
//        }

        //Store students in a List<Student>
        List<Student> students=new ArrayList<>();
        students.add(new Student("ana", 6));
        students.add(new Student("maria", 8));
        students.add(new Student("ion", 10));
        students.add(new Student("ana",6));
        //Print all students
        System.out.println("toti studentii: ");
        for(var s:students)
        {
            System.out.println(s);
        }
        //Find the student with the highest grade
        Student highestGrade=students.get(0);
        for(var s:students)
        {
            if(s.getGrade()>highestGrade.getGrade())
            {
                highestGrade=s;
            }
        }
        System.out.println();
        System.out.println("stud cu cea mai mare nota: "+highestGrade);

        //sort students by Name (alphabetically)
        students.sort((s1,s2)->s1.getName().compareTo(s2.getName()));
        System.out.println("sortare dupa nume: ");
        for(var s:students)
        {
            System.out.println(s);
        }
        //sort students by Grade (descending)
        students.sort((s1,s2)->s2.getGrade()- s1.getGrade());
        System.out.println();
        System.out.println("sortare dupa note: ");
        for(var s:students)
        {
            System.out.println(s);
        }

        //Remove Duplicates from Objects
        Set<Student> unic=new HashSet<>(students);
        System.out.println("fara duplicate: ");
        for(var s:unic)
        {
            System.out.println(s);
        }






    }
}