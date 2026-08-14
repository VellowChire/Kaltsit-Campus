package com.amap.api.col.p0933l;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.amap.api.col.3l.bh */
/* JADX INFO: compiled from: TaskManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3840bh {

    /* JADX INFO: renamed from: a */
    public static C3840bh f6045a;

    /* JADX INFO: renamed from: b */
    public C4047ja f6046b;

    /* JADX INFO: renamed from: c */
    public LinkedHashMap<String, AbstractRunnableC4048jb> f6047c = new LinkedHashMap<>();

    /* JADX INFO: renamed from: d */
    public boolean f6048d = true;

    /* JADX INFO: renamed from: a */
    public static C3840bh m3529a() {
        return m3530c();
    }

    /* JADX INFO: renamed from: c */
    public static synchronized C3840bh m3530c() {
        try {
            C3840bh c3840bh = f6045a;
            if (c3840bh == null) {
                f6045a = new C3840bh();
            } else if (c3840bh.f6046b == null) {
                c3840bh.f6046b = C4047ja.m5151b();
            }
        } finally {
        }
        return f6045a;
    }

    public C3840bh() {
        try {
            if (this.f6046b == null) {
                this.f6046b = C4047ja.m5152c();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3536d() {
        synchronized (this.f6047c) {
            try {
                if (this.f6047c.size() <= 0) {
                    return;
                }
                for (Map.Entry<String, AbstractRunnableC4048jb> entry : this.f6047c.entrySet()) {
                    entry.getKey();
                    ((C3836bd) entry.getValue()).m3518a();
                }
                this.f6047c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3532a(InterfaceC3839bg interfaceC3839bg) {
        synchronized (this.f6047c) {
            try {
                C3836bd c3836bd = (C3836bd) this.f6047c.get(interfaceC3839bg.mo3399b());
                if (c3836bd == null) {
                    return;
                }
                c3836bd.m3518a();
                this.f6047c.remove(interfaceC3839bg.mo3399b());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3533a(InterfaceC3839bg interfaceC3839bg, Context context) throws C3944ff {
        if (!this.f6047c.containsKey(interfaceC3839bg.mo3399b())) {
            C3836bd c3836bd = new C3836bd((InterfaceC3856bx) interfaceC3839bg, context.getApplicationContext(), (byte) 0);
            synchronized (this.f6047c) {
                this.f6047c.put(interfaceC3839bg.mo3399b(), c3836bd);
            }
        }
        this.f6046b.m5156a(this.f6047c.get(interfaceC3839bg.mo3399b()));
    }

    /* JADX INFO: renamed from: b */
    public final void m3534b() {
        m3536d();
        this.f6046b.m5161e();
        this.f6046b = null;
        m3531e();
    }

    /* JADX INFO: renamed from: e */
    public static void m3531e() {
        f6045a = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m3535b(InterfaceC3839bg interfaceC3839bg) {
        C3836bd c3836bd = (C3836bd) this.f6047c.get(interfaceC3839bg.mo3399b());
        if (c3836bd != null) {
            synchronized (this.f6047c) {
                c3836bd.m3519b();
                this.f6047c.remove(interfaceC3839bg.mo3399b());
            }
        }
    }
}
