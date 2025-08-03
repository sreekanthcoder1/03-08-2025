@FunctionalInterface
interface ZeroParameter {
    void normalMethod();

}
class Best{
    public static void main(String[] args) {
        ZeroParameter zeroParameter = ()-> System.out.println("this is zero lambada expression");
        zeroParameter.normalMethod();

    }
}
