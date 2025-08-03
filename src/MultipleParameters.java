@FunctionalInterface
interface MultipleParameters {
    int operation(int a ,int b);
}
 class Test3{
     public static void main(String[] args) {
         MultipleParameters add =(a,b)->a+b;
         MultipleParameters sub =(a,b)->a-b;
         System.out.println(add.operation(10,5));
         System.out.println(sub.operation(25,35));
     }
 }
