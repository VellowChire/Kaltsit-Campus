package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1407t.C18934n;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.k0 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18653k0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseScreenATView f68619a;

    public ViewOnClickListenerC18653k0(BaseScreenATView baseScreenATView) {
        this.f68619a = baseScreenATView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseScreenATView baseScreenATView = this.f68619a;
        baseScreenATView.mo77722a(111);
        baseScreenATView.f69101T = false;
        C19221d c19221d = baseScreenATView.f69050n;
        if (c19221d != null) {
            c19221d.m78202b();
        }
        if (baseScreenATView.f69113i0 == null) {
            baseScreenATView.f69113i0 = new C18934n();
        }
        baseScreenATView.f69113i0.m77870a(baseScreenATView.getContext(), baseScreenATView.f69039c, baseScreenATView.f69038b, new C18756y0(baseScreenATView));
    }
}
