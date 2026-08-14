package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24199bi;
import com.xiaomi.push.C24372i;
import com.xiaomi.push.C24414l;
import com.xiaomi.push.EnumC24356hk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.xiaomi.push.service.ap */
/* JADX INFO: loaded from: classes8.dex */
public class C24455ap {

    /* JADX INFO: renamed from: a */
    public static Context f77919a;

    /* JADX INFO: renamed from: a */
    public static Object f77920a;

    /* JADX INFO: renamed from: a */
    public static WeakHashMap<Integer, C24455ap> f77921a = new WeakHashMap<>();

    /* JADX INFO: renamed from: a */
    public static boolean f77922a;

    /* JADX INFO: renamed from: a */
    public String f77923a;

    /* JADX INFO: renamed from: b */
    public String f77924b;

    public C24455ap(String str) {
        this.f77923a = str;
    }

    /* JADX INFO: renamed from: a */
    public static int m86060a(String str) {
        try {
            return f77919a.getPackageManager().getPackageUid(str, 0);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static NotificationManager m86061a() {
        return (NotificationManager) f77919a.getSystemService(RemoteMessageConst.NOTIFICATION);
    }

    /* JADX INFO: renamed from: a */
    public static C24455ap m86062a(Context context, String str) {
        m86067a(context);
        int iHashCode = str.hashCode();
        C24455ap c24455ap = f77921a.get(Integer.valueOf(iHashCode));
        if (c24455ap != null) {
            return c24455ap;
        }
        C24455ap c24455ap2 = new C24455ap(str);
        f77921a.put(Integer.valueOf(iHashCode), c24455ap2);
        return c24455ap2;
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m86063a(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return (T) obj.getClass().getMethod("getList", new Class[0]).invoke(obj, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m86064a(List list) {
        return Class.forName("android.content.pm.ParceledListSlice").getConstructor(List.class).newInstance(list);
    }

    /* JADX INFO: renamed from: a */
    public static String m86065a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strM86066a = m86066a("mipush|%s|%s", str2, "");
        return str.startsWith(strM86066a) ? m86066a("mipush_%s_%s", str2, str.replace(strM86066a, "")) : str;
    }

    /* JADX INFO: renamed from: a */
    public static String m86066a(String str, String str2, String str3) {
        return TextUtils.isEmpty(str) ? "" : String.format(str, str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public static void m86067a(Context context) {
        if (f77919a == null) {
            f77919a = context.getApplicationContext();
            NotificationManager notificationManagerM86061a = m86061a();
            Boolean bool = (Boolean) C24199bi.m84165a((Object) notificationManagerM86061a, "isSystemConditionProviderEnabled", "xmsf_fake_condition_provider_path");
            m86068a("fwk is support.init:" + bool);
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            f77922a = zBooleanValue;
            if (zBooleanValue) {
                f77920a = C24199bi.m84165a((Object) notificationManagerM86061a, "getService", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m86068a(String str) {
        AbstractC24090b.m83710a("NMHelper:" + str);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86069a() {
        if (C24414l.m85850a() && C24457ar.m86099a(f77919a).m86107a(EnumC24356hk.NotificationBelongToAppSwitch.m85185a(), true)) {
            return f77922a;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86070a(Context context) {
        m86067a(context);
        return m86069a();
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: a */
    public NotificationChannel m86071a(String str) {
        NotificationChannel notificationChannel = null;
        try {
            if (m86069a()) {
                List<NotificationChannel> listM86075a = m86075a();
                if (listM86075a != null) {
                    Iterator<NotificationChannel> it = listM86075a.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            NotificationChannel next = it.next();
                            if (str.equals(next.getId())) {
                                notificationChannel = next;
                                break;
                            }
                        }
                    }
                }
            } else {
                notificationChannel = m86061a().getNotificationChannel(str);
            }
            break;
        } catch (Exception e) {
            m86068a("getNotificationChannel error" + e);
        }
        return notificationChannel;
    }

    /* JADX INFO: renamed from: a */
    public Context m86072a() {
        return f77919a;
    }

    /* JADX INFO: renamed from: a */
    public String m86073a() {
        return this.f77923a;
    }

    /* JADX INFO: renamed from: a */
    public String m86074a(String str) {
        return TextUtils.isEmpty(str) ? m86081b() : C24414l.m85850a() ? m86082b(str) : str;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @TargetApi(26)
    /* JADX INFO: renamed from: a */
    public List<NotificationChannel> m86075a() {
        String str;
        String str2 = this.f77923a;
        List<NotificationChannel> notificationChannels = null;
        try {
            if (m86069a()) {
                int iM86060a = m86060a(str2);
                if (iM86060a != -1) {
                    Object obj = f77920a;
                    Object[] objArr = {str2, Integer.valueOf(iM86060a), Boolean.FALSE};
                    str = "mipush|%s|%s";
                    notificationChannels = (List) m86063a(C24199bi.m84165a(obj, "getNotificationChannelsForPackage", objArr));
                } else {
                    str = null;
                }
            } else {
                notificationChannels = m86061a().getNotificationChannels();
                str = "mipush_%s_%s";
            }
            if (!C24414l.m85850a() || notificationChannels == null) {
                return notificationChannels;
            }
            ArrayList arrayList = new ArrayList();
            String strM86066a = m86066a(str, str2, "");
            for (NotificationChannel notificationChannel : notificationChannels) {
                if (notificationChannel.getId().startsWith(strM86066a)) {
                    arrayList.add(notificationChannel);
                }
            }
            return arrayList;
        } catch (Exception e) {
            m86068a("getNotificationChannels error " + e);
            return notificationChannels;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m86076a(int i) {
        String str = this.f77923a;
        try {
            if (!m86069a()) {
                m86061a().cancel(i);
                return;
            }
            int iM85414a = C24372i.m85414a();
            String packageName = m86072a().getPackageName();
            if (Build.VERSION.SDK_INT >= 30) {
                C24199bi.m84174b(f77920a, "cancelNotificationWithTag", str, packageName, null, Integer.valueOf(i), Integer.valueOf(iM85414a));
            } else {
                C24199bi.m84174b(f77920a, "cancelNotificationWithTag", str, null, Integer.valueOf(i), Integer.valueOf(iM85414a));
            }
            m86068a("cancel succ:" + i);
        } catch (Exception e) {
            m86068a("cancel error" + e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f A[Catch: Exception -> 0x0022, TRY_LEAVE, TryCatch #0 {Exception -> 0x0022, blocks: (B:3:0x0006, B:5:0x000e, B:7:0x001a, B:8:0x001f), top: B:12:0x0006 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m86077a(int i, Notification notification) {
        String str = this.f77923a;
        NotificationManager notificationManagerM86061a = m86061a();
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (m86069a()) {
                notification.extras.putString("xmsf_target_package", str);
                if (i2 >= 29) {
                    notificationManagerM86061a.notifyAsPackage(str, null, i, notification);
                } else {
                    notificationManagerM86061a.notify(i, notification);
                }
            }
        } catch (Exception unused) {
        }
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: a */
    public void m86078a(NotificationChannel notificationChannel) {
        String str = this.f77923a;
        try {
            if (m86069a()) {
                int iM86060a = m86060a(str);
                if (iM86060a != -1) {
                    C24199bi.m84174b(f77920a, "createNotificationChannelsForPackage", str, Integer.valueOf(iM86060a), m86064a(Arrays.asList(notificationChannel)));
                }
            } else {
                m86061a().createNotificationChannel(notificationChannel);
            }
        } catch (Exception e) {
            m86068a("createNotificationChannel error" + e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m86079a(NotificationChannel notificationChannel, boolean z) {
        String str = this.f77923a;
        try {
            if (z) {
                int iM86060a = m86060a(str);
                if (iM86060a != -1) {
                    C24199bi.m84174b(f77920a, "updateNotificationChannelForPackage", str, Integer.valueOf(iM86060a), notificationChannel);
                }
            } else {
                m86078a(notificationChannel);
            }
        } catch (Exception e) {
            m86068a("updateNotificationChannel error " + e);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m86080a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(m86082b(""));
    }

    /* JADX INFO: renamed from: b */
    public String m86081b() {
        if (TextUtils.isEmpty(this.f77924b)) {
            this.f77924b = m86082b("default");
        }
        return this.f77924b;
    }

    /* JADX INFO: renamed from: b */
    public final String m86082b(String str) {
        return m86066a(m86069a() ? "mipush|%s|%s" : "mipush_%s_%s", this.f77923a, str);
    }

    /* JADX INFO: renamed from: b */
    public String m86083b(String str, String str2) {
        return m86069a() ? str : str2;
    }

    /* JADX INFO: renamed from: b */
    public List<StatusBarNotification> m86084b() {
        String str = this.f77923a;
        NotificationManager notificationManagerM86061a = m86061a();
        List<StatusBarNotification> list = null;
        try {
            if (m86069a()) {
                int iM85414a = C24372i.m85414a();
                if (iM85414a != -1) {
                    list = (List) m86063a(C24199bi.m84165a(f77920a, "getAppActiveNotifications", str, Integer.valueOf(iM85414a)));
                }
            } else {
                StatusBarNotification[] activeNotifications = notificationManagerM86061a.getActiveNotifications();
                boolean zM85850a = C24414l.m85850a();
                if (activeNotifications != null && activeNotifications.length > 0) {
                    ArrayList arrayList = new ArrayList();
                    try {
                        for (StatusBarNotification statusBarNotification : activeNotifications) {
                            if (!zM85850a || str.equals(C24456aq.m86098c(statusBarNotification.getNotification()))) {
                                arrayList.add(statusBarNotification);
                            }
                        }
                        list = arrayList;
                    } catch (Throwable th) {
                        th = th;
                        list = arrayList;
                        m86068a("getActiveNotifications error " + th);
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return list;
    }

    public String toString() {
        return "NotificationManagerHelper{" + this.f77923a + C3781i.f5608d;
    }
}
