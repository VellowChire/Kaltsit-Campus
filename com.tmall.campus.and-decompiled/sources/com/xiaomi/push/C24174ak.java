package com.xiaomi.push;

import com.xiaomi.push.C24173aj;

/* JADX INFO: renamed from: com.xiaomi.push.ak */
/* JADX INFO: loaded from: classes8.dex */
public class C24174ak extends C24173aj.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24173aj f76058a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f76059a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f76060a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24174ak(C24173aj c24173aj, C24173aj.a aVar, boolean z, String str) {
        super(aVar);
        this.f76058a = c24173aj;
        this.f76060a = z;
        this.f76059a = str;
    }

    @Override // com.xiaomi.push.C24173aj.b
    /* JADX INFO: renamed from: a */
    public void mo84042a() {
        super.mo84042a();
    }

    @Override // com.xiaomi.push.C24173aj.b
    /* JADX INFO: renamed from: b */
    public void mo84043b() {
        if (this.f76060a) {
            return;
        }
        this.f76058a.f76053a.edit().putLong(this.f76059a, System.currentTimeMillis()).commit();
    }
}
