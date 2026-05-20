/**
 * An interface to compute the similarity between two users (user-based CF)
 * or two items (item-based CF).
 */

package rec.cf.nn.similarity;

import java.util.Map;

public interface SimilarityMetric {
	/**
	 * @returns the similarity between two users or items
	 * @param m1 - a HashMap containing user or item ratings
	 * @param m2 - a HashMap containing user or item ratings
	 */
	public double getSimilarity(Map<Integer,Double> m1, Map<Integer,Double> m2);
}
