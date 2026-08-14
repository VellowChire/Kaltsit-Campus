package org.spongy.pqc.jcajce.provider.rainbow;

import java.io.IOException;
import java.security.PrivateKey;
import java.util.Arrays;
import org.spongy.asn1.DERNull;
import org.spongy.asn1.pkcs.PrivateKeyInfo;
import org.spongy.asn1.x509.AlgorithmIdentifier;
import org.spongy.pqc.asn1.PQCObjectIdentifiers;
import org.spongy.pqc.asn1.RainbowPrivateKey;
import org.spongy.pqc.crypto.rainbow.Layer;
import org.spongy.pqc.crypto.rainbow.RainbowPrivateKeyParameters;
import org.spongy.pqc.crypto.rainbow.util.RainbowUtil;
import org.spongy.pqc.jcajce.spec.RainbowPrivateKeySpec;

/* JADX INFO: loaded from: classes9.dex */
public class BCRainbowPrivateKey implements PrivateKey {
    private static final long serialVersionUID = 1;
    private short[][] A1inv;
    private short[][] A2inv;

    /* JADX INFO: renamed from: b1 */
    private short[] f78970b1;

    /* JADX INFO: renamed from: b2 */
    private short[] f78971b2;
    private Layer[] layers;

    /* JADX INFO: renamed from: vi */
    private int[] f78972vi;

    public BCRainbowPrivateKey(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, Layer[] layerArr) {
        this.A1inv = sArr;
        this.f78970b1 = sArr2;
        this.A2inv = sArr3;
        this.f78971b2 = sArr4;
        this.f78972vi = iArr;
        this.layers = layerArr;
    }

    public BCRainbowPrivateKey(RainbowPrivateKeySpec rainbowPrivateKeySpec) {
        this(rainbowPrivateKeySpec.getInvA1(), rainbowPrivateKeySpec.getB1(), rainbowPrivateKeySpec.getInvA2(), rainbowPrivateKeySpec.getB2(), rainbowPrivateKeySpec.getVi(), rainbowPrivateKeySpec.getLayers());
    }

    public BCRainbowPrivateKey(RainbowPrivateKeyParameters rainbowPrivateKeyParameters) {
        throw null;
    }

    public short[][] getInvA1() {
        return this.A1inv;
    }

    public short[] getB1() {
        return this.f78970b1;
    }

    public short[] getB2() {
        return this.f78971b2;
    }

    public short[][] getInvA2() {
        return this.A2inv;
    }

    public Layer[] getLayers() {
        return this.layers;
    }

    public int[] getVi() {
        return this.f78972vi;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCRainbowPrivateKey)) {
            return false;
        }
        BCRainbowPrivateKey bCRainbowPrivateKey = (BCRainbowPrivateKey) obj;
        boolean zEquals = RainbowUtil.equals(this.A1inv, bCRainbowPrivateKey.getInvA1()) && RainbowUtil.equals(this.A2inv, bCRainbowPrivateKey.getInvA2()) && RainbowUtil.equals(this.f78970b1, bCRainbowPrivateKey.getB1()) && RainbowUtil.equals(this.f78971b2, bCRainbowPrivateKey.getB2()) && Arrays.equals(this.f78972vi, bCRainbowPrivateKey.getVi());
        if (this.layers.length != bCRainbowPrivateKey.getLayers().length) {
            return false;
        }
        for (int length = this.layers.length - 1; length >= 0; length--) {
            zEquals &= this.layers[length].equals(bCRainbowPrivateKey.getLayers()[length]);
        }
        return zEquals;
    }

    public int hashCode() {
        int length = (((((((((this.layers.length * 37) + org.spongy.util.Arrays.hashCode(this.A1inv)) * 37) + org.spongy.util.Arrays.hashCode(this.f78970b1)) * 37) + org.spongy.util.Arrays.hashCode(this.A2inv)) * 37) + org.spongy.util.Arrays.hashCode(this.f78971b2)) * 37) + org.spongy.util.Arrays.hashCode(this.f78972vi);
        for (int length2 = this.layers.length - 1; length2 >= 0; length2--) {
            length = (length * 37) + this.layers[length2].hashCode();
        }
        return length;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Rainbow";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new PrivateKeyInfo(new AlgorithmIdentifier(PQCObjectIdentifiers.rainbow, DERNull.INSTANCE), new RainbowPrivateKey(this.A1inv, this.f78970b1, this.A2inv, this.f78971b2, this.f78972vi, this.layers)).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }
}
