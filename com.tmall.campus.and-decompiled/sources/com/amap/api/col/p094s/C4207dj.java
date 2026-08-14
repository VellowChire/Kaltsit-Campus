package com.amap.api.col.p094s;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: renamed from: com.amap.api.col.s.dj */
/* JADX INFO: compiled from: RSAAESEncryptProcessor.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4207dj extends AbstractC4205dh {
    public C4207dj() {
    }

    public C4207dj(AbstractC4205dh abstractC4205dh) {
        super(abstractC4205dh);
    }

    @Override // com.amap.api.col.p094s.AbstractC4205dh
    /* JADX INFO: renamed from: a */
    public final byte[] mo6353a(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException {
        return C4166bw.m6067a(bArr);
    }
}
