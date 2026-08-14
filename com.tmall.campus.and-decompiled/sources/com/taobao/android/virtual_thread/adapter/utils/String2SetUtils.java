package com.taobao.android.virtual_thread.adapter.utils;

import android.text.TextUtils;
import com.taobao.android.virtual_thread.logger.Logger;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class String2SetUtils {
    public static Set<String> string2Set(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return new HashSet(Arrays.asList(str.split(";")));
            }
        } catch (Throwable th) {
            Logger.printThrowable(th);
        }
        return new HashSet();
    }
}
