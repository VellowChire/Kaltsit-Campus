package com.taobao.themis.kernel.solution;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.utils.TMSUniAppUtils;
import com.taobao.themis.utils.TMSUrlUtils;
import java.util.ArrayList;
import java.util.Arrays;
import p007cj.mobile.utils.Common;

/* JADX INFO: loaded from: classes7.dex */
public enum TMSSolutionType {
    MIX,
    MINIGAME,
    WEB_SINGLE_PAGE,
    WIDGET,
    CLUSTER_WIDGET,
    UNIAPP,
    WEEX;

    private static final String TAG = "TMSSolutionType";

    @Nullable
    public static TMSSolutionType getType(@NonNull TMSInstance tMSInstance) {
        String url = tMSInstance.getUrl();
        if (TextUtils.isEmpty(url)) {
            return MIX;
        }
        return getType(TMSUrlUtils.parseUrl(url));
    }

    @Nullable
    public static TMSSolutionType getType(Uri uri) {
        if (uri == null) {
            return null;
        }
        TMSLogger.m78603e(TAG, "uri: " + uri);
        String queryParameter = uri.getQueryParameter("_ariver_appid");
        String queryParameter2 = uri.getQueryParameter("_container_type");
        String queryParameter3 = uri.getQueryParameter("isClusterCanal");
        String queryParameter4 = uri.getQueryParameter("isCanal");
        TMSLogger.m78603e(TAG, "appId: " + queryParameter);
        TMSLogger.m78603e(TAG, "containerType: " + queryParameter2);
        TMSLogger.m78603e(TAG, "isClusterCanal: " + queryParameter3);
        TMSLogger.m78603e(TAG, "isCanal: " + queryParameter4);
        ArrayList arrayList = new ArrayList(Arrays.asList("3000000064426654", "3000000060917022", "3000000074071555", "3000000074598201"));
        if (TMSUniAppUtils.isUniApp(uri)) {
            return UNIAPP;
        }
        if (TMSUniAppUtils.isValidWeexV2URL(uri.toString())) {
            return WEEX;
        }
        if (TextUtils.isEmpty(queryParameter)) {
            return WEB_SINGLE_PAGE;
        }
        if (TextUtils.equals(queryParameter2, Common.GroM)) {
            return MINIGAME;
        }
        if (arrayList.contains(queryParameter)) {
            return MINIGAME;
        }
        if ("true".equals(queryParameter3)) {
            return CLUSTER_WIDGET;
        }
        if ("true".equals(queryParameter4)) {
            return WIDGET;
        }
        return MIX;
    }
}
