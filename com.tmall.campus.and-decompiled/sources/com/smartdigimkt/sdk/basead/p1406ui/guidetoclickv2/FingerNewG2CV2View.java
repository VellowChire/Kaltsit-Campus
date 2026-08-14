package com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2;

import android.content.Context;
import com.smartdigimkt.p1310d2.ViewOnClickListenerC17676j;
import com.smartdigimkt.sdk.basead.p1406ui.GuideToClickV2View;

/* JADX INFO: loaded from: classes6.dex */
public class FingerNewG2CV2View extends BaseG2CV2View {

    /* JADX INFO: renamed from: h */
    public GuideToClickV2View f69668h;

    public FingerNewG2CV2View(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void initView(int i, int i2) {
        setGravity(17);
        GuideToClickV2View guideToClickV2View = new GuideToClickV2View(getContext());
        this.f69668h = guideToClickV2View;
        guideToClickV2View.setFingerViewType(i);
        addView(this.f69668h, -1, -1);
        setClipChildren(false);
        if (this.f69657e != null) {
            setOnClickListener(new ViewOnClickListenerC17676j(this));
        }
    }
}
