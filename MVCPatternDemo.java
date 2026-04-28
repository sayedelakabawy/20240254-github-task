public class MVCPatternDemo {

    public static void main(String[] args) {

        // create model
        Employee model = new Employee(1, "Sayed", "sayed@gmail.com");

        // create view
        EmployeeView view = new EmployeeView();

        // create controller
        EmployeeController controller = new EmployeeController(model, view);

        // display data
        controller.updateView();

        System.out.println("\nAfter Update:\n");

        // update data
        controller.setEmployeeName("Ahmed");
        controller.setEmployeeEmail("ahmed@gmail.com");

        // display again
        controller.updateView();
    }
}