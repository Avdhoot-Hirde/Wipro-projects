package Project1;
public class Project1 {
    public static void data(int id){
        int[] EmpNo={1001,1002,1003,1004,1005,1006,1007};
        String[] EmpName={"Ashish","Sushma","Rahul","Chahat","Ranjan","Suman","Tanmay"};
        String[] Joindate={"01/04/2009","23/08/2012","12/11/2008","29/01/2013","16/07/2005","01/01/2000","12/06/2006"};
        char[] Designation_Code={'e','c','k','r','m','e','c'};
        String[] Department={"R&D","PM","Acct","Front Desk","Engg","Manufacturing","PM"};
        int[] basic={20000,30000,10000,12000,50000,23000,29000};
        int[] HRA={8000,12000,8000,6000,20000,9000,12000};
        int[] IT={3000,9000,1000,2000,20000,4400,10000};

        int emp=-1;
        for(int i=0;i<EmpNo.length;i++){
            if(EmpNo[i]==id){
                emp=i;
                break;
            }
        }
        if(emp==-1){
            System.out.println("There is no employee with empid: "+id);
            System.exit(1);
        }
        
        int DA=0;
        String Designation="";
        switch(Designation_Code[emp]){
            case 'e':
                DA=20000;
                Designation="Engineer";
                break;
            case 'c':
                DA=32000;
                Designation="Consultant";
                break;
            case 'k':
                DA=12000;
                Designation="clerk";
                break;
            case 'r':
                DA=15000;
                Designation="Receptionist";
                break;
            case 'm':
                DA=40000;
                Designation="Manager";
                break;


        }
        System.out.println("Emp No.\tEmp Name\tDepartment\tDesignation\tSalary");
        System.out.println(id+"\t"+EmpName[emp]+"\t\t"+Department[emp]+"\t\t"+Designation+"\t\t"+(basic[emp]+HRA[emp]+DA-IT[emp]));
    }
    public static void main(String[] args) {
        if(args.length==0){
            System.out.println("Enter a id: ");
            System.exit(1);
        }
        int id=Integer.parseInt(args[0]);
        data(id);
    }
}
