package com.byazt.p343ed;

import android.annotation.SuppressLint;
import android.content.Context;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ed.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 938, 15})
public class C7623t extends AbstractC7621a {

    /* JADX INFO: renamed from: vf */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile C7623t f32462vf;

    /* JADX INFO: renamed from: vf */
    public static C7623t m33008vf(Context context) {
        if (f32462vf == null) {
            synchronized (C7623t.class) {
                try {
                    if (f32462vf == null) {
                        f32462vf = new C7623t(context);
                    }
                } finally {
                }
            }
        }
        return f32462vf;
    }

    private C7623t(Context context) {
        super(context, "ttopensdk.db");
    }
}
