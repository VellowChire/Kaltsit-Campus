package com.xiaomi.mipush.sdk;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.w */
/* JADX INFO: loaded from: classes8.dex */
public class C24159w {

    /* JADX INFO: renamed from: a */
    public int f76029a = 0;

    /* JADX INFO: renamed from: a */
    public String f76030a = "";

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C24159w)) {
            return false;
        }
        C24159w c24159w = (C24159w) obj;
        return !TextUtils.isEmpty(c24159w.f76030a) && c24159w.f76030a.equals(this.f76030a);
    }
}
