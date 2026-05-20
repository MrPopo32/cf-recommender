/**
 * An interface to compute predictions using a nearest neighbour collaborative 
 * filtering model.
 */

package rec.cf.nn.predictor;

import rec.cf.nn.neighbourhood.Neighbourhood;
import rec.dataset.Dataset;

public interface Predictor {
	/**
	 * @returns the target user's predicted rating for the target item or null if a prediction cannot be computed
	 * @param targetUserId - the id of the target user
	 * @param targetItemId - the id of the target item
	 * @param dataset - a Dataset object
	 * @param neighbourhood - a Neighbourhood object
	 */
	public Double getPrediction(int targetUserId, int targetItemId, Dataset dataset, Neighbourhood neighbourhood);
}
