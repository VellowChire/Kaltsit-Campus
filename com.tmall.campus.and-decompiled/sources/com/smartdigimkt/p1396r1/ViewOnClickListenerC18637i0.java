package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.i0 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18637i0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseScreenATView f68601a;

    public ViewOnClickListenerC18637i0(BaseScreenATView baseScreenATView) {
        this.f68601a = baseScreenATView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseScreenATView baseScreenATView = this.f68601a;
        C19221d c19221d = baseScreenATView.f69050n;
        if (c19221d == null || baseScreenATView.f69117m0 == null) {
            return;
        }
        if (!(c19221d.f70819h != null ? r3.isMute() : false)) {
            BaseScreenATView baseScreenATView2 = this.f68601a;
            baseScreenATView2.f69104W = true;
            baseScreenATView2.f69117m0.setMute(true);
            this.f68601a.f69050n.m78204b(true);
            return;
        }
        BaseScreenATView baseScreenATView3 = this.f68601a;
        baseScreenATView3.f69104W = false;
        baseScreenATView3.f69117m0.setMute(false);
        this.f68601a.f69050n.m78204b(false);
    }
}
