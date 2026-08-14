package org.spongy.crypto.paddings;

/* JADX INFO: loaded from: classes5.dex */
public class ISO7816d4Padding implements BlockCipherPadding {
    @Override // org.spongy.crypto.paddings.BlockCipherPadding
    public int addPadding(byte[] bArr, int i) {
        int length = bArr.length - i;
        bArr[i] = -128;
        while (true) {
            i++;
            if (i >= bArr.length) {
                return length;
            }
            bArr[i] = 0;
        }
    }
}
