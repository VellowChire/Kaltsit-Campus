package org.spongy.math.p1606ec.endo;

import java.math.BigInteger;
import org.spongy.math.p1606ec.ECConstants;
import org.spongy.math.p1606ec.ECCurve;
import org.spongy.math.p1606ec.ECPointMap;
import org.spongy.math.p1606ec.ScaleXPointMap;

/* JADX INFO: loaded from: classes9.dex */
public class GLVTypeBEndomorphism implements GLVEndomorphism {
    public final ECCurve curve;
    public final GLVTypeBParameters parameters;
    public final ECPointMap pointMap;

    @Override // org.spongy.math.p1606ec.endo.ECEndomorphism
    public boolean hasEfficientPointMap() {
        return true;
    }

    public GLVTypeBEndomorphism(ECCurve eCCurve, GLVTypeBParameters gLVTypeBParameters) {
        this.curve = eCCurve;
        this.parameters = gLVTypeBParameters;
        this.pointMap = new ScaleXPointMap(eCCurve.fromBigInteger(gLVTypeBParameters.getBeta()));
    }

    @Override // org.spongy.math.p1606ec.endo.GLVEndomorphism
    public BigInteger[] decomposeScalar(BigInteger bigInteger) {
        int bits = this.parameters.getBits();
        BigInteger bigIntegerCalculateB = calculateB(bigInteger, this.parameters.getG1(), bits);
        BigInteger bigIntegerCalculateB2 = calculateB(bigInteger, this.parameters.getG2(), bits);
        GLVTypeBParameters gLVTypeBParameters = this.parameters;
        return new BigInteger[]{bigInteger.subtract(bigIntegerCalculateB.multiply(gLVTypeBParameters.getV1A()).add(bigIntegerCalculateB2.multiply(gLVTypeBParameters.getV2A()))), bigIntegerCalculateB.multiply(gLVTypeBParameters.getV1B()).add(bigIntegerCalculateB2.multiply(gLVTypeBParameters.getV2B())).negate()};
    }

    @Override // org.spongy.math.p1606ec.endo.ECEndomorphism
    public ECPointMap getPointMap() {
        return this.pointMap;
    }

    public BigInteger calculateB(BigInteger bigInteger, BigInteger bigInteger2, int i) {
        boolean z = bigInteger2.signum() < 0;
        BigInteger bigIntegerMultiply = bigInteger.multiply(bigInteger2.abs());
        boolean zTestBit = bigIntegerMultiply.testBit(i - 1);
        BigInteger bigIntegerShiftRight = bigIntegerMultiply.shiftRight(i);
        if (zTestBit) {
            bigIntegerShiftRight = bigIntegerShiftRight.add(ECConstants.ONE);
        }
        return z ? bigIntegerShiftRight.negate() : bigIntegerShiftRight;
    }
}
