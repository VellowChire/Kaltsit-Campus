package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.beizi.fusion.C6459o8;
import com.beizi.fusion.InterfaceC6085bd;
import com.beizi.fusion.InterfaceC6815zc;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeInteractionViewGroup extends ScopeViewGroup implements InterfaceC6085bd {

    /* JADX INFO: renamed from: e */
    protected InterfaceC6815zc f22848e;

    public ScopeInteractionViewGroup(Context context) {
        super(context);
    }

    @Override // com.beizi.fusion.InterfaceC6085bd
    public void bindInteractionForm(InterfaceC6815zc interfaceC6815zc) {
        this.f22848e = interfaceC6815zc;
        RenderModel renderModel = this.f23048b;
        if (renderModel == null || renderModel.getInteractionModel() == null) {
            return;
        }
        this.f22848e.mo24075a(this.f23048b.getInteractionModel());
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

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC6815zc interfaceC6815zc = this.f22848e;
        if (interfaceC6815zc != null) {
            interfaceC6815zc.mo21058a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC6815zc interfaceC6815zc = this.f22848e;
        if (interfaceC6815zc != null) {
            interfaceC6815zc.mo21063b();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC6815zc interfaceC6815zc = this.f22848e;
        if (interfaceC6815zc != null && (interfaceC6815zc instanceof C6459o8) && ((C6459o8) interfaceC6815zc).m23489a(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public ScopeInteractionViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScopeInteractionViewGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public ScopeInteractionViewGroup(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
