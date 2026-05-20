/**
 * Implements a threshold neighbourhood for user-based and item-based CF.
 */

package rec.cf.nn.neighbourhood;

import java.util.Set;

import rec.util.Matrix;

public class ThresholdNeighbourhood extends Neighbourhood {
	protected static final double EPSILON = 1e-10;

	private double threshold; // the minimum similarity required for a neighbour

	/**
	 * constructor - creates a new object
	 * @param threshold - the minimum similarity required for a neighbour
	 */
	public ThresholdNeighbourhood(double threshold) {
		super();
		this.threshold = threshold;
	}

	/**
	 * stores the neighbourhoods for all users (user-based CF) or items (item-based CF)
	 * in member Neighbour.neighbours.
	 * @param similarities - a Matrix object containing user (user-based CF) or item
	 * (item-based CF) similarities
	 */
	@Override
	public void computeNeighbourhoods(Matrix similarities) {
		for (int rowId: similarities.getRowIds()) {
			Set<Integer> colIds = similarities.getColIds(rowId);
			if (colIds != null) {
				for (int colId: colIds) {
					double sim = similarities.getValue(rowId, colId);
					if (sim + EPSILON >= threshold)
						this.add(rowId, colId, sim);
				}
			}
		}
	}
}
