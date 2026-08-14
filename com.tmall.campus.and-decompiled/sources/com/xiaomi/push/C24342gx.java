package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24200bj;
import com.xiaomi.push.C24407jh;
import com.xiaomi.push.service.C24478bl;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.xiaomi.push.gx */
/* JADX INFO: loaded from: classes8.dex */
public class C24342gx {

    /* JADX INFO: renamed from: a */
    public int f76867a;

    /* JADX INFO: renamed from: a */
    public long f76868a;

    /* JADX INFO: renamed from: a */
    public C24341gw f76870a;

    /* JADX INFO: renamed from: a */
    public String f76871a;

    /* JADX INFO: renamed from: a */
    public boolean f76872a = false;

    /* JADX INFO: renamed from: a */
    public C24200bj f76869a = C24200bj.m84176a();

    /* JADX INFO: renamed from: com.xiaomi.push.gx$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C24342gx f76873a = new C24342gx();
    }

    /* JADX INFO: renamed from: a */
    public static C24341gw m85087a() {
        C24341gw c24341gw;
        C24342gx c24342gx = a.f76873a;
        synchronized (c24342gx) {
            c24341gw = c24342gx.f76870a;
        }
        return c24341gw;
    }

    /* JADX INFO: renamed from: a */
    public static C24342gx m85088a() {
        return a.f76873a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized C24288ex m85089a() {
        C24288ex c24288ex;
        c24288ex = new C24288ex();
        c24288ex.m84778a(C24198bh.m84144a((Context) this.f76870a.f76859a));
        c24288ex.f76599a = (byte) 0;
        c24288ex.f76603b = 1;
        c24288ex.m84793d((int) (System.currentTimeMillis() / 1000));
        return c24288ex;
    }

    /* JADX INFO: renamed from: a */
    public final C24288ex m85090a(C24200bj.a aVar) {
        if (aVar.f76161a == 0) {
            Object obj = aVar.f76162a;
            if (obj instanceof C24288ex) {
                return (C24288ex) obj;
            }
            return null;
        }
        C24288ex c24288exM85089a = m85089a();
        c24288exM85089a.m84777a(EnumC24287ew.CHANNEL_STATS_COUNTER.m84774a());
        c24288exM85089a.m84789c(aVar.f76161a);
        c24288exM85089a.m84790c(aVar.f76163a);
        return c24288exM85089a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized C24289ey m85091a() {
        C24289ey c24289eyM85092a;
        if (m85098b()) {
            c24289eyM85092a = m85092a(!C24198bh.m84156e(this.f76870a.f76859a) ? 375 : 750);
        } else {
            c24289eyM85092a = null;
        }
        return c24289eyM85092a;
    }

    /* JADX INFO: renamed from: a */
    public final C24289ey m85092a(int i) {
        ArrayList arrayList = new ArrayList();
        C24289ey c24289ey = new C24289ey(this.f76871a, arrayList);
        if (!C24198bh.m84156e(this.f76870a.f76859a)) {
            c24289ey.m84806a(C24372i.m85448m(this.f76870a.f76859a));
        }
        C24409jj c24409jj = new C24409jj(i);
        AbstractC24401jb abstractC24401jbMo85826a = new C24407jh.a().mo85826a(c24409jj);
        try {
            c24289ey.mo84786b(abstractC24401jbMo85826a);
        } catch (C24394iv unused) {
        }
        LinkedList<C24200bj.a> linkedListM84178a = this.f76869a.m84178a();
        while (linkedListM84178a.size() > 0) {
            try {
                C24288ex c24288exM85090a = m85090a(linkedListM84178a.getLast());
                if (c24288exM85090a != null) {
                    c24288exM85090a.mo84786b(abstractC24401jbMo85826a);
                }
                if (c24409jj.m85836a_() > i) {
                    break;
                }
                if (c24288exM85090a != null) {
                    arrayList.add(c24288exM85090a);
                }
                linkedListM84178a.removeLast();
            } catch (C24394iv | NoSuchElementException unused2) {
            }
        }
        return c24289ey;
    }

    /* JADX INFO: renamed from: a */
    public final void m85093a() {
        if (!this.f76872a || System.currentTimeMillis() - this.f76868a <= this.f76867a) {
            return;
        }
        this.f76872a = false;
        this.f76868a = 0L;
    }

    /* JADX INFO: renamed from: a */
    public void m85094a(int i) {
        if (i > 0) {
            int i2 = i * 1000;
            if (i2 > 604800000) {
                i2 = 604800000;
            }
            if (this.f76867a == i2 && this.f76872a) {
                return;
            }
            this.f76872a = true;
            this.f76868a = System.currentTimeMillis();
            this.f76867a = i2;
            AbstractC24090b.m83717c("enable dot duration = " + i2 + " start = " + this.f76868a);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m85095a(C24288ex c24288ex) {
        this.f76869a.m84180a(c24288ex);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m85096a(XMPushService xMPushService) {
        this.f76870a = new C24341gw(xMPushService);
        this.f76871a = "";
        C24478bl.m86182a().m86190a(new C24343gy(this));
    }

    /* JADX INFO: renamed from: a */
    public boolean m85097a() {
        return this.f76872a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m85098b() {
        m85093a();
        return this.f76872a && this.f76869a.m84177a() > 0;
    }
}
