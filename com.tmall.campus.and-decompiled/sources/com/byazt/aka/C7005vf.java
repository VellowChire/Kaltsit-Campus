package com.byazt.aka;

import android.os.Handler;
import com.byazt.hpr.C8149vf;
import com.byazt.p288bt.InterfaceC7274dt;
import com.byazt.p420hs.C8155a;
import com.byazt.p457je.C8509dt;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8811fo;
import com.byazt.p622rc.C9709a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.aka.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 524, 16})
public class C7005vf {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC7274dt> f28457a;

    /* JADX INFO: renamed from: dt */
    public final Runnable f28458dt;

    /* JADX INFO: renamed from: fo */
    public long f28459fo;

    /* JADX INFO: renamed from: g */
    public long f28460g;

    /* JADX INFO: renamed from: i */
    public final Runnable f28461i;

    /* JADX INFO: renamed from: mj */
    public final AtomicBoolean f28462mj;

    /* JADX INFO: renamed from: t */
    public final Handler f28463t;

    /* JADX INFO: renamed from: vf */
    public final List<InterfaceC7274dt> f28464vf;

    /* JADX INFO: renamed from: w */
    public final AtomicBoolean f28465w;

    /* JADX INFO: renamed from: y */
    public long f28466y;

    /* JADX INFO: renamed from: z */
    public long f28467z;

    private C7005vf() {
        this.f28464vf = new CopyOnWriteArrayList();
        this.f28457a = new CopyOnWriteArrayList();
        this.f28463t = C8811fo.m40999t();
        this.f28458dt = new Runnable() { // from class: com.byazt.aka.vf$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m26933i();
            }
        };
        this.f28461i = new Runnable() { // from class: com.byazt.aka.vf$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m26938a();
            }
        };
        this.f28465w = new AtomicBoolean(false);
        this.f28462mj = new AtomicBoolean(false);
        this.f28466y = Long.MIN_VALUE;
        this.f28460g = Long.MIN_VALUE;
        this.f28459fo = Long.MIN_VALUE;
        this.f28467z = Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: com.byazt.aka.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 524, 303})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static final C7005vf f28470vf = new C7005vf();
    }

    /* JADX INFO: renamed from: vf */
    public static C7005vf m26935vf() {
        return vf.f28470vf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void m26933i() {
        m26942vf(true);
    }

    /* JADX INFO: renamed from: vf */
    public void m26941vf(InterfaceC7274dt interfaceC7274dt) {
        if (interfaceC7274dt == null) {
            return;
        }
        if (interfaceC7274dt.mo26925vf() == 3) {
            m26939a(interfaceC7274dt);
        } else {
            m26934t(interfaceC7274dt);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m26934t(InterfaceC7274dt interfaceC7274dt) {
        long jM41465cp = C8155a.m36855a().m41465cp();
        HashMap map = new HashMap();
        map.put("config_use_type", Integer.valueOf(C8155a.m36855a().m41544z()));
        map.put("config_wait_duration", Long.valueOf(jM41465cp));
        if (jM41465cp == 0) {
            interfaceC7274dt.mo26926vf(false, map);
            return;
        }
        if (m26932dt(interfaceC7274dt)) {
            map.put("is_wait_success", 2);
            interfaceC7274dt.mo26926vf(false, map);
            return;
        }
        if (!this.f28464vf.contains(interfaceC7274dt)) {
            if (this.f28460g == Long.MIN_VALUE) {
                this.f28460g = System.currentTimeMillis();
            }
            this.f28464vf.add(interfaceC7274dt);
        }
        if (this.f28465w.compareAndSet(false, true)) {
            C8155a.m36855a().m41465cp();
            this.f28463t.postDelayed(this.f28458dt, C8155a.m36855a().m41465cp());
        }
    }

    /* JADX INFO: renamed from: dt */
    private boolean m26932dt(InterfaceC7274dt interfaceC7274dt) {
        C9709a c9709aM26936vf = m26936vf(interfaceC7274dt.mo26924a(), interfaceC7274dt.mo26925vf(), 100);
        if (c9709aM26936vf == null || System.currentTimeMillis() - c9709aM26936vf.m46570a() >= C8155a.m36855a().m41464c()) {
            return !C8149vf.m36815vf().m36829vf(interfaceC7274dt.mo26924a(), interfaceC7274dt.mo26925vf(), C8509dt.m38992vf(interfaceC7274dt.mo26924a()));
        }
        C8155a.m36855a().m41464c();
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void m26942vf(final boolean z) {
        C8653i.m40024t(new Runnable() { // from class: com.byazt.aka.vf.1
            @Override // java.lang.Runnable
            public void run() {
                C7005vf.this.m26930a(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m26930a(boolean z) {
        synchronized (this.f28464vf) {
            try {
                if (this.f28464vf.isEmpty()) {
                    this.f28465w.set(false);
                    return;
                }
                ArrayList<InterfaceC7274dt> arrayList = new ArrayList(this.f28464vf);
                this.f28464vf.clear();
                long jM41465cp = C8155a.m36855a().m41465cp();
                HashMap map = new HashMap();
                map.put("config_use_type", Integer.valueOf(C8155a.m36855a().m41544z()));
                map.put("config_wait_duration", Long.valueOf(jM41465cp));
                for (InterfaceC7274dt interfaceC7274dt : arrayList) {
                    if (z) {
                        C9709a c9709aM26936vf = m26936vf(interfaceC7274dt.mo26924a(), interfaceC7274dt.mo26925vf(), 100);
                        map.put("is_wait_success", 0);
                        interfaceC7274dt.mo26926vf(c9709aM26936vf == null, map);
                    } else {
                        if (this.f28467z == Long.MIN_VALUE) {
                            this.f28467z = System.currentTimeMillis() - this.f28460g;
                        }
                        map.put("real_wait_duration", Long.valueOf(this.f28467z));
                        map.put("is_wait_success", 1);
                        interfaceC7274dt.mo26926vf(false, map);
                    }
                }
                this.f28463t.removeCallbacks(this.f28458dt);
                this.f28465w.set(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m26939a(InterfaceC7274dt interfaceC7274dt) {
        long jM41502ot = C8155a.m36855a().m41502ot();
        HashMap map = new HashMap();
        map.put("config_use_type", Integer.valueOf(C8155a.m36855a().m41544z()));
        map.put("config_wait_duration", Long.valueOf(jM41502ot));
        if (jM41502ot == 0) {
            interfaceC7274dt.mo26926vf(false, map);
            return;
        }
        if (m26932dt(interfaceC7274dt)) {
            map.put("is_wait_success", 2);
            interfaceC7274dt.mo26926vf(false, map);
            return;
        }
        if (!this.f28457a.contains(interfaceC7274dt)) {
            if (this.f28466y == Long.MIN_VALUE) {
                this.f28466y = System.currentTimeMillis();
            }
            this.f28457a.add(interfaceC7274dt);
        }
        if (this.f28462mj.compareAndSet(false, true)) {
            C8155a.m36855a().m41502ot();
            this.f28463t.postDelayed(this.f28461i, C8155a.m36855a().m41502ot());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m26938a() {
        C8653i.m40024t(new Runnable() { // from class: com.byazt.aka.vf$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m26931dt();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m26931dt() {
        synchronized (this.f28457a) {
            try {
                if (this.f28457a.isEmpty()) {
                    this.f28462mj.set(false);
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f28457a);
                this.f28457a.clear();
                long jM41502ot = C8155a.m36855a().m41502ot();
                HashMap map = new HashMap();
                map.put("config_use_type", Integer.valueOf(C8155a.m36855a().m41544z()));
                map.put("config_wait_duration", Long.valueOf(jM41502ot));
                map.put("is_wait_success", 1);
                if (this.f28459fo == Long.MIN_VALUE) {
                    this.f28459fo = System.currentTimeMillis() - this.f28466y;
                }
                map.put("real_wait_duration", Long.valueOf(this.f28459fo));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC7274dt) it.next()).mo26926vf(false, map);
                }
                this.f28463t.removeCallbacks(this.f28461i);
                this.f28462mj.set(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private C9709a m26936vf(String str, int i, int i2) {
        C9709a c9709aM41518vf = C8155a.m36855a().m41518vf(str, i, i2);
        return (c9709aM41518vf == null && i == 8) ? C8155a.m36855a().m41518vf(str, 10, i2) : c9709aM41518vf;
    }

    /* JADX INFO: renamed from: t */
    public void m26940t() {
        m26938a();
        m26942vf(false);
    }
}
