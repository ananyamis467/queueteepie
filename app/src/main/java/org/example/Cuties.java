package org.example;

class Puppy implements Cutie {
    @Override
    public String description() {
        return "A fluffy golden retriever puppy with big paws";
    }

    @Override
    public Integer cutenessRating() {
        return 10;
    }
}

class Kitty implements Cutie {
    @Override
    public String description() {
        return "A tiny tabby kitten with bright blue eyes";
    }

    @Override
    public Integer cutenessRating() {
        return 9;
    }
}

class PygmyMarmoset implements Cutie {
    @Override
    public String description() {
        return "A teeny pygmy marmoset that fits in your hand";
    }

    @Override
    public Integer cutenessRating() {
        return 10;
    }
}
