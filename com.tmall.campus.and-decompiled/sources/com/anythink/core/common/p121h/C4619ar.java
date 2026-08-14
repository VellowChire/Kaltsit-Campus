package com.anythink.core.common.p121h;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.anythink.core.api.ATAdMultipleLoadedListener;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.basead.adx.api.ATAdxBidFloorInfo;
import com.anythink.core.common.C4922n;
import com.anythink.core.common.p117d.C4553c;
import com.anythink.core.common.p117d.C4569s;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.h.ar */
/* JADX INFO: loaded from: classes2.dex */
public final class C4619ar {

    /* JADX INFO: renamed from: a */
    public String f12582a;

    /* JADX INFO: renamed from: c */
    public int f12584c;

    /* JADX INFO: renamed from: d */
    public C4553c f12585d;

    /* JADX INFO: renamed from: e */
    public C4922n f12586e;

    /* JADX INFO: renamed from: f */
    public ATAdMultipleLoadedListener f12587f;

    /* JADX INFO: renamed from: g */
    public Map<String, Object> f12588g;

    /* JADX INFO: renamed from: h */
    public int f12589h;

    /* JADX INFO: renamed from: i */
    public C4662d f12590i;

    /* JADX INFO: renamed from: l */
    public ATAdxBidFloorInfo f12593l;

    /* JADX INFO: renamed from: m */
    public final C4666h f12594m;

    /* JADX INFO: renamed from: p */
    private Context f12597p;

    /* JADX INFO: renamed from: q */
    private WeakReference<Activity> f12598q;

    /* JADX INFO: renamed from: r */
    private ATAdRequest f12599r;

    /* JADX INFO: renamed from: b */
    public int f12583b = -1;

    /* JADX INFO: renamed from: n */
    public long f12595n = 0;

    /* JADX INFO: renamed from: o */
    public long f12596o = 0;

    /* JADX INFO: renamed from: j */
    public boolean f12591j = false;

    /* JADX INFO: renamed from: k */
    public long f12592k = SystemClock.elapsedRealtime();

    public C4619ar() {
        C4666h c4666h = new C4666h();
        this.f12594m = c4666h;
        c4666h.m10017a(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: a */
    public final void m9076a(Context context) {
        this.f12597p = C4569s.m8182b().m8317g();
        if (context == null || !(context instanceof Activity)) {
            return;
        }
        Activity activity = (Activity) context;
        this.f12598q = new WeakReference<>(activity);
        C4569s.m8182b().m8253a(activity);
    }

    /* JADX INFO: renamed from: a */
    public final Context m9075a() {
        Activity activity;
        WeakReference<Activity> weakReference = this.f12598q;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            return activity;
        }
        Activity activityM8238P = C4569s.m8182b().m8238P();
        return activityM8238P != null ? activityM8238P : this.f12597p;
    }

    /* JADX INFO: renamed from: b */
    public final ATAdRequest m9078b() {
        return this.f12599r;
    }

    /* JADX INFO: renamed from: a */
    public final void m9077a(ATAdRequest aTAdRequest) {
        this.f12599r = aTAdRequest;
    }

    /* JADX INFO: renamed from: f */
    private int m9072f() {
        return this.f12584c;
    }

    /* JADX INFO: renamed from: c */
    public final C4619ar m9079c() {
        C4619ar c4619ar = new C4619ar();
        c4619ar.f12597p = this.f12597p;
        c4619ar.f12598q = this.f12598q;
        c4619ar.f12584c = this.f12584c;
        c4619ar.f12585d = this.f12585d;
        c4619ar.f12586e = this.f12586e;
        c4619ar.f12588g = this.f12588g;
        c4619ar.f12589h = this.f12589h;
        c4619ar.f12599r = this.f12599r;
        return c4619ar;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m9080d() {
        int i = this.f12584c;
        return i == 13 || i == 14;
    }

    /* JADX INFO: renamed from: g */
    private long m9073g() {
        return this.f12595n;
    }

    /* JADX INFO: renamed from: a */
    private void m9070a(long j) {
        this.f12595n = j;
    }

    /* JADX INFO: renamed from: h */
    private long m9074h() {
        return this.f12596o;
    }

    /* JADX INFO: renamed from: b */
    private void m9071b(long j) {
        this.f12596o = j;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m9081e() {
        int i = this.f12584c;
        return (i == 9 || i == 13 || i == 14) ? false : true;
    }
}
