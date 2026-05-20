/**
 * An abstract class to compute the neighbourhood for all users (user-based CF) or
 * all items (item-based CF).
 */

package rec.cf.nn.neighbourhood;

import java.util.Map;

import rec.util.Matrix;

public abstract class Neighbourhood 
{
	/**
	 * stores the neighbours and corresponding similarities for each user 
	 * (user-based CF) or each item (item-based CF)
	 */
	private Matrix neighbours; 
	
	/**
	 * constructor - creates a new object
	 */
	public Neighbourhood() {
		neighbours = new Matrix();
	}
	
	/**
	 * returns the neighbours and corresponding similarities for id or null 
	 * if id is not present in the matrix
	 * @param id - the id of the user (user-based CF) or item (item-based CF)
	 */
	public Map<Integer,Double> getNeighbours(int id) {
		return neighbours.getRow(id);
	}
	
	/**
	 * @returns true if id2 is a neighbour of id1
	 * @param id1 - the id of the first user (user-based CF) or item (item-based CF)
	 * @param id2 - the id of the first user (user-based CF) or item (item-based CF)
	 */
	public boolean isNeighbour(int id1, int id2) {
		if (neighbours.getRow(id1) != null)
			return neighbours.getRow(id1).containsKey(id2);
		else
			return false;
	}
	
	/**
	 * @returns the neighbour similarity if id2 is a neighbour of id1 or zero otherwise
	 * @param id1 - the id of the first user (user-based CF) or item (item-based CF)
	 * @param id2 - the id of the first user (user-based CF) or item (item-based CF)
	 */
	public double getNeighbourSimilarity(int id1, int id2) {
		return (isNeighbour(id1, id2)) ? neighbours.getRow(id1).get(id2) : 0;
	}
	
	/**
	 * adds id2 as a neighbour of id1
	 * @param id1 - the id of the first user (user-based CF) or item (item-based CF)
	 * @param id2 - the id of the first user (user-based CF) or item (item-based CF)
	 */
	public void add(int id1, int id2, double similarity) {
		neighbours.addValue(id1, id2, similarity);
	}
	
	/**
	 * stores the neighbourhoods for all users (user-based CF) or items (item-based CF)
	 * in member neighbours.
	 * @param similarities - a Matrix object containing user (user-based CF) or item 
	 * (item-based CF) similarities
	 */
	public abstract void computeNeighbourhoods(Matrix similarities);
}

