package com.byazt.p501lh;

import com.byazt.p356et.C7703w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p645s.C9879t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.lh.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1725, 16})
public class C8796vf {

    /* JADX INFO: renamed from: a */
    public final Map<String, C8795t> f39037a;

    /* JADX INFO: renamed from: t */
    public final Map<String, C8794dt> f39038t;

    /* JADX INFO: renamed from: vf */
    public int f39039vf;

    /* JADX INFO: renamed from: vf */
    public void m40927vf(String str, C8795t c8795t) {
        synchronized (this.f39037a) {
            this.f39037a.put(str, c8795t);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m40926vf(int i) {
        this.f39039vf = i;
    }

    /* JADX INFO: renamed from: vf */
    public C8795t m40925vf(String str, List<C9879t> list) {
        C8795t c8795tRemove;
        synchronized (this.f39037a) {
            c8795tRemove = this.f39037a.remove(str);
        }
        if (c8795tRemove == null) {
            return null;
        }
        if (C7703w.m33561vf(c8795tRemove.m40922y(), list)) {
            try {
                c8795tRemove.m40915dt();
            } catch (InterruptedException e) {
                C8826qa.m41139vf(e);
            }
            if (c8795tRemove.m40921w() && c8795tRemove.m40917i()) {
                return c8795tRemove;
            }
        }
        try {
            c8795tRemove.mo32905t();
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m40928vf(String str) {
        C8795t c8795t = this.f39037a.get(str);
        if (c8795t != null) {
            if (c8795t.m40918mj()) {
                return true;
            }
            if (c8795t.m40921w() && c8795t.m40917i()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public C8794dt m40924a(String str, List<C9879t> list) {
        C8794dt c8794dtRemove;
        synchronized (this.f39038t) {
            c8794dtRemove = this.f39038t.remove(str);
        }
        if (c8794dtRemove == null) {
            return null;
        }
        if (C7703w.m33561vf(c8794dtRemove.m40912w(), list)) {
            try {
                c8794dtRemove.m40909i();
            } catch (InterruptedException e) {
                C8826qa.m41139vf(e);
            }
            if (c8794dtRemove.m40913y() && c8794dtRemove.m40910mj()) {
                return c8794dtRemove;
            }
        }
        try {
            c8794dtRemove.mo32903dt();
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.byazt.lh.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1725, 303})
    public static final class vf {

        /* JADX INFO: renamed from: vf */
        public static final C8796vf f39040vf = new C8796vf();
    }

    /* JADX INFO: renamed from: vf */
    public static C8796vf m40923vf() {
        return vf.f39040vf;
    }

    private C8796vf() {
        this.f39037a = new HashMap();
        this.f39038t = new LinkedHashMap(3);
        this.f39039vf = 3;
    }
}
