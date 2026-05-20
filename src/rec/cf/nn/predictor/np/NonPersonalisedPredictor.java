/**
 * Implements a non-personalised predictor for the target item by returning 
 * the mean target item rating.
 */

package rec.cf.nn.predictor.np;

import rec.cf.nn.neighbourhood.Neighbourhood;
import rec.cf.nn.predictor.Predictor;
import rec.dataset.Dataset;

public class NonPersonalisedPredictor implements Predictor {
	/**
	 * constructor - creates a new object
	 */
	public NonPersonalisedPredictor() {
	}
	
	/**
	 * @returns the target user's predicted rating for the target item or null if a prediction cannot be computed
	 * @param targetUserId - the id of the target user
	 * @param targetItemId - the id of the target item
	 * @param dataset - a Dataset object
	 * @param neighbourhood - a Neighbourhood object
	 */
	@Override
	public Double getPrediction(int targetUserId, int targetItemId, Dataset dataset, Neighbourhood neighbourhood) {
		// return the prediction of null if a prediction cannot be made
		if (dataset.getItemTrainRatings(targetItemId) == null)
			return null;
		else
			return dataset.getItemTrainRatingsMean(targetItemId);
	}
}
