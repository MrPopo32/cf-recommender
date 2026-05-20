/**
 * Implements the nearest neighbourhood approach for user-based and item-based CF
 */

package rec.cf.nn.neighbourhood;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import rec.util.Matrix;
import rec.util.Pair;

public class NearestNeighbourhood extends Neighbourhood {
	protected static final double EPSILON = 1e-10;
	
	private int k; // the number of neighbours in the neighbourhood

	/**
	 * constructor - creates a new object
	 * @param k - the number of neighbours in the neighbourhood
	 */
	public NearestNeighbourhood(int k) {
		super();
		this.k = k;
	}

	/**
	 * stores the neighbourhoods for all users (user-based CF) or items (item-based CF)
	 * in member Neighbour.neighbours.
	 * @param similarities - a Matrix object containing user (user-based CF) or item 
	 * (item-based CF) similarities
	 */
	@Override
	public void computeNeighbourhoods(Matrix similarities) {	
		// iterate over each user (user-based CF) or item (item-based CF)
		for(int rowId: similarities.getRowIds()) { 
			// for the current user or item, store all similarities in a list
			List<Pair> list = new ArrayList<>();
			
			// get the similarities for the current user or item
			Set<Integer> colIds = similarities.getColIds(rowId); 
			if(colIds != null) {
				for(int colId: colIds) { 
					double sim = similarities.getValue(rowId, colId);			
					if(sim > EPSILON)
						list.add(new Pair(colId, sim)); // add Pair object to the list
				}
			}
			
			// sort the list of Pair objects by similarity - note objects are sorted in 
			// *ascending* order 
			Collections.sort(list);

			// get the k most similar neighbours - iterate over the list in *reverse* order
			int counter = 0;
			for (int i = list.size() - 1; i >= 0 && counter < k; i--) {
				int colId = list.get(i).getValue();
				double sim = list.get(i).getScore();
				this.add(rowId, colId, sim);
				counter++;
			}
		}
	}
}

