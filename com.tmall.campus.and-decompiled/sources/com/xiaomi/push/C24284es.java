package com.xiaomi.push;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24283er;
import com.xiaomi.push.service.AbstractC24467ba;

/* JADX INFO: renamed from: com.xiaomi.push.es */
/* JADX INFO: loaded from: classes8.dex */
public class C24284es implements C24283er.a {

    /* JADX INFO: renamed from: a */
    public Context f76515a;

    /* JADX INFO: renamed from: a */
    public PendingIntent f76514a = null;

    /* JADX INFO: renamed from: a */
    public volatile long f76513a = 0;

    public C24284es(Context context) {
        this.f76515a = null;
        this.f76515a = context;
    }

    /* JADX INFO: renamed from: a */
    public long mo84770a() {
        return C24309fr.m84933b();
    }

    @Override // com.xiaomi.push.C24283er.a
    /* JADX INFO: renamed from: a */
    public void mo84767a() {
        if (this.f76514a != null) {
            try {
                ((AlarmManager) this.f76515a.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(this.f76514a);
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.f76514a = null;
                AbstractC24090b.m83717c("unregister timer");
                this.f76513a = 0L;
                throw th;
            }
            this.f76514a = null;
            AbstractC24090b.m83717c("unregister timer");
            this.f76513a = 0L;
        }
        this.f76513a = 0L;
    }

    /* JADX INFO: renamed from: a */
    public void m84771a(Intent intent, long j) {
        AlarmManager alarmManager = (AlarmManager) this.f76515a.getSystemService(NotificationCompat.CATEGORY_ALARM);
        this.f76514a = PendingIntent.getBroadcast(this.f76515a, 0, intent, 0);
        C24199bi.m84165a((Object) alarmManager, "setExactAndAllowWhileIdle", 0, Long.valueOf(j), this.f76514a);
        AbstractC24090b.m83717c("register timer " + j);
    }

    @Override // com.xiaomi.push.C24283er.a
    /* JADX INFO: renamed from: a */
    public void mo84768a(boolean z) {
        long jMo84770a = mo84770a();
        if (z || this.f76513a != 0) {
            if (z) {
                mo84767a();
            }
            if (!z && this.f76513a != 0) {
                this.f76513a += jMo84770a;
                if (this.f76513a < System.currentTimeMillis()) {
                }
                Intent intent = new Intent(AbstractC24467ba.f78008o);
                intent.setPackage(this.f76515a.getPackageName());
                m84771a(intent, this.f76513a);
            }
            jMo84770a -= SystemClock.elapsedRealtime() % jMo84770a;
            this.f76513a = System.currentTimeMillis() + jMo84770a;
            Intent intent2 = new Intent(AbstractC24467ba.f78008o);
            intent2.setPackage(this.f76515a.getPackageName());
            m84771a(intent2, this.f76513a);
        }
    }

    @Override // com.xiaomi.push.C24283er.a
    /* JADX INFO: renamed from: a */
    public boolean mo84769a() {
        return this.f76513a != 0;
    }
}
