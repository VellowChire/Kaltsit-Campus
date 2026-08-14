package com.huawei.agconnect.core.p842a;

import com.huawei.agconnect.CustomCredentialsProvider;
import com.huawei.agconnect.core.service.auth.CredentialsProvider;
import com.huawei.agconnect.core.service.auth.Token;
import com.huawei.hmf.tasks.Task;

/* JADX INFO: renamed from: com.huawei.agconnect.core.a.b */
/* JADX INFO: loaded from: classes4.dex */
public class C12447b implements CredentialsProvider {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ CustomCredentialsProvider f52794a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C12449d f52795b;

    public C12447b(C12449d c12449d, CustomCredentialsProvider customCredentialsProvider) {
        this.f52795b = c12449d;
        this.f52794a = customCredentialsProvider;
    }

    @Override // com.huawei.agconnect.core.service.auth.CredentialsProvider
    public Task<Token> getTokens() {
        return this.f52794a.getTokens(false);
    }

    @Override // com.huawei.agconnect.core.service.auth.CredentialsProvider
    public Task<Token> getTokens(boolean z) {
        return this.f52794a.getTokens(z);
    }
}
