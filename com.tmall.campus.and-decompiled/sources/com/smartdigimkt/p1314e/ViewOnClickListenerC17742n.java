package com.smartdigimkt.p1314e;

import android.view.View;
import com.smartdigimkt.dlopt.activity.ApkConfirmDialogActivity;
import com.smartdigimkt.p1435x3.C19202e;

/* JADX INFO: renamed from: com.smartdigimkt.e.n */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17742n implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ApkConfirmDialogActivity f65638a;

    public ViewOnClickListenerC17742n(ApkConfirmDialogActivity apkConfirmDialogActivity) {
        this.f65638a = apkConfirmDialogActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C19202e.m78157a().m78165c(new RunnableC17741m());
        this.f65638a.finish();
    }
}
