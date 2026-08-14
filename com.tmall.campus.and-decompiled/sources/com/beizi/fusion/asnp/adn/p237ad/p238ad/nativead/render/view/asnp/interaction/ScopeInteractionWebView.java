package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beizi.fusion.InterfaceC6085bd;
import com.beizi.fusion.InterfaceC6815zc;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeWebView;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeInteractionWebView extends ScopeWebView implements InterfaceC6085bd {
    public ScopeInteractionWebView(@NonNull Context context) {
        super(context);
    }

    @Override // com.beizi.fusion.InterfaceC6085bd
    public void bindInteractionForm(InterfaceC6815zc interfaceC6815zc) {
        RenderModel renderModel = this.f23052c;
        if (renderModel == null || renderModel.getInteractionModel() == null) {
            return;
        }
        interfaceC6815zc.mo24075a(this.f23052c.getInteractionModel());
    }

    @Override // com.beizi.fusion.InterfaceC6085bd
    public String getActionType() {
        RenderModel renderModel = this.f23052c;
        if (renderModel == null || renderModel.getInteractionModel() == null) {
            return null;
        }
        return this.f23052c.getInteractionModel().getExecution();
    }

    @Override // com.beizi.fusion.InterfaceC6085bd
    public String getInteractionType() {
        RenderModel renderModel = this.f23052c;
        if (renderModel == null || renderModel.getInteractionModel() == null) {
            return null;
        }
        return this.f23052c.getInteractionModel().getBindEvent();
    }

    public ScopeInteractionWebView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScopeInteractionWebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public ScopeInteractionWebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
