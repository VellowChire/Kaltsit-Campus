package com.huawei.agconnect.core.p842a;

import com.huawei.agconnect.CustomAuthProvider;
import com.huawei.agconnect.CustomCredentialsProvider;
import com.huawei.agconnect.core.service.auth.AuthProvider;
import com.huawei.agconnect.core.service.auth.CredentialsProvider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.agconnect.core.a.d */
/* JADX INFO: loaded from: classes4.dex */
public class C12449d {

    /* JADX INFO: renamed from: a */
    private Map<Class<?>, Object> f52798a = new HashMap();

    /* JADX INFO: renamed from: a */
    public void m56099a(CustomAuthProvider customAuthProvider) {
        if (customAuthProvider == null) {
            this.f52798a.remove(AuthProvider.class);
        } else {
            this.f52798a.put(AuthProvider.class, new C12448c(this, customAuthProvider));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m56100a(CustomCredentialsProvider customCredentialsProvider) {
        if (customCredentialsProvider == null) {
            this.f52798a.remove(CredentialsProvider.class);
        } else {
            this.f52798a.put(CredentialsProvider.class, new C12447b(this, customCredentialsProvider));
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m56101a(Class<?> cls) {
        return this.f52798a.containsKey(cls) && m56102b(cls) != null;
    }

    /* JADX INFO: renamed from: b */
    public Object m56102b(Class<?> cls) {
        return this.f52798a.get(cls);
    }
}
