package com.smartdigimkt.p1371n1;

import android.view.View;

/* JADX INFO: renamed from: com.smartdigimkt.n1.g */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18308g implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18314m f67894a;

    public ViewOnClickListenerC18308g(C18314m c18314m) {
        this.f67894a = c18314m;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C18314m c18314m = this.f67894a;
        View view2 = c18314m.f67907l;
        if (view2 != null && view == view2) {
            c18314m.m77340a(1, 1, false);
            return;
        }
        View view3 = c18314m.f67905j;
        if (view3 == null || view != view3) {
            c18314m.m77340a(1, 2, false);
        } else {
            c18314m.m77340a(1, 3, false);
        }
    }
}
