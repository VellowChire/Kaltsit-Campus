package com.byazt.p251a;

import android.content.Context;
import com.byazt.p425hx.C8187vf;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.a.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 63, 16})
public abstract class AbstractC6936vf implements InterfaceC6931i {

    /* JADX INFO: renamed from: a */
    public final C8187vf f28119a;

    /* JADX INFO: renamed from: t */
    public final String f28120t;

    /* JADX INFO: renamed from: vf */
    public final Context f28121vf;

    public AbstractC6936vf(Context context, C8187vf c8187vf, String str) {
        this.f28121vf = context;
        this.f28119a = c8187vf;
        this.f28120t = str;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m26490vf() {
        if (this.f28121vf == null) {
            return false;
        }
        try {
        } catch (Throwable th) {
            if (C8763vf.m40744vf()) {
                C8826qa.m41128t("AbsDevicePlan", "check is valid failed!", th);
            }
        }
        return mo26484a().resolveActivity(this.f28121vf.getPackageManager()) != null;
    }
}
