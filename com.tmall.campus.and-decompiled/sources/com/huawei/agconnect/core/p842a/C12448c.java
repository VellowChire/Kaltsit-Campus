package com.huawei.agconnect.core.p842a;

import com.huawei.agconnect.CustomAuthProvider;
import com.huawei.agconnect.core.service.auth.AuthProvider;
import com.huawei.agconnect.core.service.auth.OnTokenListener;
import com.huawei.agconnect.core.service.auth.Token;
import com.huawei.hmf.tasks.Task;

/* JADX INFO: renamed from: com.huawei.agconnect.core.a.c */
/* JADX INFO: loaded from: classes4.dex */
public class C12448c implements AuthProvider {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ CustomAuthProvider f52796a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C12449d f52797b;

    public C12448c(C12449d c12449d, CustomAuthProvider customAuthProvider) {
        this.f52797b = c12449d;
        this.f52796a = customAuthProvider;
    }

    @Override // com.huawei.agconnect.core.service.auth.AuthProvider
    public void addTokenListener(OnTokenListener onTokenListener) {
    }

    @Override // com.huawei.agconnect.core.service.auth.AuthProvider
    public Task<Token> getTokens() {
        return this.f52796a.getTokens(false);
    }

    @Override // com.huawei.agconnect.core.service.auth.AuthProvider
    public Task<Token> getTokens(boolean z) {
        return this.f52796a.getTokens(z);
    }

    @Override // com.huawei.agconnect.core.service.auth.AuthProvider
    public String getUid() {
        return "";
    }

    @Override // com.huawei.agconnect.core.service.auth.AuthProvider
    public void removeTokenListener(OnTokenListener onTokenListener) {
    }
}
