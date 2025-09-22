package Entities;

public class Snake extends Entity {
  public Snake(int start, int end) {
      super(start,end);
  }

  public int getStart() {
    return start;
  }

  public void setStart(int start) {
      this.start = start;
  }

  public int getEnd() {
      return end;
  }

  public void setEnd(int end) {
      this.end = end;
  }
}
