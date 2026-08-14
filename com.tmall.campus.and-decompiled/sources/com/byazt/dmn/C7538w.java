package com.byazt.dmn;

import android.content.Context;
import androidx.annotation.NonNull;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.dmn.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 21, 80})
public class C7538w {

    /* JADX INFO: renamed from: vf */
    public static volatile C7538w f31948vf;

    /* JADX INFO: renamed from: a */
    public final C7536t f31949a;

    /* JADX INFO: renamed from: vf */
    public static C7538w m32217vf(Context context) {
        if (f31948vf == null) {
            synchronized (C7538w.class) {
                try {
                    if (f31948vf == null) {
                        f31948vf = new C7538w(context);
                    }
                } finally {
                }
            }
        }
        return f31948vf;
    }

    private C7538w(@NonNull Context context) {
        this.f31949a = new C7536t(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m32218vf() {
        this.f31949a.m32214vf();
    }
}
