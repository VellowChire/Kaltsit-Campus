package com.alibaba.wireless.security.open.middletier.p036fc.p037ui;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.p549nr.BaseConstants;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AppStoreUtils {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.content.pm.PackageManager] */
    public static HashMap<String, String> getInstalledMarketPackageName(Context context) {
        CharSequence charSequenceLoadLabel;
        ?? r7;
        HashMap map = new HashMap();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setData(Uri.parse(BaseConstants.MARKET_PREFIX));
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities != null && listQueryIntentActivities.size() != 0) {
            int size = listQueryIntentActivities.size();
            for (int i = 0; i < size; i++) {
                try {
                    ActivityInfo activityInfo = listQueryIntentActivities.get(i).activityInfo;
                    r7 = activityInfo.packageName;
                    try {
                        charSequenceLoadLabel = activityInfo.loadLabel(context.getPackageManager());
                        try {
                            context.getResources().getString(context.getPackageManager().getPackageInfo(r7, 0).applicationInfo.labelRes);
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                        charSequenceLoadLabel = "";
                    }
                } catch (Exception unused3) {
                    charSequenceLoadLabel = "";
                    r7 = charSequenceLoadLabel;
                }
                if (!TextUtils.isEmpty(r7)) {
                    map.put(charSequenceLoadLabel.toString(), r7);
                }
            }
        }
        return map;
    }

    public static boolean toMarket(Context context, String str, String str2) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(BaseConstants.MARKET_PREFIX + str));
        intent.addFlags(268435456);
        if (str2 != null) {
            intent.setPackage(str2);
        }
        try {
            context.startActivity(intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
