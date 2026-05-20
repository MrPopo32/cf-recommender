/**
 * Used to evaluate the matrix factorisation CF model.
 */

package expts_mf;

import java.io.File;

import rec.cf.evaluator.CFEvaluator;
import rec.cf.mf.*;
import rec.dataset.Dataset;
import rec.dataset.Reader;

public class Run_MF_Expt {
	public static void main(String[] args) {
		////////////////////////////////////////
		// *** please do not edit this class ***
		////////////////////////////////////////

		// set the evaluation option to:
		// - "validation" to evaluate over validation set data
		// - "test" to evaluate over test set data
		String evalOption = "validation";

		// set the paths and filenames of the item file, genome scores file, train file, 
		// validation file and test file ...
		String folder = "ml-2025-2026";
		String itemFile = folder + File.separator + "movie_data.txt";
		String itemGenomeScoresFile = folder + File.separator + "movie_genome_scores.txt";
		String trainFile = folder + File.separator + "train.txt";
		String validationFile = folder + File.separator + "validation.txt";
		String testFile = folder + File.separator + "test.txt";

		// read the dataset
		Reader reader = new Reader(itemFile, itemGenomeScoresFile, trainFile, validationFile, testFile);
		Dataset dataset = reader.getDataset();

		// configure the matrix factorisation CF model - set the number of latent factors, 
		// the learning rate, the regularisation parameter, and the number of epochs
		int numFactors = 50;
		double alpha = 0.01;
		double[] lambda = {0, 0.1};
		int numEpochs = 1000;

		// if true, display RMSE over the training set at certain epochs
		boolean verbose = false; 

		System.out.println("lambda test_RMSE train_RMSE Coverage global_bias user_bias_mean user_bias_std item_bias_mean item_bias_std");
		for (int i = 0; i < lambda.length; i++) {
			// fit and evaluate the model
			MatrixFactorisationWithBiasSGD model = new MatrixFactorisationWithBiasSGD(numFactors, alpha, lambda[i], numEpochs, dataset, verbose);
			model.fit();
			CFEvaluator eval = new CFEvaluator(model, dataset, evalOption);
			Double RMSE = eval.getRMSE();
			double trainRMSE = model.getTrainRMSE();
			double coverage = eval.getCoverage();			
			System.out.printf("%.2f %.4f %.4f %.2f%c ", lambda[i], RMSE, trainRMSE, coverage, '%');
			
			double globalBias = model.getGlobalBias();
			double[] userBiasesStats = computeMeanStdev(model.getUserBiases());
			double[] itemBiasesStats = computeMeanStdev(model.getItemBiases());
			System.out.printf("%.4f %.4f %.4f %.4f %.4f\n", globalBias, userBiasesStats[0], userBiasesStats[1], itemBiasesStats[0], itemBiasesStats[1]);
		}
	}
	
	/**
	 * @param vals - an array of double values
	 * @return the mean and standard deviation of the values in the array
	 */
	public static double[] computeMeanStdev(double[] vals) {
		double[] stats = new double[2];
		
		// compute the mean
		double sum = 0;
		for (double v: vals)
			sum += v;
		stats[0] = (vals.length > 0) ? sum / vals.length : 0;
		
		// compute the standard deviation
		double sqSum = 0;
		for (double v: vals)
			sqSum += Math.pow(v - stats[0], 2);
		stats[1] = (vals.length > 1) ? Math.sqrt(sqSum / (vals.length - 1)) : 0;
		
		return stats;
	}
}
