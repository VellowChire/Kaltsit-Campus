package com.smartdigimkt.p1308d0;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.smartdigimkt.p1321f.C17825g;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.AbstractC19070p;

/* JADX INFO: renamed from: com.smartdigimkt.d0.h */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17635h implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f65402a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Dialog f65403b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17636i f65404c;

    public ViewOnClickListenerC17635h(C17636i c17636i, Context context, Dialog dialog) {
        this.f65404c = c17636i;
        this.f65402a = context;
        this.f65403b = dialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            C17636i c17636i = this.f65404c;
            String str = c17636i.f65407c;
            AbstractC18074c abstractC18074c = c17636i.f65405a;
            AbstractC19029h.m77934a(str, abstractC18074c.f66765a, c17636i.f65406b, 8, (String) null, 0L, 0L, abstractC18074c, 0, 0L);
            if (AbstractC19070p.m77978b(this.f65402a, this.f65404c.f65405a)) {
                C17636i c17636i2 = this.f65404c;
                String str2 = c17636i2.f65407c;
                AbstractC18074c abstractC18074c2 = c17636i2.f65405a;
                AbstractC19029h.m77934a(str2, abstractC18074c2.f66765a, c17636i2.f65406b, 9, (String) null, 0L, 0L, abstractC18074c2, 0, c17636i2.f65409e);
            } else {
                C17636i c17636i3 = this.f65404c;
                String str3 = c17636i3.f65407c;
                AbstractC18074c abstractC18074c3 = c17636i3.f65405a;
                AbstractC19029h.m77934a(str3, abstractC18074c3.f66765a, c17636i3.f65406b, 13, (String) null, 0L, 0L, abstractC18074c3, 0, 0L);
            }
            this.f65403b.dismiss();
            C17825g c17825g = this.f65404c.f65408d;
        } catch (Throwable unused) {
        }
    }
}
