package com.ubix.ssp.p1504ad.p1509e.p1510n.p1511g;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.ubix.ssp.p1504ad.p1509e.p1510n.p1514j.C23195a;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.n.g.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23188a implements Serializable {

    /* JADX INFO: renamed from: a */
    private String f72230a;

    /* JADX INFO: renamed from: b */
    private File f72231b;

    /* JADX INFO: renamed from: c */
    private int f72232c;

    /* JADX INFO: renamed from: d */
    private C23189b f72233d;

    /* JADX INFO: renamed from: e */
    private C23195a f72234e;

    public C23188a(String str, File file, String str2, int i) {
        this.f72230a = str;
        this.f72231b = file;
        this.f72232c = i;
        C23189b c23189b = new C23189b();
        this.f72233d = c23189b;
        c23189b.m79313b(str2);
        this.f72233d.m79317d(m79304e() + "");
        this.f72233d.m79309a(m79305f());
        this.f72233d.m79315c(m79298a().getAbsolutePath());
    }

    /* JADX INFO: renamed from: a */
    public File m79298a() {
        return this.f72231b;
    }

    /* JADX INFO: renamed from: a */
    public void m79299a(C23189b c23189b) {
        this.f72233d = c23189b;
    }

    /* JADX INFO: renamed from: a */
    public void m79300a(C23195a c23195a) {
        this.f72234e = c23195a;
    }

    /* JADX INFO: renamed from: b */
    public C23189b m79301b() {
        return this.f72233d;
    }

    /* JADX INFO: renamed from: c */
    public C23195a m79302c() {
        return this.f72234e;
    }

    /* JADX INFO: renamed from: d */
    public int m79303d() {
        return this.f72232c;
    }

    /* JADX INFO: renamed from: e */
    public int m79304e() {
        return this.f72230a.hashCode();
    }

    /* JADX INFO: renamed from: f */
    public String m79305f() {
        return this.f72230a;
    }

    public String toString() {
        return "DownloadInfo{url='" + this.f72230a + DinamicTokenizer.TokenSQ + ", file=" + this.f72231b + DinamicTokenizer.TokenRBR;
    }
}
