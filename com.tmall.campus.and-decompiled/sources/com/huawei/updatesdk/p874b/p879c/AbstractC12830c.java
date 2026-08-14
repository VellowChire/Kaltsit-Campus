package com.huawei.updatesdk.p874b.p879c;

import android.os.Build;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.c.c */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12830c {

    /* JADX INFO: renamed from: a */
    private String f54041a;

    /* JADX INFO: renamed from: b */
    private String f54042b;

    /* JADX INFO: renamed from: a */
    public abstract String mo57810a();

    /* JADX INFO: renamed from: b */
    public abstract int mo57811b();

    /* JADX INFO: renamed from: c */
    public abstract String mo57812c();

    /* JADX INFO: renamed from: d */
    public abstract String mo57813d();

    /* JADX INFO: renamed from: e */
    public String m57820e() {
        if (!TextUtils.isEmpty(this.f54042b)) {
            return this.f54042b;
        }
        String strMo57812c = mo57812c();
        this.f54042b = strMo57812c;
        if (TextUtils.isEmpty(strMo57812c)) {
            this.f54042b = Build.MANUFACTURER;
        }
        return this.f54042b;
    }

    /* JADX INFO: renamed from: f */
    public String m57821f() {
        if (!TextUtils.isEmpty(this.f54041a)) {
            return this.f54041a;
        }
        String strMo57813d = mo57813d();
        this.f54041a = strMo57813d;
        if (TextUtils.isEmpty(strMo57813d)) {
            this.f54041a = Build.MODEL;
        }
        return this.f54041a;
    }

    /* JADX INFO: renamed from: g */
    public abstract List<String> mo57814g();
}
