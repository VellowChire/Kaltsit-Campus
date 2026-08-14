package com.beizi.fusion;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.beizi.fusion.InterfaceC6197fd;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.InteractionModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.SlideModel;
import com.beizi.fusion.widget.ScrollClickView;

/* JADX INFO: renamed from: com.beizi.fusion.o8 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6459o8 extends AbstractC6537r3 {

    /* JADX INFO: renamed from: i */
    private b f25554i;

    /* JADX INFO: renamed from: j */
    private final boolean f25555j;

    /* JADX INFO: renamed from: com.beizi.fusion.o8$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean mo23490a(MotionEvent motionEvent);
    }

    /* JADX INFO: renamed from: com.beizi.fusion.o8$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements b {

        /* JADX INFO: renamed from: a */
        private final String f25556a;

        /* JADX INFO: renamed from: b */
        private float f25557b;

        /* JADX INFO: renamed from: c */
        private float f25558c;

        /* JADX INFO: renamed from: d */
        private final float f25559d;

        @Override // com.beizi.fusion.C6459o8.b
        /* JADX INFO: renamed from: a */
        public boolean mo23490a(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                this.f25557b = motionEvent.getX();
                this.f25558c = motionEvent.getY();
            }
            if (motionEvent.getAction() == 1) {
                if (C6459o8.this.f25555j) {
                    C6459o8.this.m23488f();
                    return true;
                }
                int scaledTouchSlop = ViewConfiguration.get(C6459o8.this.f25997d.getContext()).getScaledTouchSlop();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float f = scaledTouchSlop;
                if ((Math.abs(this.f25557b - x) > f || Math.abs(this.f25558c - y) > f) && (Math.abs(this.f25557b - x) > this.f25559d || Math.abs(this.f25558c - y) > this.f25559d)) {
                    if ("all".equalsIgnoreCase(this.f25556a)) {
                        C6459o8.this.m23488f();
                        return true;
                    }
                    if ((Math.abs(this.f25557b - x) > Math.abs(this.f25558c - y) ? this.f25557b > x ? "left" : "right" : this.f25558c > y ? ScrollClickView.DIR_UP : ScrollClickView.DIR_DOWN).equalsIgnoreCase(this.f25556a)) {
                        C6459o8.this.m23488f();
                    }
                }
            }
            return true;
        }

        private c(SlideModel slideModel, String str) {
            this.f25556a = slideModel.getSlideDirection(str);
            this.f25559d = slideModel.getSlideDistance(str);
        }
    }

    public C6459o8(Context context, boolean z) {
        super(context);
        this.f25555j = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m23488f() {
        this.f25554i = null;
        m24074a(InterfaceC6197fd.a.GESTURE_INTERACTIVE_TRIGGER);
    }

    @Override // com.beizi.fusion.AbstractC6537r3, com.beizi.fusion.InterfaceC6785ya
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ InterfaceC6757xa mo20438d() {
        return super.mo20438d();
    }

    @Override // com.beizi.fusion.AbstractC6537r3
    /* JADX INFO: renamed from: e */
    public void mo20164e() {
        InteractionModel interactionModel = this.f25999f;
        if (interactionModel == null || interactionModel.getSlideModel() == null) {
            return;
        }
        C6447no c6447no = (C6447no) C6744wp.m25561a().m25701b(this.f25995b);
        if (c6447no.m23437a(this.f25999f.getProtectTime()) || c6447no.m23438a(this.f26000g, this.f25999f.getCoolTime())) {
            this.f25554i = new c(this.f25999f.getSlideModel(), "Cooling");
        } else {
            this.f25554i = new c(this.f25999f.getSlideModel(), "Normal");
        }
    }

    @Override // com.beizi.fusion.AbstractC6537r3, com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo21062a(InterfaceC6196fc interfaceC6196fc) {
        super.mo21062a(interfaceC6196fc);
    }

    @Override // com.beizi.fusion.AbstractC6537r3, com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ void mo21063b() {
        super.mo21063b();
    }

    @Override // com.beizi.fusion.AbstractC6537r3
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo24075a(InteractionModel interactionModel) {
        super.mo24075a(interactionModel);
    }

    @Override // com.beizi.fusion.AbstractC6537r3
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo21101a(View view, EnumC6127d enumC6127d) {
        super.mo21101a(view, enumC6127d);
    }

    @Override // com.beizi.fusion.AbstractC6537r3, com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo21058a() {
        super.mo21058a();
    }

    /* JADX INFO: renamed from: a */
    public boolean m23489a(MotionEvent motionEvent) {
        b bVar = this.f25554i;
        if (bVar != null) {
            return bVar.mo23490a(motionEvent);
        }
        return false;
    }
}
