package model;

public class Main {
    public static void main(String[] args) {
        Computadora pcGamer = new Computadora.Builder()
                .conCPU("Ryzen 13950X3D")
                .conGPU("NVIDIA RTX 9080 Ti")
                .conRam(128)
                .conDisco(20000)
                .conWifi(true)
                .build();

        System.out.println(pcGamer);
    }
}
