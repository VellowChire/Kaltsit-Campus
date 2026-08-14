package com.didi.drouter.utils;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.collection.ArrayMap;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class TextUtils {
    public static boolean isEmpty(@Nullable CharSequence str) {
        return str == null || str.length() == 0;
    }

    @NonNull
    public static String getStandardRouterKey(Uri uri) {
        if (uri == null) {
            return "@@$$";
        }
        return getNonNull(uri.getScheme()) + "@@" + getNonNull(uri.getHost()) + "$$" + getNonNull(uri.getPath());
    }

    public static String getNonNull(String content) {
        return content == null ? "" : content;
    }

    public static boolean isRegex(String string) {
        return (string == null || string.matches("[\\w/]*")) ? false : true;
    }

    @NonNull
    public static Map<String, String> getQuery(Uri rawUri) {
        if (rawUri == null) {
            return Collections.emptyMap();
        }
        ArrayMap arrayMap = new ArrayMap();
        for (String str : rawUri.getQueryParameterNames()) {
            arrayMap.put(str, rawUri.getQueryParameter(str));
        }
        return arrayMap;
    }

    public static void appendExtra(Bundle bundle, Map<String, String> extra) {
        for (Map.Entry<String, String> entry : extra.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
    }
}
