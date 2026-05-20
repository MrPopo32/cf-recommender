/**
 * Implements the simple average predictor for user-based CF
 */

package rec.cf.nn.predictor.ub;

import java.util.Map;

import rec.cf.nn.neighbourhood.Neighbourhood;
import rec.cf.nn.predictor.Predictor;
import rec.dataset.Dataset;

public class SimpleAveragePredictor implements Predictor {
	/**
	 * constructor - creates a new object
	 */
	public SimpleAveragePredictor() {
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
		// get the neighbours for the target user
		Map<Integer,Double> neighbours = neighbourhood.getNeighbours(targetUserId);
		
		// return null if the target user has no neighbours
		if (neighbours == null)
			return null;
		
		double num = 0;
		int counter = 0;

		for (int neighbour: neighbours.keySet()) { // iterate over each neighbour
			if (dataset.getUserTrainRatings(neighbour).containsKey(targetItemId)) {	
				double rating = dataset.getUserTrainRatings(neighbour).get(targetItemId); // get the neighbour's rating for the target item
				num += rating;
				counter++;
			}
		}

		// return the prediction of null if a prediction cannot be made
		return (counter > 0) ? num / counter : null;
	}
}
