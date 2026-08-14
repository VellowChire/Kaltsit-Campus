package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24199bi;
import com.xiaomi.push.C24414l;
import com.xiaomi.push.EnumC24356hk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.service.am */
/* JADX INFO: loaded from: classes8.dex */
@TargetApi(24)
public class C24452am {

    /* JADX INFO: renamed from: a */
    public static C24452am f77907a = new C24452am();

    /* JADX INFO: renamed from: com.xiaomi.push.service.am$a */
    public class a {

        /* JADX INFO: renamed from: a */
        public List<b> f77909a;

        /* JADX INFO: renamed from: b */
        public List<b> f77910b;

        public a() {
            this.f77909a = new ArrayList();
            this.f77910b = new ArrayList();
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.am$b */
    public class b {

        /* JADX INFO: renamed from: a */
        public int f77911a;

        /* JADX INFO: renamed from: a */
        public Notification f77912a;

        public b(int i, Notification notification) {
            this.f77911a = i;
            this.f77912a = notification;
        }

        public String toString() {
            return "id:" + this.f77911a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C24452am m86036a() {
        return f77907a;
    }

    /* JADX INFO: renamed from: a */
    public final int m86037a(String str, String str2) {
        return ("GroupSummary" + str + str2).hashCode();
    }

    /* JADX INFO: renamed from: a */
    public final String m86038a(Notification notification) {
        Bundle bundle;
        if (notification == null || (bundle = notification.extras) == null) {
            return null;
        }
        return bundle.getString("push_src_group_name");
    }

    /* JADX INFO: renamed from: a */
    public String m86039a(Context context, Notification.Builder builder, String str) {
        if (!m86046a() || !m86048a(context)) {
            return str;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bundle extras = builder.getExtras();
        extras.putString("push_src_group_name", str);
        extras.putLong("push_src_group_time", jCurrentTimeMillis);
        return String.format("pushmask_%s_%s", Long.valueOf(jCurrentTimeMillis), str);
    }

    /* JADX INFO: renamed from: a */
    public final List<StatusBarNotification> m86040a(C24455ap c24455ap) {
        List<StatusBarNotification> listM86084b = c24455ap != null ? c24455ap.m86084b() : null;
        if (listM86084b == null || listM86084b.size() == 0) {
            return null;
        }
        return listM86084b;
    }

    /* JADX INFO: renamed from: a */
    public void m86041a(Context context, int i, Notification notification) {
        if (m86046a()) {
            if (m86048a(context)) {
                try {
                    m86050b(context, i, notification);
                } catch (Exception e) {
                    AbstractC24090b.m83710a("group notify handle restore error " + e);
                }
            }
            if (m86052b(context)) {
                try {
                    m86042a(context, i, notification, true);
                } catch (Exception e2) {
                    AbstractC24090b.m83710a("group notify handle auto error " + e2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m86042a(Context context, int i, Notification notification, boolean z) {
        String str;
        String strM86098c = C24456aq.m86098c(notification);
        if (TextUtils.isEmpty(strM86098c)) {
            str = "group auto not extract pkg from notification:" + i;
        } else {
            List<StatusBarNotification> listM86040a = m86040a(C24455ap.m86062a(context, strM86098c));
            if (listM86040a != null) {
                String strM86049b = m86049b(notification);
                HashMap map = new HashMap();
                for (StatusBarNotification statusBarNotification : listM86040a) {
                    if (statusBarNotification.getNotification() != null && statusBarNotification.getId() != i) {
                        m86045a(map, statusBarNotification);
                    }
                }
                for (Map.Entry<String, a> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (!TextUtils.isEmpty(key)) {
                        a value = entry.getValue();
                        if (z && key.equals(strM86049b) && !m86051b(notification)) {
                            (m86047a(notification) ? value.f77910b : value.f77909a).add(new b(i, notification));
                        }
                        int size = value.f77909a.size();
                        if (value.f77910b.size() <= 0) {
                            if (z && size >= 2) {
                                m86044a(context, strM86098c, key, value.f77909a.get(0).f77912a);
                            }
                        } else if (size <= 0) {
                            m86043a(context, strM86098c, key);
                        }
                    }
                }
                return;
            }
            str = "group auto not get notifications";
        }
        AbstractC24090b.m83710a(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m86043a(Context context, String str, String str2) {
        AbstractC24090b.m83716b("group cancel summary:" + str2);
        C24455ap.m86062a(context, str).m86076a(m86037a(str, str2));
    }

    /* JADX INFO: renamed from: a */
    public final void m86044a(Context context, String str, String str2, Notification notification) {
        try {
            if (TextUtils.isEmpty(str2)) {
                AbstractC24090b.m83710a("group show summary group is null");
                return;
            }
            int iM86087a = C24456aq.m86087a(context, str);
            if (iM86087a == 0) {
                AbstractC24090b.m83710a("group show summary not get icon from " + str);
                return;
            }
            C24455ap c24455apM86062a = C24455ap.m86062a(context, str);
            String strM86083b = c24455apM86062a.m86083b(notification.getChannelId(), "groupSummary");
            NotificationChannel notificationChannelM86071a = c24455apM86062a.m86071a(strM86083b);
            if ("groupSummary".equals(strM86083b) && notificationChannelM86071a == null) {
                c24455apM86062a.m86078a(new NotificationChannel(strM86083b, "group_summary", 3));
            }
            Notification.Builder builder = new Notification.Builder(context, strM86083b);
            C24456aq.m86095a(builder, true);
            Notification notificationBuild = builder.setContentTitle("GroupSummary").setContentText("GroupSummary").setSmallIcon(Icon.createWithResource(str, iM86087a)).setAutoCancel(true).setGroup(str2).setGroupSummary(true).build();
            if (!C24414l.m85859c() && "com.xiaomi.xmsf".equals(context.getPackageName())) {
                C24456aq.m86092a(notificationBuild, str);
            }
            int iM86037a = m86037a(str, str2);
            c24455apM86062a.m86077a(iM86037a, notificationBuild);
            AbstractC24090b.m83716b("group show summary notify:" + iM86037a);
        } catch (Exception e) {
            AbstractC24090b.m83710a("group show summary error " + e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m86045a(Map<String, a> map, StatusBarNotification statusBarNotification) {
        String strM86049b = m86049b(statusBarNotification.getNotification());
        a aVar = map.get(strM86049b);
        if (aVar == null) {
            aVar = new a();
            map.put(strM86049b, aVar);
        }
        (m86047a(statusBarNotification.getNotification()) ? aVar.f77910b : aVar.f77909a).add(new b(statusBarNotification.getId(), statusBarNotification.getNotification()));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m86046a() {
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m86047a(Notification notification) {
        if (notification == null) {
            return false;
        }
        Object objM84165a = C24199bi.m84165a((Object) notification, "isGroupSummary", (Object[]) null);
        if (objM84165a instanceof Boolean) {
            return ((Boolean) objM84165a).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m86048a(Context context) {
        if (m86052b(context) && C24455ap.m86070a(context)) {
            return C24457ar.m86099a(context).m86107a(EnumC24356hk.LatestNotificationNotIntoGroupSwitch.m85185a(), false);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final String m86049b(Notification notification) {
        if (notification == null) {
            return null;
        }
        return m86051b(notification) ? m86038a(notification) : notification.getGroup();
    }

    /* JADX INFO: renamed from: b */
    public final void m86050b(Context context, int i, Notification notification) {
        String str;
        String strM86098c = C24456aq.m86098c(notification);
        if (TextUtils.isEmpty(strM86098c)) {
            str = "group restore not extract pkg from notification:" + i;
        } else {
            C24455ap c24455apM86062a = C24455ap.m86062a(context, strM86098c);
            List<StatusBarNotification> listM86040a = m86040a(c24455apM86062a);
            if (listM86040a != null) {
                for (StatusBarNotification statusBarNotification : listM86040a) {
                    Notification notification2 = statusBarNotification.getNotification();
                    if (notification2 != null && m86051b(notification2) && statusBarNotification.getId() != i) {
                        Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(context, statusBarNotification.getNotification());
                        builderRecoverBuilder.setGroup(m86038a(notification2));
                        C24456aq.m86095a(builderRecoverBuilder, m86047a(notification2));
                        c24455apM86062a.m86077a(statusBarNotification.getId(), builderRecoverBuilder.build());
                        AbstractC24090b.m83716b("group restore notification:" + statusBarNotification.getId());
                    }
                }
                return;
            }
            str = "group restore not get notifications";
        }
        AbstractC24090b.m83710a(str);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m86051b(Notification notification) {
        Bundle bundle;
        if (notification == null || notification.getGroup() == null || (bundle = notification.extras) == null) {
            return false;
        }
        return notification.getGroup().equals(String.format("pushmask_%s_%s", Long.valueOf(bundle.getLong("push_src_group_time")), m86038a(notification)));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m86052b(Context context) {
        return C24457ar.m86099a(context).m86107a(EnumC24356hk.NotificationAutoGroupSwitch.m85185a(), true);
    }
}
