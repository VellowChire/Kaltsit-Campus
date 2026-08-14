package com.alibaba.android.intl.privacy;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class PrivacyUtil {
    public static void agreePrivacy(Context context) {
        PrivacyInterceptor.getPrivacyControlImpl().agreePrivacy(context);
    }

    public static boolean isNeedShowPrivacyDialog(Context context) {
        return PrivacyInterceptor.getPrivacyControlImpl().isNeedShowPrivacyDialog(context);
    }
}
