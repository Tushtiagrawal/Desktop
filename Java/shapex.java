
 class shape{
    void area(){
        System.out.println("yes!!I'm in the area");

    }
}
class square extends shape{
    @Override
    void area(){
        System.out.println("square of a side");
    }
}
class circle extends shape{
    @Override
    void area(){
        System.out.println("pie*r*r");

    }
}
class triangle extends shape{
    @Override
    void area(){
        System.out.println("1/2*l*b");
    }
}
public class shapex{
public static void main(String[] args) {
    shape shape =new shape();
    circle c =new circle();
    triangle t=new triangle();
    square s= new square();
    s.area();
  t.area(); 
}
}

