package com.smartdigimkt.p1419v;

import com.smartdigimkt.p1308d0.C17636i;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1396r1.C18692p;
import com.smartdigimkt.sdk.basead.p1406ui.BaseATActivity;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.v.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19051c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f70249a = "1";

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f70250b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19053d f70251c;

    public RunnableC19051c(C19053d c19053d, C17636i c17636i) {
        this.f70251c = c19053d;
        this.f70250b = c17636i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC18074c abstractC18074c;
        synchronized (this.f70251c) {
            try {
                List<C18692p> list = (List) this.f70251c.f70253a.get(this.f70249a);
                if (list == null) {
                    return;
                }
                for (C18692p c18692p : list) {
                    if (c18692p != null) {
                        Object obj = this.f70250b;
                        if ((obj instanceof C17636i) && (abstractC18074c = c18692p.f68672a.f69013c) != null) {
                            C17636i c17636i = (C17636i) obj;
                            if (c17636i.f65405a.f66781m.equals(abstractC18074c.f66781m)) {
                                BaseATActivity baseATActivity = c18692p.f68672a;
                                if (baseATActivity.f69023m) {
                                    c17636i.m76609a(baseATActivity);
                                } else {
                                    baseATActivity.f69024n = c17636i;
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
