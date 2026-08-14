package org.spongy.pqc.crypto.xmss;

import java.io.IOException;
import org.spongy.crypto.params.AsymmetricKeyParameter;
import org.spongy.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class XMSSMTPrivateKeyParameters extends AsymmetricKeyParameter {
    public final BDSStateMap bdsState;
    public final long index;
    public final XMSSMTParameters params;
    public final byte[] publicSeed;
    public final byte[] root;
    public final byte[] secretKeyPRF;
    public final byte[] secretKeySeed;

    public XMSSMTPrivateKeyParameters(Builder builder) {
        BDSStateMap bDSStateMap;
        super(true);
        XMSSMTParameters xMSSMTParameters = builder.params;
        this.params = xMSSMTParameters;
        if (xMSSMTParameters == null) {
            throw new NullPointerException("params == null");
        }
        int digestSize = xMSSMTParameters.getDigestSize();
        byte[] bArr = builder.privateKey;
        if (bArr != null) {
            if (builder.xmss == null) {
                throw new NullPointerException("xmss == null");
            }
            int height = xMSSMTParameters.getHeight();
            int i = (height + 7) / 8;
            long jBytesToXBigEndian = XMSSUtil.bytesToXBigEndian(bArr, 0, i);
            this.index = jBytesToXBigEndian;
            if (!XMSSUtil.isIndexValid(height, jBytesToXBigEndian)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            this.secretKeySeed = XMSSUtil.extractBytesAtOffset(bArr, i, digestSize);
            int i2 = i + digestSize;
            this.secretKeyPRF = XMSSUtil.extractBytesAtOffset(bArr, i2, digestSize);
            int i3 = i2 + digestSize;
            this.publicSeed = XMSSUtil.extractBytesAtOffset(bArr, i3, digestSize);
            int i4 = i3 + digestSize;
            this.root = XMSSUtil.extractBytesAtOffset(bArr, i4, digestSize);
            int i5 = i4 + digestSize;
            try {
                bDSStateMap = (BDSStateMap) XMSSUtil.deserialize(XMSSUtil.extractBytesAtOffset(bArr, i5, bArr.length - i5));
            } catch (IOException e) {
                e.printStackTrace();
                bDSStateMap = null;
            } catch (ClassNotFoundException e2) {
                e2.printStackTrace();
                bDSStateMap = null;
            }
            bDSStateMap.setXMSS(builder.xmss);
            this.bdsState = bDSStateMap;
            return;
        }
        this.index = builder.index;
        byte[] bArr2 = builder.secretKeySeed;
        if (bArr2 != null) {
            if (bArr2.length != digestSize) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.secretKeySeed = bArr2;
        } else {
            this.secretKeySeed = new byte[digestSize];
        }
        byte[] bArr3 = builder.secretKeyPRF;
        if (bArr3 != null) {
            if (bArr3.length != digestSize) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.secretKeyPRF = bArr3;
        } else {
            this.secretKeyPRF = new byte[digestSize];
        }
        byte[] bArr4 = builder.publicSeed;
        if (bArr4 != null) {
            if (bArr4.length != digestSize) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.publicSeed = bArr4;
        } else {
            this.publicSeed = new byte[digestSize];
        }
        byte[] bArr5 = builder.root;
        if (bArr5 != null) {
            if (bArr5.length != digestSize) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.root = bArr5;
        } else {
            this.root = new byte[digestSize];
        }
        BDSStateMap bDSStateMap2 = builder.bdsState;
        if (bDSStateMap2 != null) {
            this.bdsState = bDSStateMap2;
            return;
        }
        if (XMSSUtil.isIndexValid(xMSSMTParameters.getHeight(), builder.index) && bArr4 != null && bArr2 != null) {
            this.bdsState = new BDSStateMap(xMSSMTParameters, builder.index, bArr4, bArr2);
        } else {
            this.bdsState = new BDSStateMap();
        }
    }

    public static class Builder {
        public final XMSSMTParameters params;
        public long index = 0;
        public byte[] secretKeySeed = null;
        public byte[] secretKeyPRF = null;
        public byte[] publicSeed = null;
        public byte[] root = null;
        public BDSStateMap bdsState = null;
        public byte[] privateKey = null;
        public XMSSParameters xmss = null;

        public Builder(XMSSMTParameters xMSSMTParameters) {
            this.params = xMSSMTParameters;
        }

        public Builder withIndex(long j) {
            this.index = j;
            return this;
        }

        public Builder withSecretKeySeed(byte[] bArr) {
            this.secretKeySeed = XMSSUtil.cloneArray(bArr);
            return this;
        }

        public Builder withSecretKeyPRF(byte[] bArr) {
            this.secretKeyPRF = XMSSUtil.cloneArray(bArr);
            return this;
        }

        public Builder withPublicSeed(byte[] bArr) {
            this.publicSeed = XMSSUtil.cloneArray(bArr);
            return this;
        }

        public Builder withRoot(byte[] bArr) {
            this.root = XMSSUtil.cloneArray(bArr);
            return this;
        }

        public Builder withBDSState(BDSStateMap bDSStateMap) {
            this.bdsState = bDSStateMap;
            return this;
        }

        public XMSSMTPrivateKeyParameters build() {
            return new XMSSMTPrivateKeyParameters(this);
        }
    }

    public byte[] toByteArray() {
        int digestSize = this.params.getDigestSize();
        int height = (this.params.getHeight() + 7) / 8;
        byte[] bArr = new byte[height + digestSize + digestSize + digestSize + digestSize];
        XMSSUtil.copyBytesAtOffset(bArr, XMSSUtil.toBytesBigEndian(this.index, height), 0);
        XMSSUtil.copyBytesAtOffset(bArr, this.secretKeySeed, height);
        int i = height + digestSize;
        XMSSUtil.copyBytesAtOffset(bArr, this.secretKeyPRF, i);
        int i2 = i + digestSize;
        XMSSUtil.copyBytesAtOffset(bArr, this.publicSeed, i2);
        XMSSUtil.copyBytesAtOffset(bArr, this.root, i2 + digestSize);
        try {
            return Arrays.concatenate(bArr, XMSSUtil.serialize(this.bdsState));
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("error serializing bds state");
        }
    }

    public XMSSMTParameters getParameters() {
        return this.params;
    }
}
