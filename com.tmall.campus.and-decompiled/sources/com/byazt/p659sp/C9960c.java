package com.byazt.p659sp;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.byazt.p545nl.C9151a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.sp.c */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, 527})
public final class C9960c {

    /* JADX INFO: renamed from: vf */
    public final SharedPreferences f44840vf;

    @WorkerThread
    public C9960c(Context context) {
        this.f44840vf = C9151a.m42942a(context, "device_register_oaid_refine", 0);
    }

    @WorkerThread
    /* JADX INFO: renamed from: vf */
    public void m48097vf(@Nullable C9979tn c9979tn) {
        if (c9979tn == null) {
            return;
        }
        this.f44840vf.edit().putString("oaid", c9979tn.m48157a().toString()).apply();
    }

    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: vf */
    public C9979tn m48096vf() {
        return C9979tn.m48156vf(this.f44840vf.getString("oaid", ""));
    }
}
