package com.unionpay.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.UUID;

/* JADX INFO: renamed from: com.unionpay.utils.e */
/* JADX INFO: loaded from: classes8.dex */
public final class C23895e {
    /* JADX INFO: renamed from: a */
    public static String m83292a() {
        String str = Build.VERSION.RELEASE;
        return !TextUtils.isEmpty(str) ? str.trim() : "";
    }

    /* JADX INFO: renamed from: a */
    public static String m83293a(Context context) {
        try {
            String packageName = context instanceof Activity ? ((Activity) context).getPackageName() : "";
            return packageName == null ? "" : packageName;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m83294b() {
        String str = Build.MODEL;
        if (!TextUtils.isEmpty(str)) {
            String strTrim = str.trim();
            if (!TextUtils.isEmpty(strTrim)) {
                return strTrim.replace(TextNode.PADDING_TEXT, "");
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: b */
    public static String m83295b(Context context) {
        if (context == null) {
            return "";
        }
        try {
            String strM83253a = UPUtils.m83253a(context, "merchant_id");
            if (TextUtils.isEmpty(strM83253a)) {
                strM83253a = UUID.randomUUID().toString();
                if (!TextUtils.isEmpty(strM83253a)) {
                    strM83253a = strM83253a.replaceAll("-", "");
                    UPUtils.m83257a(context, strM83253a, "merchant_id");
                }
            }
            return strM83253a;
        } catch (Exception unused) {
            return "";
        }
    }
}
