package com.xiaomi.push;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.C24505g;

/* JADX INFO: renamed from: com.xiaomi.push.eh */
/* JADX INFO: loaded from: classes8.dex */
public class C24274eh implements InterfaceC24270ed {
    /* JADX INFO: renamed from: a */
    private void m84695a(Service service, Intent intent) {
        if ("com.xiaomi.mipush.sdk.WAKEUP".equals(intent.getAction())) {
            String stringExtra = intent.getStringExtra("waker_pkgname");
            String stringExtra2 = intent.getStringExtra("awake_info");
            if (TextUtils.isEmpty(stringExtra)) {
                C24262dw.m84651a(service.getApplicationContext(), "service", 1007, "old version message");
                return;
            }
            if (TextUtils.isEmpty(stringExtra2)) {
                C24262dw.m84651a(service.getApplicationContext(), stringExtra, 1007, "play with service ");
                return;
            }
            String strM84649b = C24261dv.m84649b(stringExtra2);
            boolean zIsEmpty = TextUtils.isEmpty(strM84649b);
            Context applicationContext = service.getApplicationContext();
            if (zIsEmpty) {
                C24262dw.m84651a(applicationContext, "service", 1008, "B get a incorrect message");
            } else {
                C24262dw.m84651a(applicationContext, strM84649b, 1007, "old version message ");
            }
        }
    }

    @Override // com.xiaomi.push.InterfaceC24270ed
    /* JADX INFO: renamed from: a */
    public void mo84658a(Context context, Intent intent, String str) {
        if (context == null || !(context instanceof Service)) {
            return;
        }
        m84695a((Service) context, intent);
    }

    @Override // com.xiaomi.push.InterfaceC24270ed
    /* JADX INFO: renamed from: a */
    public void mo84659a(Context context, C24265dz c24265dz) {
        if (c24265dz != null) {
            m84696a(context, c24265dz.m84662a(), c24265dz.m84667c(), c24265dz.m84669d());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m84696a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str3)) {
                C24262dw.m84651a(context, "service", 1008, "argument error");
                return;
            } else {
                C24262dw.m84651a(context, str3, 1008, "argument error");
                return;
            }
        }
        if (!C24505g.m86238a(context, str)) {
            C24262dw.m84651a(context, str3, 1003, "B is not ready");
            return;
        }
        C24262dw.m84651a(context, str3, 1002, "B is ready");
        C24262dw.m84651a(context, str3, 1004, "A is ready");
        try {
            Intent intent = new Intent();
            intent.setClassName(str, str2);
            intent.setAction("com.xiaomi.mipush.sdk.WAKEUP");
            intent.putExtra("waker_pkgname", context.getPackageName());
            intent.putExtra("awake_info", C24261dv.m84647a(str3));
            if (context.startService(intent) == null) {
                C24262dw.m84651a(context, str3, 1008, "A is fail to help B's service");
            } else {
                C24262dw.m84651a(context, str3, 1005, "A is successful");
                C24262dw.m84651a(context, str3, 1006, "The job is finished");
            }
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
            C24262dw.m84651a(context, str3, 1008, "A meet a exception when help B's service");
        }
    }
}
