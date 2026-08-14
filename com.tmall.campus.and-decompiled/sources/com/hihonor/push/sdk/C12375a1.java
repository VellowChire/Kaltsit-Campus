package com.hihonor.push.sdk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.hihonor.push.sdk.a1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C12375a1 {

    /* JADX INFO: renamed from: b */
    public boolean f52647b;

    /* JADX INFO: renamed from: c */
    public Object f52648c;

    /* JADX INFO: renamed from: d */
    public Exception f52649d;

    /* JADX INFO: renamed from: a */
    public final Object f52646a = new Object();

    /* JADX INFO: renamed from: e */
    public List<InterfaceC12401j0<Object>> f52650e = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final void m56021a() {
        synchronized (this.f52646a) {
            Iterator<InterfaceC12401j0<Object>> it = this.f52650e.iterator();
            while (it.hasNext()) {
                try {
                    it.next().mo56060a(this);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.f52650e = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Exception m56022b() {
        Exception exc;
        synchronized (this.f52646a) {
            exc = this.f52649d;
        }
        return exc;
    }

    /* JADX INFO: renamed from: c */
    public final Object m56023c() {
        Object obj;
        synchronized (this.f52646a) {
            try {
                if (this.f52649d != null) {
                    throw new RuntimeException(this.f52649d);
                }
                obj = this.f52648c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m56024d() {
        synchronized (this.f52646a) {
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0012  */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m56025e() {
        boolean z;
        synchronized (this.f52646a) {
            try {
                if (this.f52647b) {
                    m56024d();
                    z = this.f52649d == null;
                }
            } finally {
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public final C12375a1 m56020a(InterfaceC12401j0 interfaceC12401j0) {
        synchronized (this.f52646a) {
            try {
                if (!this.f52647b) {
                    this.f52650e.add(interfaceC12401j0);
                } else {
                    interfaceC12401j0.mo56060a(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }
}
