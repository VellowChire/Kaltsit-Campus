package com.smartdigimkt.dlopt.common;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.smartdigimkt.p1321f.C17839u;
import com.smartdigimkt.p1327g.AbstractC17873b;
import com.smartdigimkt.p1327g.C17878d0;
import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1339i.C18030i;
import com.smartdigimkt.p1351k.BinderC18119b;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class NotificationBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C17892r c17892r;
        ConcurrentHashMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3;
        String action = intent.getAction();
        intent.getStringExtra("sdm_broadcast_receiver_extra_url");
        String stringExtra = intent.getStringExtra("sdm_broadcast_receiver_extra_unique_id");
        String stringExtra2 = intent.getStringExtra("sdm_broadcast_receiver_extra_request_status");
        int intExtra = intent.getIntExtra("sdm_broadcast_receiver_extra_notification_id", -1);
        if (TextUtils.isEmpty(action)) {
            return;
        }
        action.getClass();
        if (!action.equals("sdm_action_notification_cannel")) {
            if (action.equals("sdm_action_notification_click")) {
                C17839u.m76803a(context).m76808a(stringExtra, stringExtra2, intExtra, true);
                return;
            }
            return;
        }
        C17839u c17839uM76803a = C17839u.m76803a(context);
        c17839uM76803a.getClass();
        try {
            if (stringExtra2.equals("FAIL") && (concurrentHashMap3 = c17839uM76803a.f65992i) != null && concurrentHashMap3.containsKey(stringExtra)) {
                C17892r c17892r2 = (C17892r) c17839uM76803a.f65992i.get(stringExtra);
                String str = c17892r2.f66140c;
                C18030i.m77030a(c17839uM76803a.f65984a).m77033a(c17892r2);
                c17839uM76803a.f65992i.remove(stringExtra);
            }
            if (stringExtra2.equals("FINISH") && (concurrentHashMap2 = c17839uM76803a.f65989f) != null && concurrentHashMap2.containsKey(stringExtra)) {
                C17892r c17892r3 = (C17892r) c17839uM76803a.f65989f.get(stringExtra);
                String str2 = c17892r3.f66140c;
                C18030i.m77030a(c17839uM76803a.f65984a).m77033a(c17892r3);
                c17839uM76803a.f65989f.remove(stringExtra);
            }
            if (stringExtra2.equals("INSTALLED") && (concurrentHashMap = c17839uM76803a.f65991h) != null && concurrentHashMap.containsKey(stringExtra)) {
                C17892r c17892r4 = (C17892r) c17839uM76803a.f65991h.get(stringExtra);
                String str3 = c17892r4.f66140c;
                C18030i.m77030a(c17839uM76803a.f65984a).m77033a(c17892r4);
                c17839uM76803a.f65991h.remove(stringExtra);
            }
            if (!stringExtra2.equals("PAUSE") || (c17892r = (C17892r) c17839uM76803a.f65987d.get(stringExtra)) == null) {
                return;
            }
            BinderC18119b binderC18119b = c17839uM76803a.f65996m;
            if (binderC18119b != null) {
                AbstractC17873b abstractC17873b = (AbstractC17873b) binderC18119b.f67157a.f65620a.get(c17892r.f66152o);
                if (abstractC17873b != null) {
                    ((C17878d0) abstractC17873b).f66095c.f66197i = 5;
                }
            }
            c17839uM76803a.f65987d.remove(stringExtra);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
