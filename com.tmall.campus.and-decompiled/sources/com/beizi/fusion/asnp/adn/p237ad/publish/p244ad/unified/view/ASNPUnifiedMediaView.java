package com.beizi.fusion.asnp.adn.p237ad.publish.p244ad.unified.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.beizi.fusion.AbstractC6234gm;
import com.beizi.fusion.AbstractC6476op;
import com.beizi.fusion.InterfaceC6199ff;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ASNPUnifiedMediaView extends FrameLayout {
    public ASNPUnifiedMediaView(Context context) {
        super(context);
    }

    public InterfaceC6199ff getMediaController() {
        getTag(AbstractC6234gm.m21572a(getContext(), "scope_unified_media_ctrl"));
        return null;
    }

    public void setMediaConfig(AbstractC6476op abstractC6476op) {
        setTag(AbstractC6234gm.m21572a(getContext(), "scope_unified_media_config"), abstractC6476op);
    }

    public ASNPUnifiedMediaView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ASNPUnifiedMediaView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public ASNPUnifiedMediaView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
