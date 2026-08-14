package com.smartdigimkt.p1429w3;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.w3.g */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19179g implements Runnable {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19180h f70620c;

    /* JADX INFO: renamed from: b */
    public final ArrayList f70619b = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final ArrayList f70618a = new ArrayList();

    public RunnableC19179g(C19180h c19180h) {
        this.f70620c = c19180h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (Map.Entry entry : this.f70620c.f70624d.entrySet()) {
            View view = (View) entry.getKey();
            int i = ((C19177e) entry.getValue()).f70611a;
            int i2 = ((C19177e) entry.getValue()).f70612b;
            Integer num = ((C19177e) entry.getValue()).f70615e;
            View view2 = ((C19177e) entry.getValue()).f70614d;
            if (this.f70620c.f70625e.m78110a(view2, view, i, num)) {
                this.f70618a.add(view);
                try {
                    view.getViewTreeObserver().removeOnPreDrawListener(this.f70620c.f70623c);
                } catch (Throwable unused) {
                }
            } else if (!this.f70620c.f70625e.m78110a(view2, view, i2, null)) {
                this.f70619b.add(view);
            }
        }
        C19174b c19174b = this.f70620c.f70626f;
        if (c19174b != null) {
            for (View view3 : this.f70618a) {
                AbstractC19173a abstractC19173a = (AbstractC19173a) c19174b.f70606a.f70608b.get(view3);
                if (abstractC19173a == null) {
                    C19175c c19175c = c19174b.f70606a;
                    c19175c.f70608b.remove(view3);
                    c19175c.f70609c.remove(view3);
                    c19175c.f70607a.f70624d.remove(view3);
                } else {
                    abstractC19173a.recordImpression(view3);
                    abstractC19173a.setImpressionRecorded();
                }
            }
        }
        this.f70618a.clear();
        this.f70619b.clear();
        this.f70620c.f70629i = false;
    }
}
