package com.smartdigimkt.p1314e;

import android.view.View;
import com.smartdigimkt.dlopt.activity.ApkConfirmDialogActivity;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1448z4.AbstractC19311f;

/* JADX INFO: renamed from: com.smartdigimkt.e.j */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17738j implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18074c f65635a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ApkConfirmDialogActivity f65636b;

    public ViewOnClickListenerC17738j(ApkConfirmDialogActivity apkConfirmDialogActivity, AbstractC18074c abstractC18074c) {
        this.f65636b = apkConfirmDialogActivity;
        this.f65635a = abstractC18074c;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AbstractC19311f.m78415a(this.f65636b, this.f65635a.f66790v);
    }
}
