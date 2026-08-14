package com.byazt.ajc;

import android.annotation.SuppressLint;
import android.content.Context;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.gvs.C8077a;
import com.byazt.gvs.C8078t;
import com.byazt.nmf.C9185t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.ajc.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_LOW_VERISON_JPG, 71})
public final class C6988dt {

    /* JADX INFO: renamed from: a */
    public static volatile C8078t f28324a = null;

    /* JADX INFO: renamed from: dt */
    public static volatile Integer f28325dt = null;

    /* JADX INFO: renamed from: fo */
    public static volatile C9185t f28326fo = null;

    /* JADX INFO: renamed from: t */
    public static volatile int f28330t = 3;

    /* JADX INFO: renamed from: vf */
    public static volatile C8077a f28331vf;

    /* JADX INFO: renamed from: w */
    public static volatile boolean f28332w;

    /* JADX INFO: renamed from: y */
    public static volatile boolean f28333y;

    /* JADX INFO: renamed from: z */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile Context f28334z;

    /* JADX INFO: renamed from: i */
    public static final boolean f28328i = C8826qa.m41130t();

    /* JADX INFO: renamed from: mj */
    public static volatile boolean f28329mj = true;

    /* JADX INFO: renamed from: g */
    public static volatile int f28327g = 0;

    public static Context getContext() {
        return f28334z;
    }

    /* JADX INFO: renamed from: vf */
    public static void m26841vf(boolean z) {
        f28333y = z;
    }

    /* JADX INFO: renamed from: vf */
    public static void m26839vf(int i) {
        f28327g = i;
    }

    /* JADX INFO: renamed from: vf */
    public static void m26840vf(C8078t c8078t, Context context) {
        if (c8078t == null || context == null) {
            throw new IllegalArgumentException("DiskLruCache and Context can't be null !!!");
        }
        f28334z = context.getApplicationContext();
        if (f28324a != null) {
            return;
        }
        C8077a c8077a = f28331vf;
        if (c8077a != null && c8077a.f34863vf.getAbsolutePath().equals(c8078t.f34872vf.getAbsolutePath())) {
            throw new IllegalArgumentException("DiskLruCache and DiskCache can't use the same dir");
        }
        f28324a = c8078t;
        f28326fo = C9185t.m43249vf(context);
        f28324a.m36236vf(new C8078t.vf() { // from class: com.byazt.ajc.dt.1
            @Override // com.byazt.gvs.C8078t.vf
            /* JADX INFO: renamed from: vf */
            public void mo26842vf(String str) {
                if (C6988dt.f28328i) {
                    C8826qa.m41136vf("TAG_PROXY_DiskLruCache", "new cache created: ".concat(String.valueOf(str)));
                }
            }

            @Override // com.byazt.gvs.C8078t.vf
            /* JADX INFO: renamed from: vf */
            public void mo26843vf(Set<String> set) {
                C6988dt.f28326fo.m43251vf(set, 0);
                if (C6988dt.f28328i) {
                    C8826qa.m41136vf("TAG_PROXY_DiskLruCache", "cache file removed, ".concat(String.valueOf(set)));
                }
            }
        });
        C6991t c6991tM26849vf = C6991t.m26849vf();
        c6991tM26849vf.m26853vf(c8078t);
        c6991tM26849vf.m26854vf(f28326fo);
    }

    /* JADX INFO: renamed from: vf */
    public static C8078t m26838vf() {
        return f28324a;
    }

    /* JADX INFO: renamed from: a */
    public static C8077a m26836a() {
        return f28331vf;
    }
}
