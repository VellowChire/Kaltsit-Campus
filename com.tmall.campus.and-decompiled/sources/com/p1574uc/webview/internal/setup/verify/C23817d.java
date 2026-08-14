package com.p1574uc.webview.internal.setup.verify;

import android.content.Context;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.ErrorCode;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.p1576io.C23699c;
import com.p1574uc.webview.base.p1576io.C23700d;
import com.p1574uc.webview.base.p1576io.PathUtils;
import com.p1574uc.webview.base.timing.C23712a;
import com.p1574uc.webview.base.timing.StartupTimingKeys;
import com.p1574uc.webview.base.timing.TraceEvent;
import com.p1574uc.webview.export.Build;
import com.p1574uc.webview.internal.interfaces.IStartupController;
import com.p1574uc.webview.internal.setup.C23808l;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.verify.d */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23817d {

    /* JADX INFO: renamed from: a */
    private static final HashMap<String, Object> f74808a = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public static boolean m82279a(int i) {
        return i == 0;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m82284b(int i) {
        return 2 == i;
    }

    /* JADX INFO: renamed from: a */
    public static void m82278a(String[] strArr, boolean z) {
        TraceEvent traceEventScoped = TraceEvent.scoped(StartupTimingKeys.CHECK_COMPATIABLE);
        try {
            IStartupController iStartupController = IStartupController.Instance.get();
            if (!z) {
                if (!EnvInfo.m81488h()) {
                    ErrorCode.COMPATIABLE_NOT_SUPPORT_ARCH.report(EnvInfo.m81489i());
                }
                iStartupController.checkCompatiable(Build.Version.NAME, Build.Version.SUPPORT_U4_MIN);
            }
            iStartupController.checkAuthorization(EnvInfo.getContext(), strArr);
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
        } catch (Throwable th) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m82274a(Context context, File file, File file2) {
        m82276a(context, file, file2, 1, true);
    }

    /* JADX INFO: renamed from: a */
    public static void m82275a(Context context, File file, File file2, int i) {
        m82276a(context, file, file2, i, false);
    }

    /* JADX INFO: renamed from: a */
    private static void m82276a(Context context, File file, File file2, int i, boolean z) {
        boolean zM82264a;
        synchronized (m82273a(file)) {
            try {
                if (i == 0) {
                    Log.m81515d("Verifier", "checkDex disabled");
                    return;
                }
                TraceEvent traceEventScoped = TraceEvent.scoped(StartupTimingKeys.CHECK_DEX_VALIDITY);
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    a aVar = new a(file2, m82284b(i));
                    boolean zM82286a = aVar.m82286a();
                    if (!zM82286a) {
                        zM82264a = z ? true : C23816c.m82264a(context, file2.getAbsolutePath());
                        aVar.m82285a(zM82264a);
                    } else {
                        C23712a.m81691a(StartupTimingKeys.CHECK_DEX_VALIDITY_QUICK, 1L);
                        zM82264a = zM82286a;
                    }
                    StringBuilder sb = new StringBuilder("checkDex ");
                    sb.append(zM82264a ? "success" : "failed");
                    sb.append(", cost:");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb.append(" [");
                    sb.append(file2.getAbsolutePath());
                    sb.append("] hitQuick:");
                    sb.append(zM82286a);
                    Log.m81519i("Verifier", sb.toString());
                    if (!zM82264a) {
                        ErrorCode.VERIFY_DEX_FAILED.report();
                    }
                    if (traceEventScoped != null) {
                        traceEventScoped.close();
                    }
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m82281a(File file, File file2, int i, ClassLoader classLoader, Object[] objArr) {
        return m82282a(file, PathUtils.getDirCoreLib(file), file2, i, classLoader, false, true, objArr);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m82280a(File file, File file2, int i, ClassLoader classLoader, boolean z) {
        return m82282a(file, file2, null, i, classLoader, z, false, null);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m82282a(File file, File file2, File file3, int i, ClassLoader classLoader, boolean z, boolean z2, Object[] objArr) {
        a aVar;
        boolean zM82263a;
        synchronized (m82273a(file)) {
            try {
                if (i == 0) {
                    Log.m81515d("Verifier", "checkLib disabled");
                    return true;
                }
                TraceEvent traceEventScoped = TraceEvent.scoped(StartupTimingKeys.CHECK_LIB_VALIDITY);
                String str = null;
                if (file3 == null) {
                    try {
                        aVar = new a(PathUtils.getFileCoreLib(file2), m82284b(i));
                    } finally {
                    }
                } else {
                    aVar = null;
                }
                boolean zM82286a = aVar != null ? aVar.m82286a() : false;
                if (zM82286a && !z2) {
                    C23699c c23699cM81604b = file != null ? PathUtils.m81604b(file) : null;
                    if (c23699cM81604b == null || !c23699cM81604b.m81632c()) {
                        Log.m81515d("Verifier", "checkLibFull: no wvFlag");
                        zM82286a = false;
                    } else {
                        c23699cM81604b.m81631b();
                    }
                }
                if (!zM82286a) {
                    if (objArr == null) {
                        objArr = new Object[2];
                    }
                    zM82263a = C23815b.m82263a(file2, file3, classLoader, z, objArr);
                    if (aVar != null) {
                        aVar.m82285a(zM82263a);
                    }
                } else {
                    C23712a.m81691a(StartupTimingKeys.CHECK_LIB_VALIDITY_QUICK, 1L);
                    zM82263a = zM82286a;
                }
                StringBuilder sb = new StringBuilder("checkLib ");
                sb.append(zM82263a ? "success" : "failed");
                sb.append(" [");
                sb.append(file2.getAbsolutePath());
                sb.append("] hitQuick:");
                sb.append(zM82286a);
                Log.m81519i("Verifier", sb.toString());
                if (!zM82263a) {
                    if (objArr != null && objArr.length > 0 && objArr[0] != null) {
                        str = "vrfError=" + String.valueOf(objArr[0]);
                    }
                    ErrorCode.VERIFY_LIB_FAILED.report(str);
                }
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                }
                return zM82263a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m82277a(C23808l c23808l) {
        if (c23808l == null || c23808l.m82180j()) {
            return;
        }
        Log.m81515d("Verifier", "clearFlags");
        if (c23808l.m82192v() != null) {
            c23808l.m82192v().m81631b();
        }
        File fileM82187q = c23808l.m82187q();
        if (fileM82187q != null) {
            new a(fileM82187q, true).m82287b();
        }
        new a(c23808l.m82190t(), true).m82287b();
    }

    /* JADX INFO: renamed from: b */
    public static void m82283b(C23808l c23808l) {
        Log.m81515d("Verifier", "forceVerify");
        m82277a(c23808l);
        GlobalSettings.set(166, 2);
    }

    /* JADX INFO: renamed from: a */
    public static int m82272a() {
        return GlobalSettings.getIntValue(166);
    }

    /* JADX INFO: renamed from: a */
    private static Object m82273a(File file) {
        Object obj;
        HashMap<String, Object> map = f74808a;
        synchronized (map) {
            try {
                String absolutePath = file.getAbsolutePath();
                obj = map.get(absolutePath);
                if (obj == null) {
                    obj = new Object();
                    map.put(absolutePath, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.verify.d$a */
    /* JADX INFO: compiled from: U4Source */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final File f74809a;

        /* JADX INFO: renamed from: b */
        private final boolean f74810b;

        public a(File file, boolean z) {
            if (file.exists()) {
                this.f74809a = new File(file.isDirectory() ? file : new File(file.getParent()), ".qf" + PathUtils.generateName(file));
                this.f74810b = z;
            } else {
                this.f74809a = null;
                this.f74810b = true;
            }
            StringBuilder sb = new StringBuilder("file:");
            sb.append(file.getPath());
            sb.append(", flag:");
            File file2 = this.f74809a;
            sb.append(file2 != null ? file2.getPath() : "null");
            sb.append(", exists:");
            File file3 = this.f74809a;
            sb.append(file3 != null ? Boolean.valueOf(file3.exists()) : "null");
            sb.append(", ignore:");
            sb.append(this.f74810b);
            Log.m81519i("Qchk", sb.toString());
        }

        /* JADX INFO: renamed from: a */
        public final boolean m82286a() {
            File file;
            if (this.f74810b || (file = this.f74809a) == null) {
                return false;
            }
            return file.exists();
        }

        /* JADX INFO: renamed from: a */
        public final void m82285a(boolean z) {
            File file = this.f74809a;
            if (file == null) {
                return;
            }
            C23700d.m81649c("Qchk-sv", file);
            if (z) {
                C23700d.m81647b("Qchk-sv", this.f74809a);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m82287b() {
            File file = this.f74809a;
            if (file == null) {
                return;
            }
            C23700d.m81649c("Qchk-cl", file);
        }
    }
}
