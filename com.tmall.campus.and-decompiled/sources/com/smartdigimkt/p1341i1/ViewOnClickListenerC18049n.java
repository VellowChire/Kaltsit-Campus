package com.smartdigimkt.p1341i1;

import android.content.Context;
import android.view.View;
import com.smartdigimkt.p1407t.C18934n;

/* JADX INFO: renamed from: com.smartdigimkt.i1.n */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18049n implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f66693a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18050o f66694b;

    public ViewOnClickListenerC18049n(C18050o c18050o, Context context) {
        this.f66694b = c18050o;
        this.f66693a = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C18934n c18934n = new C18934n();
        Context context = this.f66693a;
        C18050o c18050o = this.f66694b;
        c18934n.m77870a(context, c18050o.f66702b, c18050o.f66703c, new C18048m());
    }
}
