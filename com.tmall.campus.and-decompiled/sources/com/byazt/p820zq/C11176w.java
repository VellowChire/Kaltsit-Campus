package com.byazt.p820zq;

import android.annotation.SuppressLint;
import android.content.Context;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.zq.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1247, 80})
public class C11176w extends C11173mj {

    /* JADX INFO: renamed from: vf */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile C11176w f51248vf;

    /* JADX INFO: renamed from: vf */
    public static C11176w m54846vf(Context context) {
        if (f51248vf == null) {
            synchronized (C11176w.class) {
                try {
                    if (f51248vf == null) {
                        f51248vf = new C11176w(context);
                    }
                } finally {
                }
            }
        }
        return f51248vf;
    }

    private C11176w(Context context) {
        super(context);
    }
}
