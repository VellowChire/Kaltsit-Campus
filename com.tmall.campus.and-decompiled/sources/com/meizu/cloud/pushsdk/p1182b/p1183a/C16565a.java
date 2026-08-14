package com.meizu.cloud.pushsdk.p1182b.p1183a;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.core.app.NotificationCompat;
import com.meizu.cloud.pushinternal.DebugLogger;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16565a {

    /* JADX INFO: renamed from: a */
    public AlarmManager f61529a;

    /* JADX INFO: renamed from: b */
    public Context f61530b;

    /* JADX INFO: renamed from: c */
    public Runnable f61531c;

    /* JADX INFO: renamed from: d */
    public long f61532d;

    /* JADX INFO: renamed from: e */
    public int f61533e;

    /* JADX INFO: renamed from: f */
    public a f61534f;

    /* JADX INFO: renamed from: g */
    public PendingIntent f61535g;

    /* JADX INFO: renamed from: h */
    public String f61536h;

    /* JADX INFO: renamed from: i */
    public boolean f61537i;

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.a.a$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !intent.getAction().equals("alarm.util")) {
                return;
            }
            DebugLogger.m72307i("AlarmUtils", "on receive delayed task, keyword: " + C16565a.this.f61536h);
            C16565a.this.f61537i = true;
            C16565a.this.m72390c();
            C16565a.this.f61531c.run();
        }
    }

    public C16565a(Context context, Runnable runnable, long j) {
        this(context, runnable, j, true);
    }

    public C16565a(Context context, Runnable runnable, long j, boolean z) {
        Context applicationContext = context.getApplicationContext();
        this.f61530b = applicationContext;
        this.f61531c = runnable;
        this.f61532d = j;
        this.f61533e = !z ? 1 : 0;
        this.f61529a = (AlarmManager) applicationContext.getSystemService(NotificationCompat.CATEGORY_ALARM);
        this.f61537i = true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m72388a() {
        if (!this.f61537i) {
            DebugLogger.m72305e("AlarmUtils", "last task not completed");
            return false;
        }
        this.f61537i = false;
        a aVar = new a();
        this.f61534f = aVar;
        this.f61530b.registerReceiver(aVar, new IntentFilter("alarm.util"));
        this.f61536h = String.valueOf(System.currentTimeMillis());
        this.f61535g = PendingIntent.getBroadcast(this.f61530b, 0, new Intent("alarm.util"), 1073741824);
        this.f61529a.setExactAndAllowWhileIdle(this.f61533e, System.currentTimeMillis() + this.f61532d, this.f61535g);
        DebugLogger.m72307i("AlarmUtils", "start delayed task, keyword: " + this.f61536h);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m72389b() {
        if (this.f61529a != null && this.f61535g != null && !this.f61537i) {
            DebugLogger.m72307i("AlarmUtils", "cancel  delayed task, keyword: " + this.f61536h);
            this.f61529a.cancel(this.f61535g);
        }
        m72390c();
    }

    /* JADX INFO: renamed from: c */
    public final void m72390c() {
        try {
            a aVar = this.f61534f;
            if (aVar != null) {
                this.f61530b.unregisterReceiver(aVar);
                this.f61534f = null;
            }
        } catch (Exception e) {
            DebugLogger.m72305e("AlarmUtils", "clean error, " + e.getMessage());
        }
    }
}
