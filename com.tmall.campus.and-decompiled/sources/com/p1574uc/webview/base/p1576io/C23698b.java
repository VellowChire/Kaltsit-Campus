package com.p1574uc.webview.base.p1576io;

import android.text.TextUtils;
import com.p1574uc.webview.base.Log;
import java.io.Closeable;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: renamed from: com.uc.webview.base.io.b */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23698b {

    /* JADX INFO: renamed from: a */
    public final File f74100a;

    /* JADX INFO: renamed from: b */
    public final String f74101b;

    /* JADX INFO: renamed from: c */
    private final boolean f74102c;

    /* JADX INFO: renamed from: d */
    private RandomAccessFile f74103d;

    /* JADX INFO: renamed from: e */
    private FileChannel f74104e;

    /* JADX INFO: renamed from: f */
    private FileLock f74105f;

    public C23698b(File file) {
        this(file, false);
    }

    public C23698b(File file, boolean z) {
        this(file, z, null);
    }

    public C23698b(File file, boolean z, String str) {
        this.f74102c = z;
        this.f74100a = new File(file.getAbsolutePath() + ".lk");
        this.f74101b = TextUtils.isEmpty(str) ? "FileLocker" : "FileLocker.".concat(String.valueOf(str));
    }

    /* JADX INFO: renamed from: a */
    public final void m81628a() {
        if (this.f74105f != null) {
            if (this.f74102c) {
                return;
            }
            Log.m81515d("FileLocker", "lock already");
            return;
        }
        try {
            this.f74103d = new RandomAccessFile(this.f74100a, "rw");
        } catch (Throwable th) {
            try {
                Log.m81522w(this.f74101b, "lock raf failed", th);
                if (this.f74103d == null) {
                    Log.m81521w(this.f74101b, "lock raf null");
                    return;
                }
            } catch (Throwable th2) {
                if (this.f74103d == null) {
                    Log.m81521w(this.f74101b, "lock raf null");
                    return;
                }
                throw th2;
            }
        }
        this.f74104e = this.f74103d.getChannel();
        if (!this.f74102c) {
            Log.m81515d(this.f74101b, "locking " + this.f74100a.getPath());
        }
        try {
            this.f74105f = this.f74104e.lock();
            if (this.f74102c) {
                return;
            }
            Log.m81515d(this.f74101b, this.f74100a.getPath() + " locked");
        } catch (Throwable th3) {
            Log.m81522w(this.f74101b, "lock error ", th3);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m81629b() {
        FileLock fileLock = this.f74105f;
        if (fileLock != null) {
            try {
                fileLock.release();
            } catch (Throwable th) {
                Log.m81522w(this.f74101b, "unlock failed: " + this.f74100a.getPath(), th);
            }
            this.f74105f = null;
        }
        m81627a(this.f74104e);
        this.f74104e = null;
        m81627a(this.f74103d);
        this.f74103d = null;
        if (this.f74102c) {
            return;
        }
        Log.m81515d(this.f74101b, this.f74100a.getPath() + " unlocked");
    }

    /* JADX INFO: renamed from: a */
    private void m81627a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                Log.m81522w(this.f74101b, "close failed", th);
            }
        }
    }
}
