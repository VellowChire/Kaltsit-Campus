package com.byazt.p551nt;

import android.content.Context;
import android.content.Intent;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.nt.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, 71})
public class C9225dt {

    /* JADX INFO: renamed from: com.byazt.nt.dt$vf */
    public interface vf {
    }

    /* JADX INFO: renamed from: vf */
    public static void m43502vf(Context context, Intent intent, vf vfVar) {
        if (context == null || intent == null) {
            return;
        }
        try {
            context.startActivity(intent);
        } catch (Throwable unused) {
        }
    }
}
