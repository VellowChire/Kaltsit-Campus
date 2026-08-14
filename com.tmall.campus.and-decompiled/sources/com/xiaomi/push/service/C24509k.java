package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24364hs;
import com.xiaomi.push.C24374ib;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.C24388ip;
import com.xiaomi.push.EnumC24351hf;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.List;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.xiaomi.push.service.k */
/* JADX INFO: loaded from: classes8.dex */
public class C24509k extends XMPushService.AbstractC24432i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24508j f78114a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f78115a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f78116a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f78117b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24509k(C24508j c24508j, int i, String str, List list, String str2) {
        super(i);
        this.f78114a = c24508j;
        this.f78115a = str;
        this.f78116a = list;
        this.f78117b = str2;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public String mo84945a() {
        return "Send tiny data.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public void mo84946a() {
        String strM86276a = this.f78114a.m86276a(this.f78115a);
        ArrayList<C24377ie> arrayListM86205a = C24482bp.m86205a(this.f78116a, this.f78115a, strM86276a, 32768);
        if (arrayListM86205a == null) {
            AbstractC24090b.m83718d("TinyData LongConnUploader.upload Get a null XmPushActionNotification list when TinyDataHelper.pack() in XMPushService.");
            return;
        }
        for (C24377ie c24377ie : arrayListM86205a) {
            c24377ie.m85517a("uploadWay", "longXMPushService");
            C24374ib c24374ibM86339a = C24525z.m86339a(this.f78115a, strM86276a, c24377ie, EnumC24351hf.Notification);
            if (!TextUtils.isEmpty(this.f78117b) && !TextUtils.equals(this.f78115a, this.f78117b)) {
                if (c24374ibM86339a.m85472a() == null) {
                    C24364hs c24364hs = new C24364hs();
                    c24364hs.m85265a(BiddingConst.ADN_ID.OTHER);
                    c24374ibM86339a.m85474a(c24364hs);
                }
                c24374ibM86339a.m85472a().m85279b("ext_traffic_source_pkg", this.f78117b);
            }
            this.f78114a.f78113a.m85916a(this.f78115a, C24388ip.m85766a(c24374ibM86339a), true);
        }
    }
}
