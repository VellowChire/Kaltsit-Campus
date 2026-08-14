package com.p1574uc.webview.internal.setup;

import android.text.TextUtils;
import com.p1574uc.webview.base.C23693f;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.ErrorCode;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.p1576io.C23699c;
import com.p1574uc.webview.base.p1576io.C23700d;
import com.p1574uc.webview.base.p1576io.PathUtils;
import com.p1574uc.webview.export.Build;
import com.p1574uc.webview.export.extension.ICoreVersion;
import com.p1574uc.webview.export.extension.IRunningCoreInfo;
import com.taobao.android.weex_framework.common.MUSConfig;
import java.io.File;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.l */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class C23808l extends IRunningCoreInfo {

    /* JADX INFO: renamed from: C */
    static final /* synthetic */ boolean f74720C = true;

    /* JADX INFO: renamed from: A */
    ClassLoader f74721A;

    /* JADX INFO: renamed from: B */
    public String f74722B;

    /* JADX INFO: renamed from: a */
    private ClassLoader f74723a;

    /* JADX INFO: renamed from: b */
    private IRunningCoreInfo.FailedInfo f74724b;

    /* JADX INFO: renamed from: d */
    protected boolean f74725d;

    /* JADX INFO: renamed from: e */
    protected int f74726e;

    /* JADX INFO: renamed from: f */
    protected int f74727f;

    /* JADX INFO: renamed from: g */
    protected boolean f74728g;

    /* JADX INFO: renamed from: h */
    protected boolean f74729h;

    /* JADX INFO: renamed from: i */
    protected boolean f74730i;

    /* JADX INFO: renamed from: j */
    protected boolean f74731j;

    /* JADX INFO: renamed from: k */
    protected File f74732k;

    /* JADX INFO: renamed from: l */
    protected File f74733l;

    /* JADX INFO: renamed from: m */
    protected File f74734m;

    /* JADX INFO: renamed from: n */
    protected File f74735n;

    /* JADX INFO: renamed from: o */
    protected File f74736o;

    /* JADX INFO: renamed from: p */
    protected C23699c f74737p;

    /* JADX INFO: renamed from: q */
    protected File f74738q;

    /* JADX INFO: renamed from: r */
    protected String f74739r;

    /* JADX INFO: renamed from: s */
    protected String f74740s;

    /* JADX INFO: renamed from: t */
    protected String f74741t;

    /* JADX INFO: renamed from: u */
    protected String f74742u;

    /* JADX INFO: renamed from: v */
    protected String f74743v;

    /* JADX INFO: renamed from: w */
    protected String f74744w;

    /* JADX INFO: renamed from: x */
    protected String f74745x;

    /* JADX INFO: renamed from: y */
    protected ICoreVersion f74746y;

    /* JADX INFO: renamed from: z */
    protected boolean f74747z;

    /* JADX INFO: renamed from: a */
    public static C23808l m82158a(C23810n c23810n) {
        return new C23808l(c23810n);
    }

    /* JADX INFO: renamed from: a */
    public static C23808l m82157a(UCKnownException uCKnownException) {
        return new C23808l().m82170b(uCKnownException);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m82160a(File file) {
        if (file != null) {
            return PathUtils.m81597a(file).m81632c();
        }
        return false;
    }

    public C23808l() {
        this.f74740s = Build.CORE_VERSION;
        this.f74741t = Build.CORE_TIME;
        this.f74724b = null;
        this.f74722B = null;
    }

    private C23808l(C23810n c23810n) {
        this.f74740s = Build.CORE_VERSION;
        this.f74741t = Build.CORE_TIME;
        this.f74724b = null;
        this.f74722B = null;
        this.f74725d = c23810n.f74757a;
        this.f74726e = c23810n.f74758b;
        this.f74722B = c23810n.f74768l;
        boolean z = true;
        this.f74727f = 1;
        this.f74730i = false;
        this.f74732k = null;
        this.f74733l = null;
        this.f74734m = null;
        this.f74735n = null;
        this.f74736o = null;
        this.f74739r = null;
        m82164a();
        c23810n.m82206c();
        int i = c23810n.f74766j;
        if (i == 1) {
            boolean zM81482b = EnvInfo.m81482b(c23810n.f74759c);
            this.f74730i = false;
            if (zM81482b) {
                File file = new File(EnvInfo.m81484d());
                this.f74734m = file;
                this.f74735n = file;
                File fileCoreLib = PathUtils.getFileCoreLib(file);
                this.f74736o = fileCoreLib;
                if (fileCoreLib.exists()) {
                    return;
                }
                ErrorCode.INVALID_ALLIN_CORE.report();
                return;
            }
            return;
        }
        if (i == 2) {
            File file2 = c23810n.f74761e;
            File file3 = c23810n.f74762f;
            Log.m81519i("RCI", "configCompressedCore: " + file2.getAbsolutePath());
            if (!file2.exists()) {
                ErrorCode.INVALID_COMPRESSED_LIB.report();
            }
            this.f74738q = file2;
            this.f74727f = this.f74725d ? 3 : 2;
            if (file3 != null) {
                this.f74734m = file3;
            } else {
                this.f74734m = new File(PathUtils.m81612e(EnvInfo.getContext()), PathUtils.generateName(file2));
            }
            m82172b(this.f74734m);
            if (this.f74736o.exists() && m82160a(this.f74734m)) {
                z = false;
            }
            this.f74730i = z;
            return;
        }
        if (i != 3) {
            if (i != 4) {
                Log.m81517e("RCI", "invalid configs for ".concat(String.valueOf(i)));
                ErrorCode.NEED_AT_LEAST_ONE_LIB_CONFIG.report();
                return;
            }
            String str = c23810n.f74764h;
            Log.m81519i("RCI", "configUpdateCore: ".concat(String.valueOf(str)));
            this.f74730i = true;
            this.f74727f = 4;
            this.f74739r = str;
            return;
        }
        File file4 = c23810n.f74763g;
        Log.m81519i("RCI", "configDecompressedCore: " + file4.getAbsolutePath());
        this.f74730i = false;
        this.f74727f = this.f74725d ? 3 : 2;
        this.f74734m = file4;
        m82172b(file4);
        File file5 = this.f74732k;
        if ((file5 == null || file5.exists()) && this.f74736o.exists()) {
            return;
        }
        ErrorCode.INVALID_DECOMPRESSED_DIR.report();
    }

    /* JADX INFO: renamed from: a */
    public final void m82164a() {
        ClassLoader classLoader = C23808l.class.getClassLoader();
        this.f74723a = classLoader;
        if (!this.f74725d) {
            classLoader = null;
        }
        this.f74721A = classLoader;
    }

    /* JADX INFO: renamed from: b */
    public final void m82172b(File file) {
        if (!this.f74725d) {
            this.f74732k = PathUtils.getFileCoreDex(file);
            this.f74733l = file;
        }
        File dirCoreLib = PathUtils.getDirCoreLib(file);
        this.f74735n = dirCoreLib;
        this.f74736o = PathUtils.getFileCoreLib(dirCoreLib);
        this.f74737p = PathUtils.m81604b(file);
    }

    /* JADX INFO: renamed from: a */
    public final void m82166a(File file, File file2) {
        if (!f74720C && !m82179i()) {
            throw new AssertionError("Invalid integration type");
        }
        this.f74730i = file != null;
        this.f74736o = file;
        this.f74734m = file2;
        m82172b(file2);
        if (TextUtils.isEmpty(this.f74739r)) {
            return;
        }
        C23700d.m81647b("upd", new File(this.f74734m, PathUtils.m81607b(this.f74739r)));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("RCI: ");
        sb.append(m82173c());
        File file = this.f74732k;
        m82159a(sb, "dex", file != null ? file.getPath() : null);
        File file2 = this.f74733l;
        m82159a(sb, "odex", file2 != null ? file2.getPath() : null);
        File file3 = this.f74734m;
        m82159a(sb, "rootDir", file3 != null ? file3.getPath() : null);
        File file4 = this.f74735n;
        m82159a(sb, "libDir", file4 != null ? file4.getPath() : null);
        File file5 = this.f74736o;
        m82159a(sb, "libFile", file5 != null ? file5.getPath() : null);
        File file6 = this.f74738q;
        m82159a(sb, "compressFile", file6 != null ? file6.getPath() : null);
        m82159a(sb, "url", this.f74739r);
        ClassLoader classLoader = this.f74723a;
        m82159a(sb, "sdkLoader", classLoader != null ? classLoader.toString() : null);
        if (!this.f74725d) {
            ClassLoader classLoader2 = this.f74721A;
            m82159a(sb, "coreLoader", classLoader2 != null ? classLoader2.toString() : null);
        }
        IRunningCoreInfo.FailedInfo failedInfo = this.f74724b;
        m82159a(sb, "failed", failedInfo != null ? failedInfo.toString() : null);
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public final String m82171b() {
        StringBuilder sb = new StringBuilder();
        sb.append(m82173c());
        sb.append(", ");
        File file = this.f74734m;
        sb.append(file != null ? file.getPath() : "noroot");
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public final String m82173c() {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append(new String[]{"UNKNOWN", "NORMAL", "THIN", "THICK", "UPDATE"}[this.f74727f]);
        } catch (Throwable unused) {
            sb.append("INVALID");
        }
        try {
            sb.append("_");
            sb.append(new String[]{"UK", "LT", "FL", "RI", "LD"}[this.f74726e]);
        } catch (Throwable unused2) {
            sb.append("UK");
        }
        if (this.f74730i) {
            sb.append(", first");
        }
        if (this.f74731j) {
            sb.append(", retry");
        }
        if (this.f74728g) {
            sb.append(", reuse");
        }
        if (this.f74729h) {
            sb.append(", same");
        }
        if (!EnvInfo.is64Bit()) {
            sb.append(", 32b");
        }
        if (this.f74725d != EnvInfo.m81483c()) {
            sb.append(", itcg");
        }
        if (this.f74747z) {
            sb.append(", skv");
        }
        if (!TextUtils.isEmpty(this.f74722B)) {
            sb.append(this.f74722B);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public final String m82174d() {
        return this.f74740s;
    }

    /* JADX INFO: renamed from: e */
    public final String m82175e() {
        return this.f74741t;
    }

    /* JADX INFO: renamed from: f */
    public final int m82176f() {
        return this.f74726e;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m82177g() {
        int i = this.f74726e;
        return 3 == i || 4 == i;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m82178h() {
        return 2 == this.f74726e;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m82179i() {
        return 4 == this.f74727f;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m82180j() {
        return 1 == this.f74727f;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m82181k() {
        if (m82180j() || this.f74728g) {
            return true;
        }
        C23699c c23699c = this.f74737p;
        return c23699c != null && c23699c.m81632c();
    }

    /* JADX INFO: renamed from: l */
    public final boolean m82182l() {
        return m82180j() || this.f74728g || !this.f74730i;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m82183m() {
        return this.f74725d;
    }

    /* JADX INFO: renamed from: n */
    public final String m82184n() {
        return this.f74742u;
    }

    /* JADX INFO: renamed from: o */
    public final String m82185o() {
        return this.f74743v;
    }

    /* JADX INFO: renamed from: p */
    public final String m82186p() {
        return this.f74744w;
    }

    /* JADX INFO: renamed from: q */
    public final File m82187q() {
        return this.f74732k;
    }

    /* JADX INFO: renamed from: r */
    public final File m82188r() {
        return this.f74733l;
    }

    /* JADX INFO: renamed from: s */
    public final File m82189s() {
        return this.f74735n;
    }

    /* JADX INFO: renamed from: t */
    public final File m82190t() {
        return this.f74736o;
    }

    /* JADX INFO: renamed from: u */
    public final File m82191u() {
        return this.f74734m;
    }

    /* JADX INFO: renamed from: v */
    public final C23699c m82192v() {
        return this.f74737p;
    }

    /* JADX INFO: renamed from: w */
    public final File m82193w() {
        return this.f74738q;
    }

    /* JADX INFO: renamed from: x */
    public final String m82194x() {
        return this.f74739r;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m82195y() {
        return this.f74729h;
    }

    /* JADX INFO: renamed from: z */
    public final void m82196z() {
        this.f74729h = true;
    }

    /* JADX INFO: renamed from: A */
    public final void m82161A() {
        this.f74731j = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m82165a(ICoreVersion iCoreVersion) {
        this.f74746y = iCoreVersion;
        this.f74742u = iCoreVersion.version();
        this.f74743v = this.f74746y.buildTimestamp();
        this.f74744w = this.f74746y.minSupportVersion();
    }

    /* JADX INFO: renamed from: a */
    public final void m82167a(ClassLoader classLoader) {
        try {
            ICoreVersion iCoreVersion = (ICoreVersion) C23693f.m81556a(Class.forName("com.uc.sdk_glue.extension.CoreVersionImpl", true, classLoader), MUSConfig.INSTANCE, (Class[]) null, (Object[]) null);
            if (iCoreVersion != null) {
                m82165a(iCoreVersion);
            }
        } catch (Throwable th) {
            Log.m81522w("RCI", "setCv failed", th);
        }
    }

    /* JADX INFO: renamed from: B */
    public final boolean m82162B() {
        return this.f74747z;
    }

    /* JADX INFO: renamed from: a */
    public final void m82168a(boolean z) {
        this.f74747z = z;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m82169a(C23808l c23808l) {
        if (c23808l == null) {
            return false;
        }
        File file = this.f74735n;
        if (file == null && c23808l.f74735n == null) {
            return true;
        }
        return file != null && file.equals(c23808l.f74735n);
    }

    /* JADX INFO: renamed from: b */
    public final C23808l m82170b(UCKnownException uCKnownException) {
        this.f74724b = new a(uCKnownException);
        return this;
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.l$a */
    /* JADX INFO: compiled from: U4Source */
    public final class a implements IRunningCoreInfo.FailedInfo {

        /* JADX INFO: renamed from: b */
        private final UCKnownException f74749b;

        public a(UCKnownException uCKnownException) {
            this.f74749b = uCKnownException;
        }

        @Override // com.uc.webview.export.extension.IRunningCoreInfo.FailedInfo
        public final int errorCode() {
            return this.f74749b.errCode();
        }

        @Override // com.uc.webview.export.extension.IRunningCoreInfo.FailedInfo
        public final String reason() {
            return this.f74749b.errMsg();
        }

        @Override // com.uc.webview.export.extension.IRunningCoreInfo.FailedInfo
        public final UCKnownException exception() {
            return this.f74749b;
        }

        public final String toString() {
            return errorCode() + SymbolExpUtil.SYMBOL_COLON + reason() + SymbolExpUtil.SYMBOL_COLON + Log.m81509a(exception().getCause());
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m82159a(StringBuilder sb, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        sb.append("\n  ");
        sb.append(str);
        sb.append(ResponseProtocolType.COMMENT);
        sb.append(str2);
    }

    /* JADX INFO: renamed from: C */
    public final File m82163C() {
        File file = this.f74732k;
        if (file == null) {
            return file;
        }
        if (!GlobalSettings.getBoolValue(81)) {
            Log.m81515d("RCI", "checkRawDex: use jar");
            return this.f74732k;
        }
        File fileCoreRawDex = PathUtils.getFileCoreRawDex(this.f74734m);
        if (fileCoreRawDex.exists()) {
            return fileCoreRawDex;
        }
        synchronized (PathUtils.m81603a()) {
            try {
                try {
                    if (C23700d.m81642a(this.f74732k, "classes.dex", this.f74734m)) {
                        new File(this.f74734m, "classes.dex").renameTo(fileCoreRawDex);
                        if (fileCoreRawDex.exists()) {
                            return fileCoreRawDex;
                        }
                    }
                } catch (Throwable th) {
                    Log.m81518e("RCI", "get dex failed", th);
                }
                Log.m81515d("RCI", "loadCoreDex: failed and use jar");
                return this.f74732k;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.p1574uc.webview.export.extension.IRunningCoreInfo
    public int integrationType() {
        return this.f74727f;
    }

    @Override // com.p1574uc.webview.export.extension.IRunningCoreInfo
    public boolean isFirstUsed() {
        return this.f74730i;
    }

    @Override // com.p1574uc.webview.export.extension.IRunningCoreInfo
    public boolean isReUsed() {
        return this.f74728g;
    }

    @Override // com.p1574uc.webview.export.extension.IRunningCoreInfo
    public String path() {
        File file = this.f74734m;
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }

    @Override // com.p1574uc.webview.export.extension.IRunningCoreInfo
    public String libPath() {
        File file = this.f74735n;
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }

    @Override // com.p1574uc.webview.export.extension.IRunningCoreInfo
    public ClassLoader sdkClassLoader() {
        return this.f74723a;
    }

    @Override // com.p1574uc.webview.export.extension.IRunningCoreInfo
    public ClassLoader coreClassLoader() {
        return this.f74721A;
    }

    @Override // com.p1574uc.webview.export.extension.IRunningCoreInfo
    public ICoreVersion coreVersion() {
        return this.f74746y;
    }

    @Override // com.p1574uc.webview.export.extension.IRunningCoreInfo
    public IRunningCoreInfo.FailedInfo failedInfo() {
        return this.f74724b;
    }
}
