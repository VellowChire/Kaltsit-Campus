package com.xiaomi.push;

import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.util.Date;

/* JADX INFO: renamed from: com.xiaomi.push.fk */
/* JADX INFO: loaded from: classes8.dex */
public class C24302fk implements InterfaceC24306fo {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24301fj f76669a;

    public C24302fk(C24301fj c24301fj) {
        this.f76669a = c24301fj;
    }

    @Override // com.xiaomi.push.InterfaceC24306fo
    /* JADX INFO: renamed from: a */
    public void mo84887a(AbstractC24303fl abstractC24303fl) {
        AbstractC24090b.m83717c("[Slim] " + this.f76669a.f76664a.format(new Date()) + " Connection started (" + this.f76669a.f76661a.hashCode() + ")");
    }

    @Override // com.xiaomi.push.InterfaceC24306fo
    /* JADX INFO: renamed from: a */
    public void mo84888a(AbstractC24303fl abstractC24303fl, int i, Exception exc) {
        AbstractC24090b.m83717c("[Slim] " + this.f76669a.f76664a.format(new Date()) + " Connection closed (" + this.f76669a.f76661a.hashCode() + ")");
    }

    @Override // com.xiaomi.push.InterfaceC24306fo
    /* JADX INFO: renamed from: a */
    public void mo84889a(AbstractC24303fl abstractC24303fl, Exception exc) {
        AbstractC24090b.m83717c("[Slim] " + this.f76669a.f76664a.format(new Date()) + " Reconnection failed due to an exception (" + this.f76669a.f76661a.hashCode() + ")");
        exc.printStackTrace();
    }

    @Override // com.xiaomi.push.InterfaceC24306fo
    /* JADX INFO: renamed from: b */
    public void mo84890b(AbstractC24303fl abstractC24303fl) {
        AbstractC24090b.m83717c("[Slim] " + this.f76669a.f76664a.format(new Date()) + " Connection reconnected (" + this.f76669a.f76661a.hashCode() + ")");
    }
}
