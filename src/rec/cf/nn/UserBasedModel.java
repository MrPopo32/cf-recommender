/**
 * Implements the user-based collaborative filtering model
 */

package rec.cf.nn;

import java.util.Set;

import rec.cf.nn.neighbourhood.Neighbourhood;
import rec.cf.nn.predictor.Predictor;
import rec.cf.nn.similarity.SimilarityMetric;
import rec.dataset.Dataset;
import rec.util.Matrix;

public class UserBasedModel extends NearestNeighbourModel {
	/**
	 * constructor - creates a new object
	 * @param predictor - the predictor
	 * @param neighbourhood - the neighbourhood 
	 * @param metric - the similarity metric
	 * @param dataset - a Dataset object
	 */
	public UserBasedModel(Predictor predictor, Neighbourhood neighbourhood, SimilarityMetric metric, Dataset dataset) {
		super(predictor, neighbourhood, metric, dataset);
	}

	/**
	 * fits the user-based model - computes user similarities and constructs user neighbourhoods
	 */
	@Override
	public void fit() {
		// get the set of user ids
		Set<Integer> userIds = dataset.getUserIds();

		// compute item similarities and store in a Matrix object
		Matrix similarities = new Matrix();

		for(int id1: userIds) {			
			for(int id2: userIds) {
				if(id2 < id1) {
					double sim = metric.getSimilarity(dataset.getUserTrainRatings(id1), dataset.getUserTrainRatings(id2));
					if (sim > EPSILON) { // add rank score if greater than EPSILON (EPSILON used in place of 0 to handle rounding errors)
						similarities.addValue(id1, id2, sim);
						similarities.addValue(id2, id1, sim);
					}
				}
			}
		}

		// construct user neighbourhoods
		neighbourhood.computeNeighbourhoods(similarities);
	}
}
