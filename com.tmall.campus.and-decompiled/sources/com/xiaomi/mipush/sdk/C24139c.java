package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.anythink.core.common.p119f.C4576a;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24261dv;
import com.xiaomi.push.C24267ea;
import com.xiaomi.push.C24364hs;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.EnumC24351hf;
import com.xiaomi.push.EnumC24361hp;
import com.xiaomi.push.InterfaceC24271ee;
import com.xiaomi.push.service.C24460au;
import java.util.HashMap;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.c */
/* JADX INFO: loaded from: classes8.dex */
public class C24139c implements InterfaceC24271ee {
    @Override // com.xiaomi.push.InterfaceC24271ee
    /* JADX INFO: renamed from: a */
    public void mo83952a(Context context, HashMap<String, String> map) {
        C24377ie c24377ie = new C24377ie();
        c24377ie.m85522b(C24267ea.m84676a(context).m84681a());
        c24377ie.m85530d(C24267ea.m84676a(context).m84689b());
        c24377ie.m85526c(EnumC24361hp.AwakeAppResponse.f77187a);
        c24377ie.m85509a(C24460au.m86117a());
        c24377ie.f77460a = map;
        C24129an.m83860a(context).m83881a(c24377ie, EnumC24351hf.Notification, true, (C24364hs) null, true);
        AbstractC24090b.m83710a("MoleInfo：\u3000send data in app layer");
    }

    @Override // com.xiaomi.push.InterfaceC24271ee
    /* JADX INFO: renamed from: b */
    public void mo83953b(Context context, HashMap<String, String> map) {
        MiTinyDataClient.upload("category_awake_app", "wake_up_app", 1L, C24261dv.m84648a(map));
        AbstractC24090b.m83710a("MoleInfo：\u3000send data in app layer");
    }

    @Override // com.xiaomi.push.InterfaceC24271ee
    /* JADX INFO: renamed from: c */
    public void mo83954c(Context context, HashMap<String, String> map) {
        AbstractC24090b.m83710a("MoleInfo：\u3000" + C24261dv.m84650b(map));
        String str = map.get(C4576a.a.f11990b);
        String str2 = map.get("awake_info");
        if (String.valueOf(1007).equals(str)) {
            C24151o.m83989a(context, str2);
        }
    }
}
