package src.pkgModel.pkgPlayer;

public interface Player {
	public String getName();
	public String getPass();
	public int getLevel();
	public void setLevel(int newLevel);
	public int getBestScore();
	public void updateScore(final int value);

}
