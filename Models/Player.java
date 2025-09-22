package Models;

public class Player {
  private String name;
  private int currPos;

  public Player(String name) {
      this.setName(name);
      this.setCurrPos(0);
  }

  public String getName() {
      return name;
  }

  public void setName(String name) {
      this.name = name;
  }

  public int getCurrPos() {
      return currPos;
  }

  public void setCurrPos(int currPos) {
      this.currPos = currPos;
  }
}
