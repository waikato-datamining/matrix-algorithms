package com.github.waikatodatamining.matrix.algorithms;

import com.github.waikatodatamining.matrix.core.matrix.Matrix;
import com.github.waikatodatamining.matrix.test.misc.Tags;
import com.github.waikatodatamining.matrix.test.misc.TestRegression;
import org.junit.jupiter.api.Assertions;

/**
 * Test the PCA class.
 *
 * @author Steven Lang
 */
public class PCATest extends MatrixAlgorithmTest<PCA> {

  @TestRegression
  public void center() {
    m_subject.setCenter(true);
  }

  @TestRegression
  public void maxCols3() {
    m_subject.setMaxColumns(3);
  }


  @Override
  protected void setupRegressions(PCA subject, Matrix[] inputData) {
    super.setupRegressions(subject, inputData);

    // Get input
    Matrix X = inputData[0];

    // Get matrices
    Matrix transformed = null;
    Matrix loadings = null;
    Matrix scores = null;
    try {
      transformed = subject.transform(X);
      loadings = subject.getLoadings();
      scores = subject.getScores();
    }
    catch (Exception e) {
      Assertions.fail(e);
    }

    // Add regressions
    addRegression(Tags.TRANSFORM, transformed);
    addRegression(Tags.LOADINGS, loadings);
    addRegression(Tags.SCORES, scores);
  }

  @Override
  protected PCA instantiateSubject() {
    return new PCA();
  }
}
