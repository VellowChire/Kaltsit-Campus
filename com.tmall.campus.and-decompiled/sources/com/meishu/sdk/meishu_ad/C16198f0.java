package com.meishu.sdk.meishu_ad;

import com.meishu.sdk.core.loader.IAdLoadListener;
import com.meishu.sdk.core.p1175ad.reward.InterfaceC15932a;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.meishu_ad.C16276v;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16228a;
import com.meishu.sdk.platform.p1179ms.reward.AbstractC16505a;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.f0 */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16198f0 extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16276v.c f60521a;

    public C16198f0(C16276v.c cVar) {
        this.f60521a = cVar;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        C16276v.c cVar = this.f60521a;
        InterfaceC16228a interfaceC16228a = cVar.f60911c;
        if (interfaceC16228a != null) {
            if (cVar.f60912d != 1) {
                interfaceC16228a.onADLoaded(cVar.f60913e);
            }
            InterfaceC16228a interfaceC16228a2 = this.f60521a.f60911c;
            if (interfaceC16228a2 instanceof AbstractC16505a) {
                AbstractC16505a abstractC16505a = (AbstractC16505a) interfaceC16228a2;
                abstractC16505a.getClass();
                Boolean bool = Boolean.TRUE;
                if (bool.equals(null) || bool.equals(abstractC16505a.f61404e)) {
                    return;
                }
                AbstractC16505a abstractC16505a2 = (AbstractC16505a) this.f60521a.f60911c;
                abstractC16505a2.getClass();
                try {
                    IAdLoadListener iAdLoadListener = abstractC16505a2.f61400a;
                    if (iAdLoadListener instanceof InterfaceC15932a) {
                        ((InterfaceC15932a) iAdLoadListener).onVideoCached(abstractC16505a2.f61405f);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
