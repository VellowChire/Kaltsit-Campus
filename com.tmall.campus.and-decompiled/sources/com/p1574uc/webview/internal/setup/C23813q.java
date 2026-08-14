package com.p1574uc.webview.internal.setup;

import com.p1574uc.webview.base.C23695h;
import com.p1574uc.webview.base.C23696i;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.ErrorCode;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.p1576io.C23699c;
import com.p1574uc.webview.base.p1576io.PathUtils;
import com.p1574uc.webview.export.extension.ICoreVersion;
import com.p1574uc.webview.internal.C23765d;
import com.p1574uc.webview.internal.interfaces.IStartupController;
import com.p1574uc.webview.internal.setup.component.C23776f;
import com.p1574uc.webview.internal.setup.component.C23778h;
import com.p1574uc.webview.internal.setup.component.InterfaceC23791u;
import com.p1574uc.webview.internal.setup.verify.C23817d;
import java.io.File;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.q */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23813q {

    /* JADX INFO: renamed from: a */
    static File f74801a;

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.q$c */
    /* JADX INFO: compiled from: U4Source */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public static final InterfaceC23791u f74804a = new d(0);
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.q$b */
    /* JADX INFO: compiled from: U4Source */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final int f74803a;

        static {
            int iM81793a = C23765d.m81793a("debug.uc.patch.mode", -1);
            if (iM81793a == -1) {
                iM81793a = GlobalSettings.get(162, 0);
            }
            f74803a = iM81793a;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.q$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static int f74802a = C23695h.m81583d("uc.expect.feature");

        /* JADX INFO: renamed from: a */
        public static void m82240a(int i) {
            f74802a = i;
            C23695h.a aVarM81572a = C23695h.m81572a();
            if (aVarM81572a != null) {
                aVarM81572a.mo81587a("uc.expect.feature", i).mo81591a();
            }
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.q$d */
    /* JADX INFO: compiled from: U4Source */
    public static class d implements InterfaceC23791u {
        private d() {
        }

        public /* synthetic */ d(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.setup.component.InterfaceC23791u
        /* JADX INFO: renamed from: a */
        public final boolean mo82030a(C23776f c23776f) {
            C23699c c23699cM81608c = PathUtils.m81608c(mo82031b(c23776f));
            return c23699cM81608c != null && c23699cM81608c.m81632c();
        }

        @Override // com.p1574uc.webview.internal.setup.component.InterfaceC23791u
        /* JADX INFO: renamed from: b */
        public final File mo82031b(C23776f c23776f) {
            return new File(PathUtils.m81612e(EnvInfo.getContext()), PathUtils.m81607b(c23776f.m81915d()));
        }

        @Override // com.p1574uc.webview.internal.setup.component.InterfaceC23791u
        /* JADX INFO: renamed from: a */
        public final File mo82029a() {
            return C23813q.f74801a;
        }

        @Override // com.p1574uc.webview.internal.setup.component.InterfaceC23791u
        /* JADX INFO: renamed from: a */
        public final ICoreVersion mo82028a(String str, String str2, String str3) throws UCKnownException {
            ICoreVersion iCoreVersionCoreVersion;
            try {
                C23808l c23808lM82158a = C23808l.m82158a(C23810n.m82202a(false, new File(str3), 2));
                File fileM82191u = c23808lM82158a.m82191u();
                File fileM82189s = c23808lM82158a.m82189s();
                File fileM82187q = c23808lM82158a.m82187q();
                File fileM82188r = c23808lM82158a.m82188r();
                ClassLoader classLoader = C23811o.class.getClassLoader();
                C23817d.m82274a(EnvInfo.getContext(), fileM82191u, fileM82187q);
                ClassLoader classLoaderM81592a = C23696i.m81592a(fileM82187q, fileM82188r, fileM82189s, classLoader);
                Class.forName(IStartupController.CORE_CLASS_STARTUP_CONTROLLER, true, classLoaderM81592a);
                c23808lM82158a.f74721A = classLoaderM81592a;
                C23817d.m82280a(fileM82191u, fileM82189s, 1, classLoaderM81592a, false);
                c23808lM82158a.m82167a(c23808lM82158a.coreClassLoader());
                iCoreVersionCoreVersion = c23808lM82158a.coreVersion();
                C23805i.m82127a(EnvInfo.getContext(), c23808lM82158a);
                C23699c c23699cM81608c = PathUtils.m81608c(c23808lM82158a.m82191u());
                if (c23699cM81608c != null) {
                    c23699cM81608c.m81630a();
                }
                if (iCoreVersionCoreVersion != null) {
                    C23778h.m81926b("U4Patch", "checkCompa initVer:" + str + ", initSeq:" + str2 + ", realVer:" + iCoreVersionCoreVersion.version() + ", realSeq:" + iCoreVersionCoreVersion.buildTimestamp());
                }
            } catch (Throwable th) {
                th = th;
            }
            if (iCoreVersionCoreVersion != null) {
                return iCoreVersionCoreVersion;
            }
            th = null;
            if (th == null) {
                th = new Throwable();
            }
            if (th instanceof UCKnownException) {
                throw ((UCKnownException) th);
            }
            throw new UCKnownException(ErrorCode.INIT_CORE_ENGINE_FAILED, "checkU4Compatible", th);
        }
    }
}
