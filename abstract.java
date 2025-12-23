abstract class vehicle{
   abstract void makerpm();
   void sound(){
     System.out.println("8750rpm");
     }
}
class ApacheRTR160 extends vehicle{
  void makerpm(){
    System.out.println("8750");
  }
  
  void speed(){
    System.out.println("110km");
  }
}
    class main {
  public static void main(String[] args){
    ApacheRTR160 a1=new ApacheRTR160();
    a1.speed();
    a1.sound();
    
  }
}