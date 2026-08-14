package com.p1574uc.webview.internal.setup.download.impl;

import com.p1574uc.webview.base.ErrorCode;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.p1576io.C23698b;
import com.p1574uc.webview.base.p1576io.C23700d;
import com.p1574uc.webview.base.p1576io.PathUtils;
import com.p1574uc.webview.export.extension.IUrlDownloader;
import com.p1574uc.webview.internal.setup.download.impl.C23800b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.HashMap;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.download.impl.a */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23799a implements IUrlDownloader, C23800b.a {

    /* JADX INFO: renamed from: d */
    private String f74623d = null;

    /* JADX INFO: renamed from: a */
    a f74620a = null;

    /* JADX INFO: renamed from: b */
    int f74621b = 0;

    /* JADX INFO: renamed from: c */
    int f74622c = 0;

    /* JADX INFO: renamed from: e */
    private File f74624e = null;

    /* JADX INFO: renamed from: f */
    private File f74625f = null;

    /* JADX INFO: renamed from: g */
    private C23698b f74626g = null;

    /* JADX INFO: renamed from: h */
    private int f74627h = 0;

    /* JADX INFO: renamed from: i */
    private long f74628i = 0;

    /* JADX INFO: renamed from: j */
    private long f74629j = 0;

    /* JADX INFO: renamed from: k */
    private long f74630k = 0;

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.download.impl.a$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a extends IUrlDownloader.Client {
        /* JADX INFO: renamed from: a */
        public void mo82085a(UCKnownException uCKnownException) {
        }

        /* JADX INFO: renamed from: a */
        public void mo82086a(File file, long j, long j2) {
        }

        /* JADX INFO: renamed from: a */
        public boolean mo82087a(String str, long j, long j2) {
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m82089a() {
        long j;
        long j2;
        UCKnownException uCKnownException = null;
        try {
            C23800b c23800bM82088a = m82088a((C23800b.a) null);
            if (!c23800bM82088a.m82094a() || !c23800bM82088a.m82095b() || c23800bM82088a.f74635e <= 0) {
                Log.m81521w("UpdDlder", "startHead failed statusCode:" + c23800bM82088a.f74634d + ", length:" + c23800bM82088a.f74635e);
                ErrorCode.UPDATE_GET_URL_FILE_INFO_FAILED.report();
            }
            j = c23800bM82088a.f74635e;
            this.f74628i = j;
            j2 = c23800bM82088a.f74636f;
            this.f74630k = j2;
        } catch (UCKnownException e) {
            uCKnownException = e;
        } catch (Throwable th) {
            uCKnownException = new UCKnownException(th);
        }
        if (!this.f74620a.mo82087a(this.f74623d, j, j2)) {
            Log.m81519i("UpdDlder", "u4 exists, interrupt download");
            return false;
        }
        String strGenerateName = PathUtils.generateName(this.f74623d, this.f74628i, this.f74630k);
        C23700d.m81633a(this.f74624e);
        File file = new File(this.f74624e, strGenerateName);
        this.f74625f = file;
        C23698b c23698b = new C23698b(file);
        this.f74626g = c23698b;
        c23698b.m81628a();
        Log.m81515d("UpdDlder", "startDownload url:" + this.f74623d + ", downloadFile:" + this.f74625f.getAbsolutePath());
        long length = this.f74625f.length();
        this.f74629j = length;
        long j3 = this.f74628i;
        if (length != j3) {
            if (!this.f74620a.onStart()) {
                Log.m81515d("UpdDlder", "startDownload interrupt, url:" + this.f74623d);
                ErrorCode.UPDATE_DOWNLOAD_INTERRUPTED.report();
            }
            try {
                if (!this.f74625f.exists()) {
                    C23700d.m81647b("UpdDlder-cd", this.f74625f);
                }
                if (length < this.f74628i) {
                    Log.m81515d("UpdDlder", "continueDownload recoverSize:" + length + ", totalSize:" + this.f74628i);
                    C23800b c23800bM82088a2 = m82088a(this);
                    if (length > 0) {
                        String str = "bytes=" + length + "-" + this.f74628i;
                        if (c23800bM82088a2.f74633c == null) {
                            c23800bM82088a2.f74633c = new HashMap();
                        }
                        c23800bM82088a2.f74633c.put("Range", str);
                    }
                    c23800bM82088a2.m82094a();
                }
            } catch (Throwable th2) {
                Log.m81522w("UpdDlder", "continueDownload failed", th2);
            }
            Log.m81515d("UpdDlder", "continueDownload file:" + this.f74625f.getAbsolutePath() + ", size:" + this.f74625f.length() + ", lastModified:" + this.f74625f.lastModified() + ", totalSize:" + this.f74628i);
            if (this.f74625f.length() != this.f74628i) {
                ErrorCode.UPDATE_DOWNLOAD_SIZE_NOT_MATCH.report();
            }
            Log.m81515d("UpdDlder", "startDownload success");
            this.f74620a.onSuccess(this.f74625f.getAbsolutePath(), this.f74628i, this.f74630k);
        } else {
            this.f74620a.mo82086a(this.f74625f, j3, this.f74630k);
        }
        boolean z = uCKnownException == null;
        if (!z) {
            Log.m81515d("UpdDlder", "startDownload failed:" + uCKnownException.errMsg());
            this.f74620a.mo82085a(uCKnownException);
        }
        C23698b c23698b2 = this.f74626g;
        if (c23698b2 != null) {
            c23698b2.m81629b();
        }
        return z;
    }

    @Override // com.p1574uc.webview.internal.setup.download.impl.C23800b.a
    /* JADX INFO: renamed from: a */
    public final void mo82090a(InputStream inputStream) {
        Log.m81515d("UpdDlder", "onBodyReceived stream:".concat(String.valueOf(inputStream)));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(this.f74625f, true);
            try {
                byte[] bArr = new byte[51200];
                do {
                    int i = inputStream.read(bArr);
                    if (i > 0) {
                        int i2 = 0;
                        fileOutputStream.write(bArr, 0, i);
                        long j = this.f74629j + ((long) i);
                        this.f74629j = j;
                        long j2 = this.f74628i;
                        int i3 = 100;
                        if (j2 > 0) {
                            i2 = j > j2 ? 100 : (int) ((j * 100.0f) / j2);
                        }
                        int i4 = this.f74627h;
                        if (i2 >= i4) {
                            if (i4 <= 80) {
                                i3 = i4 + 20;
                            }
                            this.f74627h = i3;
                            this.f74620a.onProgressChanged(i2);
                        }
                    }
                    if (i <= 0) {
                        break;
                    }
                } while (this.f74629j < this.f74628i);
                C23700d.m81636a(fileOutputStream);
            } catch (Throwable th) {
                C23700d.m81636a(fileOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                Log.m81516d("UpdDlder", "readBody failed", th2);
            } finally {
                C23700d.m81636a(inputStream);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private C23800b m82088a(C23800b.a aVar) {
        C23800b c23800b = new C23800b(this.f74623d, aVar);
        int i = this.f74621b;
        if (i > 0) {
            c23800b.f74631a = i;
        }
        int i2 = this.f74622c;
        if (i2 > 0) {
            c23800b.f74632b = i2;
        }
        return c23800b;
    }

    @Override // com.p1574uc.webview.export.extension.IUrlDownloader
    public final synchronized boolean start(String str, String str2, IUrlDownloader.Client client) {
        Log.m81515d("UpdDlder", "start url:" + str + ", savedPath:" + str2);
        this.f74623d = str;
        this.f74624e = new File(str2);
        return m82089a();
    }

    @Override // com.p1574uc.webview.export.extension.IUrlDownloader
    public final synchronized void stop() {
        Log.m81515d("UpdDlder", "stop not support");
    }

    @Override // com.p1574uc.webview.export.extension.IUrlDownloader
    public final synchronized void delete() {
        C23698b c23698b;
        try {
            if (this.f74625f != null && (c23698b = this.f74626g) != null) {
                c23698b.m81628a();
                Log.m81515d("UpdDlder", "delete [" + this.f74625f.getAbsolutePath() + "] for url:" + this.f74623d);
                C23700d.m81649c("UpdDlder-dl", this.f74625f);
                this.f74626g.m81629b();
                C23698b c23698b2 = this.f74626g;
                try {
                    C23700d.m81649c(c23698b2.f74101b, c23698b2.f74100a);
                } catch (Throwable th) {
                    Log.m81522w(c23698b2.f74101b, "delete failed", th);
                }
            }
        } catch (Throwable th2) {
            Log.m81522w("UpdDlder", "delete failed", th2);
        }
    }
}
