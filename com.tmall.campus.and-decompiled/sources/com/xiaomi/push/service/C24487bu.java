package com.xiaomi.push.service;

import android.content.Context;
import android.util.Log;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24173aj;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.C24527u;
import com.xiaomi.push.EnumC24361hp;
import com.xiaomi.push.service.XMPushService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.xiaomi.push.service.bu */
/* JADX INFO: loaded from: classes8.dex */
public class C24487bu implements XMPushService.InterfaceC24435l {

    /* JADX INFO: renamed from: a */
    public static Context f78064a;

    /* JADX INFO: renamed from: a */
    public static final boolean f78066a = Log.isLoggable("UNDatas", 3);

    /* JADX INFO: renamed from: a */
    public static final Map<String, List<String>> f78065a = new HashMap();

    /* JADX INFO: renamed from: b */
    public static final Map<String, List<String>> f78067b = new HashMap();

    public C24487bu(Context context) {
        f78064a = context;
    }

    /* JADX INFO: renamed from: a */
    public static void m86217a(Context context, C24377ie c24377ie) {
        if (f78066a) {
            AbstractC24090b.m83716b("UNDatas upload message notification:" + c24377ie);
        }
        C24173aj.m84029a(context).m84034a(new RunnableC24488bv(c24377ie));
    }

    /* JADX INFO: renamed from: b */
    public static void m86218b() {
        C24377ie c24377ie = new C24377ie();
        Map<String, List<String>> map = f78065a;
        if (map.size() <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = map.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                c24377ie.m85509a(C24460au.m86117a());
                c24377ie.m85526c(EnumC24361hp.NotificationRemoved.f77187a);
                c24377ie.m85517a("removed_reason", "REASON_CANCEL_ALL");
                c24377ie.m85517a("all_delete_msgId_appId", sb.toString());
                c24377ie.m85512a(false);
                m86217a(f78064a, c24377ie);
                f78065a.clear();
                return;
            }
            String next = it.next();
            sb.append(next);
            sb.append(SymbolExpUtil.SYMBOL_COLON);
            List<String> list = f78065a.get(next);
            if (!C24527u.m86362a(list)) {
                for (int i = 0; i < list.size(); i++) {
                    if (i != 0) {
                        sb.append(SymbolExpUtil.SYMBOL_COMMA);
                    }
                    sb.append(list.get(i));
                }
            }
            sb.append(";");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m86219c() {
        C24377ie c24377ie = new C24377ie();
        Map<String, List<String>> map = f78067b;
        if (map.size() <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = map.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                c24377ie.m85509a(C24460au.m86117a());
                c24377ie.m85526c(EnumC24361hp.NotificationRemoved.f77187a);
                c24377ie.m85517a("removed_reason", "REASON_GROUP_SUMMARY_CANCELED");
                c24377ie.m85517a("all_delete_msgId_appId", sb.toString());
                c24377ie.m85512a(false);
                m86217a(f78064a, c24377ie);
                f78067b.clear();
                return;
            }
            String next = it.next();
            sb.append(next);
            sb.append(SymbolExpUtil.SYMBOL_COLON);
            List<String> list = f78067b.get(next);
            if (!C24527u.m86362a(list)) {
                for (int i = 0; i < list.size(); i++) {
                    if (i != 0) {
                        sb.append(SymbolExpUtil.SYMBOL_COMMA);
                    }
                    sb.append(list.get(i));
                }
            }
            sb.append(";");
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.InterfaceC24435l
    /* JADX INFO: renamed from: a */
    public void mo85116a() {
        Map<String, List<String>> map = f78065a;
        if (map.size() > 0) {
            synchronized (map) {
                m86218b();
                AbstractC24090b.m83710a("UNDatas upload all removed messages which reason are 3");
            }
        }
        Map<String, List<String>> map2 = f78067b;
        if (map2.size() > 0) {
            synchronized (map2) {
                m86219c();
                AbstractC24090b.m83710a("UNDatas upload all removed messages which reason are 12");
            }
        }
    }
}
