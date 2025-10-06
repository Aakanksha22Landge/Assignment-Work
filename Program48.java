package com.app;

class Box {
    double width, height, depth;

   
    Box(double w, double h, double d) {
        width = w;
        height = h;
        depth = d;
    }

  
    Box() {
        width = height = depth = 0;
    }

   
    Box(double len) {
        width = height = depth = len;
    }

    double volume() {
        return width * height * depth;
    }
}
public class Program48 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Box box1 = new Box(10, 20, 15);  
		 Box box2 = new Box();            
		 Box cube = new Box(7);           
         System.out.println("Volume of box1: " + box1.volume());
		 System.out.println("Volume of box2: " + box2.volume());
		 System.out.println("Volume of cube: " + cube.volume());	
	}

}
