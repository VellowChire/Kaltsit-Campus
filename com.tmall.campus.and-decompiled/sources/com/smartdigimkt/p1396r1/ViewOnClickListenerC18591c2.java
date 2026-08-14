package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1407t.C18934n;
import com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.c2 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18591c2 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseSplashATView f68547a;

    public ViewOnClickListenerC18591c2(BaseSplashATView baseSplashATView) {
        this.f68547a = baseSplashATView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseSplashATView baseSplashATView = this.f68547a;
        baseSplashATView.mo77722a(111);
        if (baseSplashATView.f69162O == null) {
            baseSplashATView.f69162O = new C18934n();
        }
        baseSplashATView.f69162O.m77870a(baseSplashATView.getContext(), baseSplashATView.f69039c, baseSplashATView.f69038b, new C18599d2(baseSplashATView));
    }
}
