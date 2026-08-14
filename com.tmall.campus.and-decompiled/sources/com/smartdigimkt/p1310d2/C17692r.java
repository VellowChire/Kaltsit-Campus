package com.smartdigimkt.p1310d2;

import android.widget.TextView;
import com.anythink.core.common.p117d.C4559i;
import com.google.android.material.timepicker.TimeModel;
import com.smartdigimkt.p1423v3.AbstractC19105b;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.GTCV2InnerCountDownView;

/* JADX INFO: renamed from: com.smartdigimkt.d2.r */
/* JADX INFO: loaded from: classes6.dex */
public final class C17692r extends AbstractC19105b {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC17700v f65546f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ GTCV2InnerCountDownView f65547g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17692r(GTCV2InnerCountDownView gTCV2InnerCountDownView, InterfaceC17700v interfaceC17700v) {
        super(C4559i.l.f11441c);
        this.f65547g = gTCV2InnerCountDownView;
        this.f65546f = interfaceC17700v;
    }

    @Override // com.smartdigimkt.p1423v3.AbstractC19105b
    /* JADX INFO: renamed from: a */
    public final void mo76621a(long j) {
        long j2 = j / 1000;
        int i = (int) (j2 / 60);
        int i2 = (int) (j2 % 60);
        TextView textView = this.f65547g.f69693b;
        if (textView != null) {
            textView.setText(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i)));
        }
        TextView textView2 = this.f65547g.f69694c;
        if (textView2 != null) {
            textView2.setText(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i2)));
        }
    }

    @Override // com.smartdigimkt.p1423v3.AbstractC19105b
    /* JADX INFO: renamed from: a */
    public final void mo76620a() {
        InterfaceC17700v interfaceC17700v = this.f65546f;
        if (interfaceC17700v != null) {
            ((C17656c) interfaceC17700v).f65478a.m77821a();
        }
    }
}
