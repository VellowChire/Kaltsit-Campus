package com.amap.api.col.p0933l;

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

/* JADX INFO: renamed from: com.amap.api.col.3l.in */
/* JADX INFO: compiled from: HeaderAddStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4033in extends AbstractC4037ir {

    /* JADX INFO: renamed from: a */
    public Context f7430a;

    /* JADX INFO: renamed from: b */
    public String f7431b;

    /* JADX INFO: renamed from: e */
    public AbstractC4005hm f7432e;

    /* JADX INFO: renamed from: f */
    public Object[] f7433f;

    public C4033in(Context context, AbstractC4037ir abstractC4037ir, AbstractC4005hm abstractC4005hm, String str, Object... objArr) {
        super(abstractC4037ir);
        this.f7430a = context;
        this.f7431b = str;
        this.f7432e = abstractC4005hm;
        this.f7433f = objArr;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4037ir
    /* JADX INFO: renamed from: a */
    public final byte[] mo5106a(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException {
        String strM4528a = C3957fs.m4528a(bArr);
        if (TextUtils.isEmpty(strM4528a)) {
            return null;
        }
        return C3957fs.m4537a("{\"pinfo\":\"" + C3957fs.m4528a(this.f7432e.m4904b(C3957fs.m4537a(m5108b()))) + "\",\"els\":[" + strM4528a + "]}");
    }

    /* JADX INFO: renamed from: b */
    public final String m5108b() {
        try {
            return String.format(C3957fs.m4543c(this.f7431b), this.f7433f);
        } catch (Throwable th) {
            th.printStackTrace();
            C3987gv.m4789b(th, "ofm", "gpj");
            return "";
        }
    }
}
