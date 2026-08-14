package com.p1574uc.webview.internal.setup;

import android.content.Context;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1574uc.webview.base.C23688b;
import com.p1574uc.webview.base.C23693f;
import com.p1574uc.webview.base.C23696i;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.ErrorCode;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.p1576io.C23700d;
import com.p1574uc.webview.base.p1576io.PathUtils;
import com.p1574uc.webview.base.task.AbstractCallableC23708c;
import com.p1574uc.webview.base.task.C23709d;
import com.p1574uc.webview.base.timing.StartupTimingKeys;
import com.p1574uc.webview.base.timing.TraceEvent;
import com.p1574uc.webview.export.Build;
import com.p1574uc.webview.export.extension.ICoreVersion;
import com.p1574uc.webview.export.extension.IRunningCoreInfo;
import com.p1574uc.webview.internal.C23763b;
import com.p1574uc.webview.internal.C23766e;
import com.p1574uc.webview.internal.interfaces.IStartupController;
import com.p1574uc.webview.internal.setup.C23809m;
import com.p1574uc.webview.internal.setup.C23812p;
import com.p1574uc.webview.internal.setup.verify.C23817d;
import java.io.File;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.o */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class C23811o {

    /* JADX INFO: renamed from: c */
    static final /* synthetic */ boolean f74769c = true;

    /* JADX INFO: renamed from: a */
    public final C23804h f74770a = new C23804h();

    /* JADX INFO: renamed from: d */
    private final Object f74772d = new Object();

    /* JADX INFO: renamed from: e */
    private ClassLoader f74773e = C23811o.class.getClassLoader();

    /* JADX INFO: renamed from: b */
    C23808l f74771b = null;

    /* JADX INFO: renamed from: f */
    private boolean f74774f = false;

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.o$a */
    /* JADX INFO: compiled from: U4Source */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final C23811o f74784a;

        /* JADX INFO: renamed from: b */
        public static final C23812p f74785b;

        /* JADX INFO: renamed from: c */
        public static final C23770c f74786c;

        static {
            C23811o c23811o = new C23811o();
            f74784a = c23811o;
            f74785b = new C23812p(c23811o);
            f74786c = new C23770c(c23811o);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C23811o m82213b() {
        return a.f74784a;
    }

    /* JADX INFO: renamed from: c */
    public static C23812p m82214c() {
        return a.f74785b;
    }

    /* JADX INFO: renamed from: d */
    public static C23770c m82215d() {
        return a.f74786c;
    }

    /* JADX INFO: renamed from: e */
    public static void m82216e() {
        EnvInfo.is64Bit();
        EnvInfo.m81488h();
        C23688b.m81543a();
        String str = String.format("%s_%s_%s", "5.18.9.0", "250804174347", "7bdaae014992cfe522776857b8286101c80f2e13");
        Log.rInfo("Setup.ctrl", "wk_ucCoreInterfaceVersion" + ResponseProtocolType.COMMENT + str);
        C23688b.m81545a("wk_ucCoreInterfaceVersion", str);
        a.f74786c.m81843a();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m82223f() {
        return this.f74770a.m82123a(32);
    }

    /* JADX INFO: renamed from: a */
    public final File m82218a(Context context, boolean z) {
        IRunningCoreInfo iRunningCoreInfoM82224g;
        C23805i c23805iM82126a;
        if (C23766e.m81803f() || z) {
            iRunningCoreInfoM82224g = IRunningCoreInfo.Instance.get();
        } else {
            iRunningCoreInfoM82224g = m82224g();
            if (iRunningCoreInfoM82224g == null && (c23805iM82126a = C23805i.m82126a(context)) != null && c23805iM82126a.f74678a) {
                iRunningCoreInfoM82224g = c23805iM82126a;
            }
        }
        if (iRunningCoreInfoM82224g == null) {
            return null;
        }
        return new File(iRunningCoreInfoM82224g.path());
    }

    /* JADX INFO: renamed from: a */
    public synchronized C23808l mo82154a(C23810n c23810n, C23809m.a aVar) {
        TraceEvent traceEventScoped;
        C23808l c23808l;
        traceEventScoped = TraceEvent.scoped(StartupTimingKeys.CREATE_RUNNING_CORE_INFO);
        try {
            synchronized (this) {
                try {
                    if (this.f74771b != null) {
                        ErrorCode.REPEAT_INITIALIZATION.report();
                    }
                    C23809m c23809m = new C23809m(c23810n, aVar, false);
                    C23808l c23808l2 = c23809m.f74750a;
                    this.f74771b = c23808l2;
                    this.f74774f = c23808l2.m82162B();
                    Log.m81515d("Setup.ctrl", "createCoreInfo reason:" + c23809m.f74751b + ", RCI: " + this.f74771b.m82171b());
                    c23808l = this.f74771b;
                } finally {
                }
            }
            return c23808l;
        } finally {
        }
        if (traceEventScoped != null) {
            traceEventScoped.close();
        }
        return c23808l;
    }

    /* JADX INFO: renamed from: g */
    public final C23808l m82224g() {
        C23808l c23808l;
        synchronized (this) {
            c23808l = this.f74771b;
        }
        return c23808l;
    }

    /* JADX INFO: renamed from: a */
    public void mo82155a() {
        this.f74770a.m82124a(32, "STARTED", false);
    }

    /* JADX INFO: renamed from: a */
    public boolean mo82156a(C23810n c23810n) {
        if (this.f74770a.m82123a(2048) || this.f74770a.m82123a(4096) || this.f74770a.m82123a(8192) || this.f74770a.m82123a(128)) {
            Log.m81521w("Setup.ctrl", "restStatus: not support for " + this.f74770a.f74666b.get());
            return false;
        }
        Log.m81515d("Setup.ctrl", "restStatus to STARTED");
        this.f74770a.f74666b.set(32);
        synchronized (this) {
            this.f74773e = null;
            this.f74774f = false;
            C23808l c23808lM82158a = C23808l.m82158a(c23810n);
            this.f74771b = c23808lM82158a;
            c23808lM82158a.m82161A();
            Log.m81519i("Setup.ctrl", "createReExtractCoreInfo: {\n" + this.f74771b.toString() + "\n}");
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final ClassLoader m82225h() {
        if (!this.f74770a.m82123a(128)) {
            Log.m81522w("Setup.ctrl", "getCoreCL maybe error because of not inited", new Throwable());
        }
        return this.f74773e;
    }

    /* JADX INFO: renamed from: i */
    public final IStartupController m82226i() {
        if (!this.f74770a.m82123a(128)) {
            Log.m81522w("Setup.ctrl", "getCoreCtrl maybe error because of not inited", new Throwable());
        }
        return IStartupController.Instance.get();
    }

    /* JADX INFO: renamed from: a */
    private static void m82211a(File file, File file2, File file3) {
        if (file != null) {
            GlobalSettings.set(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_BITRATE, file.getAbsolutePath());
            GlobalSettings.set(176, file2.getAbsolutePath());
        }
        GlobalSettings.set(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_PLAY_SPEED, file3 == null ? "" : file3.getAbsolutePath());
    }

    /* JADX INFO: renamed from: a */
    public final synchronized ClassLoader m82219a(C23808l c23808l) {
        String str;
        try {
            if (!this.f74770a.m82123a(128)) {
                final File fileM82187q = c23808l.m82187q();
                File fileM82188r = c23808l.m82188r();
                File fileM82189s = c23808l.m82189s();
                ClassLoader classLoader = C23811o.class.getClassLoader();
                AbstractCallableC23708c abstractCallableC23708cMo81668a = null;
                if (fileM82187q != null) {
                    boolean z = f74769c;
                    if (!z && !fileM82187q.exists()) {
                        throw new AssertionError();
                    }
                    str = "thin";
                    ClassLoader classLoaderM82232a = a.f74785b.m82232a(fileM82187q);
                    if (classLoaderM82232a != null) {
                        File fileM82163C = c23808l.m82163C();
                        this.f74773e = classLoaderM82232a;
                        m82211a(fileM82163C, fileM82188r, fileM82189s);
                        if (!z && this.f74770a.m82123a(64)) {
                            throw new AssertionError();
                        }
                        this.f74770a.m82124a(64, "DEX_VF", false);
                    } else {
                        final File fileM82191u = c23808l.m82191u();
                        if (!this.f74774f && !this.f74770a.m82123a(64)) {
                            final int iM82272a = C23817d.m82272a();
                            if (C23817d.m82279a(iM82272a)) {
                                Log.m81515d("Setup.ctrl", "vfDex disabled");
                            } else {
                                abstractCallableC23708cMo81668a = new AbstractCallableC23708c() { // from class: com.uc.webview.internal.setup.o.2
                                    @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c, java.util.concurrent.Callable
                                    public final /* synthetic */ AbstractCallableC23708c.c call() throws Exception {
                                        return super.call();
                                    }

                                    @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
                                    /* JADX INFO: renamed from: d */
                                    public final void mo81672d() {
                                        C23811o.m82208a(C23811o.this, fileM82191u, fileM82187q, iM82272a);
                                    }

                                    @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
                                    /* JADX INFO: renamed from: e */
                                    public final String mo81673e() {
                                        return "Setup.ctrl.vfDex";
                                    }
                                }.mo81668a();
                            }
                        }
                        File fileM82163C2 = c23808l.m82163C();
                        m82211a(fileM82163C2, fileM82188r, fileM82189s);
                        this.f74773e = C23696i.m81592a(fileM82163C2, fileM82188r, fileM82189s, classLoader);
                        m82207a(abstractCallableC23708cMo81668a);
                    }
                    this.f74771b.f74721A = this.f74773e;
                } else {
                    str = "thick";
                    this.f74773e = classLoader;
                    m82211a((File) null, (File) null, fileM82189s);
                }
                Log.rInfo("Setup.ctrl", str + ", loadCoreDex finished classLoader: " + this.f74773e);
            }
            if (this.f74770a.m82124a(128, "DEX_READY", false)) {
                a.f74785b.f74787a.set(true);
                C23693f.m81565a(this.f74773e);
                m82226i();
                C23709d.m81678a(new AbstractCallableC23708c() { // from class: com.uc.webview.internal.setup.o.1
                    @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
                    /* JADX INFO: renamed from: f */
                    public final int mo81674f() {
                        return StartupTimingKeys.INIT_CORE_FACTORY;
                    }

                    @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c, java.util.concurrent.Callable
                    public final /* synthetic */ AbstractCallableC23708c.c call() throws Exception {
                        return super.call();
                    }

                    @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
                    /* JADX INFO: renamed from: d */
                    public final void mo81672d() {
                        C23763b.m81779a();
                        C23811o.m82217j();
                    }

                    @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
                    /* JADX INFO: renamed from: e */
                    public final String mo81673e() {
                        return "dexReady";
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f74773e;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m82222a(C23808l c23808l, String[] strArr) {
        try {
            if (!this.f74770a.m82123a(2048)) {
                final File fileM82189s = c23808l.m82189s();
                String absolutePath = fileM82189s != null ? fileM82189s.getAbsolutePath() : "";
                C23812p c23812p = a.f74785b;
                if (fileM82189s != null) {
                    System.currentTimeMillis();
                    synchronized (C23812p.b.f74795a) {
                        try {
                            C23812p.b bVar = c23812p.f74789c;
                            if (bVar != null) {
                                int i = bVar.f74796b;
                                if (i != 2) {
                                    if (i == 1) {
                                        if (!fileM82189s.equals(bVar.f74797c)) {
                                            Log.m81517e("Setup.prl", "csLib unmatched libDir, now:" + fileM82189s + ", loaded:" + c23812p.f74789c.f74797c);
                                            ErrorCode.LOAD_NATIVE_LIB_NOT_MATCH_WITH_PRELOAD.report();
                                        }
                                    }
                                }
                            }
                        } finally {
                        }
                    }
                }
                final File fileM82191u = c23808l.m82191u();
                AbstractCallableC23708c abstractCallableC23708cMo81668a = null;
                if (!this.f74774f && !this.f74770a.m82123a(1024)) {
                    final int iM82272a = C23817d.m82272a();
                    if (C23817d.m82279a(iM82272a)) {
                        Log.m81515d("Setup.ctrl", "vfLib disabled");
                    } else {
                        abstractCallableC23708cMo81668a = new AbstractCallableC23708c() { // from class: com.uc.webview.internal.setup.o.3
                            @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c, java.util.concurrent.Callable
                            public final /* synthetic */ AbstractCallableC23708c.c call() throws Exception {
                                return super.call();
                            }

                            @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
                            /* JADX INFO: renamed from: d */
                            public final void mo81672d() {
                                C23811o c23811o = C23811o.this;
                                c23811o.m82210a(fileM82191u, fileM82189s, iM82272a, c23811o.m82225h());
                            }

                            @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
                            /* JADX INFO: renamed from: e */
                            public final String mo81673e() {
                                return "Setup.ctrl.vfLib";
                            }
                        }.mo81668a();
                    }
                }
                C23817d.m82278a(strArr, this.f74774f);
                m82207a(abstractCallableC23708cMo81668a);
                try {
                    try {
                        m82226i().initCoreEngine(EnvInfo.getContext());
                    } catch (UCKnownException e) {
                        if (!ErrorCode.LOAD_NATIVE_LIB_FAILED.equals(e)) {
                            Log.m81515d("Setup.ctrl", "initNL failed: other exception");
                            throw e;
                        }
                        if (this.f74774f) {
                            if (!C23700d.m81643a(c23808l.m82191u(), c23808l.m82183m())) {
                                Log.m81515d("Setup.ctrl", "initNL failed: maybe no files");
                                throw e;
                            }
                            try {
                                C23817d.m82280a(c23808l.m82191u(), c23808l.m82189s(), 2, c23808l.coreClassLoader(), true);
                            } catch (Throwable unused) {
                                Log.m81515d("Setup.ctrl", "initNL failed: size invalid");
                                C23817d.m82277a(c23808l);
                                ErrorCode.LOAD_NATIVE_LIB_FAILED_AND_FILE_INVALID.report(e);
                            }
                        }
                        try {
                            try {
                                Log.m81515d("Setup.ctrl", "initNL: retry");
                                m82226i().initCoreEngine(EnvInfo.getContext());
                            } catch (UCKnownException e2) {
                                Log.m81516d("Setup.ctrl", "initNL: retry failed", e2);
                                if (ErrorCode.LOAD_NATIVE_LIB_FAILED.equals(e2)) {
                                    C23817d.m82277a(c23808l);
                                }
                                throw e2;
                            }
                        } catch (Throwable th) {
                            Log.m81516d("Setup.ctrl", "initNL: retry failed", th);
                            ErrorCode.INIT_CORE_ENGINE_FAILED.report(th);
                        }
                    }
                } catch (Throwable th2) {
                    ErrorCode.INIT_CORE_ENGINE_FAILED.report(th2);
                }
                Log.m81519i("Setup.ctrl", "initCoreEngine finished path:".concat(String.valueOf(absolutePath)));
                if (this.f74770a.m82124a(2048, "ENGINE_INITED", false)) {
                    a.f74785b.f74788b.set(true);
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m82221a(C23808l c23808l, int i) {
        File fileM82191u = c23808l.m82191u();
        File fileM82189s = c23808l.m82189s();
        ClassLoader classLoaderM82231a = a.f74785b.m82231a(c23808l, i, null);
        if (classLoaderM82231a == null) {
            classLoaderM82231a = C23811o.class.getClassLoader();
        }
        c23808l.f74721A = classLoaderM82231a;
        Log.m81515d("Setup.ctrl", "preVerifyDexAndLib " + c23808l.toString());
        m82210a(fileM82191u, fileM82189s, i, classLoaderM82231a);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m82212a(File file, boolean z, Object[] objArr) {
        Log.m81515d("Setup.ctrl", "verifyCoreFiles target:" + file + ", forceVerify:" + z);
        if (file == null) {
            return false;
        }
        File fileM81611d = file.isFile() ? PathUtils.m81611d(file) : file;
        File file2 = file.isFile() ? file : null;
        boolean zExists = PathUtils.getFileCoreDex(fileM81611d).exists();
        boolean z2 = !zExists;
        Log.m81515d("Setup.ctrl", "verifyCoreFiles rootDir:" + fileM81611d + ", targetFile:" + file2);
        try {
            C23808l c23808lM82158a = C23808l.m82158a(C23810n.m82202a(z2, fileM81611d, 1));
            int i = z ? 2 : 1;
            ClassLoader classLoaderM82231a = a.f74785b.m82231a(c23808lM82158a, i, objArr);
            if (file.isFile() && file.equals(c23808lM82158a.m82187q())) {
                Log.m81521w("Setup.ctrl", "verifyCoreFiles dex is " + zExists);
                return (z2 || classLoaderM82231a == null) ? false : true;
            }
            return C23817d.m82281a(fileM81611d, file2, i, classLoaderM82231a, objArr);
        } catch (Throwable unused) {
            if (objArr != null && objArr.length > 0) {
                objArr[1] = 1;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m82210a(File file, File file2, int i, ClassLoader classLoader) {
        synchronized (this.f74772d) {
            try {
                if (this.f74770a.m82123a(1024)) {
                    Log.m81515d("Setup.ctrl", "verifyLib had finished");
                } else {
                    C23817d.m82280a(file, file2, i, classLoader, false);
                    this.f74770a.m82124a(1024, "LIB_VF", false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m82207a(AbstractCallableC23708c abstractCallableC23708c) {
        if (abstractCallableC23708c != null) {
            abstractCallableC23708c.m81670b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m82220a(int i, boolean z) {
        if (256 == i || 512 == i) {
            String str = "SCLF";
            if (512 == i) {
                str = "SCLFA";
            }
            this.f74770a.m82124a(i, str, true);
            return;
        }
        a.f74786c.m81844a(i, z);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m82217j() {
        ICoreVersion iCoreVersion = ICoreVersion.Instance.get();
        if (iCoreVersion != null) {
            Build.UCM_VERSION = iCoreVersion.version();
            Build.UCM_SUPPORT_SDK_MIN = iCoreVersion.minSupportVersion();
            Build.Version.API_LEVEL = iCoreVersion.apiLevel();
            Build.CORE_VERSION = iCoreVersion.version();
            Build.CORE_TIME = iCoreVersion.buildTimestamp();
            Log.m81515d("Setup.ctrl", "versionInfo {\n  ucbs: " + Build.Version.NAME + "_" + Build.TIME + "\n  impl: " + Build.UCM_VERSION + "_" + Build.CORE_TIME + "\n  apiLevel: " + Build.Version.API_LEVEL + "\n  minSupport: " + Build.UCM_SUPPORT_SDK_MIN + "\n}");
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m82208a(C23811o c23811o, File file, File file2, int i) {
        synchronized (c23811o.f74772d) {
            try {
                if (c23811o.f74770a.m82123a(64)) {
                    Log.m81515d("Setup.ctrl", "verifyDex had finished");
                } else {
                    C23817d.m82275a(EnvInfo.getContext(), file, file2, i);
                    c23811o.f74770a.m82124a(64, "DEX_VF", false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
