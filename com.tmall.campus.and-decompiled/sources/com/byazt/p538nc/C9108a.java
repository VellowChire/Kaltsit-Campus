package com.byazt.p538nc;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.nc.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 258, 63})
public class C9108a {

    /* JADX INFO: renamed from: a */
    public List<String> f40384a;

    /* JADX INFO: renamed from: t */
    public long f40385t;

    /* JADX INFO: renamed from: vf */
    public List<String> f40386vf;

    /* JADX INFO: renamed from: vf */
    public long m42738vf() {
        return this.f40385t;
    }

    /* JADX INFO: renamed from: vf */
    public void m42739vf(long j) {
        this.f40385t = j;
    }

    /* JADX INFO: renamed from: a */
    public List<String> m42735a() {
        return this.f40386vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m42740vf(List<String> list) {
        this.f40386vf = list;
    }

    /* JADX INFO: renamed from: t */
    public List<String> m42737t() {
        return this.f40384a;
    }

    /* JADX INFO: renamed from: a */
    public void m42736a(List<String> list) {
        this.f40384a = list;
    }

    public String toString() {
        return "AdnLoadFailShowConfigBean{ breadRequestErrorCode=" + this.f40386vf + ",ritList=" + this.f40384a + ",breadRequestDuration=" + this.f40385t + " }";
    }
}
