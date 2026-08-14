package com.vivo.push.p1582b;

import android.text.TextUtils;
import com.vivo.push.C23974a;
import com.vivo.push.model.UnvarnishedMessage;

/* JADX INFO: renamed from: com.vivo.push.b.o */
/* JADX INFO: compiled from: OnMessageReceiveCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C23991o extends AbstractC23998v {

    /* JADX INFO: renamed from: a */
    protected UnvarnishedMessage f75648a;

    public C23991o() {
        super(3);
    }

    @Override // com.vivo.push.p1582b.AbstractC23998v, com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public final void mo83397c(C23974a c23974a) {
        super.mo83397c(c23974a);
        c23974a.m83370a("msg_v1", this.f75648a.unpackToJson());
    }

    @Override // com.vivo.push.p1582b.AbstractC23998v, com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public final void mo83398d(C23974a c23974a) {
        super.mo83398d(c23974a);
        String strM83366a = c23974a.m83366a("msg_v1");
        if (TextUtils.isEmpty(strM83366a)) {
            return;
        }
        UnvarnishedMessage unvarnishedMessage = new UnvarnishedMessage(strM83366a);
        this.f75648a = unvarnishedMessage;
        unvarnishedMessage.setMsgId(m83434f());
    }

    /* JADX INFO: renamed from: d */
    public final String m83421d() {
        UnvarnishedMessage unvarnishedMessage = this.f75648a;
        if (unvarnishedMessage == null) {
            return null;
        }
        return unvarnishedMessage.unpackToJson();
    }

    /* JADX INFO: renamed from: e */
    public final UnvarnishedMessage m83422e() {
        return this.f75648a;
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    public final String toString() {
        return "OnMessageCommand";
    }
}
