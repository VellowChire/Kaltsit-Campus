package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beizi.fusion.AbstractC6093bl;
import com.beizi.fusion.InterfaceC6141dd;
import com.beizi.fusion.InterfaceC6335kc;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeCapsuleCloseView extends ScopeInteractionTextView implements InterfaceC6335kc {

    /* JADX INFO: renamed from: j */
    private AbstractC6093bl f22820j;

    /* JADX INFO: renamed from: k */
    private InterfaceC6141dd f22821k;

    /* JADX INFO: renamed from: l */
    private boolean f22822l;

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.interaction.ScopeCapsuleCloseView$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6014a extends AbstractC6093bl {
        public C6014a(long j, long j2) {
            super(j, j2);
        }

        @Override // com.beizi.fusion.AbstractC6093bl
        /* JADX INFO: renamed from: a */
        public void mo19589a(long j) {
            ScopeCapsuleCloseView.this.m19587a(j);
        }

        @Override // com.beizi.fusion.AbstractC6093bl
        /* JADX INFO: renamed from: c */
        public void mo19590c() {
            ScopeCapsuleCloseView.this.m19588b();
            ScopeCapsuleCloseView.this.f22822l = false;
        }

        @Override // com.beizi.fusion.AbstractC6093bl
        /* JADX INFO: renamed from: d */
        public void mo19591d() {
            ScopeCapsuleCloseView.this.mo19582c();
            ScopeCapsuleCloseView.this.f22822l = false;
            ScopeCapsuleCloseView.this.f22820j = null;
        }
    }

    public ScopeCapsuleCloseView(@NonNull Context context) {
        super(context);
        this.f22822l = false;
    }

    @Override // com.beizi.fusion.InterfaceC6335kc
    public void addExtraExecutor(InterfaceC6141dd interfaceC6141dd) {
        this.f22821k = interfaceC6141dd;
    }

    /* JADX INFO: renamed from: b */
    public void m19588b() {
    }

    /* JADX INFO: renamed from: c */
    public void mo19582c() {
        InterfaceC6141dd interfaceC6141dd = this.f22821k;
        if (interfaceC6141dd != null) {
            interfaceC6141dd.mo20710a(this);
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo19583d() {
    }

    public int getCountDownTime() {
        RenderModel renderModel = this.f22997d;
        return (renderModel == null || renderModel.getInteractionModel() == null || this.f22997d.getInteractionModel().getCountDownTime() < 1000) ? getDefaultCountDownTime() : this.f22997d.getInteractionModel().getCountDownTime();
    }

    public int getDefaultCountDownTime() {
        return 5000;
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeInteractionTextView, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeInteractionTextView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AbstractC6093bl abstractC6093bl = this.f22820j;
        if (abstractC6093bl != null) {
            abstractC6093bl.m20234a();
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeInteractionTextView, com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeTextView, com.beizi.fusion.InterfaceC6309je
    public void onViewPause(boolean z) {
        super.onViewPause(z);
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeInteractionTextView, com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeTextView, com.beizi.fusion.InterfaceC6309je
    public void onViewResume(boolean z) {
        super.onViewResume(z);
        AbstractC6093bl abstractC6093bl = this.f22820j;
        if (abstractC6093bl == null || this.f22822l) {
            return;
        }
        abstractC6093bl.m20238g();
        this.f22822l = true;
    }

    public ScopeCapsuleCloseView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22822l = false;
    }

    /* JADX INFO: renamed from: a */
    public void m19587a(long j) {
        setText(String.format(Locale.ENGLISH, "%d %s", Integer.valueOf((int) (j / 1000)), this.f22997d.getViewModel().getTitle()));
    }

    public ScopeCapsuleCloseView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22822l = false;
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeTextView
    /* JADX INFO: renamed from: a */
    public void mo19586a() {
        if (getCountDownTime() > 0) {
            this.f22820j = new C6014a(getCountDownTime() + 500, 1000L);
        } else {
            mo19583d();
        }
    }
}
