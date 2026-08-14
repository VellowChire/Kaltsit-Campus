package com.amap.api.col.p0933l;

import android.content.Context;
import android.os.Bundle;
import com.amap.api.col.p0933l.C3851bs;
import com.amap.api.col.p0933l.InterfaceC3857by;
import java.io.IOException;

/* JADX INFO: renamed from: com.amap.api.col.3l.bd */
/* JADX INFO: compiled from: OfflineMapDownloadTask.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3836bd extends AbstractRunnableC4048jb implements C3851bs.a {

    /* JADX INFO: renamed from: a */
    public C3851bs f6037a;

    /* JADX INFO: renamed from: b */
    public C3853bu f6038b;

    /* JADX INFO: renamed from: c */
    public InterfaceC3856bx f6039c;

    /* JADX INFO: renamed from: d */
    public Context f6040d;

    /* JADX INFO: renamed from: e */
    public Bundle f6041e;

    /* JADX INFO: renamed from: g */
    public boolean f6042g;

    public C3836bd(InterfaceC3856bx interfaceC3856bx, Context context) {
        this.f6041e = new Bundle();
        this.f6042g = false;
        this.f6039c = interfaceC3856bx;
        this.f6040d = context;
    }

    public C3836bd(InterfaceC3856bx interfaceC3856bx, Context context, byte b) {
        this(interfaceC3856bx, context);
    }

    @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
    public final void runTask() {
        if (this.f6039c.mo3419u()) {
            this.f6039c.mo3395a(InterfaceC3857by.a.file_io_exception);
            return;
        }
        try {
            m3522e();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3518a() {
        this.f6042g = true;
        C3851bs c3851bs = this.f6037a;
        if (c3851bs != null) {
            c3851bs.m3582b();
        } else {
            cancelTask();
        }
        C3853bu c3853bu = this.f6038b;
        if (c3853bu != null) {
            c3853bu.m3601a();
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m3521d() {
        return C3908dx.m3980c(this.f6040d);
    }

    /* JADX INFO: renamed from: e */
    public final void m3522e() throws IOException {
        C3851bs c3851bs = new C3851bs(new C3852bt(this.f6039c.getUrl(), m3521d(), this.f6039c.mo3420v(), this.f6039c.mo3421w()), this.f6039c.getUrl(), this.f6040d, this.f6039c);
        this.f6037a = c3851bs;
        c3851bs.m3581a(this);
        InterfaceC3856bx interfaceC3856bx = this.f6039c;
        this.f6038b = new C3853bu(interfaceC3856bx, interfaceC3856bx);
        if (this.f6042g) {
            return;
        }
        this.f6037a.m3579a();
    }

    /* JADX INFO: renamed from: b */
    public final void m3519b() {
        Bundle bundle = this.f6041e;
        if (bundle != null) {
            bundle.clear();
            this.f6041e = null;
        }
    }

    @Override // com.amap.api.col.p0933l.C3851bs.a
    /* JADX INFO: renamed from: c */
    public final void mo3520c() {
        C3853bu c3853bu = this.f6038b;
        if (c3853bu != null) {
            c3853bu.m3602b();
        }
    }
}
