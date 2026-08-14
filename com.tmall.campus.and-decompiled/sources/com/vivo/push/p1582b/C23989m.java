package com.vivo.push.p1582b;

import com.vivo.push.C23974a;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.vivo.push.b.m */
/* JADX INFO: compiled from: OnListTagReceiveCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C23989m extends C23995s {

    /* JADX INFO: renamed from: a */
    private ArrayList<String> f75644a;

    public C23989m() {
        super(8);
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList<String> m83414d() {
        return this.f75644a;
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public final void mo83397c(C23974a c23974a) {
        super.mo83397c(c23974a);
        c23974a.m83371a("tags_list", this.f75644a);
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public final void mo83398d(C23974a c23974a) {
        super.mo83398d(c23974a);
        this.f75644a = c23974a.m83378c("tags_list");
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    public final String toString() {
        return "OnListTagCommand";
    }
}
