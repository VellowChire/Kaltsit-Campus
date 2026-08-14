package com.vivo.push.p1582b;

import com.baidu.mobads.sdk.internal.C5735bn;
import com.vivo.push.C23974a;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.vivo.push.b.z */
/* JADX INFO: compiled from: TagCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24002z extends C23979c {

    /* JADX INFO: renamed from: a */
    private ArrayList<String> f75668a;

    public C24002z(boolean z, String str, ArrayList<String> arrayList) {
        super(z ? 2004 : 2005, str);
        this.f75668a = arrayList;
    }

    @Override // com.vivo.push.p1582b.C23979c, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public final void mo83397c(C23974a c23974a) {
        super.mo83397c(c23974a);
        c23974a.m83369a(C5735bn.f21301l, (Serializable) this.f75668a);
    }

    @Override // com.vivo.push.p1582b.C23979c, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public final void mo83398d(C23974a c23974a) {
        super.mo83398d(c23974a);
        this.f75668a = c23974a.m83378c(C5735bn.f21301l);
    }

    @Override // com.vivo.push.p1582b.C23979c, com.vivo.push.AbstractC24057o
    public final String toString() {
        return "TagCommand";
    }
}
