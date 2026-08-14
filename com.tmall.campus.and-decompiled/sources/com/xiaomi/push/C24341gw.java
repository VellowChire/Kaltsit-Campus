package com.xiaomi.push;

import android.content.Context;
import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: renamed from: com.xiaomi.push.gw */
/* JADX INFO: loaded from: classes8.dex */
public class C24341gw implements InterfaceC24306fo {

    /* JADX INFO: renamed from: a */
    public int f76856a;

    /* JADX INFO: renamed from: a */
    public AbstractC24303fl f76858a;

    /* JADX INFO: renamed from: a */
    public XMPushService f76859a;

    /* JADX INFO: renamed from: a */
    public Exception f76860a;

    /* JADX INFO: renamed from: e */
    public long f76865e;

    /* JADX INFO: renamed from: f */
    public long f76866f;

    /* JADX INFO: renamed from: a */
    public long f76857a = 0;

    /* JADX INFO: renamed from: b */
    public long f76862b = 0;

    /* JADX INFO: renamed from: c */
    public long f76863c = 0;

    /* JADX INFO: renamed from: d */
    public long f76864d = 0;

    /* JADX INFO: renamed from: a */
    public String f76861a = "";

    public C24341gw(XMPushService xMPushService) {
        this.f76865e = 0L;
        this.f76866f = 0L;
        this.f76859a = xMPushService;
        m85083b();
        int iMyUid = Process.myUid();
        try {
            this.f76866f = TrafficStats.getUidRxBytes(iMyUid);
            this.f76865e = TrafficStats.getUidTxBytes(iMyUid);
        } catch (Exception e) {
            AbstractC24090b.m83710a("Failed to obtain traffic data during initialization: " + e);
            this.f76866f = -1L;
            this.f76865e = -1L;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m85083b() {
        this.f76862b = 0L;
        this.f76864d = 0L;
        this.f76857a = 0L;
        this.f76863c = 0L;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (C24198bh.m84153b(this.f76859a)) {
            this.f76857a = jElapsedRealtime;
        }
        if (this.f76859a.m85935c()) {
            this.f76863c = jElapsedRealtime;
        }
    }

    /* JADX INFO: renamed from: a */
    public Exception m85084a() {
        return this.f76860a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m85085a() {
        try {
            XMPushService xMPushService = this.f76859a;
            if (xMPushService == null) {
                return;
            }
            String strM84144a = C24198bh.m84144a((Context) xMPushService);
            boolean zM84153b = C24198bh.m84153b(this.f76859a);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.f76857a;
            if (j > 0) {
                this.f76862b += jElapsedRealtime - j;
                this.f76857a = 0L;
            }
            long j2 = this.f76863c;
            if (j2 != 0) {
                this.f76864d += jElapsedRealtime - j2;
                this.f76863c = 0L;
            }
            if (zM84153b) {
                if ((!TextUtils.equals(this.f76861a, strM84144a) && this.f76862b > 30000) || this.f76862b > 5400000) {
                    m85086c();
                }
                this.f76861a = strM84144a;
                if (this.f76857a == 0) {
                    this.f76857a = jElapsedRealtime;
                }
                if (this.f76859a.m85935c()) {
                    this.f76863c = jElapsedRealtime;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.xiaomi.push.InterfaceC24306fo
    /* JADX INFO: renamed from: a */
    public void mo84887a(AbstractC24303fl abstractC24303fl) {
        this.f76856a = 0;
        this.f76860a = null;
        this.f76858a = abstractC24303fl;
        this.f76861a = C24198bh.m84144a((Context) this.f76859a);
        C24344gz.m85102a(0, EnumC24287ew.CONN_SUCCESS.m84774a());
    }

    @Override // com.xiaomi.push.InterfaceC24306fo
    /* JADX INFO: renamed from: a */
    public void mo84888a(AbstractC24303fl abstractC24303fl, int i, Exception exc) {
        long uidRxBytes;
        long uidTxBytes;
        if (this.f76856a == 0 && this.f76860a == null) {
            this.f76856a = i;
            this.f76860a = exc;
            C24344gz.m85110b(abstractC24303fl.mo84894a(), exc);
        }
        if (i == 22 && this.f76863c != 0) {
            long jM84892a = abstractC24303fl.m84892a() - this.f76863c;
            if (jM84892a < 0) {
                jM84892a = 0;
            }
            this.f76864d += jM84892a + ((long) (C24309fr.m84933b() / 2));
            this.f76863c = 0L;
        }
        m85085a();
        int iMyUid = Process.myUid();
        try {
            uidRxBytes = TrafficStats.getUidRxBytes(iMyUid);
            uidTxBytes = TrafficStats.getUidTxBytes(iMyUid);
        } catch (Exception e) {
            AbstractC24090b.m83710a("Failed to obtain traffic data: " + e);
            uidRxBytes = -1;
            uidTxBytes = -1L;
        }
        AbstractC24090b.m83717c("Stats rx=" + (uidRxBytes - this.f76866f) + ", tx=" + (uidTxBytes - this.f76865e));
        this.f76866f = uidRxBytes;
        this.f76865e = uidTxBytes;
    }

    @Override // com.xiaomi.push.InterfaceC24306fo
    /* JADX INFO: renamed from: a */
    public void mo84889a(AbstractC24303fl abstractC24303fl, Exception exc) {
        C24344gz.m85103a(0, EnumC24287ew.CHANNEL_CON_FAIL.m84774a(), 1, abstractC24303fl.mo84894a(), C24198bh.m84154c(this.f76859a) ? 1 : 0);
        m85085a();
    }

    @Override // com.xiaomi.push.InterfaceC24306fo
    /* JADX INFO: renamed from: b */
    public void mo84890b(AbstractC24303fl abstractC24303fl) {
        m85085a();
        this.f76863c = SystemClock.elapsedRealtime();
        C24344gz.m85104a(0, EnumC24287ew.CONN_SUCCESS.m84774a(), abstractC24303fl.mo84894a(), abstractC24303fl.m84891a());
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m85086c() {
        AbstractC24090b.m83717c("stat connpt = " + this.f76861a + " netDuration = " + this.f76862b + " ChannelDuration = " + this.f76864d + " channelConnectedTime = " + this.f76863c);
        C24288ex c24288ex = new C24288ex();
        c24288ex.f76599a = (byte) 0;
        c24288ex.m84777a(EnumC24287ew.CHANNEL_ONLINE_RATE.m84774a());
        c24288ex.m84778a(this.f76861a);
        c24288ex.m84793d((int) (System.currentTimeMillis() / 1000));
        c24288ex.m84784b((int) (this.f76862b / 1000));
        c24288ex.m84789c((int) (this.f76864d / 1000));
        C24342gx.m85088a().m85095a(c24288ex);
        m85083b();
    }
}
