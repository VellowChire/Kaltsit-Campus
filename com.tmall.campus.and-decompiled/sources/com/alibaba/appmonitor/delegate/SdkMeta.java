package com.alibaba.appmonitor.delegate;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.ReflectUtils;
import com.alibaba.analytics.version.UTBuildInfo;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.meizu.cloud.pushsdk.notification.model.AdvertisementOption;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class SdkMeta {
    public static final Map<String, String> meta;

    public static Map<String, String> getSDKMetaData() {
        Context context = Variables.getInstance().getContext();
        if (context != null) {
            Map<String, String> map = meta;
            if (!map.containsKey(AdvertisementOption.PRIORITY_VALID_TIME)) {
                String string = getString(context, "package_type");
                if (!TextUtils.isEmpty(string)) {
                    map.put(AdvertisementOption.PRIORITY_VALID_TIME, string);
                } else {
                    map.put(AdvertisementOption.PRIORITY_VALID_TIME, "");
                }
            }
            if (!map.containsKey("pid")) {
                String string2 = getString(context, "project_id");
                if (!TextUtils.isEmpty(string2)) {
                    map.put("pid", string2);
                } else {
                    map.put("pid", "");
                }
            }
            if (!map.containsKey(C4875g.f14994i)) {
                String string3 = getString(context, "build_id");
                if (!TextUtils.isEmpty(string3)) {
                    map.put(C4875g.f14994i, string3);
                } else {
                    map.put(C4875g.f14994i, "");
                }
            }
            if (!map.containsKey("bv")) {
                String string4 = getString(context, "base_version");
                if (!TextUtils.isEmpty(string4)) {
                    map.put("bv", string4);
                } else {
                    map.put("bv", "");
                }
            }
        }
        String hotPatchVersion = getHotPatchVersion();
        if (TextUtils.isEmpty(hotPatchVersion)) {
            meta.put("hv", "");
        } else {
            meta.put("hv", hotPatchVersion);
        }
        Map<String, String> map2 = meta;
        if (!map2.containsKey("sdk-version")) {
            map2.put("sdk-version", UTBuildInfo.getInstance().getFullSDKVersion());
        }
        return map2;
    }

    public static String getHotPatchVersion() {
        Object objInvokeMethod;
        try {
            Object objInvokeStaticMethod = ReflectUtils.invokeStaticMethod("com.taobao.updatecenter.hotpatch.HotPatchManager", "getInstance");
            if (objInvokeStaticMethod == null || (objInvokeMethod = ReflectUtils.invokeMethod(objInvokeStaticMethod, "getPatchSuccessedVersion")) == null) {
                return null;
            }
            return objInvokeMethod + "";
        } catch (Throwable unused) {
            return null;
        }
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        meta = concurrentHashMap;
        concurrentHashMap.put("sdk-version", UTBuildInfo.getInstance().getFullSDKVersion());
    }

    public static String getString(Context context, String str) {
        int identifier;
        if (context == null) {
            return null;
        }
        try {
            identifier = context.getResources().getIdentifier(str, "string", context.getPackageName());
        } catch (Throwable th) {
            Logger.m1873w("SdkMeta", "getString Id error", th);
            identifier = 0;
        }
        if (identifier != 0) {
            return context.getString(identifier);
        }
        return null;
    }
}
