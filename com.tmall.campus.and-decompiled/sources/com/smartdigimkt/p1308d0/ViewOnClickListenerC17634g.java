package com.smartdigimkt.p1308d0;

import android.app.Dialog;
import android.view.View;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1417u3.AbstractC19029h;

/* JADX INFO: renamed from: com.smartdigimkt.d0.g */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17634g implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Dialog f65400a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17636i f65401b;

    public ViewOnClickListenerC17634g(C17636i c17636i, Dialog dialog) {
        this.f65401b = c17636i;
        this.f65400a = dialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C17636i c17636i = this.f65401b;
        String str = c17636i.f65407c;
        AbstractC18074c abstractC18074c = c17636i.f65405a;
        AbstractC19029h.m77934a(str, abstractC18074c.f66765a, c17636i.f65406b, 7, (String) null, 0L, 0L, abstractC18074c, 0, 0L);
        try {
            this.f65400a.dismiss();
        } catch (Throwable unused) {
        }
    }
}
