package rec.cf.mf;

import java.util.Collections;
import java.util.List;

import rec.dataset.Dataset;
import rec.dataset.Rating;

public class MatrixFactorisationWithBiasSGD extends MatrixFactorisationModel {
	private double[] userBiases; // user biases
	private double[] itemBiases; // item biases
	private double globalBias; 

	/**
	 * constructor - creates a new object
	 * @param numFactors - the number of latent factors
	 * @param alpha - the learning rate 
	 * @param lambda - the regularisation parameter
	 * @param numEpochs - the number of epochs
	 * @param dataset - a Dataset object
	 * @param verbose - if true, display RMSE over the training set at certain epochs
	 */
	public MatrixFactorisationWithBiasSGD(int numFactors, double alpha, double lambda, int numEpochs, Dataset dataset, boolean verbose) {
		super(numFactors, alpha, lambda, numEpochs, dataset, verbose);

		userBiases = initialise(numUsers);
		itemBiases = initialise(numItems);
		globalBias = rnd.nextDouble();
	}

	/**
	 * @returns the target user's predicted rating for the target item
	 * @param targetUserId - the id of the target user
	 * @param targetItemId - the id of the target item
	 */
	@Override
	public Double getPrediction(int targetUserId, int targetItemId) {
		double prediction = globalBias + userBiases[targetUserId] + itemBiases[targetItemId];
		for (int c = 0; c < numFactors; c++)
			prediction += P[targetUserId][c] * Q[targetItemId][c];
		return prediction;
	}

	/**
	 * fits the matrix factorisation model - train the model using SGD, computes
	 * user factors, item factors, user biases, item biases, and global bias
	 */
	@Override
	public void fit() {
		// train the model using SGD

		// get the training set ratings as a List of Rating objects
		List<Rating> ratings = dataset.getTrainRatings();

		for (int epoch = 0; epoch < numEpochs; epoch++) {
			// stores the training set error
			double trainError = 0;

			// randomly shuffle the List of Rating objects
			Collections.shuffle(ratings, rnd);

			// iterate over each Rating object
			for (Rating r: ratings) {
				int u = r.getUserId();
				int i = r.getItemId();
				double actualRating = r.getRating();

				// compute the prediction
				double predictedRating = getPrediction(u, i);

				// compute the error
				double error = actualRating - predictedRating;

				// update the training set error as we go
				trainError += Math.pow(error, 2);

				// update the global bias
				globalBias += alpha * (error - lambda * globalBias);

				
				// update the user bias
				userBiases[u] += alpha * (error - lambda * userBiases[u]);
				
				
				// update the item bias
				itemBiases[i] += alpha * (error - lambda * itemBiases[i]);
				

				// update the user and item latent factors sequentially
				for (int c = 0; c < numFactors; c++) {
					double userFactor = P[u][c];
					double itemFactor = Q[i][c];
					P[u][c] += alpha * (error * itemFactor - lambda * userFactor);
					
					
					Q[i][c] += alpha * (error * P[u][c] - lambda * itemFactor);
					
					
					/** Note: P[u][c] should be updated *before* Q[i][c] is updated **/
				}
			}

			// compute the training error at the final epoch
			if (epoch == numEpochs - 1) 
				trainRMSE = Math.sqrt(trainError / ratings.size());

			// optionally, calculate and display the training set error at the specified epochs
			if (verbose && (epoch + 1) % 50 == 0)
				System.out.printf("  Epoch %d: train RMSE = %.4f%n", epoch + 1, Math.sqrt(trainError / ratings.size()));
		}
	}

	/**
	 * @return the global bias
	 */
	public double getGlobalBias() {
		return globalBias;
	}

	/**
	 * @return the user biases
	 */
	public double[] getUserBiases() {
		return userBiases;
	}

	/**
	 * @return the item biases
	 */
	public double[] getItemBiases() {
		return itemBiases;
	}
}
