package com.p1574uc.webview.internal.setup;

import android.content.Context;
import android.text.TextUtils;
import com.p1574uc.webview.base.ErrorCode;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.p1576io.C23700d;
import com.p1574uc.webview.base.p1576io.PathUtils;
import com.p1574uc.webview.base.task.AbstractCallableC23708c;
import com.p1574uc.webview.base.timing.StartupTimingKeys;
import com.p1574uc.webview.export.extension.IUrlDownloader;
import com.p1574uc.webview.export.extension.U4Engine;
import com.p1574uc.webview.export.extension.UCPlayer;
import com.p1574uc.webview.internal.C23766e;
import com.p1574uc.webview.internal.setup.download.IDownloadHandle;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.j */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23806j implements UCPlayer.Updater {

    /* JADX INFO: renamed from: a */
    private static AtomicBoolean f74703a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    private Context f74704b;

    /* JADX INFO: renamed from: c */
    private String f74705c;

    /* JADX INFO: renamed from: d */
    private UCPlayer.UpdaterClient f74706d;

    /* JADX INFO: renamed from: e */
    private IUrlDownloader f74707e;

    /* JADX INFO: renamed from: f */
    private IDownloadHandle f74708f;

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.j$a */
    /* JADX INFO: compiled from: U4Source */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final C23806j f74714a = new C23806j(0);
    }

    public /* synthetic */ C23806j(byte b) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static C23806j m82143a() {
        return a.f74714a;
    }

    private C23806j() {
        this.f74706d = null;
        this.f74707e = null;
        this.f74708f = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static boolean m82149b(File file) {
        return new File(file, "libu3player.so").exists();
    }

    /* JADX INFO: renamed from: a */
    public static void m82146a(String str) {
        Log.m81515d("Setup.player", "updateLibPath:".concat(String.valueOf(str)));
        GlobalSettings.set(200, "so_dir: ".concat(String.valueOf(str)));
    }

    @Override // com.uc.webview.export.extension.UCPlayer.Updater
    public final UCPlayer.Updater setContext(Context context) {
        this.f74704b = context != null ? context.getApplicationContext() : null;
        return this;
    }

    @Override // com.uc.webview.export.extension.UCPlayer.Updater
    public final UCPlayer.Updater setClient(UCPlayer.UpdaterClient updaterClient) {
        this.f74706d = updaterClient;
        return this;
    }

    @Override // com.uc.webview.export.extension.UCPlayer.Updater
    public final UCPlayer.Updater setUrl(String str) {
        this.f74705c = str;
        return this;
    }

    @Override // com.uc.webview.export.extension.UCPlayer.Updater
    public final UCPlayer.Updater setDownloader(IUrlDownloader iUrlDownloader) {
        this.f74707e = iUrlDownloader;
        return this;
    }

    @Override // com.uc.webview.export.extension.UCPlayer.Updater
    public final void start() throws UCKnownException {
        IDownloadHandle iDownloadHandleCreate = IDownloadHandle.Instance.create();
        this.f74708f = iDownloadHandleCreate;
        if (iDownloadHandleCreate == null) {
            Log.m81521w("Setup.player", "update feature is disabled, please update u4sdk or choose other init type");
            ErrorCode.UPDATE_FEATURE_DISABLED.report();
        }
        if (f74703a.getAndSet(true)) {
            ErrorCode.UPDATE_INIT_DUPLICATED.report();
        }
        if (TextUtils.isEmpty(this.f74705c)) {
            ErrorCode.UPDATE_INVALID_URL.report();
        }
        AbstractCallableC23708c abstractCallableC23708c = new AbstractCallableC23708c() { // from class: com.uc.webview.internal.setup.j.4
            @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
            /* JADX INFO: renamed from: f */
            public final int mo81674f() {
                return StartupTimingKeys.PLAYER_INITIALIZER;
            }

            @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c, java.util.concurrent.Callable
            public final /* synthetic */ AbstractCallableC23708c.c call() throws Exception {
                return super.call();
            }

            @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
            /* JADX INFO: renamed from: d */
            public final void mo81672d() {
                if (C23766e.m81802e()) {
                    ErrorCode.UPDATE_FAILED_BECAUSE_FALLBACK_SYSTEM.report();
                }
                if (!GlobalSettings.getBoolValue(100)) {
                    ErrorCode.UPDATE_UC_PLAYER_DISABLED.report();
                }
                C23806j.m82152e(C23806j.this);
            }

            @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
            /* JADX INFO: renamed from: e */
            public final String mo81673e() {
                return "Setup.player";
            }
        };
        abstractCallableC23708c.f74129a = new AbstractCallableC23708c.b() { // from class: com.uc.webview.internal.setup.j.3
            @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c.b
            /* JADX INFO: renamed from: a */
            public final void mo81677a(UCKnownException uCKnownException) {
                C23806j.m82144a(C23806j.this, (File) null, uCKnownException);
            }
        };
        abstractCallableC23708c.mo81668a();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m82145a(C23806j c23806j, File file, File file2) {
        U4Engine.createExtractor().setContext(c23806j.f74704b).setCompressedFile(file).setSpecifiedDir(file2).setClient(new U4Engine.Extractor.Client() { // from class: com.uc.webview.internal.setup.j.2
            @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
            public final boolean onStart(File file3, File file4) {
                return true;
            }

            @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
            public final void onExists(File file3, File file4) {
                C23806j.m82144a(C23806j.this, file4, (UCKnownException) null);
            }

            @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
            public final void onSuccess(File file3) {
                C23806j.m82144a(C23806j.this, file3, (UCKnownException) null);
            }

            @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
            public final void onFailed(UCKnownException uCKnownException) {
                C23806j.m82144a(C23806j.this, (File) null, uCKnownException);
            }
        }).start();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m82144a(C23806j c23806j, File file, UCKnownException e) {
        if (e == null) {
            try {
                if (!m82149b(file)) {
                    ErrorCode.UPDATE_MISSING_UCPLAYER_SO.report();
                }
            } catch (UCKnownException e2) {
                e = e2;
            } catch (Throwable th) {
                e = new UCKnownException(th);
            }
        }
        boolean z = e == null;
        Log.m81516d("Setup.player", "onFinished isSuccess:" + z + ", mClient:" + c23806j.f74706d, e);
        if (z) {
            m82146a(file.getAbsolutePath());
            c23806j.f74706d.onSuccess(file.getAbsolutePath());
        } else {
            c23806j.f74706d.onFailed(e);
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m82152e(C23806j c23806j) {
        Log.m81515d("Setup.player", "odUpdating");
        c23806j.f74708f.setUrl(c23806j.f74705c).setSpecifiedDir(PathUtils.getDirCacheUpdate(c23806j.f74704b)).setDownloader(c23806j.f74707e).setClient(new IDownloadHandle.Client() { // from class: com.uc.webview.internal.setup.j.1

            /* JADX INFO: renamed from: b */
            private File f74710b = null;

            @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
            public final boolean onStart(String str) {
                Log.m81515d("Setup.player", "Download.onStart:".concat(String.valueOf(str)));
                if (C23806j.this.f74706d == null) {
                    return true;
                }
                return C23806j.this.f74706d.onDownloadStart(C23806j.this.f74705c, C23806j.this.f74708f);
            }

            @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
            public final void onProgress(int i) {
                if (C23806j.this.f74706d != null) {
                    C23806j.this.f74706d.onDownloadProgress(i);
                }
            }

            @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
            public final void onSuccess(File file, long j, long j2) {
                File fileM82153a = m82153a(j, j2);
                Log.m81515d("Setup.player", "Download.onSuccess:" + file.getAbsolutePath() + ", extractDir:" + fileM82153a.getAbsolutePath());
                if (C23806j.this.f74706d != null) {
                    C23806j.this.f74706d.onDownloadFinish(C23806j.this.f74705c, file);
                }
                C23806j.m82145a(C23806j.this, file, fileM82153a);
            }

            @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
            public final void onFailed(UCKnownException uCKnownException) {
                Log.m81521w("Setup.player", "Download.onFailed:" + uCKnownException.errMsg());
                C23806j.m82144a(C23806j.this, (File) null, uCKnownException);
            }

            /* JADX INFO: renamed from: a */
            private File m82153a(long j, long j2) {
                if (this.f74710b == null) {
                    File file = new File(PathUtils.m81613f(C23806j.this.f74704b), PathUtils.generateName(C23806j.this.f74705c, j, j2));
                    this.f74710b = file;
                    C23700d.m81633a(file);
                    Log.m81515d("Setup.player", "downloadExtractDir:" + this.f74710b.getAbsolutePath() + ", for url:" + C23806j.this.f74705c);
                }
                return this.f74710b;
            }

            @Override // com.uc.webview.internal.setup.download.IDownloadHandle.Client
            public final boolean onGetSizeInfo(String str, long j, long j2) {
                if (C23808l.m82160a(m82153a(j, j2))) {
                    if (!C23806j.m82149b(this.f74710b)) {
                        return true;
                    }
                    Log.m81515d("Setup.player", "Download.onGetSizeInfo:u4 exists");
                    C23806j.m82144a(C23806j.this, this.f74710b, (UCKnownException) null);
                    return false;
                }
                Log.m81515d("Setup.player", "Download.canReuse url is updated and need download");
                return true;
            }
        }).start();
    }
}
