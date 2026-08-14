package com.smartdigimkt.p1415u1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1448z4.RunnableC19308c;
import com.smartdigimkt.sdk.basead.p1406ui.WrapRoundImageView;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseMainAnimPlayerView;

/* JADX INFO: renamed from: com.smartdigimkt.u1.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C19010j implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WrapRoundImageView f70157a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseMainAnimPlayerView f70158b;

    public C19010j(BaseMainAnimPlayerView baseMainAnimPlayerView, WrapRoundImageView wrapRoundImageView) {
        this.f70158b = baseMainAnimPlayerView;
        this.f70157a = wrapRoundImageView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f70158b.f69504w)) {
            WrapRoundImageView wrapRoundImageView = this.f70157a;
            if (wrapRoundImageView != null) {
                wrapRoundImageView.post(new RunnableC19008h(this, bitmap));
            }
            BaseMainAnimPlayerView baseMainAnimPlayerView = this.f70158b;
            if (baseMainAnimPlayerView.f69505x == null || bitmap == null) {
                return;
            }
            C19202e.m78157a().m78165c(new RunnableC19308c(baseMainAnimPlayerView.getContext(), bitmap, new C19009i(this)));
        }
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
        this.f70158b.mo77811a(new C17633f(C4691b.f13857l, C4691b.f13832T));
    }
}
