package com.smartdigimkt.p1311d3;

import com.smartdigimkt.p1300c.AbstractC17571i;
import com.smartdigimkt.p1442y4.AbstractC19251o;

/* JADX INFO: renamed from: com.smartdigimkt.d3.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C17711b {

    /* JADX INFO: renamed from: a */
    public final String f65566a;

    /* JADX INFO: renamed from: b */
    public final long f65567b;

    /* JADX INFO: renamed from: c */
    public final boolean f65568c;

    /* JADX INFO: renamed from: d */
    public final String f65569d;

    /* JADX INFO: renamed from: e */
    public final boolean f65570e;

    /* JADX INFO: renamed from: f */
    public final String f65571f;

    public C17711b(String str, String str2, boolean z, long j, boolean z2, String str3) {
        this.f65566a = str;
        this.f65571f = str2;
        this.f65570e = z;
        this.f65567b = j;
        this.f65568c = z2;
        this.f65569d = str3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC19251o.f71020g);
        sb.append("InspectResult{pkgName='");
        sb.append(this.f65566a);
        sb.append("', inspectTime=");
        sb.append(this.f65567b);
        sb.append(", inspectResult=");
        sb.append(this.f65568c);
        sb.append(", appVersion='");
        sb.append(this.f65569d);
        sb.append("', isRealTimeInspect=");
        sb.append(this.f65570e);
        sb.append(", uploadKey='");
        return AbstractC17571i.m76523a(sb, this.f65571f, "'}");
    }
}
