package com.vivo.push.p1582b;

import com.vivo.push.C23974a;

/* JADX INFO: renamed from: com.vivo.push.b.u */
/* JADX INFO: compiled from: OnUndoMsgReceiveCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C23997u extends AbstractC23998v {

    /* JADX INFO: renamed from: a */
    private long f75660a;

    /* JADX INFO: renamed from: b */
    private int f75661b;

    public C23997u() {
        super(20);
        this.f75660a = -1L;
    }

    /* JADX INFO: renamed from: d */
    public final long m83432d() {
        return this.f75660a;
    }

    @Override // com.vivo.push.p1582b.AbstractC23998v, com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public final void mo83397c(C23974a c23974a) {
        super.mo83397c(c23974a);
        c23974a.m83368a("undo_msg_v1", this.f75660a);
        c23974a.m83367a("undo_msg_type_v1", this.f75661b);
    }

    @Override // com.vivo.push.p1582b.AbstractC23998v, com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public final void mo83398d(C23974a c23974a) {
        super.mo83398d(c23974a);
        this.f75660a = c23974a.m83375b("undo_msg_v1", this.f75660a);
        this.f75661b = c23974a.m83374b("undo_msg_type_v1", 0);
    }

    /* JADX INFO: renamed from: e */
    public final String m83433e() {
        long j = this.f75660a;
        if (j != -1) {
            return String.valueOf(j);
        }
        return null;
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    public final String toString() {
        return "OnUndoMsgCommand";
    }
}
