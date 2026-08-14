package com.xiaomi.push.service;

import android.app.Notification;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import androidx.core.app.NotificationCompat;
import com.byazt.p549nr.BaseConstants;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24199bi;
import com.xiaomi.push.C24318g;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.service.aq */
/* JADX INFO: loaded from: classes8.dex */
public class C24456aq {

    /* JADX INFO: renamed from: a */
    public static final String[] f77927a = {"com.mi.globalbrowser", BaseConstants.KLLK_PROMOTION_NORMAL_PKG_INFO};

    /* JADX INFO: renamed from: a */
    public static String f77926a = null;

    /* JADX INFO: renamed from: a */
    public static final Pair<String, String> f77925a = new Pair<>("canShowBadge", "canShowBadge");

    /* JADX INFO: renamed from: b */
    public static final Pair<String, String> f77928b = new Pair<>("canFloat", "canShowFloat");

    /* JADX INFO: renamed from: c */
    public static final Pair<String, String> f77929c = new Pair<>("canShowOnKeyguard", "canShowOnKeyguard");

    /* JADX INFO: renamed from: d */
    public static final Pair<String, String> f77930d = new Pair<>("canSound", "canSound");

    /* JADX INFO: renamed from: e */
    public static final Pair<String, String> f77931e = new Pair<>("canVibrate", "canVibrate");

    /* JADX INFO: renamed from: f */
    public static final Pair<String, String> f77932f = new Pair<>("canLights", "canLights");

    /* JADX INFO: renamed from: a */
    public static int m86086a(ContentResolver contentResolver) {
        try {
            return Settings.Global.getInt(contentResolver, "user_aggregate", 0);
        } catch (Exception e) {
            AbstractC24090b.m83710a("get user aggregate failed, " + e);
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m86087a(Context context, String str) {
        return C24318g.m84969b(context, str);
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m86088a(Notification notification, String str) {
        Bundle bundle = notification.extras;
        if (bundle == null) {
            return null;
        }
        try {
            return (T) bundle.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m86089a(Object obj, String str, T t) {
        Object objM86088a = null;
        try {
            if (obj instanceof Notification) {
                objM86088a = m86088a((Notification) obj, str);
            } else if (obj instanceof Map) {
                objM86088a = ((Map) obj).get(str);
            } else if (obj instanceof Bundle) {
                objM86088a = ((Bundle) obj).get(str);
            } else {
                AbstractC24090b.m83710a("not support get value from classType:" + obj);
            }
        } catch (Exception e) {
            AbstractC24090b.m83710a("get value error " + e);
        }
        return objM86088a == null ? t : (T) objM86088a;
    }

    /* JADX INFO: renamed from: a */
    public static String m86090a(Notification notification) {
        CharSequence charSequence;
        Bundle bundle = notification.extras;
        if (bundle != null) {
            charSequence = bundle.getCharSequence(NotificationCompat.EXTRA_TITLE);
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notification.extras.getCharSequence(NotificationCompat.EXTRA_TITLE_BIG);
            }
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notification.extras.getCharSequence("mipush.customTitle");
            }
        } else {
            charSequence = null;
        }
        return charSequence != null ? charSequence.toString() : "";
    }

    /* JADX INFO: renamed from: a */
    public static String m86091a(Object obj) {
        return (String) m86089a(obj, "msg_busi_type", "");
    }

    /* JADX INFO: renamed from: a */
    public static void m86092a(Notification notification, String str) {
        try {
            Bundle bundle = notification.extras;
            if (bundle != null) {
                bundle.putString(HiAnalyticsConstant.BI_KEY_TARGET_PACKAGE, str);
            }
            Object objM84164a = C24199bi.m84164a(notification, "extraNotification");
            if (objM84164a != null) {
                C24199bi.m84165a(objM84164a, "setTargetPkg", str);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m86093a(Context context, Intent intent) {
        String str;
        int i = -1;
        while (true) {
            str = i < 0 ? f77926a : f77927a[i];
            if (!TextUtils.isEmpty(str)) {
                intent.setPackage(str);
                try {
                } catch (Exception e) {
                    AbstractC24090b.m83710a("not found xm browser:" + e);
                }
                if (context.getPackageManager().resolveActivity(intent, 65536) != null) {
                    break;
                }
                i++;
                if (i >= f77927a.length) {
                    str = null;
                    break;
                }
            }
        }
        intent.setPackage(str);
        f77926a = str;
    }

    /* JADX INFO: renamed from: a */
    public static void m86094a(Map<String, String> map, Bundle bundle, String str) {
        if (map == null || bundle == null || TextUtils.isEmpty(str)) {
            AbstractC24090b.m83710a("cp map to b fail:" + str);
            return;
        }
        if (TextUtils.isEmpty(map.get(str))) {
            bundle.remove(str);
        } else {
            bundle.putString(str, map.get(str));
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86095a(Notification.Builder builder, boolean z) {
        builder.setGroupAlertBehavior(z ? 2 : 1);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86096a(ContentResolver contentResolver) {
        int iM86086a = m86086a(contentResolver);
        return iM86086a == 1 || iM86086a == 2;
    }

    /* JADX INFO: renamed from: b */
    public static String m86097b(Notification notification) {
        CharSequence charSequence;
        Bundle bundle = notification.extras;
        if (bundle != null) {
            charSequence = bundle.getCharSequence(NotificationCompat.EXTRA_TEXT);
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notification.extras.getCharSequence(NotificationCompat.EXTRA_BIG_TEXT);
            }
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notification.extras.getCharSequence("mipush.customContent");
            }
        } else {
            charSequence = null;
        }
        return charSequence != null ? charSequence.toString() : "";
    }

    /* JADX INFO: renamed from: c */
    public static String m86098c(Notification notification) {
        Object objM84164a;
        try {
            Bundle bundle = notification.extras;
            string = bundle != null ? bundle.getString(HiAnalyticsConstant.BI_KEY_TARGET_PACKAGE) : null;
            return (!TextUtils.isEmpty(string) || (objM84164a = C24199bi.m84164a(notification, "extraNotification")) == null) ? string : (String) C24199bi.m84165a(objM84164a, "getTargetPkg", new Object[0]);
        } catch (Exception unused) {
            return string;
        }
    }
}
