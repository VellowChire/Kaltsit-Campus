package com.p1574uc.webview.internal.setup;

import android.content.Context;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import com.p1574uc.webview.base.C23693f;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.ErrorCode;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.p1576io.C23698b;
import com.p1574uc.webview.base.p1576io.C23699c;
import com.p1574uc.webview.base.p1576io.C23700d;
import com.p1574uc.webview.base.p1576io.PathUtils;
import com.p1574uc.webview.base.task.AbstractCallableC23708c;
import com.p1574uc.webview.base.timing.StartupTimingKeys;
import com.p1574uc.webview.base.zip.C23713a;
import com.p1574uc.webview.base.zip.C23713a.a;
import com.p1574uc.webview.base.zip.MultiThreadSevenZip;
import com.p1574uc.webview.export.extension.U4Engine;
import com.p1574uc.webview.internal.C23766e;
import java.io.File;
import java.util.Set;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.d */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23796d implements U4Engine.Extractor {

    /* JADX INFO: renamed from: a */
    private Context f74596a = null;

    /* JADX INFO: renamed from: b */
    private U4Engine.Extractor.Client f74597b = null;

    /* JADX INFO: renamed from: c */
    private boolean f74598c = false;

    /* JADX INFO: renamed from: d */
    private boolean f74599d = true;

    /* JADX INFO: renamed from: e */
    private boolean f74600e = false;

    /* JADX INFO: renamed from: f */
    private File f74601f = null;

    /* JADX INFO: renamed from: g */
    private File f74602g = null;

    /* JADX INFO: renamed from: h */
    private UCKnownException f74603h = null;

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final U4Engine.Extractor setContext(Context context) {
        this.f74596a = context;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final U4Engine.Extractor setClient(U4Engine.Extractor.Client client) {
        this.f74597b = client;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final U4Engine.Extractor setCompressedFile(File file) {
        this.f74601f = file;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final U4Engine.Extractor setSpecifiedDir(File file) {
        this.f74602g = file;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final U4Engine.Extractor setForceVerification(boolean z) {
        this.f74600e = z;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final U4Engine.Extractor setASync(boolean z) {
        this.f74599d = z;
        return this;
    }

    /* JADX INFO: renamed from: a */
    private boolean m82069a() {
        if (!this.f74600e) {
            return true;
        }
        try {
            U4Engine.Extractor.Client client = this.f74597b;
            if (client != null && C23693f.m81566a(U4Engine.Extractor.Client.class, client.getClass(), "onVerification", (Class<?>[]) new Class[]{File.class, File.class})) {
                Log.m81515d("Setup.extract", "doCustomVerification");
                if (!this.f74597b.onVerification(this.f74601f, this.f74602g)) {
                    ErrorCode.DECOMPRESS_CUSTOM_VERIFICATION_FAILED.report();
                }
            } else {
                Log.m81515d("Setup.extract", "doU4Verification");
                if (!C23766e.m81803f()) {
                    Log.m81515d("Setup.extract", "doU4Verification start");
                    C23811o.m82213b().m82221a(C23808l.m82158a(C23810n.m82201a(this.f74596a, this.f74601f)), GlobalSettings.getIntValue(166));
                    Log.m81515d("Setup.extract", "doU4Verification success");
                }
            }
        } catch (UCKnownException e) {
            this.f74603h = e;
        } catch (Throwable th) {
            this.f74603h = new UCKnownException(th);
        }
        boolean z = this.f74603h == null;
        StringBuilder sb = new StringBuilder("doVerification ");
        sb.append(z ? "success" : "failed");
        Log.m81515d("Setup.extract", sb.toString());
        return z;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final void start() throws UCKnownException {
        if (this.f74596a == null) {
            ErrorCode.CONTEXT_IS_NULL.report();
        }
        if (EnvInfo.getContext() == null) {
            EnvInfo.m81477a(this.f74596a);
        }
        File file = this.f74601f;
        if (file == null || !file.exists()) {
            StringBuilder sb = new StringBuilder("error compressed lib:");
            File file2 = this.f74601f;
            sb.append(file2 != null ? file2.getAbsolutePath() : "null");
            Log.m81517e("Setup.extract", sb.toString());
            ErrorCode.INVALID_COMPRESSED_LIB.report();
        }
        if (this.f74602g == null) {
            File file3 = new File(PathUtils.m81612e(this.f74596a), PathUtils.generateName(this.f74601f));
            this.f74602g = file3;
            C23700d.m81633a(file3);
        }
        AbstractCallableC23708c abstractCallableC23708c = new AbstractCallableC23708c() { // from class: com.uc.webview.internal.setup.d.2
            @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
            /* JADX INFO: renamed from: f */
            public final int mo81674f() {
                return StartupTimingKeys.EXTRACTOR;
            }

            @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c, java.util.concurrent.Callable
            public final /* synthetic */ AbstractCallableC23708c.c call() throws Exception {
                return super.call();
            }

            @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
            /* JADX INFO: renamed from: d */
            public final void mo81672d() {
                C23698b c23698b;
                C23713a c23713a = new C23713a(C23796d.this.f74596a, C23796d.this.f74601f, C23796d.this.f74602g);
                if (c23713a.f74170e.m81632c()) {
                    C23796d.m82072d(C23796d.this);
                    return;
                }
                if (!C23796d.m82073e(C23796d.this)) {
                    Log.m81515d("Setup.extract", "cannot extract internal");
                    return;
                }
                synchronized (PathUtils.m81603a()) {
                    try {
                        try {
                            try {
                                c23713a.f74171f.m81628a();
                                if (c23713a.f74170e.m81632c()) {
                                    Log.m81515d("UnZipper", "unzip finished");
                                    c23713a.f74170e.m81630a();
                                    if (!TextUtils.isEmpty(null)) {
                                        C23713a.f74166a.remove(null);
                                    }
                                    c23698b = c23713a.f74171f;
                                } else {
                                    C23700d.m81633a(c23713a.f74169d);
                                    C23699c c23699c = c23713a.f74170e;
                                    C23700d.m81649c("FlagMarker-ms", c23699c.f74107b);
                                    C23700d.m81647b("FlagMarker-ms", c23699c.f74106a);
                                    File file4 = c23713a.f74169d;
                                    if (c23713a.f74172g) {
                                        file4 = new File(PathUtils.m81616i(c23713a.f74167b), PathUtils.generateName(c23713a.f74168c));
                                        Log.m81515d("UnZipper", "zipFile:" + c23713a.f74168c.getAbsolutePath());
                                        Log.m81515d("UnZipper", "tempOutDir:" + file4.getAbsolutePath());
                                    }
                                    C23700d.m81633a(file4);
                                    String absolutePath = file4.getAbsolutePath();
                                    Set<String> set = C23713a.f74166a;
                                    set.add(absolutePath);
                                    if (C23700d.m81646b(c23713a.f74168c)) {
                                        Log.m81515d("UnZipper", "start un gzip");
                                        c23713a.new a(c23713a.f74168c, file4).m81704a();
                                    } else {
                                        Log.m81515d("UnZipper", "start un sevenzip");
                                        File file5 = c23713a.f74168c;
                                        int iDeccompress = new MultiThreadSevenZip().deccompress(c23713a.f74167b, file5.getAbsolutePath(), file4.getAbsolutePath());
                                        if (iDeccompress != 0) {
                                            Log.rInfo("UnZipper", "7z decode failed:" + iDeccompress + ", length:" + (file5.length() / 1024) + "KB, freeSize:" + C23700d.m81650d(file4) + ", zipFile:" + file5.getAbsolutePath() + ", outDir:" + file4.getAbsolutePath());
                                            if (28 == iDeccompress) {
                                                ErrorCode.DECOMPRESS_SEVENZIP_ERROR_NOSPC.report();
                                            }
                                            ErrorCode.DECOMPRESS_SEVENZIP_ERROR.report("7zError=" + String.valueOf(iDeccompress));
                                        }
                                    }
                                    Log.m81515d("UnZipper", "unzip result: true");
                                    if (c23713a.f74172g) {
                                        C23713a.m81702a(file4, c23713a.f74169d);
                                    }
                                    c23713a.f74170e.m81630a();
                                    if (!TextUtils.isEmpty(absolutePath)) {
                                        set.remove(absolutePath);
                                    }
                                    c23698b = c23713a.f74171f;
                                }
                                c23698b.m81629b();
                            } catch (Throwable th) {
                                if (0 != 0) {
                                    c23713a.f74170e.m81630a();
                                }
                                if (!TextUtils.isEmpty(null)) {
                                    C23713a.f74166a.remove(null);
                                }
                                c23713a.f74171f.m81629b();
                                throw th;
                            }
                        } catch (UCKnownException e) {
                            throw e;
                        } catch (Throwable th2) {
                            if ((th2.getCause() instanceof ErrnoException) && ((ErrnoException) th2.getCause()).errno == OsConstants.ENOSPC) {
                                ErrorCode.STORAGE_SPACE_NOT_ENOUGH.report();
                            }
                            throw new UCKnownException(th2);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }

            @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
            /* JADX INFO: renamed from: e */
            public final String mo81673e() {
                return "Setup.extract";
            }
        };
        abstractCallableC23708c.f74129a = new AbstractCallableC23708c.b() { // from class: com.uc.webview.internal.setup.d.1
            @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c.b
            /* JADX INFO: renamed from: a */
            public final void mo81676a() {
                C23796d.m82068a(C23796d.this, null);
            }

            @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c.b
            /* JADX INFO: renamed from: a */
            public final void mo81677a(UCKnownException uCKnownException) {
                C23796d.m82068a(C23796d.this, uCKnownException);
            }
        };
        abstractCallableC23708c.f74130b = this.f74599d;
        abstractCallableC23708c.mo81668a();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m82068a(C23796d c23796d, UCKnownException uCKnownException) {
        U4Engine.Extractor.Client client;
        boolean z = uCKnownException == null;
        Log.m81516d("Setup.extract", "doExtraction finish isSuccess:" + z + ", exists:" + c23796d.f74598c + ", mClient:" + c23796d.f74597b, uCKnownException);
        if (c23796d.f74598c || (client = c23796d.f74597b) == null) {
            return;
        }
        if (z) {
            if (!c23796d.m82069a()) {
                c23796d.f74597b.onFailed(c23796d.f74603h);
                return;
            } else {
                c23796d.f74597b.onSuccess(c23796d.f74602g);
                return;
            }
        }
        client.onFailed(uCKnownException);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m82072d(C23796d c23796d) {
        Log.m81515d("Setup.extract", "doExtraction exists, not need to extract");
        if (!c23796d.m82069a()) {
            U4Engine.Extractor.Client client = c23796d.f74597b;
            if (client != null) {
                client.onFailed(c23796d.f74603h);
                return;
            }
            return;
        }
        c23796d.f74598c = true;
        U4Engine.Extractor.Client client2 = c23796d.f74597b;
        if (client2 != null) {
            client2.onExists(c23796d.f74601f, c23796d.f74602g);
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ boolean m82073e(C23796d c23796d) {
        Log.m81515d("Setup.extract", "doExtraction start file: " + c23796d.f74601f.getAbsolutePath() + ", outDir:" + c23796d.f74602g.getAbsolutePath());
        U4Engine.Extractor.Client client = c23796d.f74597b;
        if (client != null) {
            return client.onStart(c23796d.f74601f, c23796d.f74602g);
        }
        return true;
    }
}
