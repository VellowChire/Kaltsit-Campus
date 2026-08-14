package com.vivo.push.p1582b;

import android.text.TextUtils;
import com.vivo.push.C23974a;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.util.C24078p;

/* JADX INFO: renamed from: com.vivo.push.b.q */
/* JADX INFO: compiled from: OnNotifyArrivedReceiveCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C23993q extends AbstractC23998v {

    /* JADX INFO: renamed from: a */
    protected InsideNotificationItem f75654a;

    /* JADX INFO: renamed from: b */
    private String f75655b;

    public C23993q() {
        super(4);
    }

    /* JADX INFO: renamed from: d */
    public final InsideNotificationItem m83426d() {
        return this.f75654a;
    }

    @Override // com.vivo.push.p1582b.AbstractC23998v, com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public final void mo83397c(C23974a c23974a) {
        super.mo83397c(c23974a);
        String strM83649b = C24078p.m83649b(this.f75654a);
        this.f75655b = strM83649b;
        c23974a.m83370a("notification_v1", strM83649b);
    }

    @Override // com.vivo.push.p1582b.AbstractC23998v, com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public final void mo83398d(C23974a c23974a) {
        super.mo83398d(c23974a);
        String strM83366a = c23974a.m83366a("notification_v1");
        this.f75655b = strM83366a;
        if (TextUtils.isEmpty(strM83366a)) {
            return;
        }
        InsideNotificationItem insideNotificationItemM83647a = C24078p.m83647a(this.f75655b);
        this.f75654a = insideNotificationItemM83647a;
        if (insideNotificationItemM83647a != null) {
            insideNotificationItemM83647a.setMsgId(m83434f());
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m83427e() {
        if (!TextUtils.isEmpty(this.f75655b)) {
            return this.f75655b;
        }
        InsideNotificationItem insideNotificationItem = this.f75654a;
        if (insideNotificationItem == null) {
            return null;
        }
        return C24078p.m83649b(insideNotificationItem);
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    public final String toString() {
        return "OnNotifyArrivedCommand";
    }
}
