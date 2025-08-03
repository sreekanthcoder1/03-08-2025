import java.util.ArrayList;

class WithParameter {
    public static void main(String[] args) {
        ArrayList<Integer>list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);

        System.out.println("Print the stored Parameter List:");
        list.forEach(n-> System.out.println(n));

        System.out.println("after the prinrting values:");
        list.forEach(n->{
            if(n%2==0){
                System.out.println(n);
            }
        });
    }

}
