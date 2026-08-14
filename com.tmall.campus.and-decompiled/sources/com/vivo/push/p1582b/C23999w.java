package com.vivo.push.p1582b;

import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.vivo.push.AbstractC24057o;
import com.vivo.push.C23974a;

/* JADX INFO: renamed from: com.vivo.push.b.w */
/* JADX INFO: compiled from: PushModeCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C23999w extends AbstractC24057o {

    /* JADX INFO: renamed from: a */
    private int f75664a;

    @Override // com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public final boolean mo83436c() {
        return true;
    }

    public C23999w() {
        super(GLMapStaticValue.MAP_PARAMETERNAME_SATELLITE);
        this.f75664a = 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m83437d() {
        return this.f75664a;
    }

    @Override // com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public final void mo83397c(C23974a c23974a) {
        c23974a.m83367a("com.bbk.push.ikey.MODE_TYPE", this.f75664a);
    }

    @Override // com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public final void mo83398d(C23974a c23974a) {
        this.f75664a = c23974a.m83374b("com.bbk.push.ikey.MODE_TYPE", 0);
    }

    @Override // com.vivo.push.AbstractC24057o
    public final String toString() {
        return "PushModeCommand";
    }
}
