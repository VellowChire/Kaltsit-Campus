package com.hihonor.push.sdk;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.hihonor.push.sdk.w */
/* JADX INFO: loaded from: classes4.dex */
public class C12426w {

    /* JADX INFO: renamed from: a */
    public final String f52743a;

    /* JADX INFO: renamed from: b */
    public final int f52744b;

    public C12426w(String str) {
        this.f52743a = str;
        this.f52744b = m56071a(str);
    }

    /* JADX INFO: renamed from: a */
    public static C12426w m56072a(String str) {
        return new C12426w(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C12426w.class != obj.getClass()) {
            return false;
        }
        return TextUtils.equals(this.f52743a, ((C12426w) obj).f52743a);
    }

    public final int hashCode() {
        return this.f52744b;
    }

    /* JADX INFO: renamed from: a */
    public static int m56071a(Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}
