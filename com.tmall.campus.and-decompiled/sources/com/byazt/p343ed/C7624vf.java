package com.byazt.p343ed;

import android.annotation.SuppressLint;
import android.content.Context;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ed.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 938, 16})
public class C7624vf extends AbstractC7621a {

    /* JADX INFO: renamed from: vf */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile C7624vf f32463vf;

    /* JADX INFO: renamed from: vf */
    public static C7624vf m33009vf(Context context) {
        if (f32463vf == null) {
            synchronized (C7624vf.class) {
                try {
                    if (f32463vf == null) {
                        f32463vf = new C7624vf(context);
                    }
                } finally {
                }
            }
        }
        return f32463vf;
    }

    private C7624vf(Context context) {
        super(context, "ttopensdk2.db");
    }
}
