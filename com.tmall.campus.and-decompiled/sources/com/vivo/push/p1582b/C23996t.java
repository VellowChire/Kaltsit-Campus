package com.vivo.push.p1582b;

import com.taobao.android.weex_framework.MUSAppMonitor;
import com.vivo.push.C23974a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.vivo.push.b.t */
/* JADX INFO: compiled from: OnTagsReceiveCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C23996t extends C23995s {

    /* JADX INFO: renamed from: a */
    private ArrayList<String> f75658a;

    /* JADX INFO: renamed from: b */
    private ArrayList<String> f75659b;

    public C23996t(int i) {
        super(i);
        this.f75658a = null;
        this.f75659b = null;
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList<String> m83430d() {
        return this.f75658a;
    }

    /* JADX INFO: renamed from: e */
    public final List<String> m83431e() {
        return this.f75659b;
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public final void mo83397c(C23974a c23974a) {
        super.mo83397c(c23974a);
        c23974a.m83371a("content", this.f75658a);
        c23974a.m83371a(MUSAppMonitor.ERROR_MSG, this.f75659b);
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public final void mo83398d(C23974a c23974a) {
        super.mo83398d(c23974a);
        this.f75658a = c23974a.m83378c("content");
        this.f75659b = c23974a.m83378c(MUSAppMonitor.ERROR_MSG);
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    public final String toString() {
        return "OnSetTagsCommand";
    }
}
