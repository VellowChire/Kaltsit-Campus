package com.ubix.ssp.p1504ad.p1509e.p1531v;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.p1550c.C23339e;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.d */
/* JADX INFO: loaded from: classes7.dex */
public class C23313d {

    /* JADX INFO: renamed from: b */
    private int f72792b;

    /* JADX INFO: renamed from: d */
    private f f72794d;

    /* JADX INFO: renamed from: e */
    private e f72795e;

    /* JADX INFO: renamed from: f */
    private d f72796f;

    /* JADX INFO: renamed from: g */
    private c f72797g;

    /* JADX INFO: renamed from: h */
    private Application f72798h;

    /* JADX INFO: renamed from: i */
    private Application.ActivityLifecycleCallbacks f72799i;

    /* JADX INFO: renamed from: a */
    private int f72791a = 0;

    /* JADX INFO: renamed from: c */
    private boolean f72793c = true;

    /* JADX INFO: renamed from: j */
    private ArrayList<b> f72800j = new ArrayList<>();

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.d$a */
    public class a implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.d$a$a, reason: collision with other inner class name */
        public class C26316a extends TimerTask {
            public C26316a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (C23313d.this.f72800j.size() == 1 && ((b) C23313d.this.f72800j.get(C23313d.this.f72800j.size() - 1)).m80060a().equals("onPaused") && C23313d.this.f72795e != null) {
                    C23313d.this.f72795e.mo78763b(1000L, false);
                }
            }
        }

        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            C23329t.m80222e("onActivityPaused " + activity);
            C23313d.this.f72800j.add(new b("onPaused", SystemClock.elapsedRealtime()));
            if (C23313d.this.f72795e != null) {
                new Timer().schedule(new C26316a(), 1000L);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            b bVar;
            d dVar;
            int i;
            C23329t.m80222e("onActivityResumed " + activity);
            if (C23313d.this.f72800j.size() <= 0 || (bVar = (b) C23313d.this.f72800j.get(C23313d.this.f72800j.size() - 1)) == null) {
                return;
            }
            if (bVar.m80060a().equals("onPaused")) {
                if (C23313d.this.f72795e != null) {
                    C23313d.this.f72795e.mo78763b(SystemClock.elapsedRealtime() - bVar.m80061b(), true);
                }
                if (C23313d.this.f72796f == null) {
                    return;
                }
                dVar = C23313d.this.f72796f;
                i = 100;
            } else {
                C23313d.this.f72800j.add(new b("onResumed", SystemClock.elapsedRealtime()));
                if (C23313d.this.f72797g != null) {
                    C23313d.this.f72797g.mo78761b(SystemClock.elapsedRealtime() - C23313d.this.m80042a());
                }
                if (C23313d.this.f72796f == null) {
                    return;
                }
                int iM80044b = C23313d.this.m80044b();
                if (iM80044b != -1) {
                    if (iM80044b == 0) {
                        C23313d.this.f72796f.mo78759b(99);
                        return;
                    } else {
                        C23313d.this.f72796f.mo78759b(99 - (iM80044b * 10));
                        return;
                    }
                }
                dVar = C23313d.this.f72796f;
                i = 98;
            }
            dVar.mo78758a(i);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            C23313d.m80045b(C23313d.this);
            C23329t.m80222e("onActivityStarted " + activity + ";" + C23313d.this.f72791a + ";" + activity.hashCode() + ";" + activity.getWindow().isActive());
            if (C23313d.this.f72791a != 1 || C23313d.this.f72794d == null) {
                C23313d.this.f72800j.add(new b("onStarted", SystemClock.elapsedRealtime()));
            } else {
                C23313d.this.f72794d.mo78765b();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x00d3  */
        @Override // android.app.Application.ActivityLifecycleCallbacks
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onActivityStopped(Activity activity) {
            b bVar;
            C23313d.m80046c(C23313d.this);
            C23329t.m80222e("onActivityStopped " + activity + ";" + C23313d.this.f72791a);
            if (C23313d.this.f72791a == 0 && C23313d.this.f72794d != null) {
                C23313d.this.f72794d.mo78764a();
                return;
            }
            boolean zM80280b = C23339e.m80280b(activity);
            if (C23313d.this.f72800j.size() > 0 && (bVar = (b) C23313d.this.f72800j.get(C23313d.this.f72800j.size() - 1)) != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - bVar.m80061b();
                if (bVar.m80060a().equals("onPaused")) {
                    if (jElapsedRealtime < 1000) {
                        if (C23313d.this.f72795e != null) {
                            C23313d.this.f72795e.mo78762a(jElapsedRealtime, false);
                        }
                        if (C23313d.this.f72797g != null) {
                            C23313d.this.f72797g.mo78760a(jElapsedRealtime);
                        }
                    } else {
                        if (C23313d.this.f72795e != null) {
                            C23313d.this.f72795e.mo78763b(jElapsedRealtime, false);
                        }
                        if (zM80280b && C23313d.this.f72797g != null) {
                        }
                    }
                } else if (bVar.m80060a().equals("onStarted") && C23313d.this.f72797g != null && zM80280b) {
                }
            }
            C23313d.this.f72800j.add(new b("onStopped", SystemClock.elapsedRealtime(), C23339e.m80280b(activity)));
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.d$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private String f72803a;

        /* JADX INFO: renamed from: b */
        private long f72804b;

        /* JADX INFO: renamed from: c */
        private boolean f72805c;

        public b(String str, long j) {
            this.f72805c = true;
            this.f72803a = str;
            this.f72804b = j;
        }

        public b(String str, long j, boolean z) {
            this.f72803a = str;
            this.f72804b = j;
            this.f72805c = z;
        }

        /* JADX INFO: renamed from: a */
        public String m80060a() {
            return this.f72803a;
        }

        /* JADX INFO: renamed from: b */
        public long m80061b() {
            return this.f72804b;
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.d$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo78760a(long j);

        /* JADX INFO: renamed from: b */
        void mo78761b(long j);
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.d$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo78758a(int i);

        /* JADX INFO: renamed from: b */
        void mo78759b(int i);
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.d$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo78762a(long j, boolean z);

        /* JADX INFO: renamed from: b */
        void mo78763b(long j, boolean z);
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.d$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo78764a();

        /* JADX INFO: renamed from: b */
        void mo78765b();
    }

    public C23313d(Context context) {
        Activity activityM79971a = C23312c.m79971a();
        if (activityM79971a != null) {
            this.f72792b = activityM79971a.hashCode();
            if (C23312c.m79986a(activityM79971a)) {
                this.f72791a++;
            }
        } else {
            this.f72792b = -1;
        }
        m80043a((Application) context.getApplicationContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public long m80042a() {
        if (this.f72800j.size() > 0) {
            for (int size = this.f72800j.size() - 1; size >= 0; size--) {
                b bVar = this.f72800j.get(size);
                if (bVar != null && bVar.m80060a().equals("onStopped")) {
                    return bVar.m80061b();
                }
            }
        }
        return SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: a */
    private void m80043a(Application application) {
        this.f72798h = application;
        a aVar = new a();
        this.f72799i = aVar;
        application.registerActivityLifecycleCallbacks(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public int m80044b() {
        if (this.f72800j.size() < 4) {
            return -1;
        }
        String str = "";
        boolean z = true;
        for (b bVar : this.f72800j) {
            str = str + bVar.m80060a();
            if (!bVar.f72805c) {
                z = false;
            }
        }
        C23329t.m80222e("blockPredict-" + str);
        if (str.equals("onPausedonStoppedonStartedonResumed")) {
            return z ? 0 : -1;
        }
        String[] strArrSplit = str.split("onStoppedonStarted");
        if (strArrSplit.length <= 0) {
            return -1;
        }
        return strArrSplit.length - 1;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m80045b(C23313d c23313d) {
        int i = c23313d.f72791a;
        c23313d.f72791a = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m80046c(C23313d c23313d) {
        int i = c23313d.f72791a;
        c23313d.f72791a = i - 1;
        return i;
    }

    /* JADX INFO: renamed from: a */
    public void m80054a(c cVar) {
        this.f72797g = cVar;
    }

    /* JADX INFO: renamed from: a */
    public void m80055a(d dVar) {
        this.f72796f = dVar;
    }

    /* JADX INFO: renamed from: a */
    public void m80056a(e eVar) {
        this.f72795e = eVar;
    }

    /* JADX INFO: renamed from: a */
    public void m80057a(f fVar) {
        this.f72794d = fVar;
    }

    /* JADX INFO: renamed from: c */
    public void m80058c() {
        this.f72798h.unregisterActivityLifecycleCallbacks(this.f72799i);
    }
}
