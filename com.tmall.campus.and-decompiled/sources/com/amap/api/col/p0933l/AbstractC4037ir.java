package com.amap.api.col.p0933l;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: renamed from: com.amap.api.col.3l.ir */
/* JADX INFO: compiled from: UpdateDataStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4037ir {

    /* JADX INFO: renamed from: c */
    public AbstractC4037ir f7439c;

    /* JADX INFO: renamed from: d */
    public byte[] f7440d = null;

    /* JADX INFO: renamed from: a */
    public abstract byte[] mo5106a(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException;

    /* JADX INFO: renamed from: b */
    public void mo5107b(byte[] bArr) {
    }

    public AbstractC4037ir() {
    }

    public AbstractC4037ir(AbstractC4037ir abstractC4037ir) {
        this.f7439c = abstractC4037ir;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m5110a() throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException {
        byte[] bArrMo5106a = mo5106a(this.f7440d);
        AbstractC4037ir abstractC4037ir = this.f7439c;
        if (abstractC4037ir == null) {
            return bArrMo5106a;
        }
        abstractC4037ir.f7440d = bArrMo5106a;
        return abstractC4037ir.m5110a();
    }
}
