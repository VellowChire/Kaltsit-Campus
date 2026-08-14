package com.taobao.android.weex_framework.module.builtin;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexAdapterFactory;
import com.taobao.android.weex.WeexCallback;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.ext.WeexInstanceUnicornExt;
import com.taobao.android.weex_framework.util.MUSLog;

/* JADX INFO: loaded from: classes6.dex */
public class WXModuleAdapterUtil {
    public static final String INSTANCE_ID = "instanceId";
    public static final String LOG_TAG = "nativeApi";
    public static final String MSG_FAILED = "MUS_FAILED";
    public static final String MSG_SUCCESS = "MUS_SUCCESS";
    public static final String MUS = "com.taobao.android.intent.category.MUS";
    public static final String WEEX_POP_ID = "wx_popId";

    public static boolean pop(WeexInstance weexInstance, String str, WeexCallback weexCallback) {
        Uri uri;
        String bundleUrl = weexInstance.getBundleUrl();
        if (!TextUtils.isEmpty(bundleUrl) && (uri = Uri.parse(bundleUrl)) != null && uri.isHierarchical() && uri.getQueryParameter("wx_popId") != null && WeexAdapterFactory.getWXNavigationAdapter() != null) {
            WeexAdapterFactory.getWXNavigationAdapter().pop(weexInstance, str);
            if (weexCallback != null) {
                weexCallback.invoke(MSG_SUCCESS);
            }
            return true;
        }
        if (WeexAdapterFactory.getNavAdapter() != null && WeexAdapterFactory.getNavAdapter().pop(weexInstance.getContext(), ((WeexInstanceImpl) weexInstance).getAdapterMUSInstance(), str)) {
            if (weexCallback != null) {
                weexCallback.invoke(MSG_SUCCESS);
            }
            return true;
        }
        if (weexInstance.getContext() instanceof Activity) {
            Activity activity = (Activity) weexInstance.getContext();
            if (weexCallback != null) {
                weexCallback.invoke(MSG_SUCCESS);
            }
            activity.finish();
        }
        return true;
    }

    public static boolean replace(WeexInstance weexInstance, String str, WeexCallback weexCallback) {
        Uri uri;
        WeexInstanceUnicornExt weexInstanceUnicornExt = (WeexInstanceUnicornExt) weexInstance.getExtend(WeexInstanceUnicornExt.class);
        if (weexInstanceUnicornExt != null) {
            weexInstanceUnicornExt.setIgnoreWhiteScreenReport(true);
        }
        String bundleUrl = weexInstance.getBundleUrl();
        if (!TextUtils.isEmpty(bundleUrl) && (uri = Uri.parse(bundleUrl)) != null && uri.isHierarchical() && uri.getQueryParameter("wx_popId") != null && WeexAdapterFactory.getWXNavigationAdapter() != null) {
            WeexAdapterFactory.getWXNavigationAdapter().replace(weexInstance, str);
            if (weexCallback != null) {
                weexCallback.invoke(MSG_SUCCESS);
            }
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            if (WeexAdapterFactory.getNavAdapter() != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", (Object) str);
                if (WeexAdapterFactory.getNavAdapter().push(weexInstance.getContext(), ((WeexInstanceImpl) weexInstance).getAdapterMUSInstance(), jSONObject.toJSONString())) {
                    if (weexInstance.getContext() instanceof Activity) {
                        ((Activity) weexInstance.getContext()).finish();
                    }
                    if (weexCallback != null) {
                        weexCallback.invoke(MSG_SUCCESS);
                    }
                    return true;
                }
            }
            try {
                String string = JSON.parseObject(str).getString("url");
                if (!TextUtils.isEmpty(string)) {
                    Uri uri2 = Uri.parse(string);
                    String scheme = uri2.getScheme();
                    Uri.Builder builderBuildUpon = uri2.buildUpon();
                    if (TextUtils.isEmpty(scheme)) {
                        builderBuildUpon.scheme("http");
                    }
                    Intent intent = new Intent("android.intent.action.VIEW", builderBuildUpon.build());
                    intent.addCategory("com.taobao.android.intent.category.MUS");
                    intent.putExtra("instanceId", weexInstance.getInstanceId());
                    weexInstance.getContext().startActivity(intent);
                    if (weexInstance.getContext() instanceof Activity) {
                        ((Activity) weexInstance.getContext()).finish();
                    }
                    if (weexCallback != null) {
                        weexCallback.invoke(MSG_SUCCESS);
                    }
                }
            } catch (Exception e) {
                MUSLog.m78527e(LOG_TAG, e);
                if (weexCallback != null) {
                    weexCallback.invoke("MUS_FAILED");
                }
            }
        } else if (weexCallback != null) {
            weexCallback.invoke("MUS_FAILED");
        }
        return true;
    }
}
