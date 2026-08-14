package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24199bi;
import com.xiaomi.push.C24318g;
import com.xiaomi.push.C24414l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.xiaomi.push.service.al */
/* JADX INFO: loaded from: classes8.dex */
public class C24451al {

    /* JADX INFO: renamed from: a */
    public static boolean f77906a = Log.isLoggable("NCHelper", 3);

    @TargetApi(26)
    /* JADX INFO: renamed from: a */
    public static NotificationChannel m86024a(String str, NotificationChannel notificationChannel) {
        NotificationChannel notificationChannel2 = new NotificationChannel(str, notificationChannel.getName(), notificationChannel.getImportance());
        notificationChannel2.setDescription(notificationChannel.getDescription());
        notificationChannel2.enableVibration(notificationChannel.shouldVibrate());
        notificationChannel2.enableLights(notificationChannel.shouldShowLights());
        notificationChannel2.setSound(notificationChannel.getSound(), notificationChannel.getAudioAttributes());
        notificationChannel2.setLockscreenVisibility(notificationChannel.getLockscreenVisibility());
        return notificationChannel2;
    }

    /* JADX INFO: renamed from: a */
    public static SharedPreferences m86025a(Context context) {
        return context.getSharedPreferences("mipush_channel_copy_sp", 0);
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: a */
    public static String m86026a(C24455ap c24455ap) {
        String strM86081b = c24455ap.m86081b();
        try {
            NotificationChannel notificationChannel = new NotificationChannel(strM86081b, C24318g.m84971b(c24455ap.m86072a(), c24455ap.m86073a()), 3);
            if (f77906a) {
                m86031a("create default channel:" + notificationChannel);
            }
            m86030a(c24455ap, notificationChannel);
        } catch (Exception e) {
            AbstractC24090b.m83711a("NCHelper", "create default channel error " + e);
        }
        return strM86081b;
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: a */
    public static String m86027a(C24455ap c24455ap, String str, CharSequence charSequence, String str2, int i, int i2, String str3) {
        String strM86074a = c24455ap.m86074a(str);
        try {
            if (f77906a) {
                m86031a("createChannel: appChannelId:" + strM86074a + " serverChannelId:" + str + " serverChannelName:" + ((Object) charSequence) + " serverChannelDesc:" + str2 + " serverChannelNotifyType:" + i + " serverChannelName:" + ((Object) charSequence) + " serverChannelImportance:" + i2 + " channelSoundStr:" + str3);
            }
            NotificationChannel notificationChannel = new NotificationChannel(strM86074a, charSequence, i2);
            notificationChannel.setDescription(str2);
            notificationChannel.enableVibration((i & 2) != 0);
            notificationChannel.enableLights((i & 4) != 0);
            if ((i & 1) == 0) {
                notificationChannel.setSound(null, null);
            } else if (!TextUtils.isEmpty(str3)) {
                if (str3.startsWith("android.resource://" + c24455ap.m86073a())) {
                    notificationChannel.setSound(Uri.parse(str3), Notification.AUDIO_ATTRIBUTES_DEFAULT);
                }
            }
            if (f77906a) {
                m86031a("create channel:" + notificationChannel);
            }
            m86030a(c24455ap, notificationChannel);
        } catch (Exception e) {
            AbstractC24090b.m83711a("NCHelper", "create channel error " + e);
        }
        return strM86074a;
    }

    /* JADX INFO: renamed from: a */
    public static void m86028a(Context context, String str) {
        if (!C24414l.m85851a(context) || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            C24455ap c24455apM86062a = C24455ap.m86062a(context, str);
            Set<String> setKeySet = m86025a(context).getAll().keySet();
            ArrayList arrayList = new ArrayList();
            for (String str2 : setKeySet) {
                if (c24455apM86062a.m86080a(str2)) {
                    arrayList.add(str2);
                    if (f77906a) {
                        m86031a("delete channel copy record:" + str2);
                    }
                }
            }
            m86029a(context, arrayList);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m86029a(Context context, List<String> list) {
        if (f77906a) {
            m86031a("deleteCopiedChannelRecord:" + list);
        }
        if (list.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = m86025a(context).edit();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            editorEdit.remove(it.next());
        }
        editorEdit.apply();
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: a */
    public static void m86030a(C24455ap c24455ap, NotificationChannel notificationChannel) throws Exception {
        if (c24455ap == null || notificationChannel == null) {
            throw new Exception("params cannot be null");
        }
        if (TextUtils.isEmpty(notificationChannel.getId())) {
            throw new Exception("serverChannel id cannot be empty");
        }
        Context contextM86072a = c24455ap.m86072a();
        String id = notificationChannel.getId();
        String strM86065a = C24455ap.m86065a(id, c24455ap.m86073a());
        if (f77906a) {
            m86031a("appChannelId:" + id + " oldChannelId:" + strM86065a);
        }
        if (!C24414l.m85851a(contextM86072a) || TextUtils.equals(id, strM86065a)) {
            NotificationChannel notificationChannelM86071a = c24455ap.m86071a(id);
            if (f77906a) {
                m86031a("elseLogic getNotificationChannel:" + notificationChannelM86071a);
            }
            if (notificationChannelM86071a != null) {
                return;
            }
        } else {
            NotificationManager notificationManager = (NotificationManager) contextM86072a.getSystemService(RemoteMessageConst.NOTIFICATION);
            NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel(strM86065a);
            NotificationChannel notificationChannelM86071a2 = c24455ap.m86071a(id);
            if (f77906a) {
                m86031a("xmsfChannel:" + notificationChannel2);
                m86031a("appChannel:" + notificationChannelM86071a2);
            }
            if (notificationChannel2 != null) {
                NotificationChannel notificationChannelM86024a = m86024a(id, notificationChannel2);
                if (f77906a) {
                    m86031a("copyXmsf copyXmsfChannel:" + notificationChannelM86024a);
                }
                if (notificationChannelM86071a2 != null) {
                    c24455ap.m86079a(notificationChannelM86024a, !m86032a(notificationChannelM86071a2));
                } else {
                    c24455ap.m86078a(notificationChannelM86024a);
                }
                m86035b(contextM86072a, id);
                notificationManager.deleteNotificationChannel(strM86065a);
                return;
            }
            if (notificationChannelM86071a2 != null) {
                if (m86034a(contextM86072a, id) || !m86033a(notificationChannel, notificationChannelM86071a2)) {
                    return;
                }
                if (f77906a) {
                    m86031a("appHack updateNotificationChannel:" + notificationChannel);
                }
                c24455ap.m86079a(notificationChannel, !m86032a(notificationChannelM86071a2));
                return;
            }
            if (f77906a) {
                m86031a("appHack createNotificationChannel:" + notificationChannel);
            }
        }
        c24455ap.m86078a(notificationChannel);
    }

    /* JADX INFO: renamed from: a */
    public static void m86031a(String str) {
        AbstractC24090b.m83711a("NCHelper", str);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86032a(NotificationChannel notificationChannel) {
        int iIntValue;
        try {
            iIntValue = ((Integer) C24199bi.m84174b((Object) notificationChannel, "getUserLockedFields", new Object[0])).intValue();
            try {
                if (f77906a) {
                    m86031a("isUserLockedChannel:" + iIntValue + TextNode.PADDING_TEXT + notificationChannel);
                }
            } catch (Exception e) {
                e = e;
                AbstractC24090b.m83711a("NCHelper", "is user locked error" + e);
            }
        } catch (Exception e2) {
            e = e2;
            iIntValue = 0;
        }
        return iIntValue > 0;
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: a */
    public static boolean m86033a(NotificationChannel notificationChannel, NotificationChannel notificationChannel2) {
        boolean z;
        if (notificationChannel == null || notificationChannel2 == null) {
            return false;
        }
        boolean z2 = true;
        if (TextUtils.equals(notificationChannel.getName(), notificationChannel2.getName())) {
            z = false;
        } else {
            if (f77906a) {
                m86031a("appHack channelConfigLowerCompare:getName");
            }
            z = true;
        }
        if (!TextUtils.equals(notificationChannel.getDescription(), notificationChannel2.getDescription())) {
            if (f77906a) {
                m86031a("appHack channelConfigLowerCompare:getDescription");
            }
            z = true;
        }
        if (notificationChannel.getImportance() != notificationChannel2.getImportance()) {
            notificationChannel.setImportance(Math.min(notificationChannel.getImportance(), notificationChannel2.getImportance()));
            if (f77906a) {
                m86031a("appHack channelConfigLowerCompare:getImportance  " + notificationChannel.getImportance() + TextNode.PADDING_TEXT + notificationChannel2.getImportance());
            }
            z = true;
        }
        if (notificationChannel.shouldVibrate() != notificationChannel2.shouldVibrate()) {
            notificationChannel.enableVibration(false);
            if (f77906a) {
                m86031a("appHack channelConfigLowerCompare:enableVibration");
            }
            z = true;
        }
        if (notificationChannel.shouldShowLights() != notificationChannel2.shouldShowLights()) {
            notificationChannel.enableLights(false);
            if (f77906a) {
                m86031a("appHack channelConfigLowerCompare:enableLights");
            }
            z = true;
        }
        if ((notificationChannel.getSound() != null) != (notificationChannel2.getSound() != null)) {
            notificationChannel.setSound(null, null);
            if (f77906a) {
                m86031a("appHack channelConfigLowerCompare:setSound");
            }
        } else {
            z2 = z;
        }
        if (f77906a) {
            m86031a("appHack channelConfigLowerCompare:isDifferent:" + z2);
        }
        return z2;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86034a(Context context, String str) {
        if (f77906a) {
            m86031a("checkCopeidChannel:newFullChannelId:" + str + "  " + m86025a(context).getBoolean(str, false));
        }
        return m86025a(context).getBoolean(str, false);
    }

    /* JADX INFO: renamed from: b */
    public static void m86035b(Context context, String str) {
        if (f77906a) {
            m86031a("recordCopiedChannel:" + str);
        }
        m86025a(context).edit().putBoolean(str, true).apply();
    }
}
