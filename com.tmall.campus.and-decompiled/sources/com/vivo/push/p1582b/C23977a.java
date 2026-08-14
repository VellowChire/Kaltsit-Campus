package com.vivo.push.p1582b;

import com.baidu.mobads.sdk.internal.C5735bn;
import com.vivo.push.C23974a;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.vivo.push.b.a */
/* JADX INFO: compiled from: AliasCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C23977a extends C23979c {

    /* JADX INFO: renamed from: a */
    private ArrayList<String> f75623a;

    public C23977a(boolean z, String str, ArrayList<String> arrayList) {
        super(z ? 2002 : 2003, str);
        this.f75623a = arrayList;
    }

    @Override // com.vivo.push.p1582b.C23979c, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public final void mo83397c(C23974a c23974a) {
        super.mo83397c(c23974a);
        c23974a.m83371a(C5735bn.f21301l, this.f75623a);
    }

    @Override // com.vivo.push.p1582b.C23979c, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public final void mo83398d(C23974a c23974a) {
        super.mo83398d(c23974a);
        this.f75623a = c23974a.m83378c(C5735bn.f21301l);
    }

    @Override // com.vivo.push.p1582b.C23979c, com.vivo.push.AbstractC24057o
    public final String toString() {
        return "AliasCommand:" + m83566b();
    }
}
