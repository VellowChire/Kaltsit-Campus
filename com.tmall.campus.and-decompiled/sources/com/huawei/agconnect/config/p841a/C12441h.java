package com.huawei.agconnect.config.p841a;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.huawei.agconnect.config.a.h */
/* JADX INFO: loaded from: classes4.dex */
class C12441h implements InterfaceC12437d {

    /* JADX INFO: renamed from: a */
    private final Context f52779a;

    /* JADX INFO: renamed from: b */
    private final String f52780b;

    public C12441h(Context context, String str) {
        this.f52779a = context;
        this.f52780b = str;
    }

    /* JADX INFO: renamed from: a */
    private static String m56088a(String str) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("agc_");
            sb.append(C12438e.m56080a(m56089a(str.getBytes("UTF-8"))));
            return sb.toString();
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m56089a(byte[] bArr) throws NoSuchAlgorithmException {
        return MessageDigest.getInstance("SHA-256").digest(bArr);
    }

    @Override // com.huawei.agconnect.config.p841a.InterfaceC12437d
    public String getString(String str, String str2) {
        int identifier;
        String strM56088a = m56088a(str);
        if (TextUtils.isEmpty(strM56088a) || (identifier = this.f52779a.getResources().getIdentifier(strM56088a, "string", this.f52780b)) == 0) {
            return str2;
        }
        try {
            return this.f52779a.getResources().getString(identifier);
        } catch (Resources.NotFoundException unused) {
            return str2;
        }
    }
}
