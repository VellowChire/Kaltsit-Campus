package com.byazt.p333ds;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.byazt.p545nl.C9151a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10777a;
import java.io.File;

/* JADX INFO: renamed from: com.byazt.ds.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1541, 16})
public class C7552vf implements InterfaceC10777a, Cloneable {

    /* JADX INFO: renamed from: mj */
    public static volatile InterfaceC10777a f31981mj;

    /* JADX INFO: renamed from: a */
    public int f31982a;

    /* JADX INFO: renamed from: dt */
    public boolean f31983dt;

    /* JADX INFO: renamed from: i */
    public boolean f31984i;

    /* JADX INFO: renamed from: t */
    public int f31985t;

    /* JADX INFO: renamed from: vf */
    public long f31986vf;

    /* JADX INFO: renamed from: w */
    public File f31987w;

    @Override // com.byazt.p772xn.InterfaceC10777a
    public boolean isQueryAll() {
        return true;
    }

    public C7552vf(int i, long j, File file) {
        this(i, 524288, j, i != 0, j != 0, file);
    }

    public C7552vf(int i, int i2, long j, boolean z, boolean z2, File file) {
        this.f31986vf = j;
        this.f31982a = i;
        this.f31985t = i2;
        this.f31983dt = z;
        this.f31984i = z2;
        this.f31987w = file;
    }

    @Override // com.byazt.p772xn.InterfaceC10777a
    public long getFileCacheSize() {
        return this.f31986vf;
    }

    @Override // com.byazt.p772xn.InterfaceC10777a
    public int getMemoryCacheSize() {
        return this.f31982a;
    }

    @Override // com.byazt.p772xn.InterfaceC10777a
    public boolean isMemoryCache() {
        return this.f31983dt;
    }

    @Override // com.byazt.p772xn.InterfaceC10777a
    public boolean isDiskCache() {
        return this.f31984i;
    }

    @Override // com.byazt.p772xn.InterfaceC10777a
    public File getCacheDir() {
        return this.f31987w;
    }

    @Override // com.byazt.p772xn.InterfaceC10777a
    public boolean isRawMemoryCache() {
        return this.f31985t > 0;
    }

    @Override // com.byazt.p772xn.InterfaceC10777a
    public int getRawMemoryCacheSize() {
        return this.f31985t;
    }

    /* JADX INFO: renamed from: vf */
    public static void m32244vf(Context context, InterfaceC10777a interfaceC10777a) {
        if (interfaceC10777a != null) {
            f31981mj = interfaceC10777a;
        } else {
            f31981mj = m32243vf(new File(C9151a.m42943a(context), "image"));
        }
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10777a m32243vf(File file) {
        int iMin;
        long jMin;
        file.mkdirs();
        if (f31981mj == null) {
            iMin = Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 10485760);
            jMin = Math.min(m32241a() / 16, 31457280L);
        } else {
            iMin = Math.min(f31981mj.getMemoryCacheSize() / 2, 10485760);
            jMin = Math.min(f31981mj.getFileCacheSize() / 2, 31457280L);
        }
        return new C7552vf(Math.max(iMin, 5242880), Math.max(jMin, 10485760L), file);
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10777a m32242vf() {
        return f31981mj;
    }

    /* JADX INFO: renamed from: a */
    private static long m32241a() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
    }
}
