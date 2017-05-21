package src.pkgModel.pkgPlayer;

public class PlayerImpl implements Player {
	private String name;
	private String pass;
	private int level;
	private int bestScore=0;
	
	public PlayerImpl(final String user, final String pw, final int lvl,final int score){
		this.name=user;
		this.pass=pw;
		this.level=lvl;
		this.bestScore=score;
	}
	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return this.name;
	}

	@Override
	public String getPass() {
		// TODO Auto-generated method stub
		return this.pass;
	}

	@Override
	public int getLevel() {
		// TODO Auto-generated method stub
		return this.level;
	}
	public void setLevel(int newLevel){
		this.level=newLevel;
	}
	public int getBestScore(){
		return this.bestScore;
	}
	public void updateScore(final int value){
		if(this.bestScore<value){
			this.bestScore = value;
		}
	}

}
