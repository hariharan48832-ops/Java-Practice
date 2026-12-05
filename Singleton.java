class Test {

    private static Test instance;

    private Test() {

    }

    public static Test getInstance() {

        if(instance == null) {
            instance = new Test();
        }

        return instance;
    }
}
    public class Main{
       public static void main(String[] args) {

        Test t1 = Test.getInstance();

        Test t2 = Test.getInstance();

        System.out.println(t1 == t2);

    }  
    }

   
