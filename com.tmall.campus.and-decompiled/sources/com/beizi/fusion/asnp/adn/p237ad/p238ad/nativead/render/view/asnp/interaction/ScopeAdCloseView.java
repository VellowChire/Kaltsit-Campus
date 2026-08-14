package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.AssetModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.type.VideoModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeAdCloseView extends ScopeCapsuleCloseView {
    public ScopeAdCloseView(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: e */
    private void m19581e() {
        setText("");
        setBackground(ResourcesCompat.getDrawable(getResources(), C5985R.drawable.asnp_interaction_icon_close, null));
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int iMin = Math.min(layoutParams.width, layoutParams.height);
        layoutParams.width = iMin;
        layoutParams.height = iMin;
        setLayoutParams(layoutParams);
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeCapsuleCloseView
    /* JADX INFO: renamed from: c */
    public void mo19582c() {
        m19581e();
        RenderModel renderModel = this.f22997d;
        if (renderModel == null || renderModel.getInteractionModel() == null || !this.f22997d.getInteractionModel().isAutoSkip()) {
            return;
        }
        super.mo19582c();
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeCapsuleCloseView
    /* JADX INFO: renamed from: d */
    public void mo19583d() {
        m19581e();
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeCapsuleCloseView
    public int getCountDownTime() {
        VideoModel video;
        AssetModel assetModel = this.f22998e;
        return (assetModel == null || (video = assetModel.getVideo()) == null || video.getDuration() <= 0) ? super.getCountDownTime() : video.getDuration();
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeCapsuleCloseView
    public int getDefaultCountDownTime() {
        return 0;
    }

    public ScopeAdCloseView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScopeAdCloseView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
