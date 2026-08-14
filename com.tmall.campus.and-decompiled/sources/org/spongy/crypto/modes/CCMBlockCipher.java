package org.spongy.crypto.modes;

import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import java.io.ByteArrayOutputStream;
import org.spongy.crypto.BlockCipher;
import org.spongy.crypto.CipherParameters;
import org.spongy.crypto.DataLengthException;
import org.spongy.crypto.InvalidCipherTextException;
import org.spongy.crypto.OutputLengthException;
import org.spongy.crypto.macs.CBCBlockCipherMac;
import org.spongy.crypto.params.AEADParameters;
import org.spongy.crypto.params.ParametersWithIV;
import org.spongy.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class CCMBlockCipher {
    public int blockSize;
    public BlockCipher cipher;
    public boolean forEncryption;
    public byte[] initialAssociatedText;
    public CipherParameters keyParam;
    public byte[] macBlock;
    public int macSize;
    public byte[] nonce;
    public ExposedByteArrayOutputStream associatedText = new ExposedByteArrayOutputStream();
    public ExposedByteArrayOutputStream data = new ExposedByteArrayOutputStream();

    public CCMBlockCipher(BlockCipher blockCipher) {
        this.cipher = blockCipher;
        int blockSize = blockCipher.getBlockSize();
        this.blockSize = blockSize;
        this.macBlock = new byte[blockSize];
        if (blockSize != 16) {
            throw new IllegalArgumentException("cipher required with a block size of 16.");
        }
    }

    public void init(boolean z, CipherParameters cipherParameters) throws IllegalArgumentException {
        CipherParameters parameters;
        this.forEncryption = z;
        if (cipherParameters instanceof AEADParameters) {
            AEADParameters aEADParameters = (AEADParameters) cipherParameters;
            this.nonce = aEADParameters.getNonce();
            this.initialAssociatedText = aEADParameters.getAssociatedText();
            this.macSize = aEADParameters.getMacSize() / 8;
            parameters = aEADParameters.getKey();
        } else if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            this.nonce = parametersWithIV.getIV();
            this.initialAssociatedText = null;
            this.macSize = this.macBlock.length / 2;
            parameters = parametersWithIV.getParameters();
        } else {
            throw new IllegalArgumentException("invalid parameters passed to CCM: " + cipherParameters.getClass().getName());
        }
        if (parameters != null) {
            this.keyParam = parameters;
        }
        byte[] bArr = this.nonce;
        if (bArr == null || bArr.length < 7 || bArr.length > 13) {
            throw new IllegalArgumentException("nonce must have length from 7 to 13 octets");
        }
        reset();
    }

    public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws IllegalStateException, DataLengthException {
        if (bArr.length < i + i2) {
            throw new DataLengthException("Input buffer too short");
        }
        this.data.write(bArr, i, i2);
        return 0;
    }

    public int doFinal(byte[] bArr, int i) throws IllegalStateException, InvalidCipherTextException {
        int iProcessPacket = processPacket(this.data.getBuffer(), 0, this.data.size(), bArr, i);
        reset();
        return iProcessPacket;
    }

    public void reset() {
        this.cipher.reset();
        this.associatedText.reset();
        this.data.reset();
    }

    public int processPacket(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws IllegalStateException, InvalidCipherTextException, DataLengthException {
        int i4;
        if (this.keyParam == null) {
            throw new IllegalStateException("CCM cipher unitialized.");
        }
        byte[] bArr3 = this.nonce;
        int length = bArr3.length;
        int i5 = 15 - length;
        if (i5 < 4 && i2 >= (1 << (i5 * 8))) {
            throw new IllegalStateException("CCM packet too large for choice of q.");
        }
        byte[] bArr4 = new byte[this.blockSize];
        bArr4[0] = (byte) ((14 - length) & 7);
        System.arraycopy(bArr3, 0, bArr4, 1, bArr3.length);
        SICBlockCipher sICBlockCipher = new SICBlockCipher(this.cipher);
        sICBlockCipher.init(this.forEncryption, new ParametersWithIV(this.keyParam, bArr4));
        if (this.forEncryption) {
            int i6 = this.macSize + i2;
            if (bArr2.length < i6 + i3) {
                throw new OutputLengthException("Output buffer too short.");
            }
            calculateMac(bArr, i, i2, this.macBlock);
            byte[] bArr5 = new byte[this.blockSize];
            sICBlockCipher.processBlock(this.macBlock, 0, bArr5, 0);
            int i7 = i;
            int i8 = i3;
            while (true) {
                int i9 = i + i2;
                int i10 = this.blockSize;
                if (i7 < i9 - i10) {
                    sICBlockCipher.processBlock(bArr, i7, bArr2, i8);
                    int i11 = this.blockSize;
                    i8 += i11;
                    i7 += i11;
                } else {
                    byte[] bArr6 = new byte[i10];
                    int i12 = i9 - i7;
                    System.arraycopy(bArr, i7, bArr6, 0, i12);
                    sICBlockCipher.processBlock(bArr6, 0, bArr6, 0);
                    System.arraycopy(bArr6, 0, bArr2, i8, i12);
                    System.arraycopy(bArr5, 0, bArr2, i3 + i2, this.macSize);
                    return i6;
                }
            }
        } else {
            int i13 = this.macSize;
            if (i2 < i13) {
                throw new InvalidCipherTextException("data too short");
            }
            int i14 = i2 - i13;
            if (bArr2.length < i14 + i3) {
                throw new OutputLengthException("Output buffer too short.");
            }
            int i15 = i + i14;
            System.arraycopy(bArr, i15, this.macBlock, 0, i13);
            byte[] bArr7 = this.macBlock;
            sICBlockCipher.processBlock(bArr7, 0, bArr7, 0);
            int i16 = this.macSize;
            while (true) {
                byte[] bArr8 = this.macBlock;
                if (i16 == bArr8.length) {
                    break;
                }
                bArr8[i16] = 0;
                i16++;
            }
            int i17 = i;
            int i18 = i3;
            while (true) {
                i4 = this.blockSize;
                if (i17 >= i15 - i4) {
                    break;
                }
                sICBlockCipher.processBlock(bArr, i17, bArr2, i18);
                int i19 = this.blockSize;
                i18 += i19;
                i17 += i19;
            }
            byte[] bArr9 = new byte[i4];
            int i20 = i14 - (i17 - i);
            System.arraycopy(bArr, i17, bArr9, 0, i20);
            sICBlockCipher.processBlock(bArr9, 0, bArr9, 0);
            System.arraycopy(bArr9, 0, bArr2, i18, i20);
            byte[] bArr10 = new byte[this.blockSize];
            calculateMac(bArr2, i3, i14, bArr10);
            if (Arrays.constantTimeAreEqual(this.macBlock, bArr10)) {
                return i14;
            }
            throw new InvalidCipherTextException("mac check in CCM failed");
        }
    }

    public final int calculateMac(byte[] bArr, int i, int i2, byte[] bArr2) {
        CBCBlockCipherMac cBCBlockCipherMac = new CBCBlockCipherMac(this.cipher, this.macSize * 8);
        cBCBlockCipherMac.init(this.keyParam);
        byte[] bArr3 = new byte[16];
        if (hasAssociatedText()) {
            bArr3[0] = (byte) (bArr3[0] | InterfaceC5106c.f17081b);
        }
        int i3 = 2;
        byte macSize = (byte) (bArr3[0] | ((((cBCBlockCipherMac.getMacSize() - 2) / 2) & 7) << 3));
        bArr3[0] = macSize;
        byte[] bArr4 = this.nonce;
        bArr3[0] = (byte) (macSize | ((14 - bArr4.length) & 7));
        System.arraycopy(bArr4, 0, bArr3, 1, bArr4.length);
        int i4 = i2;
        int i5 = 1;
        while (i4 > 0) {
            bArr3[16 - i5] = (byte) (i4 & 255);
            i4 >>>= 8;
            i5++;
        }
        cBCBlockCipherMac.update(bArr3, 0, 16);
        if (hasAssociatedText()) {
            int associatedTextLength = getAssociatedTextLength();
            if (associatedTextLength < 65280) {
                cBCBlockCipherMac.update((byte) (associatedTextLength >> 8));
                cBCBlockCipherMac.update((byte) associatedTextLength);
            } else {
                cBCBlockCipherMac.update((byte) -1);
                cBCBlockCipherMac.update((byte) -2);
                cBCBlockCipherMac.update((byte) (associatedTextLength >> 24));
                cBCBlockCipherMac.update((byte) (associatedTextLength >> 16));
                cBCBlockCipherMac.update((byte) (associatedTextLength >> 8));
                cBCBlockCipherMac.update((byte) associatedTextLength);
                i3 = 6;
            }
            byte[] bArr5 = this.initialAssociatedText;
            if (bArr5 != null) {
                cBCBlockCipherMac.update(bArr5, 0, bArr5.length);
            }
            if (this.associatedText.size() > 0) {
                cBCBlockCipherMac.update(this.associatedText.getBuffer(), 0, this.associatedText.size());
            }
            int i6 = (i3 + associatedTextLength) % 16;
            if (i6 != 0) {
                while (i6 != 16) {
                    cBCBlockCipherMac.update((byte) 0);
                    i6++;
                }
            }
        }
        cBCBlockCipherMac.update(bArr, i, i2);
        return cBCBlockCipherMac.doFinal(bArr2, 0);
    }

    public final int getAssociatedTextLength() {
        int size = this.associatedText.size();
        byte[] bArr = this.initialAssociatedText;
        return size + (bArr == null ? 0 : bArr.length);
    }

    public final boolean hasAssociatedText() {
        return getAssociatedTextLength() > 0;
    }

    public class ExposedByteArrayOutputStream extends ByteArrayOutputStream {
        public ExposedByteArrayOutputStream() {
        }

        public byte[] getBuffer() {
            return ((ByteArrayOutputStream) this).buf;
        }
    }
}
