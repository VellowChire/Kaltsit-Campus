package com.anythink.core.common.p202v.p203a;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.v.a.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5169f {

    /* JADX INFO: renamed from: c */
    private static String f17529c = "f";

    /* JADX INFO: renamed from: a */
    final int f17530a;

    /* JADX INFO: renamed from: b */
    final ViewTreeObserver.OnPreDrawListener f17531b;

    /* JADX INFO: renamed from: d */
    private int f17532d;

    /* JADX INFO: renamed from: e */
    private final ArrayList<View> f17533e;

    /* JADX INFO: renamed from: f */
    private long f17534f;

    /* JADX INFO: renamed from: g */
    private final Map<View, a> f17535g;

    /* JADX INFO: renamed from: h */
    private final b f17536h;

    /* JADX INFO: renamed from: i */
    private d f17537i;

    /* JADX INFO: renamed from: j */
    private final c f17538j;

    /* JADX INFO: renamed from: k */
    private final Handler f17539k;

    /* JADX INFO: renamed from: l */
    private boolean f17540l;

    /* JADX INFO: renamed from: com.anythink.core.common.v.a.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        int f17542a;

        /* JADX INFO: renamed from: b */
        int f17543b;

        /* JADX INFO: renamed from: c */
        long f17544c;

        /* JADX INFO: renamed from: d */
        View f17545d;

        /* JADX INFO: renamed from: e */
        Integer f17546e;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.v.a.f$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo14252a(List<View> list);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ boolean m14264d(C5169f c5169f) {
        c5169f.f17540l = false;
        return false;
    }

    public C5169f(int i) {
        this(new WeakHashMap(10), new b(i), new Handler(Looper.getMainLooper()));
    }

    public C5169f() {
        this(new WeakHashMap(10), new b(1), new Handler(Looper.getMainLooper()));
        this.f17532d = 50;
    }

    private C5169f(Map<View, a> map, b bVar, Handler handler) {
        this.f17532d = 100;
        this.f17530a = 50;
        this.f17534f = 0L;
        this.f17535g = map;
        this.f17536h = bVar;
        this.f17539k = handler;
        this.f17538j = new c();
        this.f17533e = new ArrayList<>(50);
        this.f17531b = new ViewTreeObserver.OnPreDrawListener() { // from class: com.anythink.core.common.v.a.f.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                C5169f.this.m14270c();
                return true;
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public final void m14268a(d dVar) {
        this.f17537i = dVar;
    }

    /* JADX INFO: renamed from: a */
    private void m14260a(View view, View view2, int i, Integer num) {
        m14267a(view, view2, i, i, num);
    }

    /* JADX INFO: renamed from: a */
    public final void m14267a(View view, View view2, int i, int i2, Integer num) {
        try {
            if (m14261a(view2.getContext(), view2)) {
                a aVar = this.f17535g.get(view2);
                if (aVar == null) {
                    aVar = new a();
                    this.f17535g.put(view2, aVar);
                    m14270c();
                }
                int iMin = Math.min(i2, i);
                aVar.f17545d = view;
                aVar.f17542a = i;
                aVar.f17543b = iMin;
                aVar.f17544c = this.f17534f;
                aVar.f17546e = num;
                view2.getViewTreeObserver().addOnPreDrawListener(this.f17531b);
                long j = this.f17534f;
                long j2 = 1 + j;
                this.f17534f = j2;
                if (j2 % 50 == 0) {
                    m14258a(j - 49);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m14258a(long j) {
        for (Map.Entry<View, a> entry : this.f17535g.entrySet()) {
            if (entry.getValue().f17544c < j) {
                this.f17533e.add(entry.getKey());
            }
        }
        Iterator<View> it = this.f17533e.iterator();
        while (it.hasNext()) {
            m14266a(it.next());
        }
        this.f17533e.clear();
    }

    /* JADX INFO: renamed from: a */
    public final void m14266a(View view) {
        this.f17535g.remove(view);
    }

    /* JADX INFO: renamed from: a */
    public final void m14265a() {
        this.f17535g.clear();
        this.f17539k.removeMessages(0);
        this.f17540l = false;
    }

    /* JADX INFO: renamed from: b */
    public final void m14269b() {
        m14265a();
        this.f17537i = null;
    }

    /* JADX INFO: renamed from: c */
    public final void m14270c() {
        if (this.f17540l) {
            return;
        }
        this.f17540l = true;
        this.f17539k.postDelayed(this.f17538j, this.f17532d);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.v.a.f$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: c */
        private final ArrayList<View> f17552c = new ArrayList<>();

        /* JADX INFO: renamed from: b */
        private final ArrayList<View> f17551b = new ArrayList<>();

        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            for (Map.Entry entry : C5169f.this.f17535g.entrySet()) {
                View view = (View) entry.getKey();
                int i = ((a) entry.getValue()).f17542a;
                int i2 = ((a) entry.getValue()).f17543b;
                Integer num = ((a) entry.getValue()).f17546e;
                View view2 = ((a) entry.getValue()).f17545d;
                if (!C5169f.this.f17536h.m14273a(view2, view, i, num)) {
                    if (!C5169f.this.f17536h.m14273a(view2, view, i2, null)) {
                        this.f17552c.add(view);
                    }
                } else {
                    this.f17551b.add(view);
                    try {
                        view.getViewTreeObserver().removeOnPreDrawListener(C5169f.this.f17531b);
                    } catch (Throwable unused) {
                    }
                }
            }
            if (C5169f.this.f17537i != null) {
                C5169f.this.f17537i.mo14252a(this.f17551b);
            }
            this.f17551b.clear();
            this.f17552c.clear();
            C5169f.m14264d(C5169f.this);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.v.a.f$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static String f17547a = "b";

        /* JADX INFO: renamed from: b */
        private final Rect f17548b;

        /* JADX INFO: renamed from: c */
        private int f17549c;

        public b() {
            this.f17548b = new Rect();
            this.f17549c = 1;
        }

        public b(int i) {
            this.f17548b = new Rect();
            this.f17549c = i;
        }

        /* JADX INFO: renamed from: a */
        private static boolean m14272a(long j, int i) {
            return SystemClock.uptimeMillis() - j >= ((long) i);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m14273a(View view, View view2, int i, Integer num) {
            if (view2 != null && view != null) {
                try {
                    if (view.getParent() != null && view2.getWindowVisibility() == 0) {
                        if ((this.f17549c == 1 && !view2.hasWindowFocus()) || !view2.getGlobalVisibleRect(this.f17548b)) {
                            return false;
                        }
                        long jHeight = ((long) this.f17548b.height()) * ((long) this.f17548b.width());
                        long height = ((long) view2.getHeight()) * ((long) view2.getWidth());
                        if (height <= 0) {
                            return false;
                        }
                        if ((num == null || num.intValue() <= 0 || jHeight >= num.intValue()) && jHeight * 100 >= ((long) i) * height) {
                            return view2.isShown();
                        }
                        return false;
                    }
                } catch (Throwable th) {
                    Log.e(f17547a, "checkVisibilityPercent error: " + th.getMessage());
                    th.printStackTrace();
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: a */
        private static int m14271a(View view) {
            try {
                view.getGlobalVisibleRect(new Rect());
                return (int) ((((((long) r0.height()) * ((long) r0.width())) * 1.0d) / (((long) view.getHeight()) * ((long) view.getWidth()))) * 100.0d);
            } catch (Throwable unused) {
                return 100;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m14261a(Context context, View view) {
        View rootView;
        View viewFindViewById = null;
        View viewFindViewById2 = !(context instanceof Activity) ? null : ((Activity) context).getWindow().getDecorView().findViewById(R.id.content);
        if (view != null && (rootView = view.getRootView()) != null && (viewFindViewById = rootView.findViewById(R.id.content)) == null) {
            viewFindViewById = rootView;
        }
        if (viewFindViewById2 == null) {
            viewFindViewById2 = viewFindViewById;
        }
        return viewFindViewById2 != null && viewFindViewById2.getViewTreeObserver().isAlive();
    }

    /* JADX INFO: renamed from: a */
    private void m14259a(View view, int i, Integer num) {
        m14267a(view, view, i, i, num);
    }
}
