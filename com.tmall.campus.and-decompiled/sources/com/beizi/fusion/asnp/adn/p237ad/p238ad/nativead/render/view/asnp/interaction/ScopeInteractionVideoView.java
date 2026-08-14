package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.beizi.fusion.AbstractC6502pn;
import com.beizi.fusion.C6459o8;
import com.beizi.fusion.InterfaceC6085bd;
import com.beizi.fusion.InterfaceC6141dd;
import com.beizi.fusion.InterfaceC6335kc;
import com.beizi.fusion.InterfaceC6815zc;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeVideoView;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeInteractionVideoView extends ScopeVideoView implements InterfaceC6085bd, InterfaceC6335kc {

    /* JADX INFO: renamed from: x */
    private InterfaceC6815zc f22846x;

    /* JADX INFO: renamed from: y */
    private InterfaceC6141dd f22847y;

    public ScopeInteractionVideoView(Context context) {
        super(context);
    }

    @Override // com.beizi.fusion.InterfaceC6335kc
    public void addExtraExecutor(InterfaceC6141dd interfaceC6141dd) {
        this.f22847y = interfaceC6141dd;
    }

    @Override // com.beizi.fusion.InterfaceC6085bd
    public void bindInteractionForm(InterfaceC6815zc interfaceC6815zc) {
        this.f22846x = interfaceC6815zc;
        RenderModel renderModel = this.f23048b;
        if (renderModel == null || renderModel.getInteractionModel() == null) {
            return;
        }
        this.f22846x.mo24075a(this.f23048b.getInteractionModel());
    }

    @Override // com.beizi.fusion.InterfaceC6085bd
    public String getActionType() {
        RenderModel renderModel = this.f23048b;
        if (renderModel == null || renderModel.getInteractionModel() == null) {
            return null;
        }
        return this.f23048b.getInteractionModel().getExecution();
    }

    @Override // com.beizi.fusion.InterfaceC6085bd
    public String getInteractionType() {
        RenderModel renderModel = this.f23048b;
        if (renderModel == null || renderModel.getInteractionModel() == null) {
            return null;
        }
        return this.f23048b.getInteractionModel().getBindEvent();
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeVideoView
    /* JADX INFO: renamed from: h */
    public void mo19613h() {
        super.mo19613h();
        InterfaceC6141dd interfaceC6141dd = this.f22847y;
        if (interfaceC6141dd != null) {
            interfaceC6141dd.mo20710a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC6815zc interfaceC6815zc = this.f22846x;
        if (interfaceC6815zc != null) {
            interfaceC6815zc.mo21058a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC6815zc interfaceC6815zc = this.f22846x;
        if (interfaceC6815zc != null) {
            interfaceC6815zc.mo21063b();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC6815zc interfaceC6815zc = this.f22846x;
        if (interfaceC6815zc != null && (interfaceC6815zc instanceof C6459o8) && ((C6459o8) interfaceC6815zc).m23489a(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeVideoView, com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void onViewPause(boolean z) {
        super.onViewPause(z);
        InterfaceC6815zc interfaceC6815zc = this.f22846x;
        if (interfaceC6815zc == null || !(interfaceC6815zc instanceof AbstractC6502pn)) {
            return;
        }
        ((AbstractC6502pn) interfaceC6815zc).m23802a(z);
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeVideoView, com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void onViewResume(boolean z) {
        super.onViewResume(z);
        InterfaceC6815zc interfaceC6815zc = this.f22846x;
        if (interfaceC6815zc == null || !(interfaceC6815zc instanceof AbstractC6502pn)) {
            return;
        }
        ((AbstractC6502pn) interfaceC6815zc).m23803k();
    }

    public ScopeInteractionVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScopeInteractionVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public ScopeInteractionVideoView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
