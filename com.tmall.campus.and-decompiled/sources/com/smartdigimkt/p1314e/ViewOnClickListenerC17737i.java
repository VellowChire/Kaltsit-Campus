package com.smartdigimkt.p1314e;

import android.view.View;
import com.smartdigimkt.dlopt.activity.ApkConfirmDialogActivity;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1448z4.AbstractC19311f;

/* JADX INFO: renamed from: com.smartdigimkt.e.i */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17737i implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18074c f65633a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ApkConfirmDialogActivity f65634b;

    public ViewOnClickListenerC17737i(ApkConfirmDialogActivity apkConfirmDialogActivity, AbstractC18074c abstractC18074c) {
        this.f65634b = apkConfirmDialogActivity;
        this.f65633a = abstractC18074c;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AbstractC19311f.m78415a(this.f65634b, this.f65633a.f66788t);
    }
}
