package com.amap.api.col.p0933l;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: renamed from: com.amap.api.col.3l.im */
/* JADX INFO: compiled from: EncryptRsaDataStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4032im extends AbstractC4037ir {

    /* JADX INFO: renamed from: a */
    public AbstractC4005hm f7429a;

    public C4032im(AbstractC4037ir abstractC4037ir) {
        super(abstractC4037ir);
        this.f7429a = new C4007ho();
    }

    @Override // com.amap.api.col.p0933l.AbstractC4037ir
    /* JADX INFO: renamed from: a */
    public final byte[] mo5106a(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException {
        return this.f7429a.m4904b(bArr);
    }
}
