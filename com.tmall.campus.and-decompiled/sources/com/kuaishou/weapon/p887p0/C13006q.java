package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import java.io.File;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.q */
/* JADX INFO: loaded from: classes5.dex */
public class C13006q {

    /* JADX INFO: renamed from: a */
    public static final int f54694a = 3;

    /* JADX INFO: renamed from: b */
    private static C13006q f54695b = null;

    /* JADX INFO: renamed from: g */
    private static final String f54696g = "1";

    /* JADX INFO: renamed from: c */
    private volatile boolean f54697c = false;

    /* JADX INFO: renamed from: d */
    private C12991dn f54698d;

    /* JADX INFO: renamed from: e */
    private Context f54699e;

    /* JADX INFO: renamed from: f */
    private C13009t f54700f;

    private C13006q(Context context) {
        this.f54699e = context;
        this.f54698d = C12991dn.m58560a(context);
        this.f54700f = C13009t.m58713a(context);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C13006q m58687a(Context context) {
        try {
            if (f54695b == null) {
                f54695b = new C13006q(context);
            }
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            throw th;
        }
        return f54695b;
    }

    /* JADX INFO: renamed from: a */
    public void m58691a() {
        m58690d();
        if (WeaponHI.isLoad) {
            m58696b();
        } else {
            WeaponHI.m58040iD();
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m58690d() {
        try {
            C12991dn c12991dnM58559a = C12991dn.m58559a();
            if (c12991dnM58559a != null) {
                c12991dnM58559a.m58567b("W_S_V", "1");
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m58696b() {
        String canonicalPath;
        try {
            if (this.f54697c) {
                return;
            }
            this.f54697c = true;
            for (C13008s c13008s : this.f54700f.m58718a()) {
                try {
                    canonicalPath = this.f54699e.getFilesDir().getCanonicalPath();
                } catch (Throwable unused) {
                    canonicalPath = null;
                }
                if (canonicalPath != null) {
                    c13008s.f54726m = canonicalPath + C12930bg.f54270j + c13008s.f54714a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(c13008s.f54726m);
                    sb.append("/lib");
                    C12989dl.m58547c(sb.toString());
                    C12989dl.m58547c(c13008s.f54726m);
                    C12989dl.m58547c(canonicalPath + "/.tmp");
                }
            }
            this.f54700f.m58721b();
            if (!this.f54698d.m58568b(C12991dn.f54624d)) {
                this.f54698d.m58566a(C12991dn.f54624d, Boolean.TRUE, true);
            } else {
                this.f54700f.m58725c();
            }
            C13003n.m58645a().m58647a(new RunnableC13010u(this.f54699e, 1, false));
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: c */
    public void m58698c() {
        for (C13008s c13008s : this.f54700f.m58718a()) {
            C13007r c13007rM58700a = C13007r.m58700a();
            if ((c13007rM58700a != null ? c13007rM58700a.m58711d(c13008s.f54716c) : null) == null) {
                m58694a(c13008s.f54714a, c13008s.f54717d, (PackageInfo) null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m58694a(int i, String str, PackageInfo packageInfo) {
        return m58688a(i, str, null, false, packageInfo);
    }

    /* JADX INFO: renamed from: a */
    private synchronized boolean m58688a(int i, String str, String str2, boolean z, PackageInfo packageInfo) {
        if (z) {
            if (this.f54700f.m58724c(i) != 1) {
                return false;
            }
        }
        C13008s c13008sM58717a = this.f54700f.m58717a(i);
        if (c13008sM58717a == null) {
            this.f54700f.m58722b(i, -1);
            return false;
        }
        if (!C12989dl.m58542a(new File(c13008sM58717a.f54718e))) {
            this.f54700f.m58722b(i, -1);
            return false;
        }
        if (packageInfo != null) {
            c13008sM58717a.f54731r = packageInfo;
        }
        C13007r c13007rM58701a = C13007r.m58701a(this.f54699e.getApplicationContext(), true);
        if (!c13007rM58701a.m58706a(c13008sM58717a, false)) {
            this.f54700f.m58722b(i, -1);
            c13007rM58701a.m58707a(c13008sM58717a.f54718e);
            return false;
        }
        C13008s c13008sM58710c = c13007rM58701a.m58710c(c13008sM58717a.f54718e);
        c13008sM58710c.f54715b = 1;
        c13008sM58710c.f54729p = 1;
        this.f54700f.m58716a(c13008sM58710c);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m58693a(String str, String str2) {
        this.f54700f.m58719a(str);
        File file = new File(str2);
        if (file.exists()) {
            file.delete();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m58692a(final String str) {
        try {
            C13003n.m58645a().m58647a(new Runnable() { // from class: com.kuaishou.weapon.p0.q.1
                @Override // java.lang.Runnable
                public void run() {
                    final C13007r c13007rM58701a;
                    try {
                        if (TextUtils.isEmpty(str) || (c13007rM58701a = C13007r.m58701a(C13006q.this.f54699e.getApplicationContext(), true)) == null) {
                            return;
                        }
                        final C13008s c13008sM58711d = c13007rM58701a.m58711d(str);
                        if (c13008sM58711d == null) {
                            C13008s c13008sM58720b = C13006q.this.f54700f.m58720b(str);
                            if (c13008sM58720b != null) {
                                C13006q.this.m58693a(str, c13008sM58720b.f54718e);
                                return;
                            }
                            return;
                        }
                        new Timer().schedule(new TimerTask() { // from class: com.kuaishou.weapon.p0.q.1.1
                            @Override // java.util.TimerTask, java.lang.Runnable
                            public void run() {
                                c13007rM58701a.m58709b(str);
                                C13006q.this.f54700f.m58719a(str);
                                File file = new File(c13008sM58711d.f54718e);
                                if (file.exists()) {
                                    file.delete();
                                }
                            }
                        }, 600000L);
                        c13007rM58701a.m58709b(str);
                        C13006q.this.f54700f.m58719a(str);
                        File file = new File(c13008sM58711d.f54718e);
                        if (file.exists()) {
                            file.delete();
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m58695a(C13008s c13008s, String str, String str2) {
        C13007r c13007rM58701a;
        if (c13008s == null) {
            return false;
        }
        File file = new File(c13008s.f54718e);
        if (!C12989dl.m58542a(file)) {
            return false;
        }
        try {
            if (!this.f54700f.m58723b(c13008s.f54714a)) {
                this.f54700f.m58716a(c13008s);
            }
            c13007rM58701a = C13007r.m58701a(this.f54699e.getApplicationContext(), true);
            this.f54700f.m58715a(c13008s.f54714a, 1);
            m58697b(c13008s.f54716c);
        } catch (Throwable unused) {
        }
        if (!c13007rM58701a.m58706a(c13008s, true)) {
            file.delete();
            m58688a(c13008s.f54714a, c13008s.f54717d, null, true, null);
            this.f54700f.m58715a(c13008s.f54714a, 0);
            return false;
        }
        c13008s = c13007rM58701a.m58710c(c13008s.f54718e);
        if (c13008s == null) {
            this.f54700f.m58715a(c13008s.f54714a, 0);
            return false;
        }
        try {
            C13008s c13008sM58717a = this.f54700f.m58717a(c13008s.f54714a);
            File file2 = (c13008sM58717a == null || c13008sM58717a.f54717d.equals(c13008s.f54717d)) ? null : new File(c13008sM58717a.f54718e);
            c13008s.f54715b = 1;
            c13008s.f54729p = 1;
            if (this.f54700f.m58716a(c13008s) > 0 && file2 != null && file2.exists()) {
                file2.delete();
            }
            this.f54700f.m58715a(c13008s.f54714a, 0);
            return true;
        } catch (Throwable unused2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m58697b(String str) {
        C13007r c13007rM58700a;
        try {
            if (TextUtils.isEmpty(str) || (c13007rM58700a = C13007r.m58700a()) == null) {
                return;
            }
            c13007rM58700a.m58709b(str);
        } catch (Throwable unused) {
        }
    }
}
