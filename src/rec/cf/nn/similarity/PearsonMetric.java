/**
 * Computes the Pearson correlation similarity between two users or two items.
 */

package rec.cf.nn.similarity;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class PearsonMetric implements SimilarityMetric {
	private int significanceThreshold; // if greater than zero, apply significance weighting

	/**
	 * constructor - creates a new object
	 * @param significanceThreshold - the number of co-rated items used for significance weighting
	 */
	public PearsonMetric(int significanceThreshold) {
		this.significanceThreshold = significanceThreshold;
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

		double mean1 = getMean(m1, commonIds);
		double mean2 = getMean(m2, commonIds);
		double numerator = 0;
		double denominator1 = 0;
		double denominator2 = 0;

		for (int id: commonIds) {
			double diff1 = m1.get(id) - mean1;
			double diff2 = m2.get(id) - mean2;
			numerator += diff1 * diff2;
			denominator1 += Math.pow(diff1, 2);
			denominator2 += Math.pow(diff2, 2);
		}

		if (denominator1 == 0 || denominator2 == 0)
			return 0;

		double similarity = numerator / Math.sqrt(denominator1 * denominator2);
		if (significanceThreshold > 0)
			similarity *= Math.min(commonIds.size(), significanceThreshold) / (double) significanceThreshold;

		return similarity;
	}

	/**
	 * @returns the mean rating over the shared ids
	 */
	private double getMean(Map<Integer,Double> ratings, Set<Integer> ids) {
		double sum = 0;
		for (int id: ids)
			sum += ratings.get(id);

		return sum / ids.size();
	}
}
