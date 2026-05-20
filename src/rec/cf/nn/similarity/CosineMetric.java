/**
 * Computes the Cosine similarity between two users (user-based CF) or 
 * two items (item-based CF).
 */

package rec.cf.nn.similarity;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class CosineMetric implements SimilarityMetric {
	/**
	 * constructor - creates a new object
	 */
	public CosineMetric() {
	}
	
	/**
	 * @returns the similarity between two users or items
	 * @param m1 - a HashMap containing user or item ratings
	 * @param m2 - a HashMap containing user or item ratings
	 */
	@Override
	public double getSimilarity(Map<Integer,Double> m1, Map<Integer,Double> m2) {
		// get the common ids
		Set<Integer> commonIds = new HashSet<>();
		for (int id: m1.keySet())
			if (m2.containsKey(id))
				commonIds.add(id);
		
		// iterate over the common ids and compute the dot product
		double dotProduct = 0;
		for(int id: commonIds) {
			double r1 = m1.get(id);
			double r2 = m2.get(id);
			dotProduct += r1 * r2;
		}

		// compute the norms of the ratings vectors
		double n1 = 0;
		for (int id: m1.keySet())
			n1 += Math.pow(m1.get(id), 2);
		
		double n2 = 0;
		for (int id: m2.keySet())
			n2 += Math.pow(m2.get(id), 2);
		
		// compute and return the similarity - if division by zero occurs, return zero
		return (n1 > 0 && n2 > 0) ? dotProduct / Math.sqrt(n1 * n2) : 0;
	}
}
