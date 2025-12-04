public class Dog extends Animal {
        static int dogsCount;

        public Dog(String name) {
            super(name);
            this.maxRunDistance = 500;
            this.maxSwimDistance = 10;
            dogsCount++;
        }
    }


