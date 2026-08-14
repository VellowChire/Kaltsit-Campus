package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.C24483bq;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.xiaomi.push.hb */
/* JADX INFO: loaded from: classes8.dex */
public class C24347hb {

    /* JADX INFO: renamed from: a */
    public static boolean f76882a = false;

    /* JADX INFO: renamed from: com.xiaomi.push.hb$a */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public Context f76883a;

        /* JADX INFO: renamed from: a */
        public InterfaceC24350he f76884a;

        public a(Context context, InterfaceC24350he interfaceC24350he) {
            this.f76884a = interfaceC24350he;
            this.f76883a = context;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            C24347hb.m85125c(this.f76883a, this.f76884a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m85120a(Context context) {
        File file = new File(context.getFilesDir() + "/tdReadTemp");
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    /* JADX INFO: renamed from: a */
    public static void m85121a(Context context, InterfaceC24350he interfaceC24350he) {
        C24173aj.m84029a(context).m84034a(new a(context, interfaceC24350he));
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a5, code lost:
    
        r15 = "TinyData read from cache file failed cause lengthBuffer < 1 || too big. length:" + r7;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m85122a(Context context, InterfaceC24350he interfaceC24350he, File file, byte[] bArr) throws Throwable {
        String str;
        ArrayList arrayList = new ArrayList();
        byte[] bArr2 = new byte[4];
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                bufferedInputStream = null;
                loop0: while (true) {
                    int i = 0;
                    int length = 0;
                    while (true) {
                        try {
                            int i2 = bufferedInputStream2.read(bArr2);
                            if (i2 == -1) {
                                break loop0;
                            }
                            if (i2 != 4) {
                                str = "TinyData read from cache file failed cause lengthBuffer error. size:" + i2;
                                break loop0;
                            }
                            int iM84019a = C24167ad.m84019a(bArr2);
                            if (iM84019a < 1 || iM84019a > 10240) {
                                break loop0;
                            }
                            byte[] bArr3 = new byte[iM84019a];
                            int i3 = bufferedInputStream2.read(bArr3);
                            if (i3 != iM84019a) {
                                str = "TinyData read from cache file failed cause buffer size not equal length. size:" + i3 + "__length:" + iM84019a;
                                break loop0;
                            }
                            byte[] bArrM85112a = C24345h.m85112a(bArr, bArr3);
                            if (bArrM85112a == null || bArrM85112a.length == 0) {
                                AbstractC24090b.m83718d("TinyData read from cache file failed cause decrypt fail");
                            } else {
                                C24355hj c24355hj = new C24355hj();
                                C24388ip.m85765a(c24355hj, bArrM85112a);
                                c24355hj.m85158a("item_size", String.valueOf(bArrM85112a.length));
                                arrayList.add(c24355hj);
                                i++;
                                length += bArrM85112a.length;
                                if (i >= 8 || length >= 10240) {
                                    break;
                                }
                            }
                        } catch (Exception e) {
                            e = e;
                            bufferedInputStream = bufferedInputStream2;
                            AbstractC24090b.m83713a(e);
                            C24532z.m86369a(bufferedInputStream);
                        } catch (Throwable th) {
                            th = th;
                            bufferedInputStream = bufferedInputStream2;
                            C24532z.m86369a(bufferedInputStream);
                            throw th;
                        }
                    }
                    C24348hc.m85128a(context, interfaceC24350he, arrayList);
                    arrayList.clear();
                }
                AbstractC24090b.m83718d(str);
                C24348hc.m85128a(context, interfaceC24350he, arrayList);
                if (file != null && file.exists() && !file.delete()) {
                    AbstractC24090b.m83710a("TinyData delete reading temp file failed");
                }
                C24532z.m86369a(bufferedInputStream2);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m85123b(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 4).edit();
        editorEdit.putLong("last_tiny_data_upload_timestamp", System.currentTimeMillis() / 1000);
        editorEdit.commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c0  */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m85125c(Context context, InterfaceC24350he interfaceC24350he) throws Throwable {
        RandomAccessFile randomAccessFile;
        File file;
        if (f76882a) {
            AbstractC24090b.m83710a("TinyData extractTinyData is running");
            return;
        }
        f76882a = true;
        File file2 = new File(context.getFilesDir(), "tiny_data.data");
        if (!file2.exists()) {
            AbstractC24090b.m83710a("TinyData no ready file to get data.");
            return;
        }
        m85120a(context);
        byte[] bArrM86210a = C24483bq.m86210a(context);
        FileLock fileLockLock = null;
        try {
            File file3 = new File(context.getFilesDir(), "tiny_data.lock");
            C24532z.m86374a(file3);
            randomAccessFile = new RandomAccessFile(file3, "rw");
            try {
                try {
                    fileLockLock = randomAccessFile.getChannel().lock();
                    file2.renameTo(new File(context.getFilesDir() + "/tdReadTemp/tiny_data.data"));
                    if (fileLockLock != null && fileLockLock.isValid()) {
                        try {
                            fileLockLock.release();
                        } catch (IOException e) {
                            e = e;
                            AbstractC24090b.m83713a(e);
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    AbstractC24090b.m83713a(e);
                    if (fileLockLock != null && fileLockLock.isValid()) {
                        try {
                            fileLockLock.release();
                        } catch (IOException e3) {
                            e = e3;
                            AbstractC24090b.m83713a(e);
                        }
                    }
                    C24532z.m86369a(randomAccessFile);
                    file = new File(context.getFilesDir() + "/tdReadTemp/tiny_data.data");
                    if (file.exists()) {
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (fileLockLock != null && fileLockLock.isValid()) {
                    try {
                        fileLockLock.release();
                    } catch (IOException e4) {
                        AbstractC24090b.m83713a(e4);
                    }
                }
                C24532z.m86369a(randomAccessFile);
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            randomAccessFile = null;
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
            if (fileLockLock != null) {
                fileLockLock.release();
            }
            C24532z.m86369a(randomAccessFile);
            throw th;
        }
        C24532z.m86369a(randomAccessFile);
        file = new File(context.getFilesDir() + "/tdReadTemp/tiny_data.data");
        if (file.exists()) {
            AbstractC24090b.m83710a("TinyData no ready file to get data.");
            return;
        }
        m85122a(context, interfaceC24350he, file, bArrM86210a);
        C24346ha.m85114a(false);
        m85123b(context);
        f76882a = false;
    }
}
