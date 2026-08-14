package com.amap.api.col.p0933l;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: renamed from: com.amap.api.col.3l.ho */
/* JADX INFO: compiled from: RSAAESEncryptProcessor.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4007ho extends AbstractC4005hm {
    public C4007ho() {
    }

    public C4007ho(AbstractC4005hm abstractC4005hm) {
        super(abstractC4005hm);
    }

    @Override // com.amap.api.col.p0933l.AbstractC4005hm
    /* JADX INFO: renamed from: a */
    public final byte[] mo4903a(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException {
        return C3949fk.m4442a(bArr);
    }
}
