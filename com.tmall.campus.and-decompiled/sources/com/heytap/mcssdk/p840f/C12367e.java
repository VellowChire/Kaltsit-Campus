package com.heytap.mcssdk.p840f;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.C12355d;
import com.heytap.msp.push.mode.MessageStat;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.heytap.mcssdk.f.e */
/* JADX INFO: loaded from: classes4.dex */
public class C12367e {
    /* JADX INFO: renamed from: a */
    public static void m56005a(Context context, MessageStat messageStat) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(messageStat);
        m56006a(context, linkedList);
    }

    /* JADX INFO: renamed from: a */
    public static void m56006a(Context context, List<MessageStat> list) {
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(list);
        C12365c.m55999b("isSupportStatisticByMcs:" + m56007a(context) + ",list size:" + linkedList.size());
        if (linkedList.size() <= 0 || !m56007a(context)) {
            return;
        }
        m56008b(context, linkedList);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m56007a(Context context) {
        String strM55973l = C12355d.m55946k().m55973l();
        return C12369g.m56013a(context, strM55973l) && C12369g.m56015b(context, strM55973l) >= 1017;
    }

    /* JADX INFO: renamed from: b */
    public static void m56008b(Context context, List<MessageStat> list) {
        try {
            Intent intent = new Intent();
            intent.setAction(C12355d.m55946k().m55974m());
            intent.setPackage(C12355d.m55946k().m55973l());
            intent.putExtra("appPackage", context.getPackageName());
            intent.putExtra("type", 12291);
            intent.putExtra(MUSMonitor.MODULE_MEASURE_KEY_COUNT, list.size());
            ArrayList<String> arrayList = new ArrayList<>();
            Iterator<MessageStat> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().toJsonObject());
            }
            intent.putStringArrayListExtra("list", arrayList);
            context.startService(intent);
        } catch (Exception e) {
            C12365c.m56000e("statisticMessage--Exception" + e.getMessage());
        }
    }
}
