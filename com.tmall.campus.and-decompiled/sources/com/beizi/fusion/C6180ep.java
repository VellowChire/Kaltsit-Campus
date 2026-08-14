package com.beizi.fusion;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.optimize.OptimizeModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.opt.TouchOptimizeFrame;

/* JADX INFO: renamed from: com.beizi.fusion.ep */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6180ep extends C6795yk {

    /* JADX INFO: renamed from: f */
    private boolean f23864f;

    /* JADX INFO: renamed from: g */
    private View.OnTouchListener f23865g;

    /* JADX INFO: renamed from: h */
    private boolean f23866h;

    /* JADX INFO: renamed from: i */
    private boolean f23867i;

    /* JADX INFO: renamed from: com.beizi.fusion.ep$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 1 || !C6180ep.this.f23864f) {
                return false;
            }
            C6180ep.this.m26176c();
            C6180ep.this.f23864f = false;
            C6180ep.this.m21110h();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ep$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            C6180ep.this.f23864f = true;
            if (C6180ep.this.f23867i) {
                C6180ep.this.m26176c();
                return false;
            }
            C6180ep.this.m21109g();
            return false;
        }
    }

    public C6180ep(Context context) {
        super(context);
        this.f23864f = false;
        this.f23866h = false;
        this.f23867i = false;
    }

    /* JADX INFO: renamed from: f */
    private View.OnTouchListener m21108f() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m21109g() {
        if (this.f23865g == null && this.f23866h) {
            View.OnTouchListener onTouchListenerM21108f = m21108f();
            this.f23865g = onTouchListenerM21108f;
            m21102a(this.f27825d, onTouchListenerM21108f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m21110h() {
        m21102a(this.f27825d, (View.OnTouchListener) null);
    }

    @Override // com.beizi.fusion.C6795yk
    /* JADX INFO: renamed from: b */
    public void mo21112b(OptimizeModel optimizeModel) {
        super.mo21112b(optimizeModel);
        View view = this.f27825d;
        if (view != null) {
            view.setOnTouchListener(new b());
        }
    }

    @Override // com.beizi.fusion.C6795yk, com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a */
    public void mo21101a(View view, EnumC6127d enumC6127d) {
        super.mo21101a(view, enumC6127d);
        if (view instanceof TouchOptimizeFrame) {
            TouchOptimizeFrame touchOptimizeFrame = (TouchOptimizeFrame) view;
            this.f23866h = touchOptimizeFrame.isParentUp();
            this.f23867i = touchOptimizeFrame.isQuickTouch();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m21102a(View view, View.OnTouchListener onTouchListener) {
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                ((ViewGroup) parent).setOnTouchListener(onTouchListener);
            }
        }
    }
}
