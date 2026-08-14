package com.vivo.push.util;

import android.content.Context;
import android.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.vivo.push.util.a */
/* JADX INFO: compiled from: AESParseManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class C24063a {

    /* JADX INFO: renamed from: c */
    private static volatile C24063a f75794c;

    /* JADX INFO: renamed from: a */
    private byte[] f75795a;

    /* JADX INFO: renamed from: b */
    private byte[] f75796b;

    private C24063a(Context context) {
        C24085w.m83669b().m83671a(ContextDelegate.getContext(context));
        C24085w c24085wM83669b = C24085w.m83669b();
        this.f75795a = c24085wM83669b.m83672c();
        this.f75796b = c24085wM83669b.m83673d();
    }

    /* JADX INFO: renamed from: a */
    public static C24063a m83582a(Context context) {
        if (f75794c == null) {
            synchronized (C24063a.class) {
                try {
                    if (f75794c == null) {
                        f75794c = new C24063a(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f75794c;
    }

    /* JADX INFO: renamed from: a */
    public final String m83585a(String str) throws Exception {
        String strM83605a = C24068f.m83605a(m83583a());
        String strM83605a2 = C24068f.m83605a(m83584b());
        byte[] bytes = str.getBytes(SymbolExpUtil.CHARSET_UTF8);
        SecretKeySpec secretKeySpec = new SecretKeySpec(strM83605a2.getBytes(SymbolExpUtil.CHARSET_UTF8), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, secretKeySpec, new IvParameterSpec(strM83605a.getBytes(SymbolExpUtil.CHARSET_UTF8)));
        return Base64.encodeToString(cipher.doFinal(bytes), 2);
    }

    /* JADX INFO: renamed from: b */
    public final String m83586b(String str) throws Exception {
        return new String(C24068f.m83606a(C24068f.m83605a(m83583a()), C24068f.m83605a(m83584b()), Base64.decode(str, 2)), SymbolExpUtil.CHARSET_UTF8);
    }

    /* JADX INFO: renamed from: a */
    private byte[] m83583a() {
        byte[] bArr = this.f75795a;
        return (bArr == null || bArr.length <= 0) ? C24085w.m83669b().m83672c() : bArr;
    }

    /* JADX INFO: renamed from: b */
    private byte[] m83584b() {
        byte[] bArr = this.f75796b;
        return (bArr == null || bArr.length <= 0) ? C24085w.m83669b().m83673d() : bArr;
    }
}
