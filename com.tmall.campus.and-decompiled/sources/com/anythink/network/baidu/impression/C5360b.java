package com.anythink.network.baidu.impression;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.anythink.network.baidu.impression.b */
/* JADX INFO: loaded from: classes2.dex */
class C5360b {

    /* JADX INFO: renamed from: k */
    private static int f19216k = 1000;

    /* JADX INFO: renamed from: l */
    static final int f19217l = 50;

    /* JADX INFO: renamed from: a */
    private final ArrayList<View> f19218a;

    /* JADX INFO: renamed from: b */
    private long f19219b;

    /* JADX INFO: renamed from: c */
    final ViewTreeObserver.OnPreDrawListener f19220c;

    /* JADX INFO: renamed from: d */
    WeakReference<ViewTreeObserver> f19221d;

    /* JADX INFO: renamed from: e */
    private final Map<View, b> f19222e;

    /* JADX INFO: renamed from: f */
    private final c f19223f;

    /* JADX INFO: renamed from: g */
    private e f19224g;

    /* JADX INFO: renamed from: h */
    private final d f19225h;

    /* JADX INFO: renamed from: i */
    private final Handler f19226i;

    /* JADX INFO: renamed from: j */
    private boolean f19227j;

    /* JADX INFO: renamed from: com.anythink.network.baidu.impression.b$a */
    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            C5360b.this.m16121c();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.impression.b$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        int f19229a;

        /* JADX INFO: renamed from: b */
        int f19230b;

        /* JADX INFO: renamed from: c */
        long f19231c;

        /* JADX INFO: renamed from: d */
        View f19232d;

        /* JADX INFO: renamed from: e */
        Integer f19233e;
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.impression.b$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        private final Rect f19234a = new Rect();

        /* JADX INFO: renamed from: a */
        public boolean m16122a(long j, int i) {
            return SystemClock.uptimeMillis() - j >= ((long) i);
        }

        /* JADX INFO: renamed from: a */
        public boolean m16123a(View view, View view2, int i, Integer num) {
            if (view2 == null || view2.getVisibility() != 0 || view.getParent() == null || view2.getWindowVisibility() != 0 || !view2.getGlobalVisibleRect(this.f19234a)) {
                return false;
            }
            long jHeight = ((long) this.f19234a.height()) * ((long) this.f19234a.width());
            long height = ((long) view2.getHeight()) * ((long) view2.getWidth());
            if (height <= 0) {
                return false;
            }
            return (num == null || num.intValue() <= 0) ? jHeight * 100 >= ((long) i) * height : jHeight >= ((long) num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.impression.b$d */
    public class d implements Runnable {

        /* JADX INFO: renamed from: b */
        private final ArrayList<View> f19236b = new ArrayList<>();

        /* JADX INFO: renamed from: a */
        private final ArrayList<View> f19235a = new ArrayList<>();

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C5360b.this.f19227j = false;
            for (Map.Entry entry : C5360b.this.f19222e.entrySet()) {
                View view = (View) entry.getKey();
                int i = ((b) entry.getValue()).f19229a;
                int i2 = ((b) entry.getValue()).f19230b;
                Integer num = ((b) entry.getValue()).f19233e;
                View view2 = ((b) entry.getValue()).f19232d;
                if (C5360b.this.f19223f.m16123a(view2, view, i, num)) {
                    this.f19235a.add(view);
                } else if (!C5360b.this.f19223f.m16123a(view2, view, i2, null)) {
                    this.f19236b.add(view);
                }
            }
            if (C5360b.this.f19224g != null) {
                C5360b.this.f19224g.onVisibilityChanged(this.f19235a, this.f19236b);
            }
            this.f19235a.clear();
            this.f19236b.clear();
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.impression.b$e */
    public interface e {
        void onVisibilityChanged(List<View> list, List<View> list2);
    }

    public C5360b(Context context) {
        this(context, new WeakHashMap(10), new c(), new Handler(Looper.getMainLooper()));
    }

    /* JADX INFO: renamed from: b */
    public void m16120b() {
        m16114a();
        ViewTreeObserver viewTreeObserver = this.f19221d.get();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.f19220c);
        }
        this.f19221d.clear();
        this.f19224g = null;
    }

    /* JADX INFO: renamed from: c */
    public void m16121c() {
        if (this.f19227j) {
            return;
        }
        this.f19227j = true;
        this.f19226i.postDelayed(this.f19225h, f19216k);
    }

    /* JADX INFO: renamed from: a */
    private void m16110a(Context context, View view) {
        View topmostView;
        ViewTreeObserver viewTreeObserver = this.f19221d.get();
        if ((viewTreeObserver == null || !viewTreeObserver.isAlive()) && (topmostView = BDViews.getTopmostView(context, view)) != null) {
            ViewTreeObserver viewTreeObserver2 = topmostView.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                this.f19221d = new WeakReference<>(viewTreeObserver2);
                viewTreeObserver2.addOnPreDrawListener(this.f19220c);
            }
        }
    }

    public C5360b(Context context, int i) {
        this(context, new WeakHashMap(10), new c(), new Handler(Looper.getMainLooper()));
        f19216k = i;
    }

    public C5360b(Context context, Map<View, b> map, c cVar, Handler handler) {
        this.f19219b = 0L;
        this.f19222e = map;
        this.f19223f = cVar;
        this.f19226i = handler;
        this.f19225h = new d();
        this.f19218a = new ArrayList<>(50);
        this.f19220c = new a();
        this.f19221d = new WeakReference<>(null);
        m16110a(context, (View) null);
    }

    /* JADX INFO: renamed from: a */
    public void m16119a(e eVar) {
        this.f19224g = eVar;
    }

    /* JADX INFO: renamed from: a */
    public void m16116a(View view, int i, Integer num) {
        m16118a(view, view, i, num);
    }

    /* JADX INFO: renamed from: a */
    public void m16118a(View view, View view2, int i, Integer num) {
        m16117a(view, view2, i, i, num);
    }

    /* JADX INFO: renamed from: a */
    public void m16117a(View view, View view2, int i, int i2, Integer num) {
        try {
            m16110a(view2.getContext(), view2);
            b bVar = this.f19222e.get(view2);
            if (bVar == null) {
                bVar = new b();
                this.f19222e.put(view2, bVar);
                m16121c();
            }
            int iMin = Math.min(i2, i);
            bVar.f19232d = view;
            bVar.f19229a = i;
            bVar.f19230b = iMin;
            long j = this.f19219b;
            bVar.f19231c = j;
            bVar.f19233e = num;
            long j2 = 1 + j;
            this.f19219b = j2;
            if (j2 % 50 == 0) {
                m16109a(j - 49);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16109a(long j) {
        for (Map.Entry<View, b> entry : this.f19222e.entrySet()) {
            if (entry.getValue().f19231c < j) {
                this.f19218a.add(entry.getKey());
            }
        }
        Iterator<View> it = this.f19218a.iterator();
        while (it.hasNext()) {
            m16115a(it.next());
        }
        this.f19218a.clear();
    }

    /* JADX INFO: renamed from: a */
    public void m16115a(View view) {
        this.f19222e.remove(view);
    }

    /* JADX INFO: renamed from: a */
    public void m16114a() {
        this.f19222e.clear();
        this.f19226i.removeMessages(0);
        this.f19227j = false;
    }
}
