/**
 * Implements a weighted average predictor for user-based CF.
 */

package rec.cf.nn.predictor.ub;

import java.util.Map;

import rec.cf.nn.neighbourhood.Neighbourhood;
import rec.cf.nn.predictor.Predictor;
import rec.dataset.Dataset;

public class WeightedAveragePredictor implements Predictor {
	/**
	 * constructor - creates a new object
	 */
	public WeightedAveragePredictor() {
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
		Map<Integer,Double> neighbours = neighbourhood.getNeighbours(targetUserId);
		if (neighbours == null)
			return null;

		double numerator = 0;
		double denominator = 0;

		for (int neighbour: neighbours.keySet()) {
			Map<Integer,Double> ratings = dataset.getUserTrainRatings(neighbour);
			if (ratings != null && ratings.containsKey(targetItemId)) {
				double similarity = neighbours.get(neighbour);
				numerator += similarity * ratings.get(targetItemId);
				denominator += similarity;
			}
		}

		return (denominator > 0) ? numerator / denominator : null;
	}
}
