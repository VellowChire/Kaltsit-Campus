package com.p1574uc.webview.internal.setup;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p075n.C3734a;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.p1574uc.webview.base.C23688b;
import com.p1574uc.webview.base.C23694g;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.ErrorCode;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.p1576io.C23700d;
import com.p1574uc.webview.base.p1576io.PathUtils;
import com.p1574uc.webview.base.task.AbstractCallableC23708c;
import com.p1574uc.webview.base.task.C23709d;
import com.p1574uc.webview.base.timing.C23712a;
import com.p1574uc.webview.base.timing.StartupTimingKeys;
import com.p1574uc.webview.base.timing.TraceEvent;
import com.p1574uc.webview.export.extension.ICoreVersion;
import com.p1574uc.webview.export.extension.IRunningCoreInfo;
import com.p1574uc.webview.export.extension.IUrlDownloader;
import com.p1574uc.webview.export.extension.U4Engine;
import com.p1574uc.webview.internal.C23763b;
import com.p1574uc.webview.internal.C23766e;
import com.p1574uc.webview.internal.setup.C23769b;
import com.p1574uc.webview.internal.setup.C23809m;
import com.p1574uc.webview.internal.setup.download.IDownloadHandle;
import com.p1574uc.webview.internal.stats.C23822b;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.File;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.e */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class C23801e implements U4Engine.Initializer, C23809m.a {

    /* JADX INFO: renamed from: b */
    private final C23810n f74640b = C23810n.m82200a();

    /* JADX INFO: renamed from: c */
    private U4Engine.InitializerClient f74641c = null;

    /* JADX INFO: renamed from: d */
    private IUrlDownloader f74642d = null;

    /* JADX INFO: renamed from: a */
    protected C23808l f74639a = null;

    /* JADX INFO: renamed from: e */
    private boolean f74643e = true;

    /* JADX INFO: renamed from: f */
    private int f74644f = 0;

    /* JADX INFO: renamed from: g */
    private int f74645g = 0;

    /* JADX INFO: renamed from: h */
    private UCKnownException f74646h = null;

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.e$a */
    /* JADX INFO: compiled from: U4Source */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final C23801e f74658a = new C23801e();
    }

    /* JADX INFO: renamed from: d */
    public int mo82111d() {
        return StartupTimingKeys.INITIALIZER;
    }

    /* JADX INFO: renamed from: e */
    public long mo82112e() {
        return 0L;
    }

    static {
        Log.m81515d("Setup.init", "prepare");
        C23709d.m81680a("initEnv", new Runnable() { // from class: com.uc.webview.internal.setup.e.1
            @Override // java.lang.Runnable
            public final void run() {
                C23811o.m82213b();
                C23811o.m82216e();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static C23801e m82097a() {
        return a.f74658a;
    }

    public C23801e() {
        C23712a.m81695b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m82105h() {
        C23712a.m81697c(StartupTimingKeys.EXTRACTOR_START);
        new C23796d().setContext(mo82113f().f74759c).setCompressedFile(mo82113f().f74761e).setSpecifiedDir(mo82113f().f74762f).setClient(new U4Engine.Extractor.Client() { // from class: com.uc.webview.internal.setup.e.3
            @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
            public final void onExists(File file, File file2) {
                C23712a.m81697c(StartupTimingKeys.EXTRACTOR_EXISTS);
                C23801e.this.mo82109b();
            }

            @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
            public final boolean onStart(File file, File file2) {
                C23801e c23801e = C23801e.this;
                c23801e.f74643e = c23801e.f74641c != null ? C23801e.this.f74641c.onExtractStart(file, file2) : true;
                C23688b.m81545a("wk_ucbsExtractInter", String.valueOf(C23801e.this.f74643e));
                return C23801e.this.f74643e;
            }

            @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
            public final void onSuccess(File file) {
                C23712a.m81697c(StartupTimingKeys.EXTRACTOR_SUCCESS);
                if (C23801e.this.f74641c != null) {
                    C23801e.this.f74641c.onExtractFinish(file);
                }
                C23801e.this.mo82109b();
            }

            @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
            public final void onFailed(UCKnownException uCKnownException) {
                C23712a.m81691a(StartupTimingKeys.EXTRACTOR_FAILED_CODE, uCKnownException.errCode());
                C23801e.this.mo82108a(uCKnownException);
            }
        }).start();
    }

    /* JADX INFO: renamed from: b */
    public void mo82109b() {
        try {
            try {
                C23694g c23694gM81571a = C23694g.m81571a();
                try {
                    Log.m81515d(mo82110c(), "continueInitCoreLibs");
                    C23712a.m81697c(StartupTimingKeys.CONTINUE_INIT_LIBS);
                    EnvInfo.getContext();
                    C23811o c23811oMo82114g = mo82114g();
                    TraceEvent traceEventScoped = TraceEvent.scoped(StartupTimingKeys.LOAD_DEX);
                    try {
                        ClassLoader classLoaderM82219a = c23811oMo82114g.m82219a(this.f74639a);
                        U4Engine.InitializerClient initializerClient = this.f74641c;
                        if (initializerClient != null) {
                            initializerClient.onDexReady(classLoaderM82219a);
                        }
                        if (traceEventScoped != null) {
                            traceEventScoped.close();
                        }
                        traceEventScoped = TraceEvent.scoped(StartupTimingKeys.INIT_CORE_ENGINE);
                        try {
                            c23811oMo82114g.m82222a(this.f74639a, mo82113f().f74760d);
                            U4Engine.InitializerClient initializerClient2 = this.f74641c;
                            if (initializerClient2 != null) {
                                initializerClient2.onNativeReady(this.f74639a.m82189s());
                            }
                            if (traceEventScoped != null) {
                                traceEventScoped.close();
                            }
                            IRunningCoreInfo.Instance.set(this.f74639a);
                            if (c23694gM81571a != null) {
                                c23694gM81571a.close();
                            }
                        } finally {
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    if (c23694gM81571a != null) {
                        try {
                            c23694gM81571a.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (UCKnownException e) {
                mo82108a(e);
            } catch (Exception e2) {
                mo82108a(new UCKnownException(e2));
            }
        } finally {
            mo82108a((UCKnownException) null);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo82108a(UCKnownException e) {
        final boolean z = e == null;
        String strMo82110c = mo82110c();
        StringBuilder sb = new StringBuilder("onFinished isSuccess:");
        sb.append(z);
        sb.append(", coreInfo: ");
        C23808l c23808l = this.f74639a;
        sb.append(c23808l != null ? c23808l.m82171b() : " null");
        Log.m81516d(strMo82110c, sb.toString(), e);
        if (z) {
            C23766e.m81797a(3, 1);
            U4Engine.InitializerClient initializerClient = this.f74641c;
            if (initializerClient != null) {
                initializerClient.onCoreTypeReady(C23766e.m81800c(), 1);
            }
            C23811o c23811oMo82114g = mo82114g();
            if (c23811oMo82114g.f74770a.m82124a(4096, "SUCCESS", false) && !C23766e.m81802e()) {
                C23763b.m81779a();
                c23811oMo82114g.m82224g().m82165a(ICoreVersion.Instance.get());
                C23712a.m81697c(StartupTimingKeys.INIT_FINISHED);
                c23811oMo82114g.m82226i().onSdkReady();
            }
        } else {
            if (ErrorCode.REPEAT_INITIALIZATION.equals(e) && C23766e.m81803f()) {
                m82099a(false);
                return;
            }
            try {
                C23808l c23808l2 = this.f74639a;
                if (c23808l2 == null) {
                    Log.m81515d(mo82110c(), "tryReExtract: no rci");
                } else if (c23808l2.m82180j()) {
                    Log.m81515d(mo82110c(), "tryReExtract: allin");
                } else if (mo82113f().f74763g != null) {
                    Log.m81515d(mo82110c(), "tryReExtract: specific dir");
                } else if (!ErrorCode.isErrorShouldReExtract(e.errCode())) {
                    mo82110c();
                    e.errMsg();
                    Log.m81514b();
                } else if (!this.f74643e && ErrorCode.VERIFY_LIB_FAILED.equals(e)) {
                    mo82110c();
                    Log.m81514b();
                    ErrorCode.CUSTOM_EXTRACTION_AND_VERIFY_FAILED.report(e);
                } else if (!this.f74639a.m82183m() && ErrorCode.LOAD_NATIVE_LIB_FAILED_AND_FILE_INVALID.equals(e)) {
                    mo82110c();
                    Log.m81514b();
                } else {
                    UCKnownException uCKnownException = this.f74646h;
                    if (uCKnownException != null && uCKnownException.errCode() == e.errCode()) {
                        mo82110c();
                        e.errCode();
                        Log.m81514b();
                    } else {
                        this.f74646h = e;
                        int i = this.f74645g + 1;
                        this.f74645g = i;
                        C23688b.m81545a("ucbsExtractRetry", String.valueOf(i));
                        if (this.f74645g > this.f74644f) {
                            Log.m81521w(mo82110c(), "tryReExtract reach max limit:" + this.f74644f + ", error:" + e.errMsg());
                            ErrorCode.EXTRACT_MULIT_TIMES_AND_ALWAYS_INIT_FAILED.report(e.errMsg());
                        }
                        Log.m81521w(mo82110c(), "tryReExtract:" + this.f74645g + ", max:" + this.f74644f + ", error:" + e.errMsg());
                        C23811o c23811oMo82114g2 = mo82114g();
                        if (c23811oMo82114g2.mo82156a(mo82113f())) {
                            C23700d.m81637a(mo82110c() + "-re", this.f74639a.m82191u());
                            this.f74639a = c23811oMo82114g2.m82224g();
                            if (ErrorCode.DECOMPRESS_SEVENZIP_ERROR_NOSPC.equals(e)) {
                                C23810n c23810n = this.f74640b;
                                new C23768a(c23810n.f74759c, c23810n).m81831h();
                            }
                            m82105h();
                            return;
                        }
                    }
                }
            } catch (UCKnownException e2) {
                e = e2;
            } catch (Throwable th) {
                e = new UCKnownException(th);
            }
            m82098a(2);
            C23811o c23811oMo82114g3 = mo82114g();
            C23810n c23810nMo82113f = mo82113f();
            if (c23811oMo82114g3.f74770a.m82124a(8192, "FAILED", false)) {
                C23712a.m81697c(StartupTimingKeys.INIT_FINISHED);
                if (e != null) {
                    int iErrCode = e.errCode();
                    C23712a.m81691a(StartupTimingKeys.INIT_FAILED_CODE, iErrCode);
                    Log.rInfo("Setup.ctrl", "u4 init failed", e);
                    C23688b.m81545a("wk_ucbsInitFailed", e.toString());
                    String strErrMsg = e.errMsg();
                    if (!TextUtils.isEmpty(strErrMsg)) {
                        if (ErrorCode.DECOMPRESS_SEVENZIP_ERROR.equals(iErrCode) || ErrorCode.EXTRACT_MULIT_TIMES_AND_ALWAYS_INIT_FAILED.equals(iErrCode)) {
                            try {
                                C23712a.m81692a(StartupTimingKeys.EXTRACTOR_7Z_FAILED_CODE, strErrMsg.substring(8, strErrMsg.length()));
                            } catch (Throwable unused) {
                            }
                        }
                        if (ErrorCode.isUnknownError(iErrCode) || ErrorCode.isErrorHasDetailMessage(iErrCode)) {
                            strErrMsg.replace('`', DinamicTokenizer.TokenDLR).replace(C3734a.f5362h, DinamicTokenizer.TokenDLR);
                            if (strErrMsg.length() > 128) {
                                strErrMsg = strErrMsg.substring(0, 128);
                            }
                            C23712a.m81692a(StartupTimingKeys.INIT_FAILED_MESSAGE, strErrMsg);
                        }
                    }
                }
                synchronized (c23811oMo82114g3) {
                    try {
                        C23808l c23808l3 = c23811oMo82114g3.f74771b;
                        if (c23808l3 != null) {
                            c23808l3.m82170b(e);
                        } else {
                            c23811oMo82114g3.f74771b = C23808l.m82157a(e);
                        }
                        IRunningCoreInfo.Instance.set(c23811oMo82114g3.f74771b);
                        if (GlobalSettings.getBoolValue(80)) {
                            C23802f c23802fM82117h = C23802f.m82117h();
                            c23802fM82117h.f74660c = c23810nMo82113f;
                            c23802fM82117h.f74661d = c23811oMo82114g3.f74771b;
                            c23802fM82117h.m81669a(1000L);
                        }
                    } finally {
                    }
                }
                C23822b.m82309a(true);
            }
        }
        C23712a.m81691a(StartupTimingKeys.RE_EXTRACT_COUNT, this.f74645g);
        m82099a(z);
        C23709d.m81680a("handleRCIF", new Runnable() { // from class: com.uc.webview.internal.setup.e.4
            @Override // java.lang.Runnable
            public final void run() {
                C23801e.m82102b(C23801e.this, z);
            }
        });
        C23810n c23810nMo82113f2 = mo82113f();
        C23808l c23808l4 = this.f74639a;
        C23769b.a aVar = c23810nMo82113f2.f74767k;
        if (aVar != null) {
            aVar.mo81834a(c23808l4, e);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m82099a(boolean z) {
        if (this.f74641c == null) {
            return;
        }
        try {
            IRunningCoreInfo iRunningCoreInfo = IRunningCoreInfo.Instance.get();
            if (z) {
                this.f74641c.onSuccess(iRunningCoreInfo);
            } else {
                this.f74641c.onFailed(iRunningCoreInfo);
            }
        } catch (Throwable th) {
            Log.rInfo(mo82110c(), "onFinished: client handle failed", th);
            if (z && GlobalSettings.getBoolValue(80)) {
                C23802f c23802fM82117h = C23802f.m82117h();
                c23802fM82117h.f74660c = mo82113f();
                c23802fM82117h.f74661d = this.f74639a;
                c23802fM82117h.f74662e = new UCKnownException(ErrorCode.EMBEDER_INIT_FINISHED_CALLBACK_FAILED, (String) null, th);
                c23802fM82117h.m81669a(1000L);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m82098a(int i) {
        if (GlobalSettings.getBoolValue(95)) {
            Log.m81515d(mo82110c(), "fallbackToSystemWebView");
            C23766e.m81797a(2, i);
            U4Engine.InitializerClient initializerClient = this.f74641c;
            if (initializerClient != null) {
                initializerClient.onCoreTypeReady(C23766e.m81800c(), i);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private boolean m82106i() {
        if (this.f74639a.m82195y() && GlobalSettings.getBoolValue(89)) {
            Log.m81515d(mo82110c(), "postInit: same core");
            return false;
        }
        if (this.f74639a.m82178h()) {
            Log.m81515d(mo82110c(), "postInit: full cap");
            return false;
        }
        if (this.f74639a.m82177g()) {
            Log.m81515d(mo82110c(), "postInit: db");
            return false;
        }
        Log.m81515d(mo82110c(), "postInit: start");
        try {
            new C23807k(mo82113f()).setClient(this.f74641c).setDownloader(this.f74642d).start();
            return true;
        } catch (Throwable th) {
            Log.m81522w(mo82110c(), "postInit: failed", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public String mo82110c() {
        return "Setup.init";
    }

    /* JADX INFO: renamed from: f */
    public C23810n mo82113f() {
        return this.f74640b;
    }

    /* JADX INFO: renamed from: g */
    public C23811o mo82114g() {
        return C23811o.m82213b();
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public U4Engine.Initializer setContext(final Context context) {
        Log.m81515d(mo82110c(), "setContext:".concat(String.valueOf(context)));
        mo82113f().f74759c = context.getApplicationContext();
        EnvInfo.m81477a(context);
        C23709d.m81680a("initLRCI", new Runnable() { // from class: com.uc.webview.internal.setup.e.5
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    PathUtils.m81610d(context);
                    PathUtils.m81612e(context);
                } catch (Throwable unused) {
                }
                C23805i.m82129b(context);
            }
        });
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public U4Engine.Initializer setClient(U4Engine.InitializerClient initializerClient) {
        Log.m81515d(mo82110c(), "setClient:".concat(String.valueOf(initializerClient)));
        this.f74641c = initializerClient;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public U4Engine.Initializer setAuthKey(String str) {
        Log.m81515d(mo82110c(), "setAuthKey:".concat(String.valueOf(str)));
        return setAuthKey(new String[]{str});
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public U4Engine.Initializer setAuthKey(String[] strArr) {
        mo82113f().f74760d = strArr;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public U4Engine.Initializer setCompressedFile(File file) {
        String strMo82110c = mo82110c();
        StringBuilder sb = new StringBuilder("setCompressedFile:");
        sb.append(file != null ? file.getAbsolutePath() : "null");
        Log.m81515d(strMo82110c, sb.toString());
        mo82113f().f74761e = file;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public U4Engine.Initializer setSpecifiedDir(File file) {
        String strMo82110c = mo82110c();
        StringBuilder sb = new StringBuilder("setSpecifiedDir:");
        sb.append(file != null ? file.getAbsolutePath() : "null");
        Log.m81515d(strMo82110c, sb.toString());
        mo82113f().f74762f = file;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public U4Engine.Initializer setDecompressedDir(File file) {
        String strMo82110c = mo82110c();
        StringBuilder sb = new StringBuilder("setDecompressedDir:");
        sb.append(file != null ? file.getAbsolutePath() : "null");
        Log.m81515d(strMo82110c, sb.toString());
        mo82113f().f74763g = file;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public U4Engine.Initializer setUrl(String str) {
        Log.m81515d(mo82110c(), "setUrl:".concat(String.valueOf(str)));
        mo82113f().f74764h = str;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public U4Engine.Initializer setDownloader(IUrlDownloader iUrlDownloader) {
        Log.m81515d(mo82110c(), "setDownloader:".concat(String.valueOf(iUrlDownloader)));
        this.f74642d = iUrlDownloader;
        return this;
    }

    @Override // com.p1574uc.webview.internal.setup.C23809m.a
    /* JADX INFO: renamed from: a */
    public final C23808l mo82107a(C23808l c23808l, C23808l c23808l2) {
        U4Engine.InitializerClient initializerClient = this.f74641c;
        if (initializerClient != null) {
            return (C23808l) initializerClient.onDecideCore(c23808l, c23808l2);
        }
        return null;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public void start() throws UCKnownException {
        UCKnownException e;
        try {
            Log.m81515d(mo82110c(), "start");
            mo82114g().mo82155a();
            mo82113f().m82205b();
            AbstractCallableC23708c abstractCallableC23708c = new AbstractCallableC23708c() { // from class: com.uc.webview.internal.setup.e.7
                @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c, java.util.concurrent.Callable
                public final /* synthetic */ AbstractCallableC23708c.c call() throws Exception {
                    return super.call();
                }

                @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
                /* JADX INFO: renamed from: d */
                public final void mo81672d() {
                    C23801e.m82104d(C23801e.this);
                }

                @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
                /* JADX INFO: renamed from: e */
                public final String mo81673e() {
                    return C23801e.this.mo82110c();
                }

                @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
                /* JADX INFO: renamed from: f */
                public final int mo81674f() {
                    return C23801e.this.mo82111d();
                }
            };
            abstractCallableC23708c.f74129a = new AbstractCallableC23708c.b() { // from class: com.uc.webview.internal.setup.e.6
                @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c.b
                /* JADX INFO: renamed from: a */
                public final void mo81677a(UCKnownException uCKnownException) {
                    C23801e.this.mo82108a(uCKnownException);
                }
            };
            abstractCallableC23708c.m81669a(mo82112e());
            e = null;
        } catch (UCKnownException e2) {
            e = e2;
        } catch (Throwable th) {
            e = new UCKnownException(th);
        }
        if (e == null) {
            return;
        }
        mo82108a(e);
        throw e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.uc.webview.internal.setup.e] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.uc.webview.internal.setup.e] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [boolean] */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m82102b(C23801e c23801e, boolean z) {
        C23810n c23810nMo82113f = c23801e.mo82113f();
        Context context = c23810nMo82113f.f74759c;
        try {
            C23808l c23808l = c23801e.f74639a;
            if (c23808l == null || !c23808l.isReUsed()) {
                if (z) {
                    Log.m81515d(c23801e.mo82110c(), "prepare to saveLRCI");
                    C23805i.m82127a(context, c23801e.f74639a);
                }
            } else if (z) {
                c23801e = c23801e.m82106i();
                if (c23801e != 0) {
                    return;
                }
            } else {
                C23805i.m82130c(context);
            }
        } catch (Throwable th) {
            Log.m81522w(c23801e.mo82110c(), "handleReuse failed", th);
        }
        new C23768a(context, c23810nMo82113f).m81669a(C3774b.f5560a);
        C23712a.m81691a(StartupTimingKeys.SDK_INIT_READY, 1L);
        C23822b.m82309a(false);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m82104d(C23801e c23801e) {
        EnvInfo.getContext();
        c23801e.f74639a = c23801e.mo82114g().mo82154a(c23801e.mo82113f(), c23801e);
        int intValue = GlobalSettings.getIntValue(157);
        c23801e.f74644f = intValue;
        if (intValue < 0) {
            c23801e.f74644f = 0;
        }
        U4Engine.InitializerClient initializerClient = c23801e.f74641c;
        if (initializerClient != null) {
            initializerClient.onInitStart(c23801e.f74639a);
        }
        if (c23801e.f74639a.isFirstUsed()) {
            if (!c23801e.f74639a.m82179i()) {
                if (c23801e.mo82113f().f74761e != null) {
                    c23801e.m82105h();
                    return;
                }
            } else {
                if (!C23766e.m81803f()) {
                    Log.m81515d(c23801e.mo82110c(), "download core try use system webview");
                    c23801e.m82098a(3);
                }
                final IDownloadHandle iDownloadHandle = c23801e.mo82113f().f74765i;
                final String str = c23801e.mo82113f().f74764h;
                iDownloadHandle.setUrl(str).setSpecifiedDir(PathUtils.getDirCacheUpdate(c23801e.mo82113f().f74759c)).setDownloader(c23801e.f74642d).setClient(new IDownloadHandle.Client() { // from class: com.uc.webview.internal.setup.e.2

                    /* JADX INFO: renamed from: d */
                    private File f74650d = null;

                    @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
                    public final boolean onStart(String str2) {
                        Log.m81515d(C23801e.this.mo82110c(), "Download.onStart:".concat(String.valueOf(str2)));
                        boolean zOnDownloadStart = C23801e.this.f74641c != null ? C23801e.this.f74641c.onDownloadStart(str, iDownloadHandle) : true;
                        if (zOnDownloadStart) {
                            C23712a.m81697c(StartupTimingKeys.UPDATE_START);
                        }
                        return zOnDownloadStart;
                    }

                    @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
                    public final void onProgress(int i) {
                        if (C23801e.this.f74641c != null) {
                            C23801e.this.f74641c.onDownloadProgress(i);
                        }
                    }

                    @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
                    public final void onSuccess(File file, long j, long j2) {
                        File fileM82115a = m82115a(j, j2);
                        Log.m81515d(C23801e.this.mo82110c(), "Download.onSuccess:" + file.getAbsolutePath() + ", extractDir:" + fileM82115a.getAbsolutePath());
                        if (C23801e.this.f74641c != null) {
                            C23801e.this.f74641c.onDownloadFinish(str, file);
                        }
                        C23801e.this.mo82113f().f74761e = file;
                        C23801e.this.mo82113f().f74762f = fileM82115a;
                        C23801e.this.f74639a.m82166a(file, fileM82115a);
                        C23712a.m81697c(StartupTimingKeys.UPDATE_SUCCESS);
                        C23801e.this.m82105h();
                    }

                    @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
                    public final void onFailed(UCKnownException uCKnownException) {
                        Log.m81521w(C23801e.this.mo82110c(), "Download.onFailed:" + uCKnownException.errMsg());
                        if (uCKnownException.errCode() == ErrorCode.UPDATE_DOWNLOAD_INTERRUPTED.code) {
                            Log.m81521w(C23801e.this.mo82110c(), "Download.onInterrupted wait for restart");
                        } else {
                            C23712a.m81691a(StartupTimingKeys.UPDATE_FAILED_CODE, uCKnownException.errCode());
                            C23801e.this.mo82108a(uCKnownException);
                        }
                    }

                    @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
                    public final boolean onGetSizeInfo(String str2, long j, long j2) {
                        C23712a.m81697c(StartupTimingKeys.UPDATE_HEAD_VALIDITY);
                        File fileM82115a = m82115a(j, j2);
                        if (!C23808l.m82160a(fileM82115a)) {
                            return true;
                        }
                        C23712a.m81697c(StartupTimingKeys.UPDATE_EXISTS);
                        C23801e.this.mo82113f().f74762f = fileM82115a;
                        File fileM82218a = C23811o.m82213b().m82218a(C23801e.this.mo82113f().f74759c, false);
                        if (fileM82218a != null && fileM82218a.equals(fileM82115a)) {
                            Log.m81515d(C23801e.this.mo82110c(), "Download.onGetSizeInfo:u4 exists");
                        } else {
                            Log.m81515d(C23801e.this.mo82110c(), "Download.onGetSizeInfo:u4 exists but new");
                            C23801e.this.f74639a.m82166a(null, fileM82115a);
                            C23801e.this.mo82109b();
                        }
                        return false;
                    }

                    /* JADX INFO: renamed from: a */
                    private File m82115a(long j, long j2) {
                        if (this.f74650d == null) {
                            this.f74650d = PathUtils.m81601a(C23801e.this.mo82113f().f74759c, str, j, j2);
                            Log.m81515d(C23801e.this.mo82110c(), "downloadExtractDir:" + this.f74650d.getAbsolutePath() + ", for url:" + str);
                        }
                        return this.f74650d;
                    }
                }).start();
                return;
            }
        }
        c23801e.mo82109b();
    }
}
