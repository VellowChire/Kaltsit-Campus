package com.byazt.p809zf;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p378fv.C7906z;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.zf.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_ATLAS_UNSUPPORTED, 63})
public class C11065a {

    /* JADX INFO: renamed from: a */
    public final String f50734a;

    /* JADX INFO: renamed from: dt */
    public final String f50735dt;

    /* JADX INFO: renamed from: fo */
    public final boolean f50736fo;

    /* JADX INFO: renamed from: i */
    public final long f50738i;

    /* JADX INFO: renamed from: mj */
    public C7906z f50739mj;

    /* JADX INFO: renamed from: t */
    public final Map<String, String> f50740t;

    /* JADX INFO: renamed from: vf */
    public final int f50741vf;

    /* JADX INFO: renamed from: w */
    public final long f50742w;

    /* JADX INFO: renamed from: y */
    public Throwable f50743y;

    /* JADX INFO: renamed from: g */
    public File f50737g = null;

    /* JADX INFO: renamed from: z */
    public byte[] f50744z = null;

    public C11065a(boolean z, int i, String str, Map<String, String> map, String str2, long j, long j2) {
        this.f50736fo = z;
        this.f50741vf = i;
        this.f50734a = str;
        this.f50740t = map;
        this.f50735dt = str2;
        this.f50738i = j;
        this.f50742w = j2;
    }

    public C11065a(boolean z, int i, String str, Map<String, String> map, String str2, long j, long j2, Throwable th) {
        this.f50736fo = z;
        this.f50741vf = i;
        this.f50734a = str;
        this.f50740t = map;
        this.f50735dt = str2;
        this.f50738i = j;
        this.f50742w = j2;
        this.f50743y = th;
    }

    /* JADX INFO: renamed from: vf */
    public Throwable m53982vf() {
        return this.f50743y;
    }

    /* JADX INFO: renamed from: a */
    public int m53974a() {
        return this.f50741vf;
    }

    /* JADX INFO: renamed from: t */
    public String m53981t() {
        return this.f50734a;
    }

    /* JADX INFO: renamed from: dt */
    public Map<String, String> m53975dt() {
        return this.f50740t;
    }

    /* JADX INFO: renamed from: i */
    public String m53978i() {
        return this.f50735dt;
    }

    /* JADX INFO: renamed from: w */
    public long m53986w() {
        return this.f50738i;
    }

    /* JADX INFO: renamed from: mj */
    public long m53980mj() {
        return this.f50742w;
    }

    /* JADX INFO: renamed from: y */
    public File m53987y() {
        return this.f50737g;
    }

    /* JADX INFO: renamed from: vf */
    public void m53984vf(File file) {
        this.f50737g = file;
    }

    /* JADX INFO: renamed from: g */
    public boolean m53977g() {
        return this.f50736fo;
    }

    /* JADX INFO: renamed from: fo */
    public long m53976fo() {
        return this.f50738i - this.f50742w;
    }

    /* JADX INFO: renamed from: z */
    public byte[] m53988z() {
        return this.f50744z;
    }

    /* JADX INFO: renamed from: vf */
    public void m53985vf(byte[] bArr) {
        this.f50744z = bArr;
    }

    /* JADX INFO: renamed from: l */
    public C7906z m53979l() {
        return this.f50739mj;
    }

    /* JADX INFO: renamed from: vf */
    public void m53983vf(C7906z c7906z) {
        this.f50739mj = c7906z;
    }
}
