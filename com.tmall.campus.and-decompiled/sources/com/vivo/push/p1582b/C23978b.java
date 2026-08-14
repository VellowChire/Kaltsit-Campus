package com.vivo.push.p1582b;

import com.byazt.p545nl.PluginConstants;
import com.vivo.push.C23974a;

/* JADX INFO: renamed from: com.vivo.push.b.b */
/* JADX INFO: compiled from: AppCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C23978b extends C23979c {

    /* JADX INFO: renamed from: a */
    private String f75624a;

    /* JADX INFO: renamed from: b */
    private String f75625b;

    /* JADX INFO: renamed from: c */
    private String f75626c;

    /* JADX INFO: renamed from: d */
    private String f75627d;

    /* JADX INFO: renamed from: e */
    private boolean f75628e;

    public C23978b(boolean z, String str) {
        super(z ? 2006 : 2007, str);
        this.f75628e = false;
    }

    /* JADX INFO: renamed from: d */
    public final void m83399d() {
        this.f75626c = null;
    }

    /* JADX INFO: renamed from: e */
    public final void m83400e() {
        this.f75625b = null;
    }

    @Override // com.vivo.push.p1582b.C23979c, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public final void mo83397c(C23974a c23974a) {
        super.mo83397c(c23974a);
        c23974a.m83370a("sdk_clients", this.f75624a);
        c23974a.m83368a(PluginConstants.KEY_SDK_VERSION, 800L);
        c23974a.m83370a("BaseAppCommand.EXTRA_APPID", this.f75626c);
        c23974a.m83370a("BaseAppCommand.EXTRA_APPKEY", this.f75625b);
        c23974a.m83370a("PUSH_REGID", this.f75627d);
    }

    @Override // com.vivo.push.p1582b.C23979c, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public final void mo83398d(C23974a c23974a) {
        super.mo83398d(c23974a);
        this.f75624a = c23974a.m83366a("sdk_clients");
        this.f75626c = c23974a.m83366a("BaseAppCommand.EXTRA_APPID");
        this.f75625b = c23974a.m83366a("BaseAppCommand.EXTRA_APPKEY");
        this.f75627d = c23974a.m83366a("PUSH_REGID");
    }

    @Override // com.vivo.push.p1582b.C23979c, com.vivo.push.AbstractC24057o
    public final String toString() {
        return "AppCommand:" + m83566b();
    }
}
