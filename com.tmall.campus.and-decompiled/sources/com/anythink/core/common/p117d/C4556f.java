package com.anythink.core.common.p117d;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.d.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4556f implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public static final String f11233a = "start_time";

    /* JADX INFO: renamed from: b */
    public static final String f11234b = "end_time";

    /* JADX INFO: renamed from: c */
    public static final String f11235c = "psid";

    /* JADX INFO: renamed from: d */
    public static final String f11236d = "launch_mode";

    /* JADX INFO: renamed from: e */
    public static final int f11237e = 0;

    /* JADX INFO: renamed from: f */
    public static final int f11238f = 1;

    /* JADX INFO: renamed from: g */
    long f11239g;

    /* JADX INFO: renamed from: i */
    JSONObject f11241i;

    /* JADX INFO: renamed from: k */
    private final String f11243k = C4556f.class.getSimpleName();

    /* JADX INFO: renamed from: j */
    Runnable f11242j = new Runnable() { // from class: com.anythink.core.common.d.f.1
        @Override // java.lang.Runnable
        public final void run() {
            C4556f.m8113a(C4556f.this);
        }
    };

    /* JADX INFO: renamed from: h */
    int f11240h = 0;

    /* JADX INFO: renamed from: l */
    private final Handler f11244l = C5185d.m14395a().m14402a(14);

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    /* JADX INFO: renamed from: a */
    private void m8112a() {
        if (this.f11241i != null) {
            C5173ad.m14315b(C4569s.m8182b().m8317g(), C4570t.b.f11855a, C4569s.m8182b().m8334p() + "playRecord", "");
            this.f11239g = 0L;
            JSONObject jSONObject = this.f11241i;
            long jOptLong = jSONObject.optLong(f11233a);
            long jOptLong2 = jSONObject.optLong(f11234b);
            String strOptString = jSONObject.optString(f11235c);
            int iOptInt = jSONObject.optInt(f11236d);
            this.f11241i = null;
            C5160f.m14064a(iOptInt == 1 ? 3 : 1, jOptLong, jOptLong2, strOptString);
        }
    }

    public C4556f(long j) {
        this.f11239g = j;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Handler handler = this.f11244l;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.anythink.core.common.d.f.2
                @Override // java.lang.Runnable
                public final void run() {
                    C4556f.m8115b(C4556f.this);
                }
            });
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Handler handler = this.f11244l;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.anythink.core.common.d.f.3
                @Override // java.lang.Runnable
                public final void run() {
                    C4556f.m8117c(C4556f.this);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0084  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m8114b() {
        long j;
        Handler handler = this.f11244l;
        if (handler != null) {
            handler.removeCallbacks(this.f11242j);
        }
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        JSONObject jSONObject = this.f11241i;
        if (jSONObject != null) {
            long jOptLong = jSONObject.optLong(f11233a);
            long jOptLong2 = jSONObject.optLong(f11234b);
            String strOptString = jSONObject.optString(f11235c);
            int iOptInt = jSONObject.optInt(f11236d);
            if (System.currentTimeMillis() - jOptLong2 > c5263bM15374b.m15178E()) {
                C5173ad.m14315b(C4569s.m8182b().m8317g(), C4570t.b.f11855a, C4569s.m8182b().m8334p() + "playRecord", "");
                C5160f.m14064a(iOptInt == 1 ? 3 : 1, jOptLong, jOptLong2, strOptString);
                j = 0;
                this.f11239g = 0L;
            } else {
                j = 0;
            }
        }
        this.f11241i = null;
        if (this.f11239g == j) {
            this.f11240h = 1;
            try {
                this.f11239g = C4569s.m8182b().m8249a(C4569s.m8182b().m8317g(), C4569s.m8182b().m8334p(), 1);
            } catch (Exception unused) {
            }
        } else {
            String strM8334p = C4569s.m8182b().m8334p();
            C5173ad.m14315b(C4569s.m8182b().m8317g(), C4570t.b.f11855a, strM8334p + "playRecord", "");
        }
        if (this.f11239g == 0) {
            this.f11239g = System.currentTimeMillis();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m8116c() {
        String strM8334p = C4569s.m8182b().m8334p();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(f11235c, C4569s.m8182b().m8338r());
            jSONObject.put(f11233a, this.f11239g);
            jSONObject.put(f11234b, System.currentTimeMillis());
            jSONObject.put(f11236d, this.f11240h);
            this.f11241i = jSONObject;
            C5173ad.m14315b(C4569s.m8182b().m8317g(), C4570t.b.f11855a, strM8334p + "playRecord", jSONObject.toString());
        } catch (Exception unused) {
        }
        if (C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(strM8334p).m15180G() == 1) {
            this.f11244l.postDelayed(this.f11242j, r0.m15178E());
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8113a(C4556f c4556f) {
        if (c4556f.f11241i != null) {
            C5173ad.m14315b(C4569s.m8182b().m8317g(), C4570t.b.f11855a, C4569s.m8182b().m8334p() + "playRecord", "");
            c4556f.f11239g = 0L;
            JSONObject jSONObject = c4556f.f11241i;
            long jOptLong = jSONObject.optLong(f11233a);
            long jOptLong2 = jSONObject.optLong(f11234b);
            String strOptString = jSONObject.optString(f11235c);
            int iOptInt = jSONObject.optInt(f11236d);
            c4556f.f11241i = null;
            C5160f.m14064a(iOptInt == 1 ? 3 : 1, jOptLong, jOptLong2, strOptString);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0084  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m8115b(C4556f c4556f) {
        long j;
        Handler handler = c4556f.f11244l;
        if (handler != null) {
            handler.removeCallbacks(c4556f.f11242j);
        }
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        JSONObject jSONObject = c4556f.f11241i;
        if (jSONObject != null) {
            long jOptLong = jSONObject.optLong(f11233a);
            long jOptLong2 = jSONObject.optLong(f11234b);
            String strOptString = jSONObject.optString(f11235c);
            int iOptInt = jSONObject.optInt(f11236d);
            if (System.currentTimeMillis() - jOptLong2 > c5263bM15374b.m15178E()) {
                C5173ad.m14315b(C4569s.m8182b().m8317g(), C4570t.b.f11855a, C4569s.m8182b().m8334p() + "playRecord", "");
                C5160f.m14064a(iOptInt == 1 ? 3 : 1, jOptLong, jOptLong2, strOptString);
                j = 0;
                c4556f.f11239g = 0L;
            } else {
                j = 0;
            }
        }
        c4556f.f11241i = null;
        if (c4556f.f11239g == j) {
            c4556f.f11240h = 1;
            try {
                c4556f.f11239g = C4569s.m8182b().m8249a(C4569s.m8182b().m8317g(), C4569s.m8182b().m8334p(), 1);
            } catch (Exception unused) {
            }
        } else {
            String strM8334p = C4569s.m8182b().m8334p();
            C5173ad.m14315b(C4569s.m8182b().m8317g(), C4570t.b.f11855a, strM8334p + "playRecord", "");
        }
        if (c4556f.f11239g == 0) {
            c4556f.f11239g = System.currentTimeMillis();
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m8117c(C4556f c4556f) {
        String strM8334p = C4569s.m8182b().m8334p();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(f11235c, C4569s.m8182b().m8338r());
            jSONObject.put(f11233a, c4556f.f11239g);
            jSONObject.put(f11234b, System.currentTimeMillis());
            jSONObject.put(f11236d, c4556f.f11240h);
            c4556f.f11241i = jSONObject;
            C5173ad.m14315b(C4569s.m8182b().m8317g(), C4570t.b.f11855a, strM8334p + "playRecord", jSONObject.toString());
        } catch (Exception unused) {
        }
        if (C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(strM8334p).m15180G() == 1) {
            c4556f.f11244l.postDelayed(c4556f.f11242j, r0.m15178E());
        }
    }
}
