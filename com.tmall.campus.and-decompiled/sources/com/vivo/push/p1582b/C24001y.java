package com.vivo.push.p1582b;

import com.vivo.push.AbstractC24057o;
import com.vivo.push.C23974a;

/* JADX INFO: renamed from: com.vivo.push.b.y */
/* JADX INFO: compiled from: StopServiceCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24001y extends AbstractC24057o {

    /* JADX INFO: renamed from: a */
    private String f75667a;

    public C24001y(String str) {
        super(2008);
        this.f75667a = str;
    }

    public C24001y() {
        super(2008);
    }

    @Override // com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public final void mo83397c(C23974a c23974a) {
        c23974a.m83370a("package_name", this.f75667a);
    }

    @Override // com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public final void mo83398d(C23974a c23974a) {
        this.f75667a = c23974a.m83366a("package_name");
    }

    @Override // com.vivo.push.AbstractC24057o
    public final String toString() {
        return "StopServiceCommand";
    }
}
