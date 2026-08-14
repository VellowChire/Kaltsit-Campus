package com.meishu.sdk.platform.p1179ms.draw;

import android.view.View;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import com.meishu.sdk.platform.p1179ms.draw.C16472f;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.draw.c */
/* JADX INFO: compiled from: MeishuDrawAdWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16469c extends ViewOnClickListenerC16039o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16472f.a f61173a;

    public C16469c(C16472f.a aVar) {
        this.f61173a = aVar;
    }

    @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
    public void safeOnClick(View view) {
        if (C16472f.this.f61178a.f61183e.getInteractionListener() != null) {
            C16472f.this.f61178a.f61183e.getInteractionListener().onAdClosed();
        }
    }
}
