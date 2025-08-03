interface LambdaExpression {
    void abstractFun(int x);
    default void normalFun(){
        System.out.println("hell0");
    }
}
class Test{
    public static void main(String[] args) {
        LambdaExpression lambdaExpression= (int x)-> System.out.println(2*x);
        lambdaExpression.abstractFun(10);
    }
}
