package com.amap.api.col.p094s;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: renamed from: com.amap.api.col.s.dh */
/* JADX INFO: compiled from: EncryptProcessor.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4205dh {

    /* JADX INFO: renamed from: a */
    public AbstractC4205dh f8708a;

    /* JADX INFO: renamed from: a */
    public abstract byte[] mo6353a(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException;

    public AbstractC4205dh() {
    }

    public AbstractC4205dh(AbstractC4205dh abstractC4205dh) {
        this.f8708a = abstractC4205dh;
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m6354b(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException {
        AbstractC4205dh abstractC4205dh = this.f8708a;
        if (abstractC4205dh != null) {
            bArr = abstractC4205dh.m6354b(bArr);
        }
        return mo6353a(bArr);
    }
}
