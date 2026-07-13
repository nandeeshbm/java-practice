package Statements;

public class Condition {
    public static void main(String[] args) {
        int salary = 5000;
        if(salary >= 50000){
            System.out.println("increase salary");
        }else if (salary >= 30000){
            System.out.println("decrease salary");
        }else{
            System.out.println("keep same");
        }
    }
}
