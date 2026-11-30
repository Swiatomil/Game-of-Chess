import board.Board;
import board.Coordinates;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main(String[] args) {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    Scanner scanner=new Scanner(System.in);
    Board board = new Board();
    Coordinates from;
    Coordinates to;

    System.out.println(board);
    System.out.println("Ruch białych:");
    from= new Coordinates(scanner.nextLine());
    to=new Coordinates(scanner.nextLine());
    board.move(from,to);

    System.out.println(board);
    System.out.println("Ruch czarnych:");
    from= new Coordinates(scanner.nextLine());
    to=new Coordinates(scanner.nextLine());
    board.move(from,to);

    System.out.println(board);


}
