package com.byazt.p381fz;

import com.byazt.p675tg.InterfaceC10114vf;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Arrays;

/* JADX INFO: renamed from: com.byazt.fz.qa */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 735, 50})
public class C7932qa extends C7927jq {

    /* JADX INFO: renamed from: a */
    public int f34013a;

    /* JADX INFO: renamed from: vf */
    public final byte[] f34014vf;

    public C7932qa(X509Certificate x509Certificate, byte[] bArr) {
        super(x509Certificate);
        this.f34013a = -1;
        this.f34014vf = bArr;
    }

    @Override // com.byazt.p381fz.C7927jq, java.security.cert.Certificate
    public byte[] getEncoded() throws CertificateEncodingException {
        return this.f34014vf;
    }

    @Override // java.security.cert.Certificate
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7932qa)) {
            return false;
        }
        try {
            return Arrays.equals(getEncoded(), ((C7932qa) obj).getEncoded());
        } catch (CertificateEncodingException unused) {
            return false;
        }
    }

    @Override // java.security.cert.Certificate
    public int hashCode() {
        if (this.f34013a == -1) {
            try {
                this.f34013a = Arrays.hashCode(getEncoded());
            } catch (CertificateEncodingException unused) {
                this.f34013a = 0;
            }
        }
        return this.f34013a;
    }
}
