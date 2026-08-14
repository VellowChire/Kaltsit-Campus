package com.alibaba.wireless.security.framework.utils;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: renamed from: com.alibaba.wireless.security.framework.utils.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3503b {

    /* JADX INFO: renamed from: a */
    private FileChannel f4547a = null;

    /* JADX INFO: renamed from: b */
    private FileLock f4548b = null;

    /* JADX INFO: renamed from: c */
    private RandomAccessFile f4549c = null;

    /* JADX INFO: renamed from: d */
    private File f4550d = null;

    /* JADX INFO: renamed from: e */
    private boolean f4551e;

    /* JADX INFO: renamed from: f */
    private String f4552f;

    public C3503b(Context context, String str) {
        this.f4551e = true;
        this.f4552f = str;
        this.f4551e = m2070c();
    }

    /* JADX INFO: renamed from: c */
    private boolean m2070c() {
        try {
            File file = new File(this.f4552f);
            this.f4550d = file;
            if (!file.exists()) {
                this.f4550d.createNewFile();
            }
        } catch (Exception unused) {
            File file2 = this.f4550d;
            if (file2 != null && !file2.exists()) {
                try {
                    this.f4550d.createNewFile();
                } catch (Exception unused2) {
                }
            }
        }
        File file3 = this.f4550d;
        return file3 != null && file3.exists();
    }

    /* JADX INFO: renamed from: a */
    public boolean m2071a() {
        if (!this.f4551e) {
            boolean zM2070c = m2070c();
            this.f4551e = zM2070c;
            if (!zM2070c) {
                return true;
            }
        }
        try {
            if (this.f4550d != null) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(this.f4550d, "rw");
                this.f4549c = randomAccessFile;
                FileChannel channel = randomAccessFile.getChannel();
                this.f4547a = channel;
                this.f4548b = channel.lock();
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m2072b() {
        boolean z = true;
        if (!this.f4551e) {
            return true;
        }
        try {
            FileLock fileLock = this.f4548b;
            if (fileLock != null) {
                fileLock.release();
                this.f4548b = null;
            }
        } catch (IOException unused) {
            z = false;
        }
        try {
            FileChannel fileChannel = this.f4547a;
            if (fileChannel != null) {
                fileChannel.close();
                this.f4547a = null;
            }
        } catch (IOException unused2) {
            z = false;
        }
        try {
            RandomAccessFile randomAccessFile = this.f4549c;
            if (randomAccessFile != null) {
                randomAccessFile.close();
                this.f4549c = null;
            }
            return z;
        } catch (IOException unused3) {
            return false;
        }
    }
}
