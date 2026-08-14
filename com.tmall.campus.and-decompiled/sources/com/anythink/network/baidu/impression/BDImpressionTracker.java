package com.anythink.network.baidu.impression;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.anythink.network.baidu.impression.C5360b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class BDImpressionTracker {

    /* JADX INFO: renamed from: h */
    private static final int f19203h = 100;

    /* JADX INFO: renamed from: a */
    private final C5360b f19204a;

    /* JADX INFO: renamed from: b */
    private final Map<View, BDImpressionInterface> f19205b;

    /* JADX INFO: renamed from: c */
    private final Map<View, C5359a<BDImpressionInterface>> f19206c;

    /* JADX INFO: renamed from: d */
    private final Handler f19207d;

    /* JADX INFO: renamed from: e */
    private final RunnableC5358b f19208e;

    /* JADX INFO: renamed from: f */
    private final C5360b.c f19209f;

    /* JADX INFO: renamed from: g */
    private C5360b.e f19210g;

    /* JADX INFO: renamed from: com.anythink.network.baidu.impression.BDImpressionTracker$a */
    public class C5357a implements C5360b.e {
        public C5357a() {
        }

        @Override // com.anythink.network.baidu.impression.C5360b.e
        public void onVisibilityChanged(List<View> list, List<View> list2) {
            for (View view : list) {
                BDImpressionInterface bDImpressionInterface = (BDImpressionInterface) BDImpressionTracker.this.f19205b.get(view);
                if (bDImpressionInterface == null) {
                    BDImpressionTracker.this.removeView(view);
                } else {
                    C5359a c5359a = (C5359a) BDImpressionTracker.this.f19206c.get(view);
                    if (c5359a == null || !bDImpressionInterface.equals(c5359a.f19214a)) {
                        BDImpressionTracker.this.f19206c.put(view, new C5359a(bDImpressionInterface));
                    }
                }
            }
            Iterator<View> it = list2.iterator();
            while (it.hasNext()) {
                BDImpressionTracker.this.f19206c.remove(it.next());
            }
            BDImpressionTracker.this.m16105b();
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.impression.BDImpressionTracker$b */
    public class RunnableC5358b implements Runnable {

        /* JADX INFO: renamed from: a */
        private final ArrayList<View> f19212a = new ArrayList<>();

        public RunnableC5358b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (Map.Entry entry : BDImpressionTracker.this.f19206c.entrySet()) {
                View view = (View) entry.getKey();
                C5359a c5359a = (C5359a) entry.getValue();
                if (BDImpressionTracker.this.f19209f.m16122a(c5359a.f19215b, ((BDImpressionInterface) c5359a.f19214a).getImpressionMinTimeViewed())) {
                    ((BDImpressionInterface) c5359a.f19214a).recordImpression(view);
                    ((BDImpressionInterface) c5359a.f19214a).setImpressionRecorded();
                    this.f19212a.add(view);
                }
            }
            Iterator<View> it = this.f19212a.iterator();
            while (it.hasNext()) {
                BDImpressionTracker.this.removeView(it.next());
            }
            this.f19212a.clear();
            if (BDImpressionTracker.this.f19206c.isEmpty()) {
                return;
            }
            BDImpressionTracker.this.m16105b();
        }
    }

    public BDImpressionTracker(Context context) {
        this(new WeakHashMap(), new WeakHashMap(), new C5360b.c(), new C5360b(context), new Handler(Looper.getMainLooper()));
    }

    public void addView(View view, BDImpressionInterface bDImpressionInterface) {
        if (this.f19205b.get(view) == bDImpressionInterface) {
            return;
        }
        removeView(view);
        if (bDImpressionInterface.isImpressionRecorded()) {
            return;
        }
        this.f19205b.put(view, bDImpressionInterface);
        this.f19204a.m16116a(view, bDImpressionInterface.getImpressionMinPercentageViewed(), bDImpressionInterface.getImpressionMinVisiblePx());
    }

    public void clear() {
        this.f19205b.clear();
        this.f19206c.clear();
        this.f19204a.m16114a();
        this.f19207d.removeMessages(0);
    }

    public void destroy() {
        clear();
        this.f19204a.m16120b();
        this.f19210g = null;
    }

    public void removeView(View view) {
        this.f19205b.remove(view);
        m16101a(view);
        this.f19204a.m16115a(view);
    }

    /* JADX INFO: renamed from: a */
    private void m16101a(View view) {
        this.f19206c.remove(view);
    }

    /* JADX INFO: renamed from: b */
    public void m16105b() {
        if (this.f19207d.hasMessages(0)) {
            return;
        }
        this.f19207d.postDelayed(this.f19208e, 100L);
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public C5360b.e m16104a() {
        return this.f19210g;
    }

    public BDImpressionTracker(Context context, int i) {
        this(new WeakHashMap(), new WeakHashMap(), new C5360b.c(), new C5360b(context, i), new Handler(Looper.getMainLooper()));
    }

    public BDImpressionTracker(Map<View, BDImpressionInterface> map, Map<View, C5359a<BDImpressionInterface>> map2, C5360b.c cVar, C5360b c5360b, Handler handler) {
        this.f19205b = map;
        this.f19206c = map2;
        this.f19209f = cVar;
        this.f19204a = c5360b;
        C5357a c5357a = new C5357a();
        this.f19210g = c5357a;
        c5360b.m16119a(c5357a);
        this.f19207d = handler;
        this.f19208e = new RunnableC5358b();
    }
}
