package com.p1574uc.webview.internal.setup;

import android.content.Context;
import android.text.TextUtils;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.ErrorCode;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.p1576io.C23700d;
import com.p1574uc.webview.base.p1576io.PathUtils;
import com.p1574uc.webview.internal.setup.C23769b;
import com.p1574uc.webview.internal.setup.download.IDownloadHandle;
import java.io.File;
import java.util.Arrays;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.n */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23810n {

    /* JADX INFO: renamed from: a */
    public boolean f74757a;

    /* JADX INFO: renamed from: b */
    public int f74758b;

    /* JADX INFO: renamed from: c */
    public Context f74759c = null;

    /* JADX INFO: renamed from: d */
    public String[] f74760d = null;

    /* JADX INFO: renamed from: e */
    public File f74761e = null;

    /* JADX INFO: renamed from: f */
    public File f74762f = null;

    /* JADX INFO: renamed from: g */
    public File f74763g = null;

    /* JADX INFO: renamed from: h */
    public String f74764h = null;

    /* JADX INFO: renamed from: i */
    public IDownloadHandle f74765i = null;

    /* JADX INFO: renamed from: j */
    int f74766j = 0;

    /* JADX INFO: renamed from: k */
    C23769b.a f74767k = null;

    /* JADX INFO: renamed from: l */
    public String f74768l = "";

    /* JADX INFO: renamed from: a */
    public static C23810n m82200a() {
        return new C23810n(EnvInfo.m81483c(), 1);
    }

    /* JADX INFO: renamed from: a */
    public static C23810n m82201a(Context context, File file) {
        C23810n c23810nM82200a = m82200a();
        c23810nM82200a.f74759c = context.getApplicationContext();
        c23810nM82200a.f74761e = file;
        c23810nM82200a.m82205b();
        return c23810nM82200a;
    }

    /* JADX INFO: renamed from: a */
    public static C23810n m82202a(boolean z, File file, int i) {
        C23810n c23810n = new C23810n(z, i);
        c23810n.f74759c = EnvInfo.getContext();
        c23810n.f74763g = file;
        c23810n.m82205b();
        return c23810n;
    }

    private C23810n(boolean z, int i) {
        this.f74757a = z;
        this.f74758b = i;
    }

    /* JADX INFO: renamed from: b */
    public final void m82205b() {
        toString();
        Log.m81514b();
        if (this.f74759c == null) {
            ErrorCode.CONTEXT_IS_NULL.report();
        }
        m82206c();
        m82204d();
    }

    /* JADX INFO: renamed from: c */
    public final void m82206c() {
        if (this.f74766j != 0) {
            return;
        }
        File file = this.f74761e;
        if (file != null) {
            if (!file.exists()) {
                if (EnvInfo.m81482b(this.f74759c)) {
                    ErrorCode.INVALID_COMPRESSED_LIB.report();
                } else {
                    ErrorCode.UNSUPPORT_FOR_NOT_EXTRACT_NATIVE_LIBS.report();
                }
            }
            this.f74766j = 2;
            return;
        }
        File file2 = this.f74763g;
        if (file2 != null) {
            if (!C23700d.m81643a(file2, this.f74757a)) {
                ErrorCode.INVALID_DECOMPRESSED_DIR.report();
            }
            this.f74766j = 3;
            return;
        }
        if (!TextUtils.isEmpty(this.f74764h)) {
            IDownloadHandle iDownloadHandleCreate = IDownloadHandle.Instance.create();
            this.f74765i = iDownloadHandleCreate;
            if (iDownloadHandleCreate == null) {
                ErrorCode.UPDATE_FEATURE_DISABLED.report();
            }
            this.f74766j = 4;
            return;
        }
        if (EnvInfo.m81482b(this.f74759c)) {
            String strM81484d = EnvInfo.m81484d();
            if (!this.f74757a || !PathUtils.getFileCoreLib(new File(strM81484d)).exists()) {
                Log.m81517e("SetupCfg", "invalid configs {\n" + toString() + "\n}");
                ErrorCode.NEED_AT_LEAST_ONE_LIB_CONFIG.report();
            }
        }
        this.f74766j = 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{ thick:");
        sb.append(this.f74757a);
        sb.append(", cpb:");
        sb.append(this.f74758b);
        sb.append(", ctx:");
        sb.append(this.f74759c);
        sb.append(", extractNativeLibs:");
        sb.append(EnvInfo.m81482b(this.f74759c));
        sb.append(", auth:");
        sb.append(Arrays.toString(this.f74760d));
        sb.append(", lib:");
        sb.append(m82203a(this.f74761e));
        sb.append(", sdir:");
        sb.append(m82203a(this.f74762f));
        sb.append(", ddir:");
        sb.append(m82203a(this.f74763g));
        sb.append(", url:");
        sb.append(!TextUtils.isEmpty(this.f74764h) ? this.f74764h : "");
        sb.append(", dlh:");
        IDownloadHandle iDownloadHandle = this.f74765i;
        sb.append(iDownloadHandle != null ? iDownloadHandle : "");
        sb.append(this.f74768l);
        sb.append(" }");
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private static String m82203a(File file) {
        return file != null ? file.getAbsolutePath() : "";
    }

    /* JADX INFO: renamed from: d */
    private void m82204d() {
        C23769b.a aVarM81832a = C23769b.m81832a(this.f74759c);
        this.f74767k = aVarM81832a;
        if (aVarM81832a == null) {
            return;
        }
        this.f74758b = 4;
        this.f74757a = aVarM81832a.mo81835a();
        this.f74768l = ", " + this.f74767k.mo81836b();
        if (TextUtils.isEmpty(this.f74767k.mo81837c())) {
            return;
        }
        this.f74761e = new File(this.f74767k.mo81837c());
    }
}
