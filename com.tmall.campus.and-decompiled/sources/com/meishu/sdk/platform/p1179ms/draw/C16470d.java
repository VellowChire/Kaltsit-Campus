package com.meishu.sdk.platform.p1179ms.draw;

import android.view.View;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.draw.C16472f;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.draw.d */
/* JADX INFO: compiled from: MeishuDrawAdWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16470d extends ViewOnClickListenerC16039o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC16229b f61174a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16472f.a f61175b;

    public C16470d(C16472f.a aVar, InterfaceC16229b interfaceC16229b) {
        this.f61175b = aVar;
        this.f61174a = interfaceC16229b;
    }

    @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
    public void safeOnClick(View view) {
        C16473g c16473g = C16472f.this.f61178a;
        if (c16473g.f61181c) {
            T t = c16473g.f61198a;
            if (t != 0 && ((C16233f) t).getCbc() == 0 && C16472f.this.f61178a.f61183e.getInteractionListener() != null) {
                C16472f.this.f61178a.f61183e.getInteractionListener().onAdClicked();
            }
            this.f61174a.setInteractionListener(C16472f.this.f61178a.f61183e.getInteractionListener());
            this.f61174a.mo72070a().setClkActType(2);
            C16078f.m71862a((InterfaceC16465c) this.f61174a, true);
        }
    }
}
