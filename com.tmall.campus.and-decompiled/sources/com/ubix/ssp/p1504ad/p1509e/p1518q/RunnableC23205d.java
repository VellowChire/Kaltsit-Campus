package com.ubix.ssp.p1504ad.p1509e.p1518q;

import com.ubix.ssp.p1504ad.p1509e.p1525s.C23236c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1554z.C23353a;
import java.io.File;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.d */
/* JADX INFO: loaded from: classes7.dex */
class RunnableC23205d implements Runnable {

    /* JADX INFO: renamed from: a */
    private String f72363a;

    /* JADX INFO: renamed from: b */
    private File f72364b;

    /* JADX INFO: renamed from: c */
    private int f72365c;

    /* JADX INFO: renamed from: d */
    private boolean f72366d;

    /* JADX INFO: renamed from: e */
    private InterfaceC23203b f72367e;

    public RunnableC23205d(String str, File file, InterfaceC23203b interfaceC23203b) {
        this.f72363a = str;
        this.f72364b = file;
        this.f72367e = interfaceC23203b;
    }

    /* JADX INFO: renamed from: a */
    public int m79413a() {
        return this.f72365c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f9 A[Catch: all -> 0x0058, TRY_LEAVE, TryCatch #8 {all -> 0x0058, blocks: (B:7:0x0024, B:8:0x002b, B:10:0x0033, B:12:0x0037, B:22:0x005f, B:23:0x0063, B:25:0x0086, B:27:0x008d, B:28:0x0097, B:30:0x009f, B:31:0x00a4, B:33:0x00aa, B:52:0x00dc, B:61:0x00f3, B:63:0x00f9, B:60:0x00f0, B:53:0x00df, B:55:0x00e3, B:57:0x00e9), top: B:88:0x000c, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0104 A[Catch: Exception -> 0x00be, TRY_ENTER, TryCatch #2 {Exception -> 0x00be, blocks: (B:34:0x00b3, B:65:0x0104, B:67:0x0109, B:69:0x010e), top: B:84:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0109 A[Catch: Exception -> 0x00be, TryCatch #2 {Exception -> 0x00be, blocks: (B:34:0x00b3, B:65:0x0104, B:67:0x0109, B:69:0x010e), top: B:84:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010e A[Catch: Exception -> 0x00be, TRY_LEAVE, TryCatch #2 {Exception -> 0x00be, blocks: (B:34:0x00b3, B:65:0x0104, B:67:0x0109, B:69:0x010e), top: B:84:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011c A[Catch: Exception -> 0x0118, TryCatch #7 {Exception -> 0x0118, blocks: (B:72:0x0114, B:76:0x011c, B:78:0x0121), top: B:86:0x0114 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0121 A[Catch: Exception -> 0x0118, TRY_LEAVE, TryCatch #7 {Exception -> 0x0118, blocks: (B:72:0x0114, B:76:0x011c, B:78:0x0121), top: B:86:0x0114 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0114 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Throwable {
        InputStream inputStream;
        ?? r3;
        RandomAccessFile randomAccessFile;
        Exception e;
        InterfaceC23203b interfaceC23203b;
        File file;
        ?? M79626a = 1;
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                try {
                    this.f72365c = 1;
                    M79626a = C23236c.m79626a(this.f72363a);
                } catch (Exception e2) {
                    C23329t.m80221d("ResourceDownloadManager", "关闭文件过程中 发生异常");
                    e2.printStackTrace();
                    return;
                }
            } catch (Exception e3) {
                e = e3;
                M79626a = 0;
            } catch (Throwable th) {
                th = th;
                M79626a = 0;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            randomAccessFile = new RandomAccessFile(this.f72364b, "rwd");
        } catch (Exception e4) {
            e = e4;
            M79626a = M79626a;
            randomAccessFile = null;
            inputStream = null;
            e.printStackTrace();
            try {
                file = this.f72364b;
                if (file != null) {
                    this.f72364b.delete();
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
            this.f72365c = 3;
            interfaceC23203b = this.f72367e;
            if (interfaceC23203b != null) {
            }
            if (randomAccessFile != null) {
            }
            if (inputStream != null) {
            }
            if (M79626a == 0) {
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
            r3 = M79626a;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (Exception e5) {
                    C23329t.m80221d("ResourceDownloadManager", "关闭文件过程中 发生异常");
                    e5.printStackTrace();
                    throw th;
                }
            }
            if (inputStream != null) {
                inputStream.close();
            }
            if (r3 != 0) {
                r3.disconnect();
            }
            throw th;
        }
        try {
            inputStream = M79626a.getInputStream();
            try {
                byte[] bArr = new byte[8192];
                randomAccessFile.seek(0L);
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        File file2 = new File(this.f72364b.getPath().substring(0, this.f72364b.getPath().lastIndexOf(".")));
                        if (this.f72364b.renameTo(file2)) {
                            this.f72365c = 2;
                            InterfaceC23203b interfaceC23203b2 = this.f72367e;
                            if (interfaceC23203b2 != null) {
                                interfaceC23203b2.mo79404a(this.f72363a, file2.getPath());
                            }
                        } else {
                            if (this.f72364b.exists()) {
                                this.f72364b.delete();
                            }
                            this.f72365c = 3;
                            InterfaceC23203b interfaceC23203b3 = this.f72367e;
                            if (interfaceC23203b3 != null) {
                                interfaceC23203b3.mo79403a(this.f72363a, C23353a.m80318f(5, "资源下载错误"), null);
                            }
                        }
                        randomAccessFile.close();
                        inputStream.close();
                        M79626a.disconnect();
                        return;
                    }
                    if (this.f72366d) {
                        C23329t.m80217b("ResourceDownloadManager", "下载过程 设置了 暂停");
                        M79626a.disconnect();
                        randomAccessFile.close();
                        inputStream.close();
                        try {
                            randomAccessFile.close();
                            inputStream.close();
                            M79626a.disconnect();
                            return;
                        } catch (Exception e6) {
                            C23329t.m80221d("ResourceDownloadManager", "关闭文件过程中 发生异常");
                            e6.printStackTrace();
                            return;
                        }
                    }
                    randomAccessFile.write(bArr, 0, i);
                }
            } catch (Exception e7) {
                e = e7;
                e.printStackTrace();
                file = this.f72364b;
                if (file != null && file.exists()) {
                    this.f72364b.delete();
                }
                this.f72365c = 3;
                interfaceC23203b = this.f72367e;
                if (interfaceC23203b != null) {
                    interfaceC23203b.mo79403a(this.f72363a, C23353a.m80318f(5, "资源下载错误"), null);
                }
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                if (M79626a == 0) {
                    M79626a.disconnect();
                }
            }
        } catch (Exception e8) {
            e = e8;
            inputStream = null;
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
            randomAccessFile2 = randomAccessFile;
            r3 = M79626a;
            if (randomAccessFile2 != null) {
            }
            if (inputStream != null) {
            }
            if (r3 != 0) {
            }
            throw th;
        }
    }
}
