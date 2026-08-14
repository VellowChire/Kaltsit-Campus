package com.smartdigimkt.p1377o1;

import android.content.Context;
import com.smartdigimkt.p1301c0.C17584a;
import com.smartdigimkt.p1301c0.C17585b;
import com.smartdigimkt.p1308d0.C17630c;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;

/* JADX INFO: renamed from: com.smartdigimkt.o1.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18394c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17630c f68083a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18395d f68084b;

    public RunnableC18394c(C18395d c18395d, C17630c c17630c) {
        this.f68084b = c18395d;
        this.f68083a = c17630c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f68084b.f68086a;
        if (C17584a.f65238b == null) {
            C17584a.f65238b = new C17584a(context);
        }
        C17584a c17584a = C17584a.f65238b;
        String str = this.f68083a.f65388f;
        synchronized (c17584a) {
            synchronized (c17584a) {
                try {
                    String str2 = "record_date != '" + str + DXBindingXConstant.SINGLE_QUOTE;
                    if (C17585b.m76561a(c17584a.f65239a).getWritableDatabase() != null) {
                        C17585b.m76561a(c17584a.f65239a).getWritableDatabase().delete("my_offer_cap_pacing", str2, null);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Context context2 = this.f68084b.f68086a;
        if (C17584a.f65238b == null) {
            C17584a.f65238b = new C17584a(context2);
        }
        C17584a.f65238b.m76559a(this.f68083a);
    }
}
