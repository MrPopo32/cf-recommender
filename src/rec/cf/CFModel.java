/**
 * A collaborative filtering model interface
 */ 

package rec.cf;

public interface CFModel {
	/**
	 * fit the model
	 */
	public void fit();
	
	/**
	 * @returns the target user's predicted rating for the target item or null if a prediction cannot be computed
	 * @param targetUserId - the id of the target user
	 * @param targetItemId - the id of the target item
	 */
	public Double getPrediction(int targetUserId, int targetItemId);
}
