package com.xiaomi.push.service;

import com.alipay.sdk.p048m.p058e0.C3687a;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24342gx;
import com.xiaomi.push.service.XMPushService.C24427d;

/* JADX INFO: renamed from: com.xiaomi.push.service.bg */
/* JADX INFO: loaded from: classes8.dex */
public class C24473bg {

    /* JADX INFO: renamed from: d */
    public static int f78030d = 300000;

    /* JADX INFO: renamed from: a */
    public XMPushService f78033a;

    /* JADX INFO: renamed from: b */
    public int f78034b = 0;

    /* JADX INFO: renamed from: c */
    public int f78035c = 0;

    /* JADX INFO: renamed from: a */
    public int f78031a = 500;

    /* JADX INFO: renamed from: a */
    public long f78032a = 0;

    public C24473bg(XMPushService xMPushService) {
        this.f78033a = xMPushService;
    }

    /* JADX INFO: renamed from: a */
    public final int m86173a() {
        double d;
        if (this.f78034b > 8) {
            return C3687a.f4972a;
        }
        double dRandom = (Math.random() * 2.0d) + 1.0d;
        int i = this.f78034b;
        if (i > 4) {
            d = 60000.0d;
        } else {
            if (i <= 1) {
                if (this.f78032a == 0) {
                    return 0;
                }
                if (System.currentTimeMillis() - this.f78032a >= 310000) {
                    this.f78031a = 1000;
                    this.f78035c = 0;
                    return 0;
                }
                int i2 = this.f78031a;
                int i3 = f78030d;
                if (i2 >= i3) {
                    return i2;
                }
                int i4 = this.f78035c + 1;
                this.f78035c = i4;
                if (i4 >= 4) {
                    return i3;
                }
                this.f78031a = (int) (((double) i2) * 1.5d);
                return i2;
            }
            d = 10000.0d;
        }
        return (int) (dRandom * d);
    }

    /* JADX INFO: renamed from: a */
    public void m86174a() {
        this.f78032a = System.currentTimeMillis();
        this.f78033a.m85903a(1);
        this.f78034b = 0;
    }

    /* JADX INFO: renamed from: a */
    public void m86175a(boolean z) {
        if (!this.f78033a.m85920a()) {
            AbstractC24090b.m83717c("should not reconnect as no client or network.");
            return;
        }
        if (z) {
            if (!this.f78033a.m85921a(1)) {
                this.f78034b++;
            }
            this.f78033a.m85903a(1);
            XMPushService xMPushService = this.f78033a;
            xMPushService.getClass();
            xMPushService.m85909a(xMPushService.new C24427d());
            return;
        }
        if (this.f78033a.m85921a(1)) {
            return;
        }
        int iM86173a = m86173a();
        this.f78034b++;
        AbstractC24090b.m83710a("schedule reconnect in " + iM86173a + "ms");
        XMPushService xMPushService2 = this.f78033a;
        xMPushService2.getClass();
        xMPushService2.m85910a(xMPushService2.new C24427d(), (long) iM86173a);
        if (this.f78034b == 2 && C24342gx.m85088a().m85097a()) {
            C24448ah.m86021b();
        }
        if (this.f78034b == 3) {
            C24448ah.m86018a();
        }
    }
}
