package com.meishu.sdk.core.utils;

import android.content.Context;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.a1 */
/* JADX INFO: compiled from: ResourceHelper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16064a1 {
    /* JADX INFO: renamed from: a */
    public static int m71828a(Context context, String str) {
        return context.getResources().getIdentifier(str, "id", context.getPackageName());
    }
}
