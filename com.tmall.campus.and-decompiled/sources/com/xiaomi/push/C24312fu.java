package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: renamed from: com.xiaomi.push.fu */
/* JADX INFO: loaded from: classes8.dex */
public class C24312fu extends XMPushService.AbstractC24432i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC24310fs f76714a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Exception f76715a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f76716b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24312fu(AbstractC24310fs abstractC24310fs, int i, int i2, Exception exc) {
        super(i);
        this.f76714a = abstractC24310fs;
        this.f76716b = i2;
        this.f76715a = exc;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public String mo84945a() {
        return "shutdown the connection. " + this.f76716b + ", " + this.f76715a;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public void mo84946a() {
        this.f76714a.f76705b.m85904a(this.f76716b, this.f76715a);
    }
}
