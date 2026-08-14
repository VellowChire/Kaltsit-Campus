package com.huawei.agconnect.core.p842a;

import android.content.Context;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.CustomAuthProvider;
import com.huawei.agconnect.CustomCredentialsProvider;

/* JADX INFO: renamed from: com.huawei.agconnect.core.a.a */
/* JADX INFO: loaded from: classes4.dex */
public class C12446a extends AGConnectInstance {

    /* JADX INFO: renamed from: a */
    private final Context f52791a;

    /* JADX INFO: renamed from: b */
    private final C12452g f52792b;

    /* JADX INFO: renamed from: c */
    private C12449d f52793c = new C12449d();

    public C12446a(Context context) {
        this.f52791a = context;
        this.f52792b = new C12452g(new C12451f(context).m56106a());
    }

    /* JADX INFO: renamed from: a */
    public void m56097a(CustomAuthProvider customAuthProvider) {
        this.f52793c.m56099a(customAuthProvider);
    }

    /* JADX INFO: renamed from: a */
    public void m56098a(CustomCredentialsProvider customCredentialsProvider) {
        this.f52793c.m56100a(customCredentialsProvider);
    }

    @Override // com.huawei.agconnect.AGConnectInstance
    public Context getContext() {
        return this.f52791a;
    }

    @Override // com.huawei.agconnect.AGConnectInstance
    public <T> T getService(Class<? super T> cls) {
        return this.f52793c.m56101a(cls) ? (T) this.f52793c.m56102b(cls) : (T) this.f52792b.m56110a(this, cls);
    }
}
