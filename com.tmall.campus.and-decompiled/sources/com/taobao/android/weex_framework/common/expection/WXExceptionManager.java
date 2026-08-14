package com.taobao.android.weex_framework.common.expection;

import com.taobao.android.weex.WeexAdapterFactory;
import com.taobao.android.weex_framework.adapter.IWeex2ExceptionAdapter;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class WXExceptionManager {
    public static void setCrashInfo(String str, String str2, String str3) {
        IWeex2ExceptionAdapter exceptionAdapter = WeexAdapterFactory.getExceptionAdapter();
        if (exceptionAdapter != null) {
            HashMap map = new HashMap();
            map.put(IWeex2ExceptionAdapter.KEY_CRASH_INFO_URL, str);
            map.put(IWeex2ExceptionAdapter.KEY_CRASH_INFO_JS_VERSION, str2);
            exceptionAdapter.setCrashInfo(map);
        }
    }
}
