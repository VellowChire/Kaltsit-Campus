package com.smartdigimkt.p1429w3;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.w3.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C19175c {

    /* JADX INFO: renamed from: a */
    public final C19180h f70607a;

    /* JADX INFO: renamed from: b */
    public final Map f70608b;

    /* JADX INFO: renamed from: c */
    public final Map f70609c;

    public C19175c(int i) {
        WeakHashMap weakHashMap = new WeakHashMap();
        WeakHashMap weakHashMap2 = new WeakHashMap();
        new C19178f(i);
        C19180h c19180h = new C19180h(new WeakHashMap(10), new C19178f(i), new Handler(Looper.getMainLooper()));
        new Handler(Looper.getMainLooper());
        this(weakHashMap, weakHashMap2, c19180h);
    }

    /* JADX INFO: renamed from: a */
    public final void m78108a(View view, AbstractC19173a abstractC19173a) {
        if (this.f70608b.get(view) == abstractC19173a) {
            return;
        }
        this.f70608b.remove(view);
        this.f70609c.remove(view);
        this.f70607a.f70624d.remove(view);
        if (abstractC19173a.isImpressionRecorded()) {
            return;
        }
        this.f70608b.put(view, abstractC19173a);
        C19180h c19180h = this.f70607a;
        int impressionMinPercentageViewed = abstractC19173a.getImpressionMinPercentageViewed();
        Integer impressionMinVisiblePx = abstractC19173a.getImpressionMinVisiblePx();
        c19180h.getClass();
        try {
            Context context = view.getContext();
            View viewFindViewById = null;
            View viewFindViewById2 = !(context instanceof Activity) ? null : ((Activity) context).getWindow().getDecorView().findViewById(R.id.content);
            View rootView = view.getRootView();
            if (rootView != null && (viewFindViewById = rootView.findViewById(R.id.content)) == null) {
                viewFindViewById = rootView;
            }
            if (viewFindViewById2 == null) {
                viewFindViewById2 = viewFindViewById;
            }
            if (viewFindViewById2 != null && viewFindViewById2.getViewTreeObserver().isAlive()) {
                C19177e c19177e = (C19177e) c19180h.f70624d.get(view);
                if (c19177e == null) {
                    c19177e = new C19177e();
                    c19180h.f70624d.put(view, c19177e);
                    if (!c19180h.f70629i) {
                        c19180h.f70629i = true;
                        c19180h.f70628h.postDelayed(c19180h.f70627g, 100);
                    }
                }
                int iMin = Math.min(impressionMinPercentageViewed, impressionMinPercentageViewed);
                c19177e.f70614d = view;
                c19177e.f70611a = impressionMinPercentageViewed;
                c19177e.f70612b = iMin;
                c19177e.f70613c = c19180h.f70622b;
                c19177e.f70615e = impressionMinVisiblePx;
                view.getViewTreeObserver().addOnPreDrawListener(c19180h.f70623c);
                long j = c19180h.f70622b;
                long j2 = 1 + j;
                c19180h.f70622b = j2;
                if (j2 % 50 == 0) {
                    c19180h.m78111a(j - 49);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public C19175c(int i, int i2) {
        WeakHashMap weakHashMap = new WeakHashMap();
        WeakHashMap weakHashMap2 = new WeakHashMap();
        new C19178f(i);
        C19180h c19180h = new C19180h(new WeakHashMap(10), new C19178f(i), new Handler(Looper.getMainLooper()));
        new Handler(Looper.getMainLooper());
        this(weakHashMap, weakHashMap2, c19180h);
    }

    public C19175c(WeakHashMap weakHashMap, WeakHashMap weakHashMap2, C19180h c19180h) {
        this.f70608b = weakHashMap;
        this.f70609c = weakHashMap2;
        this.f70607a = c19180h;
        c19180h.f70626f = new C19174b(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m78107a() {
        this.f70608b.clear();
        this.f70609c.clear();
        C19180h c19180h = this.f70607a;
        c19180h.f70624d.clear();
        c19180h.f70628h.removeMessages(0);
        c19180h.f70629i = false;
        C19180h c19180h2 = this.f70607a;
        c19180h2.f70624d.clear();
        c19180h2.f70628h.removeMessages(0);
        c19180h2.f70629i = false;
        c19180h2.f70626f = null;
    }
}
