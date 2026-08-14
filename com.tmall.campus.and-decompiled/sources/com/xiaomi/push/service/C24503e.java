package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.AbstractC24321gc;
import com.xiaomi.push.C24292fa;
import com.xiaomi.push.C24319ga;
import com.xiaomi.push.C24320gb;
import com.xiaomi.push.C24323ge;
import com.xiaomi.push.C24414l;
import com.xiaomi.push.service.C24462aw;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.xiaomi.push.service.e */
/* JADX INFO: loaded from: classes8.dex */
public class C24503e {

    /* JADX INFO: renamed from: a */
    public C24515q f78090a = new C24515q();

    /* JADX INFO: renamed from: a */
    public static String m86223a(C24462aw.b bVar) {
        StringBuilder sb;
        String str;
        if ("9".equals(bVar.f77963g)) {
            sb = new StringBuilder();
            sb.append(bVar.f77953a);
            str = ".permission.MIMC_RECEIVE";
        } else {
            sb = new StringBuilder();
            sb.append(bVar.f77953a);
            str = ".permission.MIPUSH_RECEIVE";
        }
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m86224a(Context context, Intent intent, C24462aw.b bVar) {
        if ("com.xiaomi.xmsf".equals(context.getPackageName())) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, m86223a(bVar));
        }
    }

    /* JADX INFO: renamed from: a */
    public C24462aw.b m86225a(C24292fa c24292fa) {
        Collection<C24462aw.b> collectionM86129a = C24462aw.m86124a().m86129a(Integer.toString(c24292fa.m84820a()));
        if (collectionM86129a.isEmpty()) {
            return null;
        }
        Iterator<C24462aw.b> it = collectionM86129a.iterator();
        if (collectionM86129a.size() == 1) {
            return it.next();
        }
        String strM84841g = c24292fa.m84841g();
        while (it.hasNext()) {
            C24462aw.b next = it.next();
            if (TextUtils.equals(strM84841g, next.f77957b)) {
                return next;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C24462aw.b m86226a(AbstractC24321gc abstractC24321gc) {
        Collection<C24462aw.b> collectionM86129a = C24462aw.m86124a().m86129a(abstractC24321gc.m85014k());
        if (collectionM86129a.isEmpty()) {
            return null;
        }
        Iterator<C24462aw.b> it = collectionM86129a.iterator();
        if (collectionM86129a.size() == 1) {
            return it.next();
        }
        String strM85018m = abstractC24321gc.m85018m();
        String strM85016l = abstractC24321gc.m85016l();
        while (it.hasNext()) {
            C24462aw.b next = it.next();
            if (TextUtils.equals(strM85018m, next.f77957b) || TextUtils.equals(strM85016l, next.f77957b)) {
                return next;
            }
        }
        return null;
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: a */
    public void m86227a(Context context) {
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.service_started");
        if (C24414l.m85859c()) {
            intent.addFlags(16777216);
        }
        context.sendBroadcast(intent);
    }

    /* JADX INFO: renamed from: a */
    public void m86228a(Context context, C24462aw.b bVar, int i) {
        if ("5".equalsIgnoreCase(bVar.f77963g)) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.channel_closed");
        intent.setPackage(bVar.f77953a);
        intent.putExtra(AbstractC24467ba.f78012s, bVar.f77963g);
        intent.putExtra("ext_reason", i);
        intent.putExtra(AbstractC24467ba.f78009p, bVar.f77957b);
        intent.putExtra(AbstractC24467ba.f77988E, bVar.f77965i);
        if (bVar.f77947a == null || !"9".equals(bVar.f77963g)) {
            m86224a(context, intent, bVar);
            return;
        }
        try {
            bVar.f77947a.send(Message.obtain(null, 17, intent));
        } catch (RemoteException unused) {
            bVar.f77947a = null;
            StringBuilder sb = new StringBuilder();
            sb.append("peer may died: ");
            String str = bVar.f77957b;
            sb.append(str.substring(str.lastIndexOf(64)));
            AbstractC24090b.m83710a(sb.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m86229a(Context context, C24462aw.b bVar, String str, String str2) {
        if ("5".equalsIgnoreCase(bVar.f77963g)) {
            AbstractC24090b.m83718d("mipush kicked by server");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.kicked");
        intent.setPackage(bVar.f77953a);
        intent.putExtra("ext_kick_type", str);
        intent.putExtra("ext_kick_reason", str2);
        intent.putExtra("ext_chid", bVar.f77963g);
        intent.putExtra(AbstractC24467ba.f78009p, bVar.f77957b);
        intent.putExtra(AbstractC24467ba.f77988E, bVar.f77965i);
        m86224a(context, intent, bVar);
    }

    /* JADX INFO: renamed from: a */
    public void m86230a(Context context, C24462aw.b bVar, boolean z, int i, String str) {
        if ("5".equalsIgnoreCase(bVar.f77963g)) {
            this.f78090a.m86327a(context, bVar, z, i, str);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.channel_opened");
        intent.setPackage(bVar.f77953a);
        intent.putExtra("ext_succeeded", z);
        if (!z) {
            intent.putExtra("ext_reason", i);
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("ext_reason_msg", str);
        }
        intent.putExtra("ext_chid", bVar.f77963g);
        intent.putExtra(AbstractC24467ba.f78009p, bVar.f77957b);
        intent.putExtra(AbstractC24467ba.f77988E, bVar.f77965i);
        m86224a(context, intent, bVar);
    }

    /* JADX INFO: renamed from: a */
    public void m86231a(XMPushService xMPushService, String str, C24292fa c24292fa) {
        C24462aw.b bVarM86225a = m86225a(c24292fa);
        if (bVarM86225a == null) {
            AbstractC24090b.m83718d("error while notify channel closed! channel " + str + " not registered");
            return;
        }
        if ("5".equalsIgnoreCase(str)) {
            this.f78090a.m86328a(xMPushService, c24292fa, bVarM86225a);
            return;
        }
        String str2 = bVarM86225a.f77953a;
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.new_msg");
        intent.setPackage(str2);
        intent.putExtra("ext_chid", str);
        intent.putExtra("ext_raw_packet", c24292fa.m84832a(bVarM86225a.f77964h));
        intent.putExtra(AbstractC24467ba.f77988E, bVarM86225a.f77965i);
        intent.putExtra(AbstractC24467ba.f78015w, bVarM86225a.f77964h);
        if (bVarM86225a.f77947a != null) {
            try {
                bVarM86225a.f77947a.send(Message.obtain(null, 17, intent));
                AbstractC24090b.m83710a("message was sent by messenger for chid=" + str);
                return;
            } catch (RemoteException unused) {
                bVarM86225a.f77947a = null;
                StringBuilder sb = new StringBuilder();
                sb.append("peer may died: ");
                String str3 = bVarM86225a.f77957b;
                sb.append(str3.substring(str3.lastIndexOf(64)));
                AbstractC24090b.m83710a(sb.toString());
            }
        }
        if ("com.xiaomi.xmsf".equals(str2)) {
            return;
        }
        AbstractC24090b.m83710a("broadcast message to " + str2 + ", chid=" + str);
        m86224a(xMPushService, intent, bVarM86225a);
    }

    /* JADX INFO: renamed from: a */
    public void m86232a(XMPushService xMPushService, String str, AbstractC24321gc abstractC24321gc) {
        String str2;
        String str3;
        C24462aw.b bVarM86226a = m86226a(abstractC24321gc);
        if (bVarM86226a != null) {
            if ("5".equalsIgnoreCase(str)) {
                this.f78090a.m86329a(xMPushService, abstractC24321gc, bVarM86226a);
                return;
            }
            String str4 = bVarM86226a.f77953a;
            if (abstractC24321gc instanceof C24320gb) {
                str3 = "com.xiaomi.push.new_msg";
            } else if (abstractC24321gc instanceof C24319ga) {
                str3 = "com.xiaomi.push.new_iq";
            } else if (abstractC24321gc instanceof C24323ge) {
                str3 = "com.xiaomi.push.new_pres";
            } else {
                str2 = "unknown packet type, drop it";
            }
            Intent intent = new Intent();
            intent.setAction(str3);
            intent.setPackage(str4);
            intent.putExtra("ext_chid", str);
            intent.putExtra("ext_packet", abstractC24321gc.mo84976a());
            intent.putExtra(AbstractC24467ba.f77988E, bVarM86226a.f77965i);
            intent.putExtra(AbstractC24467ba.f78015w, bVarM86226a.f77964h);
            m86224a(xMPushService, intent, bVarM86226a);
            return;
        }
        str2 = "error while notify channel closed! channel " + str + " not registered";
        AbstractC24090b.m83718d(str2);
    }
}
