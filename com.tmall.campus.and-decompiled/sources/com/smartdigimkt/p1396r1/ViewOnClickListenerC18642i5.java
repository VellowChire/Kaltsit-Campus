package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.sdk.basead.p1406ui.SimplePlayerMediaView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.i5 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18642i5 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SimplePlayerMediaView f68606a;

    public ViewOnClickListenerC18642i5(SimplePlayerMediaView simplePlayerMediaView) {
        this.f68606a = simplePlayerMediaView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SimplePlayerMediaView simplePlayerMediaView = this.f68606a;
        simplePlayerMediaView.f69443o = false;
        simplePlayerMediaView.f69437i.setVisibility(8);
        C19221d c19221d = this.f68606a.f69430b;
        if (c19221d != null) {
            c19221d.m78205c();
        }
    }
}
