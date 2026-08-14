package org.android.agoo.assist.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.taobao.accs.common.Constants;

/* JADX INFO: loaded from: classes8.dex */
public class SharedPreferencesUtil {
    public static SharedPreferences.Editor editor(Context context) {
        return getSP(context).edit();
    }

    public static String getStringVal(Context context, String str, String str2) {
        return getSP(context).getString(str, str2);
    }

    public static SharedPreferences getSP(Context context) {
        return context.getSharedPreferences(Constants.SP_FILE_NAME, 4);
    }
}
