package com.octopus.p1218ad.internal.p1259b;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.kuaishou.weapon.p887p0.C12995g;
import com.octopus.p1218ad.internal.p1260c.AbstractC17236d;
import com.octopus.p1218ad.internal.p1260c.C17237e;
import com.octopus.p1218ad.internal.p1260c.EnumC17241i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.octopus.ad.internal.b.g */
/* JADX INFO: compiled from: SharedNetworkManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17231g {

    /* JADX INFO: renamed from: a */
    private static C17231g f63643a;

    /* JADX INFO: renamed from: b */
    private ArrayList<a> f63644b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    private Timer f63645c;

    /* JADX INFO: renamed from: d */
    private boolean f63646d;

    /* JADX INFO: renamed from: a */
    public static C17231g m75031a(Context context) {
        if (f63643a == null) {
            f63643a = new C17231g(context);
        }
        return f63643a;
    }

    private C17231g(Context context) {
        if (context != null) {
            this.f63646d = context.getPackageManager().checkPermission(C12995g.f54641b, context.getPackageName()) == 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m75037b(Context context) {
        if (!this.f63646d) {
            return true;
        }
        if (context == null) {
            return false;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m75036a(String str, Context context) {
        this.f63644b.add(new a(str));
        m75035c(context);
    }

    /* JADX INFO: renamed from: c */
    private void m75035c(Context context) {
        if (this.f63645c == null) {
            final WeakReference weakReference = new WeakReference(context);
            Timer timer = new Timer();
            this.f63645c = timer;
            timer.scheduleAtFixedRate(new TimerTask() { // from class: com.octopus.ad.internal.b.g.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    Context context2 = (Context) weakReference.get();
                    if (context2 != null) {
                        while (!C17231g.this.f63644b.isEmpty() && C17231g.this.m75037b(context2)) {
                            boolean z = false;
                            final a aVar = (a) C17231g.this.f63644b.remove(0);
                            if (aVar.f63652b < 3) {
                                new AbstractC17236d(z) { // from class: com.octopus.ad.internal.b.g.1.1
                                    @Override // com.octopus.p1218ad.internal.p1260c.AbstractC17236d
                                    /* JADX INFO: renamed from: a */
                                    public void mo75039a(C17237e c17237e) {
                                        if (c17237e == null || (!c17237e.m75085a() && c17237e.m75087c() == EnumC17241i.CONNECTION_FAILURE)) {
                                            aVar.f63652b++;
                                            C17231g.this.f63644b.add(aVar);
                                        }
                                    }

                                    @Override // com.octopus.p1218ad.internal.p1260c.AbstractC17236d
                                    /* JADX INFO: renamed from: a */
                                    public String mo75038a() {
                                        return aVar.f63651a;
                                    }
                                }.m75079b();
                            }
                        }
                        if (C17231g.this.f63644b.isEmpty()) {
                            C17231g.this.m75033a();
                            return;
                        }
                        return;
                    }
                    C17231g.this.m75033a();
                }
            }, 10000L, 10000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m75033a() {
        Timer timer = this.f63645c;
        if (timer != null) {
            timer.cancel();
            this.f63645c = null;
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.b.g$a */
    /* JADX INFO: compiled from: SharedNetworkManager.java */
    public class a {

        /* JADX INFO: renamed from: a */
        String f63651a;

        /* JADX INFO: renamed from: b */
        int f63652b = 0;

        public a(String str) {
            this.f63651a = str;
        }
    }
}
