package com.autonavi.aps.amapapi.storage;

import com.amap.api.col.p0933l.InterfaceC3998hf;
import com.amap.api.col.p0933l.InterfaceC3999hg;
import com.amap.api.location.AMapLocation;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.storage.b */
/* JADX INFO: compiled from: LastLocationInfo.java */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC3998hf(m4882a = "c")
public class C5619b {

    /* JADX INFO: renamed from: a */
    @InterfaceC3999hg(m4884a = "a2", m4885b = 6)
    private String f20728a;

    /* JADX INFO: renamed from: b */
    @InterfaceC3999hg(m4884a = "a3", m4885b = 5)
    private long f20729b;

    /* JADX INFO: renamed from: c */
    @InterfaceC3999hg(m4884a = "a4", m4885b = 6)
    private String f20730c;

    /* JADX INFO: renamed from: d */
    private AMapLocation f20731d;

    /* JADX INFO: renamed from: a */
    public final AMapLocation m17541a() {
        return this.f20731d;
    }

    /* JADX INFO: renamed from: a */
    public final void m17543a(AMapLocation aMapLocation) {
        this.f20731d = aMapLocation;
    }

    /* JADX INFO: renamed from: b */
    public final String m17545b() {
        return this.f20730c;
    }

    /* JADX INFO: renamed from: a */
    public final void m17544a(String str) {
        this.f20730c = str;
    }

    /* JADX INFO: renamed from: c */
    public final String m17547c() {
        return this.f20728a;
    }

    /* JADX INFO: renamed from: b */
    public final void m17546b(String str) {
        this.f20728a = str;
    }

    /* JADX INFO: renamed from: d */
    public final long m17548d() {
        return this.f20729b;
    }

    /* JADX INFO: renamed from: a */
    public final void m17542a(long j) {
        this.f20729b = j;
    }
}
