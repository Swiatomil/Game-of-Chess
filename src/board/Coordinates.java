package board;

public record Coordinates(int letter, int number) {
    public Coordinates(String coord){
        this(Character.toLowerCase(coord.charAt(0))-96,Character.toLowerCase(coord.charAt(1))-48);
    }

}

