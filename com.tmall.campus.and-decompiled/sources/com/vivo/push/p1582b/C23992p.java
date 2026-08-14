package com.vivo.push.p1582b;

import android.text.TextUtils;
import com.vivo.push.AbstractC24057o;
import com.vivo.push.C23974a;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.util.C24078p;

/* JADX INFO: renamed from: com.vivo.push.b.p */
/* JADX INFO: compiled from: OnNotificationClickReceiveCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C23992p extends AbstractC24057o {

    /* JADX INFO: renamed from: a */
    private String f75649a;

    /* JADX INFO: renamed from: b */
    private String f75650b;

    /* JADX INFO: renamed from: c */
    private byte[] f75651c;

    /* JADX INFO: renamed from: d */
    private long f75652d;

    /* JADX INFO: renamed from: e */
    private InsideNotificationItem f75653e;

    public C23992p(String str, long j, InsideNotificationItem insideNotificationItem) {
        super(5);
        this.f75649a = str;
        this.f75652d = j;
        this.f75653e = insideNotificationItem;
    }

    public C23992p() {
        super(5);
    }

    /* JADX INFO: renamed from: d */
    public final String m83423d() {
        return this.f75649a;
    }

    /* JADX INFO: renamed from: e */
    public final long m83424e() {
        return this.f75652d;
    }

    /* JADX INFO: renamed from: f */
    public final InsideNotificationItem m83425f() {
        return this.f75653e;
    }

    @Override // com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public final void mo83397c(C23974a c23974a) {
        c23974a.m83370a("package_name", this.f75649a);
        c23974a.m83368a("notify_id", this.f75652d);
        c23974a.m83370a("notification_v1", C24078p.m83649b(this.f75653e));
        c23974a.m83370a("open_pkg_name", this.f75650b);
        c23974a.m83373a("open_pkg_name_encode", this.f75651c);
    }

    @Override // com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public final void mo83398d(C23974a c23974a) {
        this.f75649a = c23974a.m83366a("package_name");
        this.f75652d = c23974a.m83375b("notify_id", -1L);
        this.f75650b = c23974a.m83366a("open_pkg_name");
        this.f75651c = c23974a.m83377b("open_pkg_name_encode");
        String strM83366a = c23974a.m83366a("notification_v1");
        if (!TextUtils.isEmpty(strM83366a)) {
            this.f75653e = C24078p.m83647a(strM83366a);
        }
        InsideNotificationItem insideNotificationItem = this.f75653e;
        if (insideNotificationItem != null) {
            insideNotificationItem.setMsgId(this.f75652d);
        }
    }

    @Override // com.vivo.push.AbstractC24057o
    public final String toString() {
        return "OnNotificationClickCommand";
    }
}
