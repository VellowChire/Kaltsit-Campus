package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.xiaomi.push.aj */
/* JADX INFO: loaded from: classes8.dex */
public class C24173aj {

    /* JADX INFO: renamed from: a */
    public static volatile C24173aj f76052a;

    /* JADX INFO: renamed from: a */
    public SharedPreferences f76053a;

    /* JADX INFO: renamed from: a */
    public ScheduledThreadPoolExecutor f76056a = new ScheduledThreadPoolExecutor(1);

    /* JADX INFO: renamed from: a */
    public Map<String, ScheduledFuture> f76055a = new HashMap();

    /* JADX INFO: renamed from: a */
    public Object f76054a = new Object();

    /* JADX INFO: renamed from: com.xiaomi.push.aj$a */
    public static abstract class a implements Runnable {
        /* JADX INFO: renamed from: a */
        public abstract String mo83747a();
    }

    /* JADX INFO: renamed from: com.xiaomi.push.aj$b */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public a f76057a;

        public b(a aVar) {
            this.f76057a = aVar;
        }

        /* JADX INFO: renamed from: a */
        public void mo84042a() {
        }

        /* JADX INFO: renamed from: b */
        public void mo84043b() {
            throw null;
        }

        @Override // java.lang.Runnable
        public void run() {
            mo84042a();
            this.f76057a.run();
            mo84043b();
        }
    }

    public C24173aj(Context context) {
        this.f76053a = context.getSharedPreferences("mipush_extra", 0);
    }

    /* JADX INFO: renamed from: a */
    public static C24173aj m84029a(Context context) {
        if (f76052a == null) {
            synchronized (C24173aj.class) {
                try {
                    if (f76052a == null) {
                        f76052a = new C24173aj(context);
                    }
                } finally {
                }
            }
        }
        return f76052a;
    }

    /* JADX INFO: renamed from: a */
    public static String m84031a(String str) {
        return "last_job_time" + str;
    }

    /* JADX INFO: renamed from: a */
    public final ScheduledFuture m84033a(a aVar) {
        ScheduledFuture scheduledFuture;
        synchronized (this.f76054a) {
            scheduledFuture = this.f76055a.get(aVar.mo83747a());
        }
        return scheduledFuture;
    }

    /* JADX INFO: renamed from: a */
    public void m84034a(Runnable runnable) {
        m84035a(runnable, 0);
    }

    /* JADX INFO: renamed from: a */
    public void m84035a(Runnable runnable, int i) {
        this.f76056a.schedule(runnable, i, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: a */
    public boolean m84036a(a aVar) {
        return m84041b(aVar, 0);
    }

    /* JADX INFO: renamed from: a */
    public boolean m84037a(a aVar, int i) {
        return m84038a(aVar, i, 0);
    }

    /* JADX INFO: renamed from: a */
    public boolean m84038a(a aVar, int i, int i2) {
        return m84039a(aVar, i, i2, false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m84039a(a aVar, int i, int i2, boolean z) {
        if (aVar == null || m84033a(aVar) != null) {
            return false;
        }
        String strM84031a = m84031a(aVar.mo83747a());
        C24174ak c24174ak = new C24174ak(this, aVar, z, strM84031a);
        if (!z) {
            long jAbs = Math.abs(System.currentTimeMillis() - this.f76053a.getLong(strM84031a, 0L)) / 1000;
            if (jAbs < i - i2) {
                i2 = (int) (((long) i) - jAbs);
            }
        }
        try {
            ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = this.f76056a.scheduleAtFixedRate(c24174ak, i2, i, TimeUnit.SECONDS);
            synchronized (this.f76054a) {
                this.f76055a.put(aVar.mo83747a(), scheduledFutureScheduleAtFixedRate);
            }
            return true;
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m84040a(String str) {
        synchronized (this.f76054a) {
            try {
                ScheduledFuture scheduledFuture = this.f76055a.get(str);
                if (scheduledFuture == null) {
                    return false;
                }
                this.f76055a.remove(str);
                return scheduledFuture.cancel(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m84041b(a aVar, int i) {
        if (aVar == null || m84033a(aVar) != null) {
            return false;
        }
        ScheduledFuture<?> scheduledFutureSchedule = this.f76056a.schedule(new C24175al(this, aVar), i, TimeUnit.SECONDS);
        synchronized (this.f76054a) {
            this.f76055a.put(aVar.mo83747a(), scheduledFutureSchedule);
        }
        return true;
    }
}
