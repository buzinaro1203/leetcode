public class LengthOfLastWord {
  public static void main(String[] args) {
    String text = "Hello     World";
    System.out.println(lengthOfLastWord(text));

  }

  public static int lengthOfLastWord(String s) {
    int end = s.length() - 1;
    while (end >= 0 && s.charAt(end) == ' ') {
      end--;

      System.out.println("Valor end " + end);
    }
    int st = end;
    while (st >= 0 && s.charAt(st) != ' ') {
      st--;
      System.out.println("Valor de st " + st);
    }
    return end - st;
  }
}
