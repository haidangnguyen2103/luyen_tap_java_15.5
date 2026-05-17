public class Developer extends Employee {
    private int overtimeHours;

    public Developer(String id, String name, double baseSalary, int overtimeHours) {
        super(id, name, baseSalary);
        this.overtimeHours = overtimeHours;
    }

    public double caculatorSalary(){
        return getBaseSalary() +  (overtimeHours * 200000);
    }
}
