package com.smartdigimkt.p1314e;

import android.content.Intent;
import com.smartdigimkt.dlopt.activity.ApkConfirmDialogActivity;

/* JADX INFO: renamed from: com.smartdigimkt.e.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17729a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f65622a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RunnableC17730b f65623b;

    public RunnableC17729a(RunnableC17730b runnableC17730b, boolean z) {
        this.f65623b = runnableC17730b;
        this.f65622a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RunnableC17730b runnableC17730b = this.f65623b;
        ApkConfirmDialogActivity.f65615c = runnableC17730b.f65625b;
        ApkConfirmDialogActivity.f65616d = runnableC17730b.f65624a;
        Intent intent = new Intent(this.f65623b.f65626c, (Class<?>) ApkConfirmDialogActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("flag_apk_exists", this.f65622a);
        this.f65623b.f65626c.startActivity(intent);
    }
}
