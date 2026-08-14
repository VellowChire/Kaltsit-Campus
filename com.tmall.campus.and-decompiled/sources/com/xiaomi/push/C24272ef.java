package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.C24505g;

/* JADX INFO: renamed from: com.xiaomi.push.ef */
/* JADX INFO: loaded from: classes8.dex */
public class C24272ef implements InterfaceC24270ed {
    /* JADX INFO: renamed from: b */
    private void m84691b(Context context, C24265dz c24265dz) {
        String strM84665b = c24265dz.m84665b();
        String strM84669d = c24265dz.m84669d();
        int iM84661a = c24265dz.m84661a();
        if (context == null || TextUtils.isEmpty(strM84665b) || TextUtils.isEmpty(strM84669d)) {
            if (TextUtils.isEmpty(strM84669d)) {
                C24262dw.m84651a(context, "provider", 1008, "argument error");
                return;
            } else {
                C24262dw.m84651a(context, strM84669d, 1008, "argument error");
                return;
            }
        }
        if (!C24505g.m86240b(context, strM84665b)) {
            C24262dw.m84651a(context, strM84669d, 1003, "B is not ready");
            return;
        }
        C24262dw.m84651a(context, strM84669d, 1002, "B is ready");
        C24262dw.m84651a(context, strM84669d, 1004, "A is ready");
        String strM84647a = C24261dv.m84647a(strM84669d);
        try {
            if (TextUtils.isEmpty(strM84647a)) {
                C24262dw.m84651a(context, strM84669d, 1008, "info is empty");
                return;
            }
            if (iM84661a == 1 && !C24267ea.m84678a(context)) {
                C24262dw.m84651a(context, strM84669d, 1008, "A not in foreground");
                return;
            }
            String type = context.getContentResolver().getType(C24261dv.m84646a(strM84665b, strM84647a));
            if (TextUtils.isEmpty(type) || !"success".equals(type)) {
                C24262dw.m84651a(context, strM84669d, 1008, "A is fail to help B's provider");
            } else {
                C24262dw.m84651a(context, strM84669d, 1005, "A is successful");
                C24262dw.m84651a(context, strM84669d, 1006, "The job is finished");
            }
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
            C24262dw.m84651a(context, strM84669d, 1008, "A meet a exception when help B's provider");
        }
    }

    @Override // com.xiaomi.push.InterfaceC24270ed
    /* JADX INFO: renamed from: a */
    public void mo84658a(Context context, Intent intent, String str) {
        m84692a(context, str);
    }

    @Override // com.xiaomi.push.InterfaceC24270ed
    /* JADX INFO: renamed from: a */
    public void mo84659a(Context context, C24265dz c24265dz) {
        if (c24265dz != null) {
            m84691b(context, c24265dz);
        } else {
            C24262dw.m84651a(context, "provider", 1008, "A receive incorrect message");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m84692a(Context context, String str) {
        try {
            if (!TextUtils.isEmpty(str) && context != null) {
                String[] strArrSplit = str.split("/");
                if (strArrSplit.length > 0 && !TextUtils.isEmpty(strArrSplit[strArrSplit.length - 1])) {
                    String str2 = strArrSplit[strArrSplit.length - 1];
                    if (TextUtils.isEmpty(str2)) {
                        C24262dw.m84651a(context, "provider", 1008, "B get a incorrect message");
                        return;
                    }
                    String strDecode = Uri.decode(str2);
                    if (TextUtils.isEmpty(strDecode)) {
                        C24262dw.m84651a(context, "provider", 1008, "B get a incorrect message");
                        return;
                    }
                    String strM84649b = C24261dv.m84649b(strDecode);
                    if (!TextUtils.isEmpty(strM84649b)) {
                        C24262dw.m84651a(context, strM84649b, 1007, "play with provider successfully");
                        return;
                    }
                }
            }
            C24262dw.m84651a(context, "provider", 1008, "B get a incorrect message");
        } catch (Exception e) {
            C24262dw.m84651a(context, "provider", 1008, "B meet a exception" + e.getMessage());
        }
    }
}
