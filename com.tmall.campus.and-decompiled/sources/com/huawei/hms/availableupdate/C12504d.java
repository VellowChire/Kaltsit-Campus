package com.huawei.hms.availableupdate;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.provider.UpdateProvider;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.FileUtil;
import com.huawei.hms.utils.IOUtils;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.huawei.hms.availableupdate.d */
/* JADX INFO: compiled from: UpdateDownload.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12504d implements InterfaceC12506e {

    /* JADX INFO: renamed from: a */
    public final Context f53035a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12514k f53036b = new C12513j();

    /* JADX INFO: renamed from: c */
    public final C12498a f53037c = new C12498a();

    /* JADX INFO: renamed from: d */
    public InterfaceC12508f f53038d;

    /* JADX INFO: renamed from: e */
    public File f53039e;

    /* JADX INFO: renamed from: com.huawei.hms.availableupdate.d$a */
    /* JADX INFO: compiled from: UpdateDownload.java */
    public class a extends C12500b {

        /* JADX INFO: renamed from: b */
        public long f53040b;

        /* JADX INFO: renamed from: c */
        public int f53041c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f53042d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f53043e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(File file, int i, int i2, String str) {
            super(file, i);
            this.f53042d = i2;
            this.f53043e = str;
            this.f53040b = 0L;
            this.f53041c = C12504d.this.f53037c.m56285a();
        }

        /* JADX INFO: renamed from: a */
        public final void m56310a(int i) {
            C12504d.this.f53037c.m56286a(C12504d.this.m56309b(), i, this.f53043e);
            C12504d.this.m56306a(2100, i, this.f53042d);
        }

        @Override // com.huawei.hms.availableupdate.C12500b, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            super.write(bArr, i, i2);
            int i3 = this.f53041c + i2;
            this.f53041c = i3;
            if (i3 > 209715200) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (Math.abs(jCurrentTimeMillis - this.f53040b) > 1000) {
                this.f53040b = jCurrentTimeMillis;
                m56310a(this.f53041c);
            }
            int i4 = this.f53041c;
            if (i4 == this.f53042d) {
                m56310a(i4);
            }
        }
    }

    public C12504d(Context context) {
        this.f53035a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: b */
    public Context m56309b() {
        return this.f53035a;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m56307a(InterfaceC12508f interfaceC12508f) {
        this.f53038d = interfaceC12508f;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m56306a(int i, int i2, int i3) {
        InterfaceC12508f interfaceC12508f = this.f53038d;
        if (interfaceC12508f != null) {
            interfaceC12508f.mo56301a(i, i2, i3, this.f53039e);
        }
    }

    @Override // com.huawei.hms.availableupdate.InterfaceC12506e
    /* JADX INFO: renamed from: a */
    public void mo56299a() {
        HMSLog.m57339i("UpdateDownload", "Enter cancel.");
        m56307a((InterfaceC12508f) null);
        this.f53036b.mo56342a();
    }

    @Override // com.huawei.hms.availableupdate.InterfaceC12506e
    /* JADX INFO: renamed from: a */
    public void mo56300a(InterfaceC12508f interfaceC12508f, C12510g c12510g) {
        Checker.checkNonNull(interfaceC12508f, "callback must not be null.");
        HMSLog.m57339i("UpdateDownload", "Enter downloadPackage.");
        m56307a(interfaceC12508f);
        if (c12510g != null && c12510g.m56339a()) {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                HMSLog.m57337e("UpdateDownload", "In downloadPackage, Invalid external storage for downloading file.");
                m56306a(2204, 0, 0);
                return;
            }
            String str = c12510g.f53060b;
            if (TextUtils.isEmpty(str)) {
                HMSLog.m57337e("UpdateDownload", "In DownloadHelper.downloadPackage, Download the package,  packageName is null: ");
                m56306a(2201, 0, 0);
                return;
            }
            File localFile = UpdateProvider.getLocalFile(this.f53035a, str + ".apk");
            this.f53039e = localFile;
            if (localFile == null) {
                HMSLog.m57337e("UpdateDownload", "In downloadPackage, Failed to get local file for downloading.");
                m56306a(2204, 0, 0);
                return;
            }
            File parentFile = localFile.getParentFile();
            if (parentFile == null || !(parentFile.mkdirs() || parentFile.isDirectory())) {
                HMSLog.m57337e("UpdateDownload", "In downloadPackage, Failed to create directory for downloading file.");
                m56306a(2201, 0, 0);
                return;
            } else if (parentFile.getUsableSpace() < c12510g.f53062d * 3) {
                HMSLog.m57337e("UpdateDownload", "In downloadPackage, No space for downloading file.");
                m56306a(2203, 0, 0);
                return;
            } else {
                try {
                    m56308a(c12510g);
                    return;
                } catch (C12512i unused) {
                    HMSLog.m57340w("UpdateDownload", "In downloadPackage, Canceled to download the update file.");
                    m56306a(2101, 0, 0);
                    return;
                }
            }
        }
        HMSLog.m57337e("UpdateDownload", "In downloadPackage, Invalid update info.");
        m56306a(2201, 0, 0);
    }

    /* JADX INFO: renamed from: a */
    public void m56308a(C12510g c12510g) throws C12512i {
        String str;
        HMSLog.m57339i("UpdateDownload", "Enter downloadPackage.");
        C12500b c12500bM56305a = null;
        try {
            try {
                str = c12510g.f53060b;
            } catch (IOException e) {
                HMSLog.m57337e("UpdateDownload", "In DownloadHelper.downloadPackage, Failed to download." + e.getMessage());
                m56306a(2201, 0, 0);
            }
            if (TextUtils.isEmpty(str)) {
                HMSLog.m57337e("UpdateDownload", "In DownloadHelper.downloadPackage, Download the package,  packageName is null: ");
                m56306a(2201, 0, 0);
                return;
            }
            this.f53037c.m56287a(m56309b(), str);
            if (this.f53037c.m56291b(c12510g.f53061c, c12510g.f53062d, c12510g.f53063e)) {
                if (this.f53037c.m56285a() == this.f53037c.m56289b()) {
                    if (FileUtil.verifyHash(c12510g.f53063e, this.f53039e)) {
                        m56306a(2000, 0, 0);
                        return;
                    } else {
                        this.f53037c.m56288a(c12510g.f53061c, c12510g.f53062d, c12510g.f53063e);
                        c12500bM56305a = m56305a(this.f53039e, c12510g.f53062d, str);
                    }
                } else {
                    c12500bM56305a = m56305a(this.f53039e, c12510g.f53062d, str);
                    c12500bM56305a.m56295a(this.f53037c.m56285a());
                }
            } else {
                this.f53037c.m56288a(c12510g.f53061c, c12510g.f53062d, c12510g.f53063e);
                c12500bM56305a = m56305a(this.f53039e, c12510g.f53062d, str);
            }
            int iMo56341a = this.f53036b.mo56341a(c12510g.f53061c, c12500bM56305a, this.f53037c.m56285a(), this.f53037c.m56289b(), this.f53035a);
            if (iMo56341a != 200 && iMo56341a != 206) {
                HMSLog.m57337e("UpdateDownload", "In DownloadHelper.downloadPackage, Download the package, HTTP code: " + iMo56341a);
                m56306a(2201, 0, 0);
                return;
            }
            if (!FileUtil.verifyHash(c12510g.f53063e, this.f53039e)) {
                m56306a(2202, 0, 0);
            } else {
                m56306a(2000, 0, 0);
            }
        } finally {
            this.f53036b.close();
            IOUtils.closeQuietly((OutputStream) null);
        }
    }

    /* JADX INFO: renamed from: a */
    public final C12500b m56305a(File file, int i, String str) throws IOException {
        return new a(file, i, i, str);
    }
}
