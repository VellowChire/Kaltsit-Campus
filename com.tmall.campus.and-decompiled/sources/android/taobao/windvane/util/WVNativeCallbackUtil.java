package android.taobao.windvane.util;

import android.webkit.ValueCallback;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class WVNativeCallbackUtil {
    public static ConcurrentHashMap<String, ValueCallback<String>> mNativeCallbackIdMap = new ConcurrentHashMap<>();

    public static void putNativeCallbak(String str, ValueCallback<String> valueCallback) {
        mNativeCallbackIdMap.put(str, valueCallback);
    }

    public static ValueCallback<String> getNativeCallback(String str) {
        return mNativeCallbackIdMap.get(str);
    }

    public static void clearNativeCallback(String str) {
        mNativeCallbackIdMap.remove(str);
    }
}
