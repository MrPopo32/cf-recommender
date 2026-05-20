/**
 * Used to evaluate the user-based CF model.
 */

package expts_ub;

import java.io.File;

import rec.cf.CFModel;
import rec.cf.evaluator.CFEvaluator;
import rec.cf.nn.UserBasedModel;
import rec.cf.nn.neighbourhood.NearestNeighbourhood;
import rec.cf.nn.neighbourhood.Neighbourhood;
import rec.cf.nn.predictor.Predictor;
import rec.cf.nn.predictor.ub.DeviationFromUserMeanPredictor;
import rec.cf.nn.similarity.CosineMetric;
import rec.cf.nn.similarity.MeanSquaredDifferenceMetric;
import rec.cf.nn.similarity.PearsonMetric;
import rec.cf.nn.similarity.SimilarityMetric;
import rec.dataset.Dataset;
import rec.dataset.Reader;

public class Run_UB_Expt3 {
	public static void main(String[] args) {
		////////////////////////////////////////
		// *** please do not edit this class ***
		////////////////////////////////////////

		// set the evaluation option to:
		// - "validation" to evaluate over validation set data
		// - "test" to evaluate over test set data
		String evalOption = "validation";
		
		// set the paths and filenames of the item file, genome scores file, train file, validation file and test file ...
		String folder = "ml-2025-2026";
		String itemFile = folder + File.separator + "movie_data.txt";
		String itemGenomeScoresFile = folder + File.separator + "movie_genome_scores.txt";
		String trainFile = folder + File.separator + "train.txt";
		String validationFile = folder + File.separator + "validation.txt";
		String testFile = folder + File.separator + "test.txt";

		// read the dataset
		Reader reader = new Reader(itemFile, itemGenomeScoresFile, trainFile, validationFile, testFile);
		Dataset dataset = reader.getDataset();

		// create an array of similarity metrics
		SimilarityMetric[] metrics = {
				new CosineMetric(),
				new PearsonMetric(0),
				new PearsonMetric(50),
				new MeanSquaredDifferenceMetric(0.5, 5.0)
		};

		// calculate RMSE and coverage using different similarity metrics
		System.out.println("Metric RMSE Coverage");
		String[] labels = {"Cosine", "Pearson(0)", "Pearson(50)", "MSD"};
		for (int i = 0; i < metrics.length; i++) { // iterate over similarity metrics
			// configure the user-based CF model - set the predictor, neighbourhood and similarity 
			// metric and evaluate the model
			Predictor predictor = new DeviationFromUserMeanPredictor();
			Neighbourhood neighbourhood = new NearestNeighbourhood(100);
			CFModel model = new UserBasedModel(predictor, neighbourhood, metrics[i], dataset);
			model.fit();
			CFEvaluator eval = new CFEvaluator(model, dataset, evalOption);
			Double RMSE = eval.getRMSE();
			double coverage = eval.getCoverage();	
			System.out.printf("%s %.4f %.2f%c\n", labels[i], RMSE, coverage, '%');
		}
	}
}