package LLD.Builder;

class Computer {
    private String brand;
    private String processor;
    private String ram;
    private String storage;
    private String gpu;

    private Computer(Builder builder) {
        this.brand = builder.brand;
        this.processor = builder.processor;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.gpu = builder.gpu;
    }

    public void display() {
        System.out.println(" " + brand + " " + processor + " " + ram + " " + storage + " " + gpu);
    }

    static class Builder {
        private String brand;
        private String processor;
        private String ram;
        private String storage;
        private String gpu;

        public Builder brand(String brand) {
            this.brand = brand;
            return this;
        }

        public Builder processor(String processor) {
            this.processor = processor;
            return this;
        }

        public Builder ram(String ram) {
            this.ram = ram;
            return this;
        }

        public Builder storage(String storage) {
            this.storage = storage;
            return this;
        }

        public Builder gpu(String gpu) {
            this.gpu = gpu;
            return this;
        }

        public Computer build() {
            return new Computer(this);
        }
    }
}



class Main {
    public static void main(String[] args) {
        Computer c1 = new Computer.Builder().brand("Asus")
                .processor("Intel")
                .ram("16GB")
                .storage("1TB")
                .gpu("RTX 5090")
                .build();

        c1.display();
    }
}


