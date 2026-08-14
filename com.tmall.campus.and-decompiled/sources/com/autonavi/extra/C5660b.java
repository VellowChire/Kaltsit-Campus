package com.autonavi.extra;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.autonavi.extra.b */
/* JADX INFO: compiled from: AMapExtraInterfaceManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class C5660b {

    /* JADX INFO: renamed from: a */
    private List<InterfaceC5659a> f20915a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final void m17799a() {
        synchronized (C5660b.class) {
            try {
                List<InterfaceC5659a> list = this.f20915a;
                if (list != null) {
                    list.add(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m17800b() {
        synchronized (C5660b.class) {
            try {
                Iterator<InterfaceC5659a> it = this.f20915a.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m17801c() {
        synchronized (C5660b.class) {
            try {
                Iterator<InterfaceC5659a> it = this.f20915a.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m17802d() {
        synchronized (C5660b.class) {
            try {
                Iterator<InterfaceC5659a> it = this.f20915a.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m17803e() {
        synchronized (C5660b.class) {
            try {
                Iterator<InterfaceC5659a> it = this.f20915a.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m17804f() {
        synchronized (C5660b.class) {
            try {
                Iterator<InterfaceC5659a> it = this.f20915a.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                this.f20915a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m17805g() {
        String string;
        synchronized (C5660b.class) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                for (InterfaceC5659a interfaceC5659a : this.f20915a) {
                    if (interfaceC5659a != null) {
                        String strM17797a = interfaceC5659a.m17797a();
                        if (!TextUtils.isEmpty(strM17797a)) {
                            stringBuffer.append(strM17797a);
                            if (!strM17797a.endsWith(";")) {
                                stringBuffer.append(";");
                            }
                        }
                    }
                }
                string = stringBuffer.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: h */
    public final void m17806h() {
        synchronized (C5660b.class) {
            try {
                Iterator<InterfaceC5659a> it = this.f20915a.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m17807i() {
        synchronized (C5660b.class) {
            try {
                Iterator<InterfaceC5659a> it = this.f20915a.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final Object m17808j() {
        Object objM17798b;
        synchronized (C5660b.class) {
            try {
                for (InterfaceC5659a interfaceC5659a : this.f20915a) {
                    if (interfaceC5659a != null && (objM17798b = interfaceC5659a.m17798b()) != null) {
                        return objM17798b;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
