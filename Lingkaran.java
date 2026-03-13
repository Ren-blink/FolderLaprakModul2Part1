package FolderLaprakModul2Part1;

public class Lingkaran {
    public static float PI = 3.14f;
    public float r; //ditambahkan static disini //static dihapus

    public Lingkaran(float r) {
        this.r = r;
    }

    public static float luas() { //nambahin static lagi disini
        return PI * r * r;
    }

    public static float keliling() { //dibuat method static keliling()
        return 2 * PI * r;
    }
}
