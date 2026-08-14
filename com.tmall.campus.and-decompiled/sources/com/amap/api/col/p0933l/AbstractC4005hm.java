package com.amap.api.col.p0933l;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: renamed from: com.amap.api.col.3l.hm */
/* JADX INFO: compiled from: EncryptProcessor.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4005hm {

    /* JADX INFO: renamed from: a */
    public AbstractC4005hm f7199a;

    /* JADX INFO: renamed from: a */
    public abstract byte[] mo4903a(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException;

    public AbstractC4005hm() {
    }

    public AbstractC4005hm(AbstractC4005hm abstractC4005hm) {
        this.f7199a = abstractC4005hm;
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m4904b(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException {
        AbstractC4005hm abstractC4005hm = this.f7199a;
        if (abstractC4005hm != null) {
            bArr = abstractC4005hm.m4904b(bArr);
        }
        return mo4903a(bArr);
    }
}
