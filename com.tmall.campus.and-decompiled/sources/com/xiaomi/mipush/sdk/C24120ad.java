package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.C24173aj;
import com.xiaomi.push.C24364hs;
import com.xiaomi.push.C24369hx;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.C24388ip;
import com.xiaomi.push.EnumC24351hf;
import com.xiaomi.push.EnumC24357hl;
import com.xiaomi.push.EnumC24361hp;
import com.xiaomi.push.service.C24457ar;
import com.xiaomi.push.service.C24458as;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.ad */
/* JADX INFO: loaded from: classes8.dex */
public class C24120ad extends C24173aj.a {

    /* JADX INFO: renamed from: a */
    public Context f75932a;

    public C24120ad(Context context) {
        this.f75932a = context;
    }

    @Override // com.xiaomi.push.C24173aj.a
    /* JADX INFO: renamed from: a */
    public String mo83747a() {
        return "2";
    }

    @Override // java.lang.Runnable
    public void run() {
        C24457ar c24457arM86099a = C24457ar.m86099a(this.f75932a);
        C24369hx c24369hx = new C24369hx();
        c24369hx.m85375a(C24458as.m86111a(c24457arM86099a, EnumC24357hl.MISC_CONFIG));
        c24369hx.m85380b(C24458as.m86111a(c24457arM86099a, EnumC24357hl.PLUGIN_CONFIG));
        C24377ie c24377ie = new C24377ie(BiddingConst.ADN_ID.OTHER, false);
        c24377ie.m85526c(EnumC24361hp.DailyCheckClientConfig.f77187a);
        c24377ie.m85513a(C24388ip.m85766a(c24369hx));
        C24129an.m83860a(this.f75932a).m83878a(c24377ie, EnumC24351hf.Notification, (C24364hs) null);
    }
}
