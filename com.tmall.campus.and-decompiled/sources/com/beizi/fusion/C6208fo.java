package com.beizi.fusion;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.optimize.OptimizeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.optimize.par.SlideParams;

/* JADX INFO: renamed from: com.beizi.fusion.fo */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6208fo extends C6795yk {

    /* JADX INFO: renamed from: f */
    private ViewTreeObserver.OnScrollChangedListener f24017f;

    /* JADX INFO: renamed from: g */
    private Rect f24018g;

    /* JADX INFO: renamed from: h */
    private int f24019h;

    /* JADX INFO: renamed from: i */
    private int f24020i;

    /* JADX INFO: renamed from: j */
    private SlideParams f24021j;

    /* JADX INFO: renamed from: k */
    private final long f24022k;

    /* JADX INFO: renamed from: l */
    private boolean f24023l;

    /* JADX INFO: renamed from: com.beizi.fusion.fo$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ViewTreeObserver.OnScrollChangedListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            if (C6208fo.this.f24023l) {
                C6208fo c6208fo = C6208fo.this;
                c6208fo.f27825d.getGlobalVisibleRect(c6208fo.f24018g);
                if (C6208fo.this.f24020i == 0) {
                    C6208fo c6208fo2 = C6208fo.this;
                    c6208fo2.f24020i = c6208fo2.f24018g.top;
                }
                C6208fo c6208fo3 = C6208fo.this;
                C6208fo.m21241b(c6208fo3, Math.abs(c6208fo3.f24018g.top - C6208fo.this.f24020i));
                if (C6208fo.this.f24019h <= C6208fo.this.f24021j.getDistance() || System.currentTimeMillis() - C6208fo.this.f24022k <= C6208fo.this.f24021j.getNeedTime()) {
                    return;
                }
                C6208fo.this.m26176c();
                C6208fo.this.f27825d.getViewTreeObserver().removeOnScrollChangedListener(C6208fo.this.f24017f);
            }
        }
    }

    public C6208fo(Context context) {
        super(context);
        this.f24023l = false;
        this.f24022k = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m21241b(C6208fo c6208fo, int i) {
        int i2 = c6208fo.f24019h + i;
        c6208fo.f24019h = i2;
        return i2;
    }

    /* JADX INFO: renamed from: f */
    private ViewTreeObserver.OnScrollChangedListener m21247f() {
        if (this.f24021j == null) {
            return null;
        }
        this.f24018g = new Rect();
        return new a();
    }

    @Override // com.beizi.fusion.C6795yk, com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: b */
    public void mo21063b() {
        super.mo21063b();
        this.f24023l = false;
    }

    @Override // com.beizi.fusion.C6795yk, com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a */
    public void mo21058a() {
        super.mo21058a();
        this.f24023l = true;
    }

    @Override // com.beizi.fusion.C6795yk
    /* JADX INFO: renamed from: b */
    public void mo21112b(OptimizeModel optimizeModel) {
        ViewTreeObserver.OnScrollChangedListener onScrollChangedListener;
        this.f24021j = optimizeModel.getSlide();
        if (this.f27825d != null) {
            this.f24017f = m21247f();
            ViewTreeObserver viewTreeObserver = this.f27825d.getViewTreeObserver();
            if (viewTreeObserver == null || (onScrollChangedListener = this.f24017f) == null) {
                return;
            }
            viewTreeObserver.addOnScrollChangedListener(onScrollChangedListener);
        }
    }

    @Override // com.beizi.fusion.C6795yk, com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a */
    public void mo21101a(View view, EnumC6127d enumC6127d) {
        super.mo21101a(view, enumC6127d);
    }
}
