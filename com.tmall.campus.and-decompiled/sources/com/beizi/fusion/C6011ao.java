package com.beizi.fusion;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.kuaishou.weapon.p887p0.C12995g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.beizi.fusion.ao */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6011ao {

    /* JADX INFO: renamed from: d */
    private static C6011ao f22801d;

    /* JADX INFO: renamed from: a */
    private ArrayList f22802a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private Timer f22803b;

    /* JADX INFO: renamed from: c */
    private boolean f22804c;

    /* JADX INFO: renamed from: com.beizi.fusion.ao$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a extends TimerTask {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ WeakReference f22805a;

        /* JADX INFO: renamed from: com.beizi.fusion.ao$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class AsyncTaskC25921a extends AbstractAsyncTaskC6755x8 {

            /* JADX INFO: renamed from: d */
            final /* synthetic */ b f22807d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AsyncTaskC25921a(boolean z, boolean z2, b bVar) {
                super(z, z2);
                this.f22807d = bVar;
            }

            @Override // com.beizi.fusion.AbstractAsyncTaskC6755x8
            /* JADX INFO: renamed from: a */
            public String mo19566a() {
                return this.f22807d.f22809a;
            }

            @Override // android.os.AsyncTask
            public void onPostExecute(C6783y8 c6783y8) {
                if (c6783y8 == null || (!c6783y8.m26138d() && c6783y8.m26135b() == EnumC6332k9.CONNECTION_FAILURE)) {
                    this.f22807d.f22810b++;
                    C6011ao.this.f22802a.add(this.f22807d);
                }
            }
        }

        public a(WeakReference weakReference) {
            this.f22805a = weakReference;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Context context = (Context) this.f22805a.get();
            if (context == null) {
                C6011ao.this.m19561a();
                return;
            }
            while (!C6011ao.this.f22802a.isEmpty() && C6011ao.this.m19565b(context)) {
                b bVar = (b) C6011ao.this.f22802a.remove(0);
                if (bVar.f22810b < 3) {
                    new AsyncTaskC25921a(false, true, bVar).execute(new Void[0]);
                }
            }
            if (C6011ao.this.f22802a.isEmpty()) {
                C6011ao.this.m19561a();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ao$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b {

        /* JADX INFO: renamed from: a */
        String f22809a;

        /* JADX INFO: renamed from: b */
        int f22810b = 0;

        public b(String str) {
            this.f22809a = str;
        }
    }

    private C6011ao(Context context) {
        if (context != null) {
            this.f22804c = context.getPackageManager().checkPermission(C12995g.f54641b, context.getPackageName()) == 0;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m19563c(Context context) {
        if (this.f22803b == null) {
            WeakReference weakReference = new WeakReference(context);
            Timer timer = new Timer();
            this.f22803b = timer;
            timer.scheduleAtFixedRate(new a(weakReference), 10000L, 10000L);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C6011ao m19559a(Context context) {
        if (f22801d == null) {
            f22801d = new C6011ao(context);
        }
        return f22801d;
    }

    /* JADX INFO: renamed from: b */
    public boolean m19565b(Context context) {
        try {
            if (!this.f22804c) {
                return true;
            }
            if (context != null) {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
                NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
                if (activeNetworkInfo != null) {
                    if (activeNetworkInfo.isConnected()) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m19564a(String str, Context context) {
        this.f22802a.add(new b(str));
        m19563c(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19561a() {
        Timer timer = this.f22803b;
        if (timer != null) {
            timer.cancel();
            this.f22803b = null;
        }
    }
}
