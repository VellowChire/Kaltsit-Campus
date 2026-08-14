package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.xiaomi.push.v */
/* JADX INFO: loaded from: classes8.dex */
public final class C24528v {

    /* JADX INFO: renamed from: a */
    public static final Set<String> f78168a = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: a */
    public Context f78169a;

    /* JADX INFO: renamed from: a */
    public RandomAccessFile f78170a;

    /* JADX INFO: renamed from: a */
    public String f78171a;

    /* JADX INFO: renamed from: a */
    public FileLock f78172a;

    public C24528v(Context context) {
        this.f78169a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C24528v m86363a(Context context, File file) throws IOException {
        AbstractC24090b.m83717c("Locking: " + file.getAbsolutePath());
        String str = file.getAbsolutePath() + ".LOCK";
        File file2 = new File(str);
        if (!file2.exists()) {
            file2.getParentFile().mkdirs();
            file2.createNewFile();
        }
        Set<String> set = f78168a;
        if (!set.add(str)) {
            throw new IOException("abtain lock failure");
        }
        C24528v c24528v = new C24528v(context);
        c24528v.f78171a = str;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
            c24528v.f78170a = randomAccessFile;
            c24528v.f78172a = randomAccessFile.getChannel().lock();
            AbstractC24090b.m83717c("Locked: " + str + " :" + c24528v.f78172a);
            if (c24528v.f78172a == null) {
                RandomAccessFile randomAccessFile2 = c24528v.f78170a;
                if (randomAccessFile2 != null) {
                    C24532z.m86369a(randomAccessFile2);
                }
                set.remove(c24528v.f78171a);
            }
            return c24528v;
        } catch (Throwable th) {
            if (c24528v.f78172a == null) {
                RandomAccessFile randomAccessFile3 = c24528v.f78170a;
                if (randomAccessFile3 != null) {
                    C24532z.m86369a(randomAccessFile3);
                }
                f78168a.remove(c24528v.f78171a);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m86364a() {
        AbstractC24090b.m83717c("unLock: " + this.f78172a);
        FileLock fileLock = this.f78172a;
        if (fileLock != null && fileLock.isValid()) {
            try {
                this.f78172a.release();
            } catch (IOException unused) {
            }
            this.f78172a = null;
        }
        RandomAccessFile randomAccessFile = this.f78170a;
        if (randomAccessFile != null) {
            C24532z.m86369a(randomAccessFile);
        }
        f78168a.remove(this.f78171a);
    }
}
