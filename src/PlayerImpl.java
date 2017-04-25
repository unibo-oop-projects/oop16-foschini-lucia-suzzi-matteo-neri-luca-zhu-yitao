package src;

public class PlayerImpl implements Player {
	private String name;
	private String pass;
	private int level;
	
	public PlayerImpl(final String user, final String pw, final int lvl){
		this.name=user;
		this.pass=pw;
		this.level=lvl;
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

}
