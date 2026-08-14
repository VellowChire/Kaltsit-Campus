package com.meishu.sdk.platform.p1179ms.recycler;

import android.text.TextUtils;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.recycler.InterfaceC15928a;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerMixAdLoader;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16127v0;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16228a;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b;
import com.meishu.sdk.platform.p1179ms.C16466d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.a */
/* JADX INFO: compiled from: MeishuAdListenerAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16484a implements InterfaceC16228a {

    /* JADX INFO: renamed from: a */
    public InterfaceC15928a f61221a;

    /* JADX INFO: renamed from: b */
    public C16486c f61222b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f61223c;

    public C16484a(C16486c c16486c, InterfaceC15928a interfaceC15928a) {
        this.f61222b = c16486c;
        this.f61221a = interfaceC15928a;
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
    public void onADExposure() {
        try {
            if (this.f61223c) {
                return;
            }
            this.f61223c = true;
            C16127v0.m71994a(((C16233f) this.f61222b.f61198a).getPosId(), 3);
            String[] monitorUrl = ((C16233f) this.f61222b.f61198a).getMonitorUrl();
            if (monitorUrl != null) {
                for (String str : monitorUrl) {
                    if (!TextUtils.isEmpty(str)) {
                        int act_type = ((C16233f) this.f61222b.f61198a).getAct_type();
                        if ((act_type & 2) == 2) {
                            act_type = (act_type - 2) | 1;
                        }
                        C16063a0.m71815a(this.f61222b.getContext(), C16088i0.m71902a(C16088i0.m71904a(str, act_type, AdType.FEED_MIX)), new C16087i());
                    }
                }
            }
            InterfaceC15928a interfaceC15928a = this.f61221a;
            if (interfaceC15928a != null) {
                interfaceC15928a.onAdExposure();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onADLoaded(List<InterfaceC16229b> list) {
        boolean z;
        List<InterfaceC16229b> list2 = list;
        try {
            if (this.f61221a == null || list2 == null) {
                return;
            }
            int drawing = ((C16233f) this.f61222b.f61198a).getDrawing();
            int i = 0;
            if (this.f61222b.getAdLoader() instanceof RecyclerMixAdLoader) {
                z = true;
                if (drawing == 1) {
                    z = false;
                }
            }
            ArrayList arrayList = new ArrayList();
            for (InterfaceC16229b interfaceC16229b : list2) {
                if (z) {
                    arrayList.add(new C16492i(this.f61222b, interfaceC16229b, i));
                } else {
                    arrayList.add(new C16495l(this.f61222b, interfaceC16229b, i));
                }
                i++;
            }
            this.f61221a.onAdReady(arrayList);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
    public void onAdRenderFail(String str, int i) {
        try {
            if (((C16233f) this.f61222b.f61198a).getErrorUrl() != null) {
                C16063a0.m71819a(((C16233f) this.f61222b.f61198a).getErrorUrl()[0], Integer.valueOf(i), str);
            }
            InterfaceC15928a interfaceC15928a = this.f61221a;
            if (interfaceC15928a != null) {
                interfaceC15928a.onAdPlatformError(new C16466d(str, Integer.valueOf(i)));
                this.f61221a.onAdRenderFail(str, i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
