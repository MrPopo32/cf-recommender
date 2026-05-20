/**
 * An abstract class to implement a matrix factorisation collaborative filtering model
 */

package rec.cf.mf;

import java.util.Random;

import rec.cf.CFModel;
import rec.dataset.Dataset;

public abstract class MatrixFactorisationModel implements CFModel {
	protected int numFactors; // number of latent factors
	protected double alpha; // learning rate 
	protected double lambda; // regularisation parameter
	protected int numEpochs; // number of epochs
	protected Dataset dataset; // Dataset object
	protected double[][] P; // user latent factors
	protected double[][] Q; // item latent factors
	protected int numUsers; // number of users
	protected int numItems; // number of items
	protected Random rnd; // random number generator
	protected double trainRMSE; // RMSE over the training set
	protected boolean verbose; // if true, display RMSE over the training set at certain epochs

	/**
	 * constructor - creates a new object
	 * @param numFactors - the number of latent factors
	 * @param alpha - the learning rate 
	 * @param lambda - the regularisation parameter
	 * @param numEpochs - the number of epochs
	 * @param dataset - a Dataset object
	 * @param verbose - if true, display RMSE over the training set at certain epochs
	 */
	public MatrixFactorisationModel(int numFactors, double alpha, double lambda, int numEpochs, Dataset dataset, boolean verbose) {
		rnd = new Random(0);
		
		this.numFactors = numFactors;
		this.alpha = alpha;
		this.lambda = lambda;
		this.numEpochs = numEpochs;
		this.dataset = dataset;
		this.verbose = verbose;
		
		numUsers = dataset.getUserIds().size();
		numItems = dataset.getItemIds().size();
		
		P = initialise(numUsers, numFactors);
		Q = initialise(numItems, numFactors);
	}
	
	/**
	 * @return the user latent factor matrix
	 */
	public double[][] getP() {
		return P;
	}
	
	/**
	 * @return the item latent factor matrix
	 */
	public double[][] getQ() {
		return Q;
	}
	
	/**
	 * @return the RMSE over the training set
	 */
	public double getTrainRMSE() {
		return trainRMSE;
	}

	/**
	 * @returns an initialised matrix
	 * @param nrows - the number of rows
	 * @param ncols - the number of columns
	 */
	private double[][] initialise(int nrows, int ncols) {
		double[][] matrix = new double[nrows][ncols];
		for (int i = 0; i < matrix.length; i++)	
			for (int j = 0; j < matrix[0].length; j++)
				matrix[i][j] = rnd.nextDouble()/Math.sqrt(numFactors); // small random values
		
		return matrix;
	}

	/**
	 * @returns an initialised vector
	 * @param n - the number of components
	 */
	protected double[] initialise(int n) {
		double[] vec = new double[n];
		for (int i = 0; i < n; i++)
			vec[i] = rnd.nextDouble()/Math.sqrt(numFactors); // small random values
		
		return vec;
	}
}
