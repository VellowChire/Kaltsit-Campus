package com.amap.api.col.p094s;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: renamed from: com.amap.api.col.s.ef */
/* JADX INFO: compiled from: HeaderAddStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4229ef extends AbstractC4233ej {

    /* JADX INFO: renamed from: a */
    public Context f8919a;

    /* JADX INFO: renamed from: b */
    public String f8920b;

    /* JADX INFO: renamed from: e */
    public AbstractC4205dh f8921e;

    /* JADX INFO: renamed from: f */
    public Object[] f8922f;

    public C4229ef(Context context, AbstractC4233ej abstractC4233ej, AbstractC4205dh abstractC4205dh, String str, Object... objArr) {
        super(abstractC4233ej);
        this.f8919a = context;
        this.f8920b = str;
        this.f8921e = abstractC4205dh;
        this.f8922f = objArr;
    }

    @Override // com.amap.api.col.p094s.AbstractC4233ej
    /* JADX INFO: renamed from: a */
    public final byte[] mo6547a(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException {
        String strM6153a = C4174cd.m6153a(bArr);
        if (TextUtils.isEmpty(strM6153a)) {
            return null;
        }
        return C4174cd.m6162a("{\"pinfo\":\"" + C4174cd.m6153a(this.f8921e.m6354b(C4174cd.m6162a(m6549b()))) + "\",\"els\":[" + strM6153a + "]}");
    }

    /* JADX INFO: renamed from: b */
    public final String m6549b() {
        try {
            return String.format(C4174cd.m6167c(this.f8920b), this.f8922f);
        } catch (Throwable th) {
            th.printStackTrace();
            C4198da.m6321c(th, "ofm", "gpj");
            return "";
        }
    }
}
