package org.spongy.math.p1606ec.endo;

import com.alipay.sdk.p048m.p090x.AbstractC3792c;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes9.dex */
public class GLVTypeBParameters {
    public final BigInteger beta;
    public final int bits;

    /* JADX INFO: renamed from: g1 */
    public final BigInteger f78933g1;

    /* JADX INFO: renamed from: g2 */
    public final BigInteger f78934g2;
    public final BigInteger lambda;
    public final BigInteger v1A;
    public final BigInteger v1B;
    public final BigInteger v2A;
    public final BigInteger v2B;

    public static void checkVector(BigInteger[] bigIntegerArr, String str) {
        if (bigIntegerArr == null || bigIntegerArr.length != 2 || bigIntegerArr[0] == null || bigIntegerArr[1] == null) {
            throw new IllegalArgumentException(DXBindingXConstant.SINGLE_QUOTE + str + "' must consist of exactly 2 (non-null) values");
        }
    }

    public GLVTypeBParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger[] bigIntegerArr, BigInteger[] bigIntegerArr2, BigInteger bigInteger3, BigInteger bigInteger4, int i) {
        checkVector(bigIntegerArr, AbstractC3792c.f5671c);
        checkVector(bigIntegerArr2, AbstractC3792c.f5672d);
        this.beta = bigInteger;
        this.lambda = bigInteger2;
        this.v1A = bigIntegerArr[0];
        this.v1B = bigIntegerArr[1];
        this.v2A = bigIntegerArr2[0];
        this.v2B = bigIntegerArr2[1];
        this.f78933g1 = bigInteger3;
        this.f78934g2 = bigInteger4;
        this.bits = i;
    }

    public BigInteger getBeta() {
        return this.beta;
    }

    public BigInteger getV1A() {
        return this.v1A;
    }

    public BigInteger getV1B() {
        return this.v1B;
    }

    public BigInteger getV2A() {
        return this.v2A;
    }

    public BigInteger getV2B() {
        return this.v2B;
    }

    public BigInteger getG1() {
        return this.f78933g1;
    }

    public BigInteger getG2() {
        return this.f78934g2;
    }

    public int getBits() {
        return this.bits;
    }
}
