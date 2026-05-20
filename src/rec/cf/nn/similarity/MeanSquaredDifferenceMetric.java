/**
 * Computes mean squared difference similarity between two users or two items.
 */

package rec.cf.nn.similarity;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MeanSquaredDifferenceMetric implements SimilarityMetric {
	private double minRating; // the minimum possible rating
	private double maxRating; // the maximum possible rating

	/**
	 * constructor - creates a new object
	 * @param minRating - the minimum possible rating
	 * @param maxRating - the maximum possible rating
	 */
	public MeanSquaredDifferenceMetric(double minRating, double maxRating) {
		this.minRating = minRating;
		this.maxRating = maxRating;
	}

	/**
	 * @returns the similarity between two users or items
	 * @param m1 - a HashMap containing user or item ratings
	 * @param m2 - a HashMap containing user or item ratings
	 */
	@Override
	public double getSimilarity(Map<Integer,Double> m1, Map<Integer,Double> m2) {
		Set<Integer> commonIds = new HashSet<>();
		for (int id: m1.keySet())
			if (m2.containsKey(id))
				commonIds.add(id);

		if (commonIds.isEmpty())
			return 0;

		double squareError = 0;
		for (int id: commonIds)
			squareError += Math.pow(m1.get(id) - m2.get(id), 2);

		double range = maxRating - minRating;
		if (range <= 0)
			return 0;

		double meanSquaredDifference = squareError / commonIds.size();
		return 1 - meanSquaredDifference / Math.pow(range, 2);
	}
}
