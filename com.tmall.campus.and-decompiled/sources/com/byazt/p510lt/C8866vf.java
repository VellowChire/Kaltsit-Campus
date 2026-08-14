package com.byazt.p510lt;

import android.content.Context;
import android.widget.ScrollView;
import com.byazt.p413hl.C8138vf;
import com.byazt.p418hq.C8150vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.lt.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1998, 16})
public class C8866vf extends C8138vf<ScrollView> {
    public C8866vf(Context context) {
        super(context);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: au, reason: merged with bridge method [inline-methods] */
    public ScrollView mo29260vf() {
        UGScrollView uGScrollView = new UGScrollView(this.f35222a);
        uGScrollView.m41267vf(this);
        return uGScrollView;
    }

    @Override // com.byazt.p413hl.C8138vf
    /* JADX INFO: renamed from: y */
    public C8138vf.vf mo36741y() {
        return new C8150vf.vf(this);
    }
}
