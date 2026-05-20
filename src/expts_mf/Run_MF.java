/**
 * Used to evaluate the matrix factorisation CF model.
 */

package expts_mf;

import java.io.File;

import rec.cf.evaluator.CFEvaluator;
import rec.cf.mf.*;
import rec.dataset.Dataset;
import rec.dataset.Reader;

public class Run_MF {
	public static void main(String[] args) {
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
		double lambda = 0.1;
		int numEpochs = 1000;
		
		// if true, display RMSE over the training set at certain epochs
		boolean verbose = true; 
				
		MatrixFactorisationWithBiasSGD model = new MatrixFactorisationWithBiasSGD(numFactors, alpha, lambda, numEpochs, dataset, verbose);
		model.fit();
				
		// evaluate the model
		CFEvaluator eval = new CFEvaluator(model, dataset, evalOption);		
		eval.writeResults("results/predictions.txt");
		Double RMSE = eval.getRMSE();
		double trainRMSE = model.getTrainRMSE();
		double coverage = eval.getCoverage();	
		System.out.printf("test RMSE: %.4f\n", RMSE);
		System.out.printf("train RMSE: %.4f\n", trainRMSE);
		System.out.printf("Coverage: %.2f%c\n", coverage, '%');
	}
}
