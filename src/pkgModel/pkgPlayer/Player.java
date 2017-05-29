package src.pkgModel.pkgPlayer;
/**
 * Interface that specify some method for the Player
 * 
 *
 */
public interface Player {
	/**Method used to get the current player username
	 * 
	 * @return  Player's name
	 */
	public String getName();
	
	/**Method used to get the current player password
	 * 
	 * @return Player's password
	 */
	public String getPass();
	
	/**Method that returns the player reached level 
	 * 
	 * @return Player's level
	 */
	public int getLevel();
	
	/**Method that updates the current player reached level
	 * 
	 * @param newLevel update level to set
	 */
	public void setLevel(int newLevel);
	
	/**Method used to obtain the best score
	 * 
	 * @return Player's best score across all levels
	 */
	public int getBestScore();
	
	/**Method used to update the user best score
	 * 
	 * @param value new score to set
	 */
	public void updateScore(final int value);

}
