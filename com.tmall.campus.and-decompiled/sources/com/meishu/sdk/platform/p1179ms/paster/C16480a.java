package com.meishu.sdk.platform.p1179ms.paster;

import android.view.View;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.paster.C16483d;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.paster.a */
/* JADX INFO: compiled from: MeishuPasterAdWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16480a extends ViewOnClickListenerC16039o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC16229b f61202a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16483d.a f61203b;

    public C16480a(C16483d.a aVar, InterfaceC16229b interfaceC16229b) {
        this.f61203b = aVar;
        this.f61202a = interfaceC16229b;
    }

    @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
    public void safeOnClick(View view) {
        C16483d c16483d = C16483d.this;
        if (c16483d.f61209d) {
            T t = c16483d.f61198a;
            if (t != 0 && ((C16233f) t).getCbc() == 0 && C16483d.this.f61211f.getInteractionListener() != null) {
                C16483d.this.f61211f.getInteractionListener().onAdClicked();
            }
            this.f61202a.setInteractionListener(C16483d.this.f61211f.getInteractionListener());
            this.f61202a.mo72070a().setClkActType(1);
            C16078f.m71862a((InterfaceC16465c) this.f61202a, true);
        }
    }
}
