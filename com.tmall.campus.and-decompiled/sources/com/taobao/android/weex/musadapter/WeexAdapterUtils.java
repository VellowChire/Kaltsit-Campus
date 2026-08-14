package com.taobao.android.weex.musadapter;

import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex_framework.MUSValue;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexAdapterUtils {
    public static WeexValue[] musValuesConvertWeex(MUSValue[] mUSValueArr) {
        if (mUSValueArr == null) {
            return null;
        }
        WeexValue[] weexValueArr = new WeexValue[mUSValueArr.length];
        for (int i = 0; i < mUSValueArr.length; i++) {
            weexValueArr[i] = mUSValueArr[i].convertWeex();
        }
        return weexValueArr;
    }
}
