package com.github.waikatodatamining.matrix.algorithms;

import com.github.waikatodatamining.matrix.core.matrix.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Tests the Center Transformation.
 *
 * @author Steven Lang
 */
public class CenterTest extends MatrixAlgorithmTest<Center> {

  @Test
  public void meanIsZero() {
    configure(m_subject, m_inputData);
    Matrix X = m_inputData[0];
    Matrix transform = null;
    try {
      transform = m_subject.transform(X);
    }
    catch (Exception e) {
      Assertions.fail(e);
    }

    double actual = transform.mean();
    double expected = 0.0;
    Assertions.assertEquals(expected, actual, 1e-7);
  }

  @Override
  protected Center instantiateSubject() {
    return new Center();
  }
}
