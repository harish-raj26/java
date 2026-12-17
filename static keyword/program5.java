class Chart{
    
    
    static int total=0;
    int chart;
    Chart(int Chart){
        this.chart=Chart;
        customer(chart);

    }
 static void customer(int chart){
    total=total+chart;

 }  
 static void display(){
    System.out.println(total);
 }

}
public class program5{
    public static void main(String[] args) {
        Chart ch1=new Chart(30);
        
        Chart ch2=new Chart(40);
        
        Chart.display();

    }
}