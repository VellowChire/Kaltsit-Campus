package com.smartdigimkt.p1321f;

import android.content.Intent;
import com.smartdigimkt.dlopt.common.service.ApkDownloadService;
import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1327g.EnumC17875c;
import com.smartdigimkt.p1351k.BinderC18119b;

/* JADX INFO: renamed from: com.smartdigimkt.f.r */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17836r implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17892r f65976a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f65977b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17839u f65978c;

    public RunnableC17836r(C17839u c17839u, C17892r c17892r, String str) {
        this.f65978c = c17839u;
        this.f65976a = c17892r;
        this.f65977b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f65976a.f66156s = EnumC17875c.IDLE;
            BinderC18119b binderC18119b = this.f65978c.f65996m;
            if (binderC18119b != null) {
                String str = this.f65977b;
                ApkDownloadService apkDownloadService = binderC18119b.f67157a;
                int i = ApkDownloadService.f65619b;
                apkDownloadService.m76631a(str);
                return;
            }
            Intent intent = new Intent();
            intent.setClass(this.f65978c.f65984a, ApkDownloadService.class);
            intent.putExtra("extra_unique_id", this.f65977b);
            C17839u c17839u = this.f65978c;
            c17839u.f65984a.bindService(intent, c17839u.f65997n, 1);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
