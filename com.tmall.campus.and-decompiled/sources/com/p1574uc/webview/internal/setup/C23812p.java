package com.p1574uc.webview.internal.setup;

import android.content.Context;
import com.p1574uc.webview.base.C23693f;
import com.p1574uc.webview.base.C23696i;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.timing.C23712a;
import com.p1574uc.webview.base.timing.StartupTimingKeys;
import com.p1574uc.webview.base.timing.TraceEvent;
import com.p1574uc.webview.internal.interfaces.IStartupController;
import com.p1574uc.webview.internal.setup.C23770c;
import com.p1574uc.webview.internal.setup.verify.C23817d;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.p */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class C23812p {

    /* JADX INFO: renamed from: a */
    final AtomicBoolean f74787a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    final AtomicBoolean f74788b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    b f74789c;

    /* JADX INFO: renamed from: d */
    private final C23811o f74790d;

    /* JADX INFO: renamed from: e */
    private HashMap<Integer, a> f74791e;

    public C23812p(C23811o c23811o) {
        this.f74790d = c23811o;
    }

    /* JADX INFO: renamed from: a */
    public final ClassLoader m82232a(File file) {
        if (file == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (a.f74792a) {
            try {
                String absolutePath = file.getAbsolutePath();
                int iHashCode = absolutePath.hashCode();
                HashMap<Integer, a> map = this.f74791e;
                a aVar = map != null ? map.get(Integer.valueOf(iHashCode)) : null;
                if (aVar == null) {
                    Log.m81515d("Setup.prl", "no dex preload for ".concat(absolutePath));
                    return null;
                }
                aVar.f74799d = jCurrentTimeMillis;
                if (aVar.f74800e > 0) {
                    aVar.m82239d();
                }
                ClassLoader classLoader = aVar.f74794c;
                this.f74791e.remove(Integer.valueOf(iHashCode));
                Log.m81515d("Setup.prl", "csLoader:".concat(String.valueOf(classLoader)));
                C23712a.m81691a(StartupTimingKeys.USE_PRELOAD_CORE_DEX, classLoader != null ? 1L : 0L);
                return classLoader;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m82235b(File file) {
        if (file == null) {
            return;
        }
        synchronized (a.f74792a) {
            try {
                if (this.f74791e == null) {
                    return;
                }
                String absolutePath = file.getAbsolutePath();
                Log.m81515d("Setup.prl", " removeLoader:".concat(String.valueOf(absolutePath)));
                this.f74791e.remove(Integer.valueOf(absolutePath.hashCode()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final ClassLoader m82231a(C23808l c23808l, int i, Object[] objArr) {
        return m82230a(EnvInfo.getContext(), c23808l, i, objArr);
    }

    /* JADX INFO: renamed from: a */
    public final ClassLoader m82230a(Context context, C23808l c23808l, int i, Object[] objArr) {
        if (this.f74787a.get() && c23808l != null && c23808l.m82169a(this.f74790d.m82224g())) {
            Log.m81515d("Setup.prl", "loadDex: use running");
            return this.f74790d.m82225h();
        }
        ClassLoader classLoader = C23812p.class.getClassLoader();
        if (c23808l.m82183m()) {
            Log.m81515d("Setup.prl", "loadDex: thick");
            return classLoader;
        }
        File fileM82187q = c23808l.m82187q();
        byte b2 = 0;
        ClassLoader classLoaderM81592a = null;
        if (fileM82187q == null || !fileM82187q.exists()) {
            if (objArr != null && objArr.length > 0) {
                objArr[0] = 8;
            }
            return null;
        }
        synchronized (a.f74792a) {
            try {
                int iHashCode = fileM82187q.getAbsolutePath().hashCode();
                HashMap<Integer, a> map = this.f74791e;
                a aVar = map != null ? map.get(Integer.valueOf(iHashCode)) : null;
                if (aVar != null) {
                    Log.m81515d("Setup.prl", "loadDex: repeat for " + aVar.f74794c);
                    return aVar.f74794c;
                }
                a aVar2 = new a(b2);
                aVar2.f74800e = System.currentTimeMillis();
                try {
                    TraceEvent traceEventScoped = TraceEvent.scoped("Setup.prl.dex");
                    try {
                        C23817d.m82275a(context, c23808l.m82191u(), fileM82187q, i);
                        fileM82187q = c23808l.m82163C();
                        Log.m81519i("Setup.prl", "loadDex:" + fileM82187q.getAbsolutePath());
                        classLoaderM81592a = C23696i.m81592a(fileM82187q, c23808l.m82188r(), c23808l.m82189s(), classLoader);
                        m82227a(classLoaderM81592a);
                        if (traceEventScoped != null) {
                            traceEventScoped.close();
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    Log.m81522w("Setup.prl", "loadDex failed", th);
                    if (objArr != null) {
                        if (objArr.length > 0) {
                            objArr[0] = 8;
                        }
                        if (objArr.length >= 2) {
                            objArr[1] = th;
                        }
                    }
                }
                if (classLoaderM81592a != null) {
                    aVar2.f74793b = fileM82187q;
                    aVar2.f74794c = classLoaderM81592a;
                    if (this.f74791e == null) {
                        this.f74791e = new HashMap<>();
                    }
                    this.f74791e.put(Integer.valueOf(iHashCode), aVar2);
                    Log.m81515d("Setup.prl", "loadDex: ok for " + aVar2.f74794c);
                    aVar2.m82238c();
                }
                return classLoaderM81592a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m82233a(Context context, File file) {
        TraceEvent traceEventScoped;
        File fileM82189s;
        HashMap<Integer, a> map;
        a aVar;
        if (this.f74788b.get()) {
            return true;
        }
        synchronized (b.f74795a) {
            C23808l c23808l = null;
            try {
                m82228a((C23808l) null, false);
                b bVar = this.f74789c;
                int i = bVar.f74796b;
                if (i != 1 && i != 2) {
                    C23808l c23808lM82234b = m82234b(context, file);
                    if (c23808lM82234b == null) {
                        m82228a(c23808lM82234b, true);
                        return false;
                    }
                    try {
                        ClassLoader classLoaderCoreClassLoader = c23808lM82234b.coreClassLoader();
                        if (classLoaderCoreClassLoader == null) {
                            synchronized (a.f74792a) {
                                try {
                                    File fileM82187q = c23808lM82234b.m82187q();
                                    if (fileM82187q != null && (map = this.f74791e) != null && (aVar = map.get(Integer.valueOf(fileM82187q.getAbsolutePath().hashCode()))) != null) {
                                        classLoaderCoreClassLoader = aVar.f74794c;
                                    }
                                } finally {
                                }
                            }
                        }
                        if (classLoaderCoreClassLoader == null) {
                            this.f74789c.f74796b = 3;
                            m82228a(c23808lM82234b, true);
                            return false;
                        }
                        if (!m82229a(c23808lM82234b, classLoaderCoreClassLoader)) {
                            m82228a(c23808lM82234b, true);
                            return false;
                        }
                        try {
                            traceEventScoped = TraceEvent.scoped("Setup.prl.lib");
                            try {
                                fileM82189s = c23808lM82234b.m82189s();
                            } finally {
                            }
                        } catch (Throwable th) {
                            Log.m81522w("Setup.prl", "loadLib failed", th);
                        }
                        if (!((Boolean) C23693f.m81558a(null, m82227a(classLoaderCoreClassLoader), "preloadSo", new Class[]{String.class}, new Object[]{fileM82189s != null ? fileM82189s.getAbsolutePath() : null})).booleanValue()) {
                            if (traceEventScoped != null) {
                                traceEventScoped.close();
                            }
                            this.f74789c.f74796b = 6;
                            m82228a(c23808lM82234b, true);
                            return false;
                        }
                        b bVar2 = this.f74789c;
                        bVar2.f74796b = 1;
                        bVar2.f74797c = fileM82189s;
                        if (traceEventScoped != null) {
                            traceEventScoped.close();
                        }
                        m82228a(c23808lM82234b, true);
                        return true;
                        Log.m81522w("Setup.prl", "loadLib failed", th);
                        this.f74789c.f74796b = 6;
                        m82228a(c23808lM82234b, true);
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        c23808l = c23808lM82234b;
                        m82228a(c23808l, true);
                        throw th;
                    }
                }
                bVar.f74796b = 2;
                m82228a((C23808l) null, true);
                return true;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (com.p1574uc.webview.internal.setup.verify.C23817d.m82280a(r4.m82191u(), r4.m82189s(), 1, r5, false) == false) goto L15;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m82229a(C23808l c23808l, ClassLoader classLoader) {
        File fileM82191u = c23808l.m82191u();
        if (fileM82191u != null && GlobalSettings.getBoolValue(85) && new C23770c.a(fileM82191u).m81851a()) {
            this.f74789c.f74796b = 4;
            return false;
        }
        if (!c23808l.m82181k()) {
        }
        return true;
        this.f74789c.f74796b = 5;
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m82228a(C23808l c23808l, boolean z) {
        this.f74790d.m82220a(16, z);
        if (this.f74789c == null) {
            this.f74789c = new b((byte) 0);
        }
        if (z) {
            Log.m81515d("Setup.prl", "onLoadLibFinish rci:" + c23808l.m82171b() + ", status:" + this.f74789c.f74796b);
            this.f74789c.m82238c();
            C23712a.m81691a(StartupTimingKeys.USE_PRELOAD_CORE_SO, (long) this.f74789c.f74796b);
            return;
        }
        this.f74789c.f74800e = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    private static Class m82227a(ClassLoader classLoader) {
        try {
            return Class.forName(IStartupController.CORE_CLASS_STARTUP_CONTROLLER, true, classLoader);
        } catch (Throwable th) {
            Log.m81522w("Setup.prl", "entryFailed", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C23808l m82234b(Context context, File file) {
        C23808l c23808lM82224g = this.f74790d.m82224g();
        if (c23808lM82224g == null) {
            C23810n c23810nM82200a = C23810n.m82200a();
            c23810nM82200a.f74759c = context.getApplicationContext();
            if (file != null) {
                if (file.isFile()) {
                    c23810nM82200a.f74761e = file;
                } else if (file.isDirectory()) {
                    c23810nM82200a.f74763g = file;
                }
            }
            c23808lM82224g = C23809m.m82198a(c23810nM82200a).f74750a;
        }
        StringBuilder sb = new StringBuilder("maybeRci:");
        sb.append(c23808lM82224g != null ? c23808lM82224g.m82171b() : "null");
        sb.append(", target:");
        sb.append(file);
        Log.m81515d("Setup.prl", sb.toString());
        return c23808lM82224g;
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.p$c */
    /* JADX INFO: compiled from: U4Source */
    public static abstract class c {

        /* JADX INFO: renamed from: a */
        private long f74798a;

        /* JADX INFO: renamed from: d */
        long f74799d;

        /* JADX INFO: renamed from: e */
        long f74800e;

        /* JADX INFO: renamed from: a */
        public abstract int mo82236a();

        /* JADX INFO: renamed from: b */
        public abstract int mo82237b();

        private c() {
            this.f74799d = 0L;
            this.f74800e = 0L;
            this.f74798a = 0L;
        }

        public /* synthetic */ c(byte b) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public final void m82238c() {
            this.f74798a = System.currentTimeMillis();
            if (this.f74799d > 0) {
                m82239d();
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m82239d() {
            if (this.f74799d <= 0) {
                return;
            }
            C23712a.m81691a(mo82236a(), this.f74799d - this.f74800e);
            C23712a.m81691a(mo82237b(), this.f74798a - this.f74799d);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.p$a */
    /* JADX INFO: compiled from: U4Source */
    public static final class a extends c {

        /* JADX INFO: renamed from: a */
        public static final Object f74792a = new Object();

        /* JADX INFO: renamed from: b */
        public File f74793b;

        /* JADX INFO: renamed from: c */
        public ClassLoader f74794c;

        @Override // com.p1574uc.webview.internal.setup.C23812p.c
        /* JADX INFO: renamed from: a */
        public final int mo82236a() {
            return StartupTimingKeys.PRELOAD_CORE_DEX_LEAD_TIME;
        }

        @Override // com.p1574uc.webview.internal.setup.C23812p.c
        /* JADX INFO: renamed from: b */
        public final int mo82237b() {
            return StartupTimingKeys.PRELOAD_CORE_DEX_WAIT_TIME;
        }

        private a() {
            super((byte) 0);
            this.f74793b = null;
            this.f74794c = null;
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.p$b */
    /* JADX INFO: compiled from: U4Source */
    public static final class b extends c {

        /* JADX INFO: renamed from: a */
        public static final Object f74795a = new Object();

        /* JADX INFO: renamed from: b */
        public int f74796b;

        /* JADX INFO: renamed from: c */
        public File f74797c;

        @Override // com.p1574uc.webview.internal.setup.C23812p.c
        /* JADX INFO: renamed from: a */
        public final int mo82236a() {
            return StartupTimingKeys.PRELOAD_CORE_LIB_LEAD_TIME;
        }

        @Override // com.p1574uc.webview.internal.setup.C23812p.c
        /* JADX INFO: renamed from: b */
        public final int mo82237b() {
            return StartupTimingKeys.PRELOAD_CORE_LIB_WAIT_TIME;
        }

        private b() {
            super((byte) 0);
            this.f74796b = 0;
            this.f74797c = null;
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }
}
