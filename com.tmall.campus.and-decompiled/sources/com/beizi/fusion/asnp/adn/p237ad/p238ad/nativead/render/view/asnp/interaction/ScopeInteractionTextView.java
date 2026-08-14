package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beizi.fusion.AbstractC6502pn;
import com.beizi.fusion.C6459o8;
import com.beizi.fusion.InterfaceC6085bd;
import com.beizi.fusion.InterfaceC6815zc;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeTextView;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeInteractionTextView extends ScopeTextView implements InterfaceC6085bd {

    /* JADX INFO: renamed from: i */
    private InterfaceC6815zc f22845i;

    public ScopeInteractionTextView(@NonNull Context context) {
        super(context);
    }

    @Override // com.beizi.fusion.InterfaceC6085bd
    public void bindInteractionForm(InterfaceC6815zc interfaceC6815zc) {
        this.f22845i = interfaceC6815zc;
        RenderModel renderModel = this.f22997d;
        if (renderModel == null || renderModel.getInteractionModel() == null) {
            return;
        }
        this.f22845i.mo24075a(this.f22997d.getInteractionModel());
    }

    public String getActionType() {
        RenderModel renderModel = this.f22997d;
        if (renderModel == null || renderModel.getInteractionModel() == null) {
            return null;
        }
        return this.f22997d.getInteractionModel().getExecution();
    }

    public String getInteractionType() {
        RenderModel renderModel = this.f22997d;
        if (renderModel == null || renderModel.getInteractionModel() == null) {
            return null;
        }
        return this.f22997d.getInteractionModel().getBindEvent();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC6815zc interfaceC6815zc = this.f22845i;
        if (interfaceC6815zc != null) {
            interfaceC6815zc.mo21058a();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC6815zc interfaceC6815zc = this.f22845i;
        if (interfaceC6815zc != null) {
            interfaceC6815zc.mo21063b();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC6815zc interfaceC6815zc = this.f22845i;
        if (interfaceC6815zc != null && (interfaceC6815zc instanceof C6459o8) && ((C6459o8) interfaceC6815zc).m23489a(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeTextView, com.beizi.fusion.InterfaceC6309je
    public void onViewPause(boolean z) {
        super.onViewPause(z);
        InterfaceC6815zc interfaceC6815zc = this.f22845i;
        if (interfaceC6815zc == null || !(interfaceC6815zc instanceof AbstractC6502pn)) {
            return;
        }
        ((AbstractC6502pn) interfaceC6815zc).m23802a(z);
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeTextView, com.beizi.fusion.InterfaceC6309je
    public void onViewResume(boolean z) {
        super.onViewResume(z);
        InterfaceC6815zc interfaceC6815zc = this.f22845i;
        if (interfaceC6815zc == null || !(interfaceC6815zc instanceof AbstractC6502pn)) {
            return;
        }
        ((AbstractC6502pn) interfaceC6815zc).m23803k();
    }

    public ScopeInteractionTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScopeInteractionTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
