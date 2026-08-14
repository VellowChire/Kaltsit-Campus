package com.amap.api.col.p0933l;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Messenger;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5635i;
import com.p1574uc.webview.export.media.MessageID;

/* JADX INFO: renamed from: com.amap.api.col.3l.f */
/* JADX INFO: compiled from: ApsServiceCore.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3938f {

    /* JADX INFO: renamed from: a */
    public C3911e f6620a;

    /* JADX INFO: renamed from: b */
    public Context f6621b;

    /* JADX INFO: renamed from: c */
    public Messenger f6622c = null;

    public C3938f(Context context) {
        this.f6620a = null;
        this.f6621b = null;
        this.f6621b = context.getApplicationContext();
        this.f6620a = new C3911e(this.f6621b);
    }

    /* JADX INFO: renamed from: a */
    public final IBinder m4230a(Intent intent) {
        this.f6620a.m4022b(intent);
        this.f6620a.m4012a(intent);
        Messenger messenger = new Messenger(this.f6620a.m4021b());
        this.f6622c = messenger;
        return messenger.getBinder();
    }

    /* JADX INFO: renamed from: a */
    public final void m4231a() {
        try {
            C3911e.m4010d();
            this.f6620a.f6346j = C5635i.m17762b();
            this.f6620a.f6347k = C5635i.m17741a();
            this.f6620a.m4011a();
        } catch (Throwable th) {
            C5628b.m17647a(th, "ApsServiceCore", "onCreate");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4232b() {
        try {
            C3911e c3911e = this.f6620a;
            if (c3911e != null) {
                c3911e.m4021b().sendEmptyMessage(11);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "ApsServiceCore", MessageID.onDestroy);
        }
    }
}
