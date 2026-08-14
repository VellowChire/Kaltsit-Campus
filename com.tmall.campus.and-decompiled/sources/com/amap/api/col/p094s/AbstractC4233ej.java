package com.amap.api.col.p094s;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: renamed from: com.amap.api.col.s.ej */
/* JADX INFO: compiled from: UpdateDataStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4233ej {

    /* JADX INFO: renamed from: c */
    public AbstractC4233ej f8928c;

    /* JADX INFO: renamed from: d */
    public byte[] f8929d = null;

    /* JADX INFO: renamed from: a */
    public abstract byte[] mo6547a(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException;

    /* JADX INFO: renamed from: b */
    public void mo6548b(byte[] bArr) {
    }

    public AbstractC4233ej() {
    }

    public AbstractC4233ej(AbstractC4233ej abstractC4233ej) {
        this.f8928c = abstractC4233ej;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m6551a() throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException {
        byte[] bArrMo6547a = mo6547a(this.f8929d);
        AbstractC4233ej abstractC4233ej = this.f8928c;
        if (abstractC4233ej == null) {
            return bArrMo6547a;
        }
        abstractC4233ej.f8929d = bArrMo6547a;
        return abstractC4233ej.m6551a();
    }
}
