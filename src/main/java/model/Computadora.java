package model;

public class Computadora {
    private String cpu;
    private String gpu;
    private int disco;
    private int ram;
    private boolean wifi;

    private Computadora(Builder builder) {
        this.cpu = builder.cpu;
        this.gpu = builder.gpu;
        this.disco = builder.disco;
        this.ram = builder.ram;
        this.wifi = builder.wifi;
    }

    @Override
    public String toString() {
        return "Computadora{" +
                "cpu='" + cpu + '\'' +
                ", gpu='" + gpu + '\'' +
                ", disco=" + disco +
                ", ram=" + ram +
                ", wifi=" + wifi +
                '}';
    }

    public static class Builder {
        private String cpu;
        private String gpu;
        private int disco = 256;
        private int ram = 8;
        private boolean wifi;

        public Builder conCPU(String cpu) {
            this.cpu = cpu;
            return this;
        }

        public Builder conGPU(String gpu) {
            this.gpu = gpu;
            return this;
        }

        public Builder conDisco(int disco) {
            this.disco = disco;
            return this;
        }

        public Builder conRam(int ram) {
            this.ram = ram;
            return this;
        }

        public Builder conWifi(boolean wifi) {
            this.wifi = wifi;
            return this;
        }

        public Computadora build() {
            if (cpu == null) throw new IllegalStateException("CPU requerido");
            if (ram < 4) throw new IllegalStateException("4 GB RAM minimo");
            return new Computadora(this);
        }
    }
}