package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeInteractionTagView extends ScopeInteractionTextView {
    public ScopeInteractionTagView(@NonNull Context context) {
        super(context);
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeTextView
    /* JADX INFO: renamed from: a */
    public void mo19586a() {
        RenderModel renderModel = this.f22997d;
        if (renderModel == null || renderModel.getViewModel() == null) {
            return;
        }
        setText(this.f22997d.getViewModel().getCMD5());
    }

    public ScopeInteractionTagView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScopeInteractionTagView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
