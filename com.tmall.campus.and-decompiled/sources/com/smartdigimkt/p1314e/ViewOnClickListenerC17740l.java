package com.smartdigimkt.p1314e;

import android.view.View;
import com.smartdigimkt.dlopt.activity.ApkConfirmDialogActivity;
import com.smartdigimkt.p1435x3.C19202e;

/* JADX INFO: renamed from: com.smartdigimkt.e.l */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17740l implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ApkConfirmDialogActivity f65637a;

    public ViewOnClickListenerC17740l(ApkConfirmDialogActivity apkConfirmDialogActivity) {
        this.f65637a = apkConfirmDialogActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C19202e.m78157a().m78165c(new RunnableC17739k());
        this.f65637a.finish();
    }
}
