package com.taobao.android.weex_framework.util;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.instance.WeexDOMInstance;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexCommonUtil {
    public static String getDomSchemeLocalPageUrl(@NonNull WeexInstance weexInstance, String str) {
        if (!(weexInstance instanceof WeexDOMInstance)) {
            return str;
        }
        return ((WeexDOMInstance) weexInstance).getOriginURLString() + str;
    }
}
