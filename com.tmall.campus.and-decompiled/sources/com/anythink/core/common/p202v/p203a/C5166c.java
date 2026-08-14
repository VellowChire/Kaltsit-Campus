package com.anythink.core.common.p202v.p203a;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.anythink.core.common.p202v.p203a.C5169f;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.v.a.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5166c {

    /* JADX INFO: renamed from: a */
    public static final int f17519a = 1;

    /* JADX INFO: renamed from: b */
    public static final int f17520b = 2;

    /* JADX INFO: renamed from: c */
    private final C5169f f17521c;

    /* JADX INFO: renamed from: d */
    private final Map<View, InterfaceC5165b> f17522d;

    /* JADX INFO: renamed from: e */
    private final Map<View, C5167d<InterfaceC5165b>> f17523e;

    /* JADX INFO: renamed from: f */
    private final C5169f.b f17524f;

    /* JADX INFO: renamed from: g */
    private C5169f.d f17525g;

    private C5166c(int i) {
        WeakHashMap weakHashMap = new WeakHashMap();
        WeakHashMap weakHashMap2 = new WeakHashMap();
        C5169f.b bVar = new C5169f.b(i);
        C5169f c5169f = new C5169f(i);
        new Handler(Looper.getMainLooper());
        this(weakHashMap, weakHashMap2, bVar, c5169f);
    }

    public C5166c() {
        WeakHashMap weakHashMap = new WeakHashMap();
        WeakHashMap weakHashMap2 = new WeakHashMap();
        C5169f.b bVar = new C5169f.b(1);
        C5169f c5169f = new C5169f();
        new Handler(Looper.getMainLooper());
        this(weakHashMap, weakHashMap2, bVar, c5169f);
    }

    private C5166c(Map<View, InterfaceC5165b> map, Map<View, C5167d<InterfaceC5165b>> map2, C5169f.b bVar, C5169f c5169f) {
        this.f17522d = map;
        this.f17523e = map2;
        this.f17524f = bVar;
        this.f17521c = c5169f;
        C5169f.d dVar = new C5169f.d() { // from class: com.anythink.core.common.v.a.c.1
            @Override // com.anythink.core.common.p202v.p203a.C5169f.d
            /* JADX INFO: renamed from: a */
            public final void mo14252a(List<View> list) {
                for (View view : list) {
                    InterfaceC5165b interfaceC5165b = (InterfaceC5165b) C5166c.this.f17522d.get(view);
                    if (interfaceC5165b == null) {
                        C5166c.this.m14250a(view);
                    } else {
                        interfaceC5165b.recordImpression(view);
                        interfaceC5165b.setImpressionRecorded();
                    }
                }
            }
        };
        this.f17525g = dVar;
        c5169f.m14268a(dVar);
    }

    /* JADX INFO: renamed from: a */
    public final void m14251a(View view, InterfaceC5165b interfaceC5165b) {
        if (this.f17522d.get(view) == interfaceC5165b) {
            return;
        }
        m14250a(view);
        if (interfaceC5165b.isImpressionRecorded()) {
            return;
        }
        this.f17522d.put(view, interfaceC5165b);
        C5169f c5169f = this.f17521c;
        int impressionMinPercentageViewed = interfaceC5165b.getImpressionMinPercentageViewed();
        c5169f.m14267a(view, view, impressionMinPercentageViewed, impressionMinPercentageViewed, interfaceC5165b.getImpressionMinVisiblePx());
    }

    /* JADX INFO: renamed from: a */
    public final void m14250a(View view) {
        this.f17522d.remove(view);
        m14247b(view);
        this.f17521c.m14266a(view);
    }

    /* JADX INFO: renamed from: a */
    public final void m14249a() {
        this.f17522d.clear();
        this.f17523e.clear();
        this.f17521c.m14265a();
    }

    /* JADX INFO: renamed from: b */
    private void m14246b() {
        m14249a();
        this.f17521c.m14269b();
        this.f17525g = null;
    }

    /* JADX INFO: renamed from: b */
    private void m14247b(View view) {
        this.f17523e.remove(view);
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    private C5169f.d m14248c() {
        return this.f17525g;
    }
}
