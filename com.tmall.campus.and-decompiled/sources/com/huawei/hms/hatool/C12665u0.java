package com.huawei.hms.hatool;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.UserManager;

/* JADX INFO: renamed from: com.huawei.hms.hatool.u0 */
/* JADX INFO: loaded from: classes5.dex */
public class C12665u0 {

    /* JADX INFO: renamed from: c */
    public static C12665u0 f53424c = new C12665u0();

    /* JADX INFO: renamed from: a */
    public boolean f53425a = false;

    /* JADX INFO: renamed from: b */
    public Context f53426b = AbstractC12614b.m56702f();

    /* JADX INFO: renamed from: b */
    public static C12665u0 m57007b() {
        return f53424c;
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: a */
    public boolean m57008a() {
        if (!this.f53425a) {
            Context context = this.f53426b;
            if (context == null) {
                return false;
            }
            UserManager userManager = (UserManager) context.getSystemService("user");
            if (userManager != null) {
                this.f53425a = userManager.isUserUnlocked();
            } else {
                this.f53425a = false;
            }
        }
        return this.f53425a;
    }
}
