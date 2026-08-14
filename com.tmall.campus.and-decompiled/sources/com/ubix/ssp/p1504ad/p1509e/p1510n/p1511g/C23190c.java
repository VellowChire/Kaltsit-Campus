package com.ubix.ssp.p1504ad.p1509e.p1510n.p1511g;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.ubix.ssp.open.comm.DownloadService;
import java.io.Serializable;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.n.g.c */
/* JADX INFO: loaded from: classes7.dex */
public class C23190c implements Serializable {

    /* JADX INFO: renamed from: a */
    private int f72242a;

    /* JADX INFO: renamed from: b */
    private C23188a f72243b;

    /* JADX INFO: renamed from: c */
    private int f72244c;

    /* JADX INFO: renamed from: d */
    private boolean f72245d = true;

    /* JADX INFO: renamed from: e */
    private DownloadService.DownloadBinder f72246e;

    /* JADX INFO: renamed from: a */
    public DownloadService.DownloadBinder m79321a() {
        return this.f72246e;
    }

    /* JADX INFO: renamed from: a */
    public void m79322a(int i) {
        this.f72244c = i;
    }

    /* JADX INFO: renamed from: a */
    public void m79323a(C23188a c23188a) {
        this.f72243b = c23188a;
    }

    /* JADX INFO: renamed from: a */
    public void m79324a(DownloadService.DownloadBinder downloadBinder) {
        this.f72246e = downloadBinder;
    }

    /* JADX INFO: renamed from: b */
    public C23188a m79325b() {
        return this.f72243b;
    }

    /* JADX INFO: renamed from: b */
    public void m79326b(int i) {
        this.f72242a = i;
    }

    /* JADX INFO: renamed from: c */
    public int m79327c() {
        return this.f72244c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m79328d() {
        return this.f72245d;
    }

    public String toString() {
        return "RequestInfo{, downloadInfo=" + this.f72243b + DinamicTokenizer.TokenRBR;
    }
}
