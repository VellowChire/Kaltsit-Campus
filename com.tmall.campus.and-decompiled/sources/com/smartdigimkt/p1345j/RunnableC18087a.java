package com.smartdigimkt.p1345j;

import android.content.Context;
import com.smartdigimkt.p1331g3.C17983g;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.C18076e;

/* JADX INFO: renamed from: com.smartdigimkt.j.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18087a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f67102a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f67103b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC18074c f67104c;

    public RunnableC18087a(Context context, String str, AbstractC18074c abstractC18074c) {
        this.f67102a = context;
        this.f67103b = str;
        this.f67104c = abstractC18074c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18076e c18076eM76965a = C17983g.m76963a(this.f67102a).m76965a(this.f67103b);
        if (c18076eM76965a != null) {
            this.f67104c.f66746H = c18076eM76965a.f66950B;
        } else {
            this.f67104c.f66746H = 0;
        }
    }
}
