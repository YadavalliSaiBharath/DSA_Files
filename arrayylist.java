import java.util.*;

public class arrayylist {

    public void alist(){
        Scanner scan = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>(10);

//        list.add(92);
//        list.add(32);
//        list.add(42);
//        list.add(11);
//        list.add(53);
//
//        list.set(2,64);
//
//        System.out.println(list.contains(64));
//
//        System.out.println(list);

//        (or)

        for(int i = 0;i < 5;i++){
            list.add(scan.nextInt());
        }

        System.out.println(list);

        for(int i = 0;i <5;i++){
            System.out.print(list.get(i));
        }
    }

    public void multidimarrlist(){
        Scanner scan = new Scanner(System.in);
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        // this creats 3 lists inside one list
        for(int i =0;i < 3;i++){
            list.add(new ArrayList<>());
        }

        // now adding elements
        for(int i =0;i <3;i++){
            for(int j=0;j<3;j++){
                list.get(i).add(scan.nextInt());
            }
        }
        System.out.println(list);
    }
    public static void main(String[] args) {
        arrayylist array = new arrayylist();

        // array.alist();
        array.multidimarrlist();
    }
}
