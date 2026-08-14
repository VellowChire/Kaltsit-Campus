package com.taobao.android.weex.util;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexUrlUtil {
    public static void preloadClass() {
    }

    public static Pair<String, String> parseUrl(String str) {
        String string;
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("_wx_tpl");
            if (queryParameter == null) {
                queryParameter = uri.getQueryParameter("_mus_tpl");
            }
            if (queryParameter == null) {
                string = uri.buildUpon().clearQuery().build().toString();
            } else {
                string = Uri.parse(queryParameter).buildUpon().clearQuery().build().toString();
            }
            return new Pair<>(str, string);
        } catch (Exception unused) {
            return new Pair<>(str, str);
        }
    }

    public static String getHost(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        if (!uri.isHierarchical()) {
            return str;
        }
        return uri.getHost() + uri.getPath();
    }

    public static String parseUrlPathToPrint(String str) {
        try {
            return Uri.parse(str).buildUpon().clearQuery().build().toString();
        } catch (Exception unused) {
            return "<invalidUrl>";
        }
    }

    public static String getBusinessBundleUrl(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            Uri uri = Uri.parse(str);
            StringBuilder sb = new StringBuilder();
            if (uri.isHierarchical()) {
                sb.append(uri.getScheme());
                sb.append("://");
                sb.append(uri.getHost());
                sb.append(uri.getPath());
            }
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
