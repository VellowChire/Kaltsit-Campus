package com.byazt.p785yc;

import com.amap.api.services.core.AMapException;
import com.byazt.mrv.C8988dt;
import com.byazt.mrv.C8989t;
import com.byazt.p276bd.C7159a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ydj.C10890g;
import com.byazt.ydj.C10894mj;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipException;

/* JADX INFO: renamed from: com.byazt.yc.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_SERVICE_ILLEGAL_REQUEST, 16})
public class C10880vf {

    /* JADX INFO: renamed from: a */
    public final C7159a f49477a = new C7159a();

    /* JADX INFO: renamed from: vf */
    public final C8988dt f49478vf;

    public C10880vf(C8988dt c8988dt) {
        this.f49478vf = c8988dt;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0121 A[Catch: all -> 0x0118, TryCatch #3 {all -> 0x0118, blocks: (B:28:0x00cb, B:34:0x0136, B:33:0x0121), top: B:62:0x00cb }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0182  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m53080vf(boolean z, boolean z2) throws Throwable {
        File file;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        File file2;
        Iterator<C8989t> it;
        File file3 = new File(this.f49478vf.m42050t().getAbsolutePath() + ".rm_tmp");
        if (file3.exists()) {
            file3.delete();
        }
        RandomAccessFile randomAccessFile3 = null;
        try {
            randomAccessFile = new RandomAccessFile(file3, "rw");
            try {
                randomAccessFile2 = new RandomAccessFile(this.f49478vf.m42050t(), C13009t.f54750k);
                try {
                    List<C8989t> listM42076vf = this.f49478vf.m42051vf().m42076vf();
                    HashSet hashSet = new HashSet();
                    Iterator<C8989t> it2 = listM42076vf.iterator();
                    int iM42066t = 0;
                    while (it2.hasNext()) {
                        try {
                            C8989t next = it2.next();
                            if (m53077vf(next, z, z2)) {
                                hashSet.add(next.m42064l());
                            } else {
                                long jM42063ju = next.m42063ju();
                                if ("resources.arsc".equals(next.m42064l())) {
                                    long filePointer = randomAccessFile.getFilePointer() + next.m42057dt();
                                    long jM42073w = filePointer % 4096 == 0 ? 0L : 4096 - ((filePointer - ((long) next.m42073w())) % 4096);
                                    if (jM42073w != 0) {
                                        int iM42073w = next.m42073w();
                                        int i = (int) jM42073w;
                                        next.m42055a(i);
                                        it = it2;
                                        file2 = file3;
                                        try {
                                            m53079vf(randomAccessFile2, randomAccessFile, jM42063ju, next.m42062i(), next.m42064l());
                                            this.f49478vf.m42049dt().m29292vf(randomAccessFile, i);
                                            m53079vf(randomAccessFile2, randomAccessFile, jM42063ju + next.m42062i() + 2, next.m42060fo(), next.m42064l());
                                            randomAccessFile.write(new byte[i]);
                                            m53079vf(randomAccessFile2, randomAccessFile, jM42063ju + next.m42062i() + 2 + ((long) next.m42060fo()) + ((long) iM42073w), next.m42054a(), next.m42064l());
                                        } catch (Throwable th) {
                                            th = th;
                                            randomAccessFile3 = randomAccessFile2;
                                            file = file2;
                                            if (randomAccessFile3 != null) {
                                                randomAccessFile3.close();
                                            }
                                            if (randomAccessFile != null) {
                                                randomAccessFile.close();
                                            }
                                            m53078vf(file);
                                            throw th;
                                        }
                                    } else {
                                        it = it2;
                                        file2 = file3;
                                        m53079vf(randomAccessFile2, randomAccessFile, jM42063ju, next.m42066t(), next.m42064l());
                                    }
                                    long j = iM42066t;
                                    next.m42059dt(j);
                                    iM42066t = (int) (j + next.m42066t());
                                    it2 = it;
                                    file3 = file2;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            file2 = file3;
                        }
                    }
                    File file4 = file3;
                    try {
                        this.f49478vf.m42051vf().m42078vf(hashSet);
                        this.f49477a.m29283vf(this.f49478vf, randomAccessFile);
                        file = file4;
                    } catch (Throwable th3) {
                        th = th3;
                        file = file4;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    file = file3;
                }
            } catch (Throwable th5) {
                th = th5;
                file = file3;
            }
        } catch (Throwable th6) {
            th = th6;
            file = file3;
            randomAccessFile = null;
        }
        try {
            m53076vf(this.f49478vf.m42050t(), file);
            randomAccessFile2.close();
            randomAccessFile.close();
            m53078vf(file);
        } catch (Throwable th7) {
            th = th7;
            randomAccessFile3 = randomAccessFile2;
            if (randomAccessFile3 != null) {
            }
            if (randomAccessFile != null) {
            }
            m53078vf(file);
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m53077vf(C8989t c8989t, boolean z, boolean z2) {
        if (z) {
            if (C10890g.m53127i() && c8989t.m42064l().equals("classes.dex")) {
                return false;
            }
            if (c8989t.m42064l().startsWith("classes") && c8989t.m42064l().endsWith(".dex")) {
                return true;
            }
        }
        return z2 && c8989t.m42064l().startsWith("lib/") && c8989t.m42064l().endsWith(".so");
    }

    /* JADX INFO: renamed from: vf */
    public void m53078vf(File file) throws ZipException {
        if (file.exists() && !file.delete()) {
            throw new ZipException("Could not delete temporary file");
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m53079vf(RandomAccessFile randomAccessFile, RandomAccessFile randomAccessFile2, long j, long j2, String str) throws IOException {
        C10894mj.m53185vf(randomAccessFile, randomAccessFile2, j, j + j2, str);
    }

    /* JADX INFO: renamed from: vf */
    private void m53076vf(File file, File file2) throws ZipException {
        if (!file2.renameTo(file)) {
            throw new ZipException("cannot rename modified zip file");
        }
    }
}
