package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import com.beizi.fusion.AbstractC6502pn;
import com.beizi.fusion.C6459o8;
import com.beizi.fusion.InterfaceC6085bd;
import com.beizi.fusion.InterfaceC6309je;
import com.beizi.fusion.InterfaceC6815zc;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.InteractionModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.SlideModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeArcView;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeInteractionArcView extends ScopeArcView implements InterfaceC6085bd {

    /* JADX INFO: renamed from: x */
    private InterfaceC6815zc f22842x;

    /* JADX INFO: renamed from: y */
    private boolean f22843y;

    public ScopeInteractionArcView(Context context) {
        super(context);
        this.f22843y = false;
    }

    @Override // com.beizi.fusion.InterfaceC6085bd
    public void bindInteractionForm(InterfaceC6815zc interfaceC6815zc) {
        SlideModel slideModel;
        this.f22842x = interfaceC6815zc;
        RenderModel renderModel = this.f22991b;
        if (renderModel == null || renderModel.getInteractionModel() == null) {
            return;
        }
        InteractionModel interactionModel = this.f22991b.getInteractionModel();
        this.f22842x.mo24075a(interactionModel);
        if (interactionModel == null || (slideModel = interactionModel.getSlideModel()) == null) {
            return;
        }
        slideModel.getSlideDirection("Normal");
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeArcView, com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeSimpleView, com.beizi.fusion.InterfaceC6309je
    public void fillContent(InterfaceC6309je.a aVar) {
        super.fillContent(aVar);
    }

    @Override // com.beizi.fusion.InterfaceC6085bd
    public String getActionType() {
        RenderModel renderModel = this.f22991b;
        if (renderModel == null || renderModel.getInteractionModel() == null) {
            return null;
        }
        return this.f22991b.getInteractionModel().getExecution();
    }

    @Override // com.beizi.fusion.InterfaceC6085bd
    public String getInteractionType() {
        RenderModel renderModel = this.f22991b;
        if (renderModel == null || renderModel.getInteractionModel() == null) {
            return null;
        }
        return this.f22991b.getInteractionModel().getBindEvent();
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeArcView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC6815zc interfaceC6815zc = this.f22842x;
        if (interfaceC6815zc != null) {
            interfaceC6815zc.mo21058a();
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeArcView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC6815zc interfaceC6815zc = this.f22842x;
        if (interfaceC6815zc != null) {
            interfaceC6815zc.mo21063b();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f22843y = false;
            if (!m19695a(motionEvent.getX(), motionEvent.getY())) {
                return true;
            }
            this.f22843y = true;
        }
        if (motionEvent.getAction() == 1 && !this.f22843y) {
            return true;
        }
        InterfaceC6815zc interfaceC6815zc = this.f22842x;
        if (interfaceC6815zc != null && (interfaceC6815zc instanceof C6459o8) && ((C6459o8) interfaceC6815zc).m23489a(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeSimpleView, com.beizi.fusion.InterfaceC6309je
    public void onViewPause(boolean z) {
        super.onViewPause(z);
        InterfaceC6815zc interfaceC6815zc = this.f22842x;
        if (interfaceC6815zc == null || !(interfaceC6815zc instanceof AbstractC6502pn)) {
            return;
        }
        ((AbstractC6502pn) interfaceC6815zc).m23802a(z);
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeSimpleView, com.beizi.fusion.InterfaceC6309je
    public void onViewResume(boolean z) {
        super.onViewResume(z);
        InterfaceC6815zc interfaceC6815zc = this.f22842x;
        if (interfaceC6815zc == null || !(interfaceC6815zc instanceof AbstractC6502pn)) {
            return;
        }
        ((AbstractC6502pn) interfaceC6815zc).m23803k();
    }

    public ScopeInteractionArcView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22843y = false;
    }

    public ScopeInteractionArcView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22843y = false;
    }
}
