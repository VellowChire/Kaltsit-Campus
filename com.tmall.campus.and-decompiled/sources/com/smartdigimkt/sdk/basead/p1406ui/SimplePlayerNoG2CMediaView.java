package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class SimplePlayerNoG2CMediaView extends SimplePlayerMediaView {
    public SimplePlayerNoG2CMediaView(@NonNull Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.SimplePlayerMediaView
    /* JADX INFO: renamed from: a */
    public final void mo77802a() {
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_simple_player_no_g2c_media_ad_view", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
    }

    public SimplePlayerNoG2CMediaView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SimplePlayerNoG2CMediaView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
