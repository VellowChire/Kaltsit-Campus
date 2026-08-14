package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24355hj;
import com.xiaomi.push.C24532z;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* JADX INFO: renamed from: com.xiaomi.push.service.br */
/* JADX INFO: loaded from: classes8.dex */
public final class RunnableC24484br implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f78061a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24355hj f78062a;

    public RunnableC24484br(Context context, C24355hj c24355hj) {
        this.f78061a = context;
        this.f78062a = c24355hj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.nio.channels.FileLock] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // java.lang.Runnable
    public void run() {
        RandomAccessFile randomAccessFile;
        synchronized (C24483bq.f78060a) {
            ?? r1 = 0;
            fileLockLock = null;
            FileLock fileLockLock = null;
            r1 = 0;
            try {
                try {
                    File file = new File(this.f78061a.getFilesDir(), "tiny_data.lock");
                    C24532z.m86374a(file);
                    randomAccessFile = new RandomAccessFile(file, "rw");
                    try {
                        fileLockLock = randomAccessFile.getChannel().lock();
                        C24483bq.m86213c(this.f78061a, this.f78062a);
                        r1 = fileLockLock;
                        if (fileLockLock != null) {
                            boolean zIsValid = fileLockLock.isValid();
                            r1 = fileLockLock;
                            if (zIsValid) {
                                try {
                                    fileLockLock.release();
                                    r1 = fileLockLock;
                                } catch (IOException e) {
                                    AbstractC24090b.m83713a(e);
                                    r1 = e;
                                }
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        AbstractC24090b.m83713a(e);
                        r1 = fileLockLock;
                        if (fileLockLock != null) {
                            boolean zIsValid2 = fileLockLock.isValid();
                            r1 = fileLockLock;
                            if (zIsValid2) {
                                try {
                                    fileLockLock.release();
                                    r1 = fileLockLock;
                                } catch (IOException e3) {
                                    AbstractC24090b.m83713a(e3);
                                    r1 = e3;
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    if (r1 != 0 && r1.isValid()) {
                        try {
                            r1.release();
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
                if (r1 != 0) {
                    r1.release();
                }
                C24532z.m86369a(randomAccessFile);
                throw th;
            }
            C24532z.m86369a(randomAccessFile);
        }
    }
}
