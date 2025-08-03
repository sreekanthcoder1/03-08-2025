public class CustomrException {
    static int fun(){
        try{
            throw new NullPointerException("demo");
        }catch (NullPointerException E){
            System.out.println("caught the fun");
            throw E;
        }
    }

    public static void main(String[] args) {

        try {
            fun();

        }catch (NullPointerException E){
            System.out.println("caught the exception");
        }

    }
}
