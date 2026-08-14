package com.smartdigimkt.p1429w3;

import android.os.Handler;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.w3.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C19180h {

    /* JADX INFO: renamed from: d */
    public final Map f70624d;

    /* JADX INFO: renamed from: e */
    public final C19178f f70625e;

    /* JADX INFO: renamed from: f */
    public C19174b f70626f;

    /* JADX INFO: renamed from: h */
    public final Handler f70628h;

    /* JADX INFO: renamed from: i */
    public boolean f70629i;

    /* JADX INFO: renamed from: b */
    public long f70622b = 0;

    /* JADX INFO: renamed from: g */
    public final RunnableC19179g f70627g = new RunnableC19179g(this);

    /* JADX INFO: renamed from: a */
    public final ArrayList f70621a = new ArrayList(50);

    /* JADX INFO: renamed from: c */
    public final ViewTreeObserverOnPreDrawListenerC19176d f70623c = new ViewTreeObserverOnPreDrawListenerC19176d(this);

    public C19180h(WeakHashMap weakHashMap, C19178f c19178f, Handler handler) {
        this.f70624d = weakHashMap;
        this.f70625e = c19178f;
        this.f70628h = handler;
    }

    /* JADX INFO: renamed from: a */
    public final void m78111a(long j) {
        for (Map.Entry entry : this.f70624d.entrySet()) {
            if (((C19177e) entry.getValue()).f70613c < j) {
                this.f70621a.add((View) entry.getKey());
            }
        }
        Iterator it = this.f70621a.iterator();
        while (it.hasNext()) {
            this.f70624d.remove((View) it.next());
        }
        this.f70621a.clear();
    }
}
