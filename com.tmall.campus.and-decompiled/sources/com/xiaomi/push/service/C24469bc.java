package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24261dv;
import com.xiaomi.push.C24267ea;
import com.xiaomi.push.C24349hd;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.C24388ip;
import com.xiaomi.push.EnumC24351hf;
import com.xiaomi.push.EnumC24361hp;
import com.xiaomi.push.InterfaceC24271ee;
import java.util.HashMap;

/* JADX INFO: renamed from: com.xiaomi.push.service.bc */
/* JADX INFO: loaded from: classes8.dex */
public class C24469bc implements InterfaceC24271ee {
    @Override // com.xiaomi.push.InterfaceC24271ee
    /* JADX INFO: renamed from: a */
    public void mo83952a(Context context, HashMap<String, String> map) {
        C24377ie c24377ie = new C24377ie();
        c24377ie.m85522b(C24267ea.m84676a(context).m84681a());
        c24377ie.m85530d(C24267ea.m84676a(context).m84689b());
        c24377ie.m85526c(EnumC24361hp.AwakeAppResponse.f77187a);
        c24377ie.m85509a(C24460au.m86117a());
        c24377ie.f77460a = map;
        byte[] bArrM85766a = C24388ip.m85766a(C24525z.m86339a(c24377ie.m85527c(), c24377ie.m85523b(), c24377ie, EnumC24351hf.Notification));
        if (!(context instanceof XMPushService)) {
            AbstractC24090b.m83710a("MoleInfo : context is not correct in pushLayer " + c24377ie.m85514a());
            return;
        }
        AbstractC24090b.m83710a("MoleInfo : send data directly in pushLayer " + c24377ie.m85514a());
        ((XMPushService) context).m85916a(context.getPackageName(), bArrM85766a, true);
    }

    @Override // com.xiaomi.push.InterfaceC24271ee
    /* JADX INFO: renamed from: b */
    public void mo83953b(Context context, HashMap<String, String> map) {
        C24349hd c24349hdM85130a = C24349hd.m85130a(context);
        if (c24349hdM85130a != null) {
            c24349hdM85130a.m85135a("category_awake_app", "wake_up_app", 1L, C24261dv.m84648a(map));
        }
    }

    @Override // com.xiaomi.push.InterfaceC24271ee
    /* JADX INFO: renamed from: c */
    public void mo83954c(Context context, HashMap<String, String> map) {
        AbstractC24090b.m83710a("MoleInfo：\u3000" + C24261dv.m84650b(map));
    }
}
