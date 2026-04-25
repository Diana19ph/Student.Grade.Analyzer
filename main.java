public class main{
    public static void main(String[] args) {
        String Name="Diana Tariverdiyeva";
        int[] grades={99,97,100,99,100,98};
        System.out.println("Telebenin Adı:"+Name.toUpperCase());
        int sum=0;
        int maxGrade= 0;
        System.out.println("---Bütün Qiymetler---");
        for(int i= 0; i<grades.length;i++){
            System.out.println("Qiymet"+(i+1)+":"+grades[i]);
        sum=sum+ grades[i];
        if(grades[i] > maxGrade) 
        maxGrade=grades[i];
    }
       System.out.println("-----------------");
       System.out.println("En Yüksek Qiymet:"+maxGrade);
       double average=sum/grades.length;
       System.out.println("Orta Bal:"+average);
       if(average>=51){
        System.out.println("Status:Kecdi");
       }
       else{
        System.out.println("Status:Qaldı");
       }











    }
}