package com.smartdigimkt.p1372n2;

import android.content.Context;
import android.view.View;
import com.smartdigimkt.p1407t.C18934n;

/* JADX INFO: renamed from: com.smartdigimkt.n2.k */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18329k implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f67926a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18330l f67927b;

    public ViewOnClickListenerC18329k(C18330l c18330l, Context context) {
        this.f67927b = c18330l;
        this.f67926a = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C18934n c18934n = new C18934n();
        Context context = this.f67926a;
        C18330l c18330l = this.f67927b;
        c18934n.m77870a(context, c18330l.f67929b, c18330l.f67930c, new C18328j());
    }
}
