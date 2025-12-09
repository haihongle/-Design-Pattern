package CreationalDesignPattern;

public class Factory {
    //Factory như một "nhà máy" tạo đối tượng. Thay vì bạn tự new, bạn gọi factory và nó tạo đối tượng cho bạn.

    // === 1. INTERFACE CHUNG ===
    interface Animal {
        void speak();
    }

    // === 2. CÁC LOẠI ĐỘNG VẬT ===
    static class Dog implements Animal {
        public void speak() { System.out.println("Gâu gâu!"); }
    }

    static class Cat implements Animal {
        public void speak() { System.out.println("Meo meo!"); }
    }

    static class Duck implements Animal {
        public void speak() { System.out.println("Cạp cạp!"); }
    }

    // === 3. FACTORY - NHÀ MÁY TẠO ĐỘNG VẬT ===
    static class AnimalFactory {
        public Animal createAnimal(String type) {
            switch(type.toLowerCase()) {
                case "dog":    return new Dog();
                case "cat":    return new Cat();
                case "duck":   return new Duck();
                default:       throw new RuntimeException("Không biết loại: " + type);
            }
        }
    }

    // === 4. SỬ DỤNG ===
    public static void main(String[] args) {
        AnimalFactory factory = new AnimalFactory();

        // Tạo động vật
        Animal dog = factory.createAnimal("dog");
        dog.speak();

        Animal cat = factory.createAnimal("cat");
        cat.speak();

        Animal duck = factory.createAnimal("duck");
        duck.speak();
    }
}