package com.meizu.cloud.pushsdk.notification.p1213c;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.media.RingtoneManager;
import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.util.C16735b;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.notification.c.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16702b {

    /* JADX INFO: renamed from: a */
    public static Field f62091a;

    /* JADX INFO: renamed from: b */
    public static Field f62092b;

    /* JADX INFO: renamed from: c */
    public static Field f62093c;

    /* JADX INFO: renamed from: d */
    public static final Object f62094d = new Object();

    /* JADX INFO: renamed from: e */
    public static final Map<String, Set<String>> f62095e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f */
    public static Map<String, Uri> f62096f;

    static {
        try {
            f62091a = Notification.class.getDeclaredField("mFlymeNotification");
            Field declaredField = Class.forName("android.app.NotificationExt").getDeclaredField("internalApp");
            f62092b = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = Notification.class.getDeclaredField("replyIntent");
            f62093c = declaredField2;
            declaredField2.setAccessible(true);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (NoSuchFieldException e2) {
            DebugLogger.m72305e("NotificationUtils", "init NotificationUtils error " + e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m73143a(Notification notification, PendingIntent pendingIntent) {
        Field field = f62093c;
        if (field != null) {
            try {
                field.set(notification, pendingIntent);
            } catch (IllegalAccessException e) {
                DebugLogger.m72305e("NotificationUtils", "setReplyIntent error " + e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m73144a(Notification notification, boolean z) {
        Field field = f62091a;
        if (field == null || f62092b == null) {
            return;
        }
        try {
            f62092b.set(field.get(notification), Integer.valueOf(z ? 1 : 0));
        } catch (IllegalAccessException e) {
            DebugLogger.m72305e("NotificationUtils", "setInternalApp error " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m73145a(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION);
        if (notificationManager != null) {
            notificationManager.cancelAll();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m73146a(Context context, String str) {
        Set<String> set;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION);
        if (notificationManager == null || TextUtils.isEmpty(str) || (set = f62095e.get(str)) == null) {
            return;
        }
        for (String str2 : set) {
            DebugLogger.m72307i("NotificationUtils", "clear notifyId " + str2 + " notification");
            notificationManager.cancel(Integer.parseInt(str2));
        }
        set.clear();
    }

    /* JADX INFO: renamed from: a */
    public static void m73147a(Context context, String str, int i) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION);
        if (notificationManager != null) {
            DebugLogger.m72307i("NotificationUtils", "clear clearNotification notifyId " + i);
            notificationManager.cancel(i);
            Set<String> set = f62095e.get(str);
            if (set != null) {
                set.remove(String.valueOf(i));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m73148a(Context context, String str, String str2) {
        synchronized (f62094d) {
            try {
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                int iM73351i = C16735b.m73351i(context, str, str2);
                DebugLogger.m72305e("NotificationUtils", "removeNotifyKey " + str2 + " notifyId " + iM73351i);
                m73152c(context, str, iM73351i);
                return C16735b.m73354j(context, str, str2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static Uri m73149b(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str) || RingtoneManager.getActualDefaultRingtoneUri(context, 2) == null) {
            return null;
        }
        if (f62096f == null) {
            m73150b(context);
        }
        Map<String, Uri> map = f62096f;
        if (map != null && map.size() != 0) {
            return f62096f.get(str.toLowerCase());
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m73150b(Context context) {
        if (f62096f != null) {
            return;
        }
        Cursor cursor = null;
        try {
            try {
                RingtoneManager ringtoneManager = new RingtoneManager(context);
                ringtoneManager.setType(2);
                cursor = ringtoneManager.getCursor();
                if (cursor == null) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    return;
                }
                f62096f = new HashMap(cursor.getCount());
                for (boolean zMoveToFirst = cursor.moveToFirst(); zMoveToFirst; zMoveToFirst = cursor.moveToNext()) {
                    String string = cursor.getString(1);
                    Uri uriWithAppendedId = ContentUris.withAppendedId(Uri.parse(cursor.getString(2)), cursor.getLong(0));
                    if (!TextUtils.isEmpty(string) && uriWithAppendedId != null) {
                        f62096f.put(string.toLowerCase(), uriWithAppendedId);
                    }
                }
            } catch (Exception e) {
                DebugLogger.m72305e("NotificationUtils", "get ringtone info error, " + e.getMessage());
                if (0 != 0) {
                }
            }
            cursor.close();
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m73151b(Context context, String str, int i) {
        Map<String, Set<String>> map = f62095e;
        Set<String> set = map.get(str);
        DebugLogger.m72307i("NotificationUtils", "store notifyId " + i);
        if (set != null) {
            set.add(String.valueOf(i));
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(String.valueOf(i));
        map.put(str, hashSet);
    }

    /* JADX INFO: renamed from: c */
    public static void m73152c(Context context, String str, int i) {
        Set<String> set = f62095e.get(str);
        if (set != null) {
            set.remove(String.valueOf(i));
            DebugLogger.m72307i("NotificationUtils", "remove notifyId " + i);
        }
    }
}
