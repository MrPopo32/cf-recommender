/**
 * Evaluates a collaborative filtering model.
 */

package rec.cf.evaluator;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Set;

import rec.cf.CFModel;
import rec.dataset.Dataset;
import rec.util.Matrix;

public class CFEvaluator {
	private static final double EPSILON = 1e-10;
	
	private Matrix actualRatings; // a Matrix object to store actual ratings
	private Matrix predictedRatings; // a Matrix object to store predicted ratings

	/**
	 * constructor - creates a new object
	 * @param model - the collaborative filtering model
	 * @param dataset - a Dataset object
	 * @param option - "validation" or "test" to evaluate over validation or test set 
	 */
	public CFEvaluator(CFModel model, Dataset dataset, String option) {
		// get the evaluation data
		if (option.equals("validation")) 
			actualRatings = dataset.getUserValidationRatings();
		else if (option.equals("test")) 
			actualRatings = dataset.getUserTestRatings();
		else 
			fatal("Invalid option specified - options are \"validation\" or \"test\"");

		// compute predictions for all user-item pairs
		predictedRatings = new Matrix();

		Set<Integer> userIds = actualRatings.getRowIds();
		for (int userId: userIds) {
			Set<Integer> itemIds = actualRatings.getColIds(userId);
			for (int itemId: itemIds) {
				Double prediction = model.getPrediction(userId, itemId);
				if (prediction != null)
					predictedRatings.addValue(userId, itemId, prediction);
			}
		}
	}

	/**
	 * @returns the coverage (as a percentage)
	 */
	public double getCoverage() {
		int count = 0;
		int total = 0;

		Set<Integer> userIds = actualRatings.getRowIds();
		for (int userId: userIds) {
			Set<Integer> itemIds = actualRatings.getColIds(userId);
			for (int itemId: itemIds) {
				if (predictedRatings.containsValue(userId, itemId))
					count++;
				total++;
			}
		}

		return (total > 0) ? 100.0 * count / total : 0;
	}

	/**
	 * @returns the root mean square error (RMSE) or null if no predictions have 
	 * been made
	 */
	public Double getRMSE() {
		int count = 0;
		double squareError = 0;

		Set<Integer> userIds = actualRatings.getRowIds();
		for (int userId: userIds) {
			Set<Integer> itemIds = actualRatings.getColIds(userId);
			for (int itemId: itemIds) {
				if (predictedRatings.containsValue(userId, itemId)) {
					squareError += Math.pow(actualRatings.getValue(userId, itemId) - predictedRatings.getValue(userId, itemId), 2);
					count++;
				}
			}
		}

		return (count > 0) ? Math.sqrt(squareError / count) : null;
	}

	/**
	 * @param targetRating - RMSE is computed over those actual ratings which are
	 * equal to the target rating
	 * @returns the root mean square error (RMSE) and the number of user-item pairs
	 * over which RMSE is computed or null if no predictions have been made for 
	 * those actual ratings which are equal to the target rating
	 */
	public Double[] getRMSE(double targetRating) {
		int count = 0;
		double squareError = 0;

		Set<Integer> userIds = actualRatings.getRowIds();
		for (int userId: userIds) {
			Set<Integer> itemIds = actualRatings.getColIds(userId);
			for (int itemId: itemIds) {
				if(Math.abs(actualRatings.getValue(userId, itemId) - targetRating) < EPSILON) {
					if (predictedRatings.containsValue(userId, itemId)) {
						squareError += Math.pow(actualRatings.getValue(userId, itemId) - predictedRatings.getValue(userId, itemId), 2);
						count++;
					}
				}
			}
		}

		if (count > 0)
			return new Double[]{Math.sqrt(squareError / count), (double)count};
		else 
			return null;
	}
	
	/**
	 * writes results to output file - for each user-item pair for which a 
	 * prediction can be made, the following is written on a separate line:
	 *   userId, itemId, actual rating, predicted rating
	 * @param filename - the path and filename of the output file
	 */
	public void writeResults(String outputFile) {
		try
        {
			File file = new File(outputFile);
			File parent = file.getParentFile();
			if (parent != null && !parent.exists() && !parent.mkdirs())
				fatal("Error creating output directory");

			PrintWriter pw = new PrintWriter(new FileWriter(file)); // open output file for writing
			pw.println("userId,itemId,actual rating,predicted rating");
			
			Set<Integer> userIds = actualRatings.getRowIds();
			for (int userId: userIds) {
				Set<Integer> itemIds = actualRatings.getColIds(userId);
				for (int itemId: itemIds) {
					if (predictedRatings.containsValue(userId, itemId))
						pw.println(userId + "," + itemId + "," + actualRatings.getValue(userId, itemId) + "," + predictedRatings.getValue(userId, itemId));
				}
			}
			
			pw.close(); // close output file
        } catch(IOException e) {
			e.printStackTrace();
			fatal("Error writing to output file");
		}
	}

	/**
	 * terminates the program
	 * @param msg - the message to be displayed
	 */
	private void fatal(String msg) {
		System.out.println(msg);
		System.exit(0);
	}
}
