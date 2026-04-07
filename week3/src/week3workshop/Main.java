package week3workshop;
class Box {
    int width;
    int height;
    int depth;

    Box() {
        width = 10;
        height = 12;
        depth = 8;
    }

    Box(int length) {
        width = length;
        height = length;
        depth = length;
    }

    Box(int w, int h, int d) {
        width = w;
        height = h;
        depth = d;
    }

    void getVolume() {
        int volume = width * height * depth;
        System.out.println("Volume: " + volume);
    }
}

public class Main {
    public static void main(String[] args) {

        Box box1 = new Box();
        box1.getVolume(); 
        Box box2 = new Box(5);
        box2.getVolume(); 

        Box box3 = new Box(3, 4, 5);
        box3.getVolume(); 
    }
}

