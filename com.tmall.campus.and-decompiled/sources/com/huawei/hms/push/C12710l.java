package com.huawei.hms.push;

import android.R;
import android.annotation.TargetApi;
import android.app.Notification;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: renamed from: com.huawei.hms.push.l */
/* JADX INFO: compiled from: NotificationIconUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12710l {
    /* JADX INFO: renamed from: a */
    public static int m57239a(Context context) {
        int i = context.getApplicationInfo().icon;
        if (i != 0) {
            return i;
        }
        int identifier = context.getResources().getIdentifier("btn_star_big_on", "drawable", "android");
        HMSLog.m57334d("PushSelfShowLog", "icon is btn_star_big_on ");
        if (identifier != 0) {
            return identifier;
        }
        HMSLog.m57334d("PushSelfShowLog", "icon is sym_def_app_icon ");
        return R.drawable.sym_def_app_icon;
    }

    /* JADX INFO: renamed from: b */
    public static int m57242b(Context context, C12709k c12709k) {
        int iM57276a = 0;
        if (context == null || c12709k == null) {
            HMSLog.m57339i("PushSelfShowLog", "enter getSmallIconId, context or msg is null");
            return 0;
        }
        if (!TextUtils.isEmpty(c12709k.m57225m())) {
            String[] strArrSplit = c12709k.m57225m().split("/");
            if (strArrSplit.length == 3) {
                iM57276a = C12716r.m57277a(context, strArrSplit[1], strArrSplit[2]);
            }
        }
        if (iM57276a == 0) {
            iM57276a = C12716r.m57276a(context, "com.huawei.messaging.default_notification_icon");
        }
        return iM57276a != 0 ? iM57276a : m57239a(context);
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m57240a(Context context, C12709k c12709k) {
        if (context == null || c12709k == null) {
            return null;
        }
        try {
            if (HwBuildEx.VERSION.EMUI_SDK_INT >= 11) {
                HMSLog.m57339i("PushSelfShowLog", "huawei phone, and emui5.0, need not show large icon.");
                return null;
            }
            if ("com.huawei.android.pushagent".equals(c12709k.m57222k())) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("get left bitmap from ");
            sb.append(c12709k.m57222k());
            HMSLog.m57339i("PushSelfShowLog", sb.toString());
            return ((BitmapDrawable) context.getPackageManager().getApplicationIcon(c12709k.m57222k())).getBitmap();
        } catch (PackageManager.NameNotFoundException e) {
            HMSLog.m57338e("PushSelfShowLog", "" + e.toString(), e);
            return null;
        } catch (Exception e2) {
            HMSLog.m57338e("PushSelfShowLog", "" + e2.toString(), e2);
            return null;
        }
    }

    @TargetApi(23)
    /* JADX INFO: renamed from: a */
    public static void m57241a(Context context, Notification.Builder builder, C12709k c12709k) {
        if (context != null && builder != null && c12709k != null) {
            builder.setSmallIcon(m57242b(context, c12709k));
        } else {
            HMSLog.m57337e("PushSelfShowLog", "msg is null");
        }
    }
}
