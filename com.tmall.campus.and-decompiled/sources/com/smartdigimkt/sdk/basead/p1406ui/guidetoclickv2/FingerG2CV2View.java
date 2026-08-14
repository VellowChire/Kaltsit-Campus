package com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2;

import android.content.Context;
import android.graphics.Color;
import com.smartdigimkt.p1310d2.ViewOnClickListenerC17674i;
import com.smartdigimkt.sdk.basead.p1406ui.GuideToClickView;

/* JADX INFO: loaded from: classes6.dex */
public class FingerG2CV2View extends BaseG2CV2View {

    /* JADX INFO: renamed from: h */
    public GuideToClickView f69666h;

    /* JADX INFO: renamed from: i */
    public int f69667i;

    public FingerG2CV2View(Context context) {
        super(context);
        this.f69667i = 501;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void initView(int i, int i2) {
        setGravity(17);
        GuideToClickView guideToClickView = new GuideToClickView(getContext());
        this.f69666h = guideToClickView;
        guideToClickView.setFingerViewMode(this.f69667i);
        addView(this.f69666h, -2, -2);
        setClipChildren(false);
        if (this.f69657e != null) {
            setOnClickListener(new ViewOnClickListenerC17674i(this));
        }
    }

    public void setFingerViewMode(int i) {
        if (i == 503) {
            setBackgroundColor(Color.parseColor("#66000000"));
        }
        this.f69667i = i;
        GuideToClickView guideToClickView = this.f69666h;
        if (guideToClickView != null) {
            guideToClickView.setFingerViewMode(i);
        }
    }
}
