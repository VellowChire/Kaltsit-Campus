package com.byazt.p404hb;

import android.text.TextUtils;
import com.byazt.p397gs.C8057vf;
import com.byazt.p505ln.C8806c;
import com.byazt.p505ln.C8826qa;
import com.byazt.p615qt.C9665i;
import com.byazt.p650sf.C9914vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p823zt.C11196i;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.byazt.hb.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 92, 73})
public class C8104i extends AbstractC8106t {

    /* JADX INFO: renamed from: a */
    public static volatile C8104i f35039a;

    /* JADX INFO: renamed from: vf */
    public static File f35040vf;

    /* JADX INFO: renamed from: t */
    public AtomicBoolean f35044t = new AtomicBoolean(true);

    /* JADX INFO: renamed from: dt */
    public AtomicBoolean f35041dt = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    public boolean f35042i = false;

    /* JADX INFO: renamed from: w */
    public AtomicBoolean f35045w = new AtomicBoolean(false);

    /* JADX INFO: renamed from: mj */
    public AtomicInteger f35043mj = new AtomicInteger(0);

    /* JADX INFO: renamed from: y */
    public AtomicLong f35046y = new AtomicLong();

    /* JADX INFO: renamed from: a */
    public static C8104i m36404a() {
        if (f35039a == null) {
            synchronized (C8104i.class) {
                try {
                    if (f35039a == null) {
                        f35039a = new C8104i();
                    }
                } finally {
                }
            }
        }
        return f35039a;
    }

    private C8104i() {
        m36408y();
    }

    /* JADX INFO: renamed from: y */
    private void m36408y() {
        C11196i.m54933a(new AbstractRunnableC10183mj("init") { // from class: com.byazt.hb.i.1
            @Override // java.lang.Runnable
            public void run() {
                C8109y.m36467vf();
                C8104i.this.f35044t.set(false);
                C8104i.this.m36411t();
                C8104i.this.m36415w();
                if (C9914vf.m47892vf().m47896t() == null || !C8806c.m40980vf(C9914vf.m47892vf().m47896t().getContext())) {
                    return;
                }
                C9914vf.m47892vf().m47896t().mo44659a().post(new Runnable() { // from class: com.byazt.hb.i.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C9914vf.m47892vf().m47896t() != null) {
                            C9914vf.m47892vf();
                        }
                    }
                });
            }
        }, 10);
    }

    /* JADX INFO: renamed from: t */
    public void m36411t() {
        C8057vf c8057vfM36463a = C8109y.m36463a();
        if (c8057vfM36463a == null || !c8057vfM36463a.mo32181w()) {
            return;
        }
        boolean zM36414vf = m36414vf(c8057vfM36463a);
        if (!zM36414vf) {
            C8109y.m36465dt();
        }
        this.f35042i = zM36414vf;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m36414vf(C8057vf c8057vf) {
        if (c8057vf == null) {
            return false;
        }
        return m36449vf(c8057vf.m36086vf()) || m36446vf(c8057vf.m36082i()) || m36448vf(c8057vf.getResources());
    }

    /* JADX INFO: renamed from: dt */
    public boolean m36409dt() {
        return this.f35042i;
    }

    /* JADX INFO: renamed from: i */
    public C8057vf m36410i() {
        return C8109y.m36463a();
    }

    @Override // com.byazt.p404hb.AbstractC8106t
    /* JADX INFO: renamed from: vf */
    public File mo36412vf() {
        return m36406mj();
    }

    /* JADX INFO: renamed from: w */
    public void m36415w() {
        m36413vf(false);
    }

    /* JADX INFO: renamed from: vf */
    public void m36413vf(boolean z) {
        List<C8057vf.vf> listM36444vf;
        boolean z2;
        if (this.f35044t.get()) {
            return;
        }
        try {
            if (this.f35041dt.get()) {
                if (z) {
                    this.f35043mj.getAndIncrement();
                    return;
                }
                return;
            }
            boolean z3 = true;
            this.f35041dt.set(true);
            C8057vf c8057vfMo44669t = C9914vf.m47892vf().m47896t().mo44669t();
            C8057vf c8057vfM36463a = C8109y.m36463a();
            if (c8057vfMo44669t != null && c8057vfMo44669t.mo32181w()) {
                if (!C8109y.m36464a(c8057vfMo44669t)) {
                    this.f35041dt.set(false);
                    this.f35046y.set(System.currentTimeMillis());
                    return;
                }
                if (C9914vf.m47892vf().m47896t() != null) {
                    C9914vf.m47892vf().m47896t().mo44659a().post(new Runnable() { // from class: com.byazt.hb.i.2
                        @Override // java.lang.Runnable
                        public void run() {
                            C9665i.m46183vf().m46186a();
                        }
                    });
                }
                C8109y.m36468vf(c8057vfMo44669t);
                boolean zM36447vf = (c8057vfMo44669t.m36082i() == null || TextUtils.isEmpty(c8057vfMo44669t.m36082i().m36094vf())) ? false : m36447vf(c8057vfMo44669t.m36082i().m36094vf());
                if (c8057vfMo44669t.m36086vf().size() != 0) {
                    listM36444vf = m36444vf(c8057vfMo44669t, c8057vfM36463a);
                    z2 = listM36444vf != null;
                } else {
                    listM36444vf = null;
                    z2 = zM36447vf;
                }
                if (!zM36447vf) {
                    List<C8057vf.vf> listM36441a = m36441a(c8057vfMo44669t, c8057vfM36463a);
                    if (listM36444vf == null || listM36441a == null) {
                        listM36444vf = listM36441a;
                    } else {
                        listM36444vf.addAll(listM36441a);
                    }
                    if (listM36441a == null) {
                        z3 = false;
                    }
                    if (listM36441a == null) {
                        this.f35041dt.set(false);
                    }
                    z2 = z3;
                }
                if (z2 && m36414vf(c8057vfMo44669t)) {
                    C8109y.m36468vf(c8057vfMo44669t);
                    C8109y.m36466t();
                    m36442a(listM36444vf);
                }
                m36411t();
                this.f35041dt.set(false);
                this.f35046y.set(System.currentTimeMillis());
                m36405g();
                return;
            }
            this.f35041dt.set(false);
            m36445vf(109);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    private void m36405g() {
        if (this.f35043mj.getAndSet(0) <= 0 || System.currentTimeMillis() - this.f35046y.get() <= 600000) {
            return;
        }
        m36415w();
    }

    /* JADX INFO: renamed from: mj */
    public static File m36406mj() {
        if (f35040vf == null) {
            try {
                File file = new File(new File(C8103dt.m36403vf(), "tt_tmpl_pkg"), "template");
                file.mkdirs();
                f35040vf = file;
            } catch (Throwable th) {
                C8826qa.m41128t("TemplateManager", "getTemplateDir error", th);
            }
        }
        return f35040vf;
    }
}
