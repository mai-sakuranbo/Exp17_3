class Student { 
  String name; 
  int score; 
  } 
  
  class Teacher { 
  void introduceStudent(Student s) { 
  System.out.println(s.name + "さんです。成績は " + s.score 
  + " 点です。みなさん、よろしくね。"); 
  } 
  } 
  
  public class SchoolDays { 
  public static void main(String[] args) { 
  Teacher sudo = new Teacher(); 
  
  Student taro = new Student(); 
  taro.name = "太郎"; 
  taro.score = 40; 
  
  System.out.println("=== 先生が太郎を紹介する ==="); 
  sudo.introduceStudent(taro); 
  } 
  } 