import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Main15_5 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        HashSet<String> set =  new HashSet<>();
        ArrayList<Employee> arr =  new ArrayList<>();

        System.out.println("Quá trình thêm nhân viên");
        String id1 = "NV1";
        if(!set.contains(id1)){
            set.add(id1);
            arr.add(new Developer(id1, "nguyễn văn A", 15000000, 10));
            System.out.println("đã thêm nhân viên :" + id1);
        }

        String id2 = "NV2";
        if(!set.contains(id2)){
            set.add(id2);
            arr.add(new Developer(id2, "nguyễn văn A", 25000000, 12));
            System.out.println("đã thêm nhân viên :" + id2);
        }

        String id3 = "NV3";
        if(!set.contains(id3)){
            set.add(id3);
            arr.add(new Developer(id3, "nguyễn văn A", 35000000, 15));
            System.out.println("đã thêm nhân viên :" + id3);
        }

        System.out.println("----bảng lương tháng 5----");
        double tongQuyLuong = 0;
        for(Employee emp : arr){
            emp.displayinfor();
            double luongNhanDuoc = emp.caculatorSalary();
            System.out.println("Lương nhận được :" + luongNhanDuoc + "VND\n");
            tongQuyLuong += luongNhanDuoc;
        }
        System.out.println("tổng quỹ lương công ty  là :" + tongQuyLuong);


        HashMap<String, Employee> map = new  HashMap<>();
        for(Employee emp : arr){
            map.put(emp.getId(), emp);
        }
        System.out.println("---Tra cứu Hồ sơ---");
        System.out.println("nhập mã nhân viên:");
        String search = sc.nextLine().trim();

        if(map.containsKey(search)){
            System.out.println("đã tìm thấy hồ sơ:");
            Employee  foundemp = map.get(search);
            foundemp.displayinfor();
        } else {
            System.out.println("ko tìm thấy mã nhân viên" + " " + search);
        }

    }
}
