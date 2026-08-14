package com.p1574uc.webview.internal.setup.download.impl;

import com.anythink.core.common.p120g.C4598c;
import com.p1574uc.webview.base.ErrorCode;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.annotations.Reflection;
import com.p1574uc.webview.base.task.C23711f;
import com.p1574uc.webview.export.extension.IUrlDownloader;
import com.p1574uc.webview.internal.setup.download.IDownloadHandle;
import com.p1574uc.webview.internal.setup.download.impl.C23799a;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
class DownloadHandle implements IDownloadHandle {

    /* JADX INFO: renamed from: a */
    private static final AtomicInteger f74606a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b */
    private C23711f f74607b = null;

    /* JADX INFO: renamed from: c */
    private IDownloadHandle.Client f74608c = null;

    /* JADX INFO: renamed from: d */
    private C23799a.a f74609d = null;

    /* JADX INFO: renamed from: e */
    private IUrlDownloader f74610e = null;

    /* JADX INFO: renamed from: f */
    private String f74611f = null;

    /* JADX INFO: renamed from: g */
    private File f74612g = null;

    /* JADX INFO: renamed from: h */
    private File f74613h = null;

    /* JADX INFO: renamed from: i */
    private long f74614i = 0;

    /* JADX INFO: renamed from: j */
    private long f74615j = 0;

    /* JADX INFO: renamed from: k */
    private long f74616k = 0;

    @Reflection
    public static IDownloadHandle create() {
        return new DownloadHandle();
    }

    private DownloadHandle() {
    }

    /* JADX INFO: renamed from: a */
    private void m82076a() {
        synchronized (this) {
            try {
                C23711f c23711f = this.f74607b;
                if (c23711f != null) {
                    c23711f.f74154a.quitSafely();
                }
                this.f74607b = null;
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m82077a(long j) {
        Runnable runnable = new Runnable() { // from class: com.uc.webview.internal.setup.download.impl.DownloadHandle.1
            @Override // java.lang.Runnable
            public final void run() {
                DownloadHandle.m82078a(DownloadHandle.this);
            }
        };
        synchronized (this) {
            try {
                if (this.f74607b == null) {
                    this.f74607b = new C23711f(C23711f.m81688a("dl" + f74606a.getAndIncrement()));
                }
                this.f74607b.f74155b.postDelayed(runnable, j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.p1574uc.webview.internal.setup.download.IDownloadHandle
    public void delete() {
        IUrlDownloader iUrlDownloader = this.f74610e;
        if (iUrlDownloader != null) {
            iUrlDownloader.delete();
        }
    }

    @Override // com.uc.webview.export.extension.U4Engine.IDownloadHandle
    public void restart() {
        cancel();
        m82077a(0L);
    }

    @Override // com.uc.webview.export.extension.U4Engine.IDownloadHandle
    public void cancel() {
        m82076a();
    }

    @Override // com.p1574uc.webview.internal.setup.download.IDownloadHandle
    public IDownloadHandle setClient(IDownloadHandle.Client client) {
        this.f74608c = client;
        return this;
    }

    @Override // com.p1574uc.webview.internal.setup.download.IDownloadHandle
    public IDownloadHandle setDownloader(IUrlDownloader iUrlDownloader) {
        this.f74610e = iUrlDownloader;
        return this;
    }

    @Override // com.p1574uc.webview.internal.setup.download.IDownloadHandle
    public IDownloadHandle setUrl(String str) {
        this.f74611f = str;
        return this;
    }

    @Override // com.p1574uc.webview.internal.setup.download.IDownloadHandle
    public IDownloadHandle setSpecifiedDir(File file) {
        this.f74612g = file;
        return this;
    }

    @Override // com.p1574uc.webview.internal.setup.download.IDownloadHandle
    public String getUrl() {
        return this.f74611f;
    }

    @Override // com.p1574uc.webview.internal.setup.download.IDownloadHandle
    public long getRemoteSize() {
        return this.f74614i;
    }

    @Override // com.p1574uc.webview.internal.setup.download.IDownloadHandle
    public long getRemoteLastModified() {
        return this.f74615j;
    }

    @Override // com.p1574uc.webview.internal.setup.download.IDownloadHandle
    public File getSavedFile() {
        return this.f74613h;
    }

    public void finalize() throws Throwable {
        m82076a();
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.download.impl.DownloadHandle$a */
    /* JADX INFO: compiled from: U4Source */
    public class C23798a extends C23799a.a {

        /* JADX INFO: renamed from: b */
        private boolean f74619b;

        private C23798a() {
            this.f74619b = false;
        }

        public /* synthetic */ C23798a(DownloadHandle downloadHandle, byte b) {
            this();
        }

        @Override // com.uc.webview.export.extension.IUrlDownloader.Client
        public final boolean onStart() {
            Log.m81515d("DlHandle", "DClient.onStart");
            if (DownloadHandle.this.f74608c != null) {
                return DownloadHandle.this.f74608c.onStart(DownloadHandle.this.f74611f);
            }
            return true;
        }

        @Override // com.uc.webview.export.extension.IUrlDownloader.Client
        public final void onProgressChanged(int i) {
            Log.m81515d("DlHandle", "DClient.onProgressChanged:".concat(String.valueOf(i)));
            if (DownloadHandle.this.f74608c != null) {
                DownloadHandle.this.f74608c.onProgress(i);
            }
        }

        @Override // com.uc.webview.export.extension.IUrlDownloader.Client
        public final void onSuccess(String str, long j, long j2) {
            Log.m81519i("DlHandle", "DClient.onSuccess filePath:" + str + ", size:" + j);
            DownloadHandle.this.f74613h = new File(str);
            DownloadHandle.this.f74614i = j;
            DownloadHandle.this.f74615j = j2;
            if (!this.f74619b && !mo82087a(DownloadHandle.this.f74611f, DownloadHandle.this.f74614i, DownloadHandle.this.f74615j)) {
                Log.m81519i("DlHandle", "DClient.onSuccess u4 exists size:" + DownloadHandle.this.f74614i + "lastModified:" + DownloadHandle.this.f74615j + ", url:" + DownloadHandle.this.f74611f);
                return;
            }
            DownloadHandle.m82079a(DownloadHandle.this, (UCKnownException) null);
        }

        @Override // com.uc.webview.export.extension.IUrlDownloader.Client
        public final void onFailed(String str, Throwable th) {
            Log.m81522w("DlHandle", "DClient.onFailed msg:".concat(String.valueOf(str)), th);
            mo82085a(new UCKnownException(th));
        }

        @Override // com.p1574uc.webview.internal.setup.download.impl.C23799a.a
        /* JADX INFO: renamed from: a */
        public final boolean mo82087a(String str, long j, long j2) {
            this.f74619b = true;
            if (DownloadHandle.this.f74608c != null) {
                return DownloadHandle.this.f74608c.onGetSizeInfo(str, j, j2);
            }
            return true;
        }

        @Override // com.p1574uc.webview.internal.setup.download.impl.C23799a.a
        /* JADX INFO: renamed from: a */
        public final void mo82086a(File file, long j, long j2) {
            Log.m81515d("DlHandle", "DClient.onFileExists:" + file.getAbsolutePath() + ", length:" + file.length() + ", remoteSize:" + j + ", remoteLastModified:" + j2);
            DownloadHandle.this.f74613h = file;
            DownloadHandle.this.f74614i = j;
            DownloadHandle.this.f74615j = j2;
            DownloadHandle.m82079a(DownloadHandle.this, (UCKnownException) null);
        }

        @Override // com.p1574uc.webview.internal.setup.download.impl.C23799a.a
        /* JADX INFO: renamed from: a */
        public final void mo82085a(UCKnownException uCKnownException) {
            Log.m81515d("DlHandle", "DClient.onFailed:" + uCKnownException.errMsg());
            DownloadHandle.m82079a(DownloadHandle.this, uCKnownException);
        }
    }

    @Override // com.p1574uc.webview.internal.setup.download.IDownloadHandle
    public void start() {
        this.f74609d = new C23798a(this, (byte) 0);
        if (this.f74610e == null) {
            Log.m81515d("DlHandle", "checkConfigs use internal IUrlDownloader");
            C23799a c23799a = new C23799a();
            c23799a.f74620a = this.f74609d;
            c23799a.f74621b = GlobalSettings.getIntValue(159);
            c23799a.f74622c = GlobalSettings.getIntValue(158);
            this.f74610e = c23799a;
        } else {
            Log.m81515d("DlHandle", "checkConfigs use delegate IUrlDownloader");
        }
        m82077a(0L);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m82078a(DownloadHandle downloadHandle) {
        Log.m81515d("DlHandle", "startDownload url:" + downloadHandle.f74611f);
        downloadHandle.f74610e.start(downloadHandle.f74611f, downloadHandle.f74612g.getAbsolutePath(), downloadHandle.f74609d);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m82079a(DownloadHandle downloadHandle, UCKnownException uCKnownException) {
        boolean z;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = uCKnownException == null;
        try {
            if (z4) {
                IDownloadHandle.Client client = downloadHandle.f74608c;
                if (client != null) {
                    client.onSuccess(downloadHandle.f74613h, downloadHandle.f74614i, downloadHandle.f74615j);
                }
                downloadHandle.m82076a();
                return;
            }
            if (uCKnownException.errCode() == ErrorCode.UPDATE_DOWNLOAD_INTERRUPTED.code) {
                Log.m81521w("DlHandle", "onInterrupted, do not retry");
                downloadHandle.m82076a();
                return;
            }
            try {
                long j = downloadHandle.f74616k + 180000;
                downloadHandle.f74616k = j;
                if (j < C4598c.f12292a) {
                    Log.m81522w("DlHandle", "onFailed retry after 3 mins", uCKnownException);
                    try {
                        downloadHandle.m82077a(180000L);
                    } catch (Throwable th) {
                        th = th;
                        z3 = true;
                        z = z3;
                        try {
                            Log.m81522w("DlHandle", "finish failed", th);
                            if (!z4) {
                                downloadHandle.delete();
                            }
                            if (z3) {
                                downloadHandle.m82076a();
                                return;
                            }
                            return;
                        } catch (Throwable th2) {
                            if (z) {
                                downloadHandle.delete();
                            }
                            if (!z3) {
                                downloadHandle.m82076a();
                            }
                            throw th2;
                        }
                    }
                } else {
                    Log.m81522w("DlHandle", "onFailed retry multi times and failed", uCKnownException);
                    IDownloadHandle.Client client2 = downloadHandle.f74608c;
                    if (client2 != null) {
                        client2.onFailed(uCKnownException);
                    }
                    z2 = false;
                }
                downloadHandle.delete();
                if (z2) {
                    return;
                }
                downloadHandle.m82076a();
            } catch (Throwable th3) {
                th = th3;
                z = true;
                Log.m81522w("DlHandle", "finish failed", th);
                if (!z4) {
                }
                if (z3) {
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
