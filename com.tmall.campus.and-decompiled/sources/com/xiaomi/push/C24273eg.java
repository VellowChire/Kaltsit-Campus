package com.xiaomi.push;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.C24505g;

/* JADX INFO: renamed from: com.xiaomi.push.eg */
/* JADX INFO: loaded from: classes8.dex */
public class C24273eg implements InterfaceC24270ed {
    /* JADX INFO: renamed from: b */
    private void m84693b(Context context, C24265dz c24265dz) {
        String strM84662a = c24265dz.m84662a();
        String strM84665b = c24265dz.m84665b();
        String strM84669d = c24265dz.m84669d();
        int iM84661a = c24265dz.m84661a();
        if (context == null || TextUtils.isEmpty(strM84662a) || TextUtils.isEmpty(strM84665b) || TextUtils.isEmpty(strM84669d)) {
            if (TextUtils.isEmpty(strM84669d)) {
                C24262dw.m84651a(context, "service", 1008, "argument error");
                return;
            } else {
                C24262dw.m84651a(context, strM84669d, 1008, "argument error");
                return;
            }
        }
        if (!C24505g.m86239a(context, strM84662a, strM84665b)) {
            C24262dw.m84651a(context, strM84669d, 1003, "B is not ready");
            return;
        }
        C24262dw.m84651a(context, strM84669d, 1002, "B is ready");
        C24262dw.m84651a(context, strM84669d, 1004, "A is ready");
        try {
            Intent intent = new Intent();
            intent.setAction(strM84665b);
            intent.setPackage(strM84662a);
            intent.putExtra("awake_info", C24261dv.m84647a(strM84669d));
            if (iM84661a == 1 && !C24267ea.m84678a(context)) {
                C24262dw.m84651a(context, strM84669d, 1008, "A not in foreground");
            } else if (context.startService(intent) == null) {
                C24262dw.m84651a(context, strM84669d, 1008, "A is fail to help B's service");
            } else {
                C24262dw.m84651a(context, strM84669d, 1005, "A is successful");
                C24262dw.m84651a(context, strM84669d, 1006, "The job is finished");
            }
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
            C24262dw.m84651a(context, strM84669d, 1008, "A meet a exception when help B's service");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m84694a(Service service, Intent intent) {
        String stringExtra = intent.getStringExtra("awake_info");
        if (!TextUtils.isEmpty(stringExtra)) {
            String strM84649b = C24261dv.m84649b(stringExtra);
            if (!TextUtils.isEmpty(strM84649b)) {
                C24262dw.m84651a(service.getApplicationContext(), strM84649b, 1007, "play with service successfully");
                return;
            }
        }
        C24262dw.m84651a(service.getApplicationContext(), "service", 1008, "B get a incorrect message");
    }

    @Override // com.xiaomi.push.InterfaceC24270ed
    /* JADX INFO: renamed from: a */
    public void mo84658a(Context context, Intent intent, String str) {
        if (context == null || !(context instanceof Service)) {
            C24262dw.m84651a(context, "service", 1008, "A receive incorrect message");
        } else {
            m84694a((Service) context, intent);
        }
    }

    @Override // com.xiaomi.push.InterfaceC24270ed
    /* JADX INFO: renamed from: a */
    public void mo84659a(Context context, C24265dz c24265dz) {
        if (c24265dz != null) {
            m84693b(context, c24265dz);
        } else {
            C24262dw.m84651a(context, "service", 1008, "A receive incorrect message");
        }
    }
}
