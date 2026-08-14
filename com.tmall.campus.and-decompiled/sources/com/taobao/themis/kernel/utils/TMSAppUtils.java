package com.taobao.themis.kernel.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.taobao.themis.kernel.basic.TMSLogger;

/* JADX INFO: loaded from: classes7.dex */
public class TMSAppUtils {
    public static boolean isTMSUrl(Uri uri) {
        if (uri == null || !uri.isHierarchical()) {
            return false;
        }
        return TextUtils.equals("true", uri.getQueryParameter("isThemis"));
    }

    public static boolean isAFCLink(Uri uri) {
        return uri != null && uri.isHierarchical() && TextUtils.equals(uri.getQueryParameter("_afc_link"), "1");
    }

    public static boolean isNav2H5(Context context, Uri uri) {
        Intent intent = new Intent();
        intent.setData(uri);
        intent.setPackage(context.getPackageName());
        intent.setAction("android.intent.action.VIEW");
        ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 65536);
        if (resolveInfoResolveActivity == null) {
            TMSLogger.m78606i("isNav2H5", "isNav2H5 : false");
            return false;
        }
        if ("com.taobao.browser.BrowserActivity".contains(resolveInfoResolveActivity.activityInfo.name)) {
            TMSLogger.m78606i("isNav2H5", "isNav2H5 : true");
            return true;
        }
        TMSLogger.m78606i("isNav2H5", "isNav2H5 : false");
        return false;
    }
}
