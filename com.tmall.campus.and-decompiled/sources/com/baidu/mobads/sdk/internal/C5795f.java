package com.baidu.mobads.sdk.internal;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mobads.sdk.internal.C5707an;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5795f {

    /* JADX INFO: renamed from: a */
    private static volatile C5795f f21632a;

    private C5795f() {
    }

    /* JADX INFO: renamed from: a */
    public static C5795f m18543a() {
        if (f21632a == null) {
            synchronized (C5795f.class) {
                try {
                    if (f21632a == null) {
                        f21632a = new C5795f();
                    }
                } finally {
                }
            }
        }
        return f21632a;
    }

    /* JADX INFO: renamed from: a */
    public void m18546a(double d, C5707an.b bVar) {
        C5773cs c5773csM18423a = C5773cs.m18423a();
        String strM18432c = c5773csM18423a.m18432c(C5823z.f21839a);
        HashMap<String, String> map = new HashMap<>();
        map.put("v", "" + d);
        map.put("os", "android");
        map.put("tp", m18545a(C5735bn.m18234a((Context) null).m18249d()));
        map.put("bdr", m18545a(C5735bn.m18234a((Context) null).m18246b()));
        C5707an c5707an = new C5707an(c5773csM18423a.m18426a(strM18432c, map));
        c5707an.m17985a(bVar);
        c5707an.m17989b();
    }

    /* JADX INFO: renamed from: a */
    public String m18545a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException | NullPointerException unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public DexClassLoader m18544a(String str, String str2, String str3, ClassLoader classLoader) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                return null;
            }
            file.setReadOnly();
            return new DexClassLoader(str, str2, str3, classLoader);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
