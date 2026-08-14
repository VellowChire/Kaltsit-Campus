package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.AbstractC24303fl;
import com.xiaomi.push.service.C24462aw;
import com.xiaomi.push.service.C24472bf;
import com.xiaomi.push.service.C24478bl;
import com.xiaomi.push.service.XMPushService;
import java.util.Iterator;

/* JADX INFO: renamed from: com.xiaomi.push.fh */
/* JADX INFO: loaded from: classes8.dex */
public class C24299fh extends AbstractC24310fs {

    /* JADX INFO: renamed from: a */
    public C24294fc f76654a;

    /* JADX INFO: renamed from: a */
    public C24295fd f76655a;

    /* JADX INFO: renamed from: a */
    public Thread f76656a;

    /* JADX INFO: renamed from: a */
    public byte[] f76657a;

    public C24299fh(XMPushService xMPushService, C24304fm c24304fm) {
        super(xMPushService, c24304fm);
    }

    /* JADX INFO: renamed from: a */
    public final C24292fa m84866a(boolean z) {
        C24298fg c24298fg = new C24298fg();
        if (z) {
            c24298fg.m84826a("1");
        }
        byte[] bArrM85108a = C24344gz.m85108a();
        if (bArrM85108a != null) {
            du$j du_j = new du$j();
            du_j.m84623a(C24163a.m84006a(bArrM85108a));
            c24298fg.m84829a(du_j.m84675a(), (String) null);
        }
        return c24298fg;
    }

    @Override // com.xiaomi.push.AbstractC24310fs
    /* JADX INFO: renamed from: a */
    public synchronized void mo84867a() {
        m84879h();
        this.f76655a.m84850a();
    }

    @Override // com.xiaomi.push.AbstractC24310fs
    /* JADX INFO: renamed from: a */
    public synchronized void mo84868a(int i, Exception exc) {
        try {
            C24294fc c24294fc = this.f76654a;
            if (c24294fc != null) {
                c24294fc.m84847b();
                this.f76654a = null;
            }
            C24295fd c24295fd = this.f76655a;
            if (c24295fd != null) {
                try {
                    c24295fd.m84851b();
                } catch (Exception e) {
                    AbstractC24090b.m83713a(e);
                }
                this.f76655a = null;
            }
            this.f76657a = null;
            super.mo84868a(i, exc);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84869a(C24292fa c24292fa) {
        if (c24292fa == null) {
            return;
        }
        if (c24292fa.m84830a()) {
            AbstractC24090b.m83710a("[Slim] RCV blob chid=" + c24292fa.m84820a() + "; id=" + c24292fa.m84839e() + "; errCode=" + c24292fa.m84833b() + "; err=" + c24292fa.m84837c());
        }
        if (c24292fa.m84820a() == 0) {
            if ("PING".equals(c24292fa.m84821a())) {
                AbstractC24090b.m83710a("[Slim] RCV ping id=" + c24292fa.m84839e());
                m84944g();
            } else if ("CLOSE".equals(c24292fa.m84821a())) {
                m84941c(13, null);
            }
        }
        Iterator<AbstractC24303fl.a> it = ((AbstractC24303fl) this).f76680a.values().iterator();
        while (it.hasNext()) {
            it.next().m84914a(c24292fa);
        }
    }

    @Override // com.xiaomi.push.AbstractC24303fl
    @Deprecated
    /* JADX INFO: renamed from: a */
    public void mo84870a(AbstractC24321gc abstractC24321gc) throws C24314fw {
        mo84877b(C24292fa.m84817a(abstractC24321gc, (String) null));
    }

    @Override // com.xiaomi.push.AbstractC24303fl
    /* JADX INFO: renamed from: a */
    public synchronized void mo84871a(C24462aw.b bVar) {
        C24290ez.m84812a(bVar, m84940c(), this);
    }

    @Override // com.xiaomi.push.AbstractC24303fl
    /* JADX INFO: renamed from: a */
    public synchronized void mo84872a(String str, String str2) {
        C24290ez.m84813a(str, str2, this);
    }

    @Override // com.xiaomi.push.AbstractC24310fs
    /* JADX INFO: renamed from: a */
    public void mo84873a(boolean z) throws C24314fw {
        if (this.f76655a == null) {
            throw new C24314fw("The BlobWriter is null.");
        }
        C24292fa c24292faM84866a = m84866a(z);
        AbstractC24090b.m83710a("[Slim] SND ping id=" + c24292faM84866a.m84839e());
        mo84877b(c24292faM84866a);
        m84943f();
    }

    @Override // com.xiaomi.push.AbstractC24303fl
    /* JADX INFO: renamed from: a */
    public void mo84874a(C24292fa[] c24292faArr) throws C24314fw {
        for (C24292fa c24292fa : c24292faArr) {
            mo84877b(c24292fa);
        }
    }

    @Override // com.xiaomi.push.AbstractC24303fl
    /* JADX INFO: renamed from: a */
    public boolean mo84875a() {
        return true;
    }

    /* JADX INFO: renamed from: a */
    public synchronized byte[] m84876a() {
        try {
            if (this.f76657a == null && !TextUtils.isEmpty(((AbstractC24303fl) this).f76677a)) {
                String strM86183a = C24478bl.m86183a();
                StringBuilder sb = new StringBuilder();
                String str = ((AbstractC24303fl) this).f76677a;
                sb.append(str.substring(str.length() / 2));
                sb.append(strM86183a.substring(strM86183a.length() / 2));
                this.f76657a = C24472bf.m86167a(((AbstractC24303fl) this).f76677a.getBytes(), sb.toString().getBytes());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f76657a;
    }

    @Override // com.xiaomi.push.AbstractC24303fl
    /* JADX INFO: renamed from: b */
    public void mo84877b(C24292fa c24292fa) throws C24314fw {
        if (C24169af.f76049a) {
            C24414l.m85857b(((AbstractC24310fs) this).f76705b);
        }
        C24295fd c24295fd = this.f76655a;
        if (c24295fd == null) {
            throw new C24314fw("the writer is null.");
        }
        try {
            int iM84849a = c24295fd.m84849a(c24292fa);
            ((AbstractC24303fl) this).f76687d = System.currentTimeMillis();
            String strM84840f = c24292fa.m84840f();
            if (!TextUtils.isEmpty(strM84840f)) {
                C24335gq.m85066a(((AbstractC24303fl) this).f76676a, strM84840f, iM84849a, false, true, System.currentTimeMillis());
            }
            Iterator<AbstractC24303fl.a> it = ((AbstractC24303fl) this).f76684b.values().iterator();
            while (it.hasNext()) {
                it.next().m84914a(c24292fa);
            }
        } catch (Exception e) {
            throw new C24314fw(e);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m84878b(AbstractC24321gc abstractC24321gc) {
        if (abstractC24321gc == null) {
            return;
        }
        Iterator<AbstractC24303fl.a> it = ((AbstractC24303fl) this).f76680a.values().iterator();
        while (it.hasNext()) {
            it.next().m84915a(abstractC24321gc);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m84879h() throws C24314fw {
        try {
            this.f76654a = new C24294fc(((AbstractC24310fs) this).f76704a.getInputStream(), this);
            this.f76655a = new C24295fd(((AbstractC24310fs) this).f76704a.getOutputStream(), this);
            C24300fi c24300fi = new C24300fi(this, "Blob Reader (" + ((AbstractC24303fl) this).f76681b + ")");
            this.f76656a = c24300fi;
            c24300fi.start();
        } catch (Exception e) {
            throw new C24314fw("Error to init reader and writer", e);
        }
    }
}
