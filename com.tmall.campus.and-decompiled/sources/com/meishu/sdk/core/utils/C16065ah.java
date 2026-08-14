package com.meishu.sdk.core.utils;

import android.content.Intent;
import com.meishu.sdk.core.domain.C15961ar;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.ah */
/* JADX INFO: loaded from: classes5.dex */
public class C16065ah extends C15961ar {
    /* JADX INFO: renamed from: c */
    public Object m71829c(Intent intent, String str, String str2) {
        try {
            Class<?> cls = Class.forName(str);
            return cls.getDeclaredMethod(this.f59877d, cls, CharSequence.class).invoke(null, intent, str2);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
