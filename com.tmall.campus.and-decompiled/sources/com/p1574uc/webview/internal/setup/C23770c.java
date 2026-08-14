package com.p1574uc.webview.internal.setup;

import android.text.TextUtils;
import com.ali.user.mobile.app.constant.UTConstant;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.p1574uc.webview.base.C23688b;
import com.p1574uc.webview.base.C23689c;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.build.CoreType;
import com.p1574uc.webview.base.p1576io.C23700d;
import com.p1574uc.webview.base.p1576io.PathUtils;
import com.p1574uc.webview.base.task.C23709d;
import com.p1574uc.webview.internal.setup.verify.C23817d;
import java.io.File;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.c */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23770c {

    /* JADX INFO: renamed from: a */
    final C23811o f74362a;

    /* JADX INFO: renamed from: c */
    boolean f74364c;

    /* JADX INFO: renamed from: d */
    boolean f74365d;

    /* JADX INFO: renamed from: e */
    a f74366e;

    /* JADX INFO: renamed from: g */
    private boolean f74368g;

    /* JADX INFO: renamed from: h */
    private b f74369h;

    /* JADX INFO: renamed from: f */
    private final AtomicBoolean f74367f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    final AtomicInteger f74363b = new AtomicInteger(0);

    public C23770c(C23811o c23811o) {
        this.f74362a = c23811o;
    }

    /* JADX INFO: renamed from: a */
    public final void m81843a() {
        int iM81547b;
        if (this.f74367f.get()) {
            return;
        }
        synchronized (this.f74367f) {
            try {
                if (this.f74367f.get()) {
                    return;
                }
                boolean boolValue = GlobalSettings.getBoolValue(85);
                this.f74364c = boolValue;
                boolean z = boolValue && (13 == (iM81547b = C23688b.m81547b()) || 14 == iM81547b);
                boolean zM81842b = (z && this.f74364c) ? m81842b(C23688b.m81542a("nativeCrashLibName")) : false;
                this.f74365d = zM81842b;
                this.f74368g = z || zM81842b;
                String str = "enabled: " + this.f74364c + ", nativeCrash: " + this.f74368g + ", coreLibCrash: " + this.f74365d;
                Log.m81515d("NCD", str);
                C23688b.m81545a("ucbsNCDFeat", str);
                if (GlobalSettings.getBoolValue(83)) {
                    C23688b.m81546a("u4sdk-init-logs", new Callable<String>() { // from class: com.uc.webview.internal.setup.c.2
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ String call() throws Exception {
                            C23770c c23770c = C23770c.this;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            StringBuilder sb = new StringBuilder();
                            C23808l c23808lM82224g = c23770c.f74362a.m82224g();
                            String strM82116a = c23808lM82224g != null ? C23802f.m82116a(c23808lM82224g.coreClassLoader()) : null;
                            sb.append("!!runningCore:\n");
                            sb.append(c23808lM82224g != null ? c23808lM82224g.toString() : "null");
                            sb.append("\n!!nativeLibsInfo:\n");
                            if (TextUtils.isEmpty(strM82116a)) {
                                strM82116a = "null";
                            }
                            sb.append(strM82116a);
                            sb.append("\n!!rootDirFiles:\n");
                            sb.append(C23700d.m81635a(EnvInfo.getContext()));
                            sb.append("\n\ninit logs start:\n");
                            Log.m81511a(sb);
                            sb.append("\n !!total time:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                            return sb.toString();
                        }
                    });
                }
                this.f74367f.set(true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m81846b() {
        boolean zM81851a;
        m81843a();
        if (!this.f74364c || !this.f74368g) {
            return false;
        }
        synchronized (this.f74363b) {
            try {
                a aVar = this.f74366e;
                zM81851a = aVar != null ? aVar.m81851a() : false;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zM81851a;
    }

    /* JADX INFO: renamed from: c */
    public final void m81847c() {
        m81843a();
        if (this.f74364c) {
            synchronized (this.f74363b) {
                try {
                    a aVar = this.f74366e;
                    if (aVar != null) {
                        aVar.m81852b();
                    }
                    this.f74366e = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m81844a(final int i, final boolean z) {
        m81843a();
        if (this.f74364c) {
            if (i == 1 || i == 2 || i == 4 || i == 8 || i == 16) {
                C23709d.m81684b("NCD", new Runnable() { // from class: com.uc.webview.internal.setup.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C23770c c23770c = C23770c.this;
                        int i2 = i;
                        boolean z2 = z;
                        synchronized (c23770c.f74363b) {
                            try {
                                if (c23770c.f74366e == null) {
                                    return;
                                }
                                int i3 = c23770c.f74363b.get();
                                StringBuilder sb = new StringBuilder("onInitNative");
                                sb.append(z2 ? UTConstant.Args.UT_SUCCESS_F : "S");
                                sb.append(ResponseProtocolType.COMMENT);
                                String string = sb.toString();
                                Log.m81515d("NCD", string + i2 + ", now:" + i3);
                                boolean z3 = (i3 & i2) != 0;
                                if (z2) {
                                    if (!z3) {
                                        Log.m81515d("NCD", string + "invalid");
                                        return;
                                    }
                                    c23770c.f74363b.set(i2 ^ i3);
                                    if (c23770c.m81848d() && !c23770c.f74365d) {
                                        a aVar = c23770c.f74366e;
                                        Log.m81515d("NCD", "CFlag: fin");
                                        C23700d.m81649c("NCD-f", aVar.f74374a);
                                    }
                                } else {
                                    if (z3) {
                                        Log.m81515d("NCD", string + "repeat");
                                        return;
                                    }
                                    c23770c.f74363b.set(i2 | i3);
                                    if (!c23770c.m81848d()) {
                                        a aVar2 = c23770c.f74366e;
                                        Log.m81515d("NCD", "CFlag: sta");
                                        C23700d.m81647b("NCD-s", aVar2.f74374a);
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m81845a(String str) {
        try {
            m81843a();
            Log.m81515d("NCD", "PFlag: process crashed on ".concat(String.valueOf(str)));
            if (this.f74364c && m81842b(str)) {
                if (this.f74369h == null) {
                    this.f74369h = new b(this, (byte) 0);
                }
                b bVar = this.f74369h;
                bVar.f74378a.incrementAndGet();
                bVar.f74380c = bVar.f74379b.m81553a();
                String str2 = "count:" + bVar.f74378a.get() + ", " + bVar.f74380c;
                Log.m81515d("NCD", "PFlag: crashed ".concat(String.valueOf(str2)));
                C23688b.m81545a("ucbsNCDProc", str2);
                b bVar2 = this.f74369h;
                if (bVar2.f74378a.get() < 4 || bVar2.f74380c > 60000) {
                    if (this.f74369h.f74380c > 60000) {
                    }
                }
                Log.m81521w("NCD", "PFlag: maybe damaged");
                C23688b.m81545a("ucbsProcNativeMaybeDamaged", "crashedCnt:" + this.f74369h.f74378a.get() + ", crashedInterval:" + this.f74369h.f74380c);
                C23808l c23808lM82224g = this.f74362a.m82224g();
                if (c23808lM82224g != null) {
                    C23817d.m82283b(c23808lM82224g);
                }
                Log.m81515d("NCD", "PFlag: reset");
                this.f74369h = null;
            }
        } finally {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81841a(File file) {
        try {
            if (CoreType.CORE_THICK != CoreType.Type) {
                return false;
            }
            if (file != null) {
                return EnvInfo.m81484d().startsWith(file.getAbsolutePath());
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m81848d() {
        return this.f74363b.get() == 0;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m81842b(String str) {
        return !TextUtils.isEmpty(str) && str.contains("webviewuc");
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.c$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {

        /* JADX INFO: renamed from: a */
        final File f74374a;

        /* JADX INFO: renamed from: b */
        private final String f74375b;

        /* JADX INFO: renamed from: c */
        private final int f74376c;

        /* JADX INFO: renamed from: d */
        private final File f74377d;

        public a(File file) {
            this.f74377d = file;
            String strM81606b = PathUtils.m81606b();
            this.f74375b = strM81606b;
            int iM81849a = m81849a(strM81606b);
            File fileM81850a = m81850a(strM81606b, iM81849a);
            String str = "index:" + String.valueOf(iM81849a);
            if (fileM81850a.exists() && fileM81850a.lastModified() + C12930bg.f54279s < System.currentTimeMillis()) {
                Log.m81515d("NCD", "CFlag: expired and reset");
                str = str + ", expired";
                m81852b();
                iM81849a = 1;
                fileM81850a = m81850a(strM81606b, 1);
            }
            this.f74376c = iM81849a;
            this.f74374a = fileM81850a;
            Log.m81515d("NCD", "CFlag: " + fileM81850a.getAbsolutePath());
            C23688b.m81545a("ucbsNCDFlag", str);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m81851a() {
            return this.f74376c > 3;
        }

        /* JADX INFO: renamed from: b */
        public final void m81852b() {
            Log.m81515d("NCD", "CFlag: clear");
            for (int i = 1; i <= 3; i++) {
                C23700d.m81649c("NCD-c", m81850a(this.f74375b, i));
            }
        }

        /* JADX INFO: renamed from: a */
        private int m81849a(String str) {
            for (int i = 1; i <= 3; i++) {
                if (!m81850a(str, i).exists()) {
                    return i;
                }
            }
            return 4;
        }

        /* JADX INFO: renamed from: a */
        private File m81850a(String str, int i) {
            return new File(this.f74377d, str + "_" + String.valueOf(i));
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.c$b */
    /* JADX INFO: compiled from: U4Source */
    public class b {

        /* JADX INFO: renamed from: a */
        final AtomicInteger f74378a;

        /* JADX INFO: renamed from: b */
        final C23689c f74379b;

        /* JADX INFO: renamed from: c */
        long f74380c;

        private b() {
            this.f74378a = new AtomicInteger(0);
            this.f74379b = new C23689c();
            this.f74380c = 0L;
        }

        public /* synthetic */ b(C23770c c23770c, byte b) {
            this();
        }
    }
}
