# CF Recommender

A plain Java collaborative filtering recommender system for the COMP31010 2025-2026 coursework dataset. The project includes user-based nearest-neighbour collaborative filtering, matrix factorisation with bias terms, evaluation utilities, and the `ml-2025-2026` data files used by the runners.

## Project Structure

- `src/rec` - recommender, dataset, evaluation, and utility classes.
- `src/expts_ub` - user-based collaborative filtering runners and experiments.
- `src/expts_mf` - matrix factorisation runners and experiments.
- `ml-2025-2026` - movie metadata, genome scores, and train/validation/test ratings.
- `results` - generated prediction files. This directory is created automatically when a runner writes output.

## Requirements

- Java JDK 11 or newer.
- No external Java libraries are required.

Check your Java installation with:

```bash
javac -version
java -version
```

## Build

From the project root, compile all source files into `bin`.

PowerShell:

```powershell
New-Item -ItemType Directory -Force bin | Out-Null
$sources = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d bin $sources
```

macOS/Linux shell:

```bash
mkdir -p bin
javac -d bin $(find src -name "*.java")
```

## Run

Run the user-based recommender:

```bash
java -cp bin expts_ub.Run_UB
```

Run the matrix factorisation recommender:

```bash
java -cp bin expts_mf.Run_MF
```

Both runners read from `ml-2025-2026`, evaluate against the validation split by default, and write predictions to `results/predictions.txt`.

Additional experiment runners are available:

```bash
java -cp bin expts_ub.Run_UB_Expt1
java -cp bin expts_ub.Run_UB_Expt2
java -cp bin expts_ub.Run_UB_Expt3
java -cp bin expts_mf.Run_MF_Expt
```

## Verified Output

Verified locally with JDK 25:

```text
java -cp bin expts_ub.Run_UB
RMSE: 0.9460
Coverage: 98.71%

java -cp bin expts_mf.Run_MF
test RMSE: 0.7875
train RMSE: 0.5269
Coverage: 100.00%
```

Because matrix factorisation uses random initialisation with a fixed seed, its output should be reproducible for the included data and code.
