package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.opt;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.beizi.fusion.AbstractC6093bl;
import com.beizi.fusion.AbstractC6318jn;
import com.beizi.fusion.AbstractC6531qo;
import com.beizi.fusion.C6795yk;
import com.beizi.fusion.InterfaceC6366lf;
import com.beizi.fusion.InterfaceC6815zc;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.optimize.OptimizeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.optimize.par.ClickAreaParams;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AreaOptimizeFrame extends BaseOptimizeFrame {

    /* JADX INFO: renamed from: d */
    private final ClickAreaParams f22877d;

    /* JADX INFO: renamed from: e */
    private AbstractC6093bl f22878e;

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.opt.AreaOptimizeFrame$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6022a implements C6795yk.b {
        public C6022a() {
        }

        @Override // com.beizi.fusion.C6795yk.b
        /* JADX INFO: renamed from: a */
        public void mo19664a(View view, MotionEvent motionEvent) {
            InterfaceC6366lf interfaceC6366lfM19762f;
            View view2 = AreaOptimizeFrame.this.f22883c;
            if (!(view2 instanceof ScopeExpressContainer) || (interfaceC6366lfM19762f = ScopeExpressContainer.C6040d.m19762f((ScopeExpressContainer) view2)) == null) {
                return;
            }
            interfaceC6366lfM19762f.mo20789a(view, AreaOptimizeFrame.this.f22883c, motionEvent);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.opt.AreaOptimizeFrame$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6023b extends AbstractC6093bl {
        public C6023b(long j, long j2) {
            super(j, j2);
        }

        @Override // com.beizi.fusion.AbstractC6093bl
        /* JADX INFO: renamed from: a */
        public void mo19589a(long j) {
        }

        @Override // com.beizi.fusion.AbstractC6093bl
        /* JADX INFO: renamed from: c */
        public void mo19590c() {
        }

        @Override // com.beizi.fusion.AbstractC6093bl
        /* JADX INFO: renamed from: d */
        public void mo19591d() {
            AreaOptimizeFrame.this.f22878e = null;
            AreaOptimizeFrame.this.removeFromParent();
        }
    }

    public AreaOptimizeFrame(@NonNull Context context, @NonNull OptimizeModel optimizeModel) {
        super(context, optimizeModel);
        this.f22877d = optimizeModel.getClickArea();
        m19663b();
    }

    /* JADX INFO: renamed from: b */
    private void m19663b() {
        int duration;
        ClickAreaParams clickAreaParams = this.f22877d;
        if (clickAreaParams == null || (duration = clickAreaParams.getDuration()) <= 0) {
            return;
        }
        this.f22878e = new C6023b(duration, 1000L);
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.opt.BaseOptimizeFrame
    public void addToWindow() {
        ViewGroup viewGroup;
        FrameLayout.LayoutParams layoutParamsM19660a;
        onViewReappear();
        View view = this.f22883c;
        if (view != null) {
            View rootView = view.getRootView();
            if (!(rootView instanceof ViewGroup) || (viewGroup = (ViewGroup) rootView.findViewById(R.id.content)) == null || (layoutParamsM19660a = m19660a()) == null) {
                return;
            }
            viewGroup.addView(this, layoutParamsM19660a);
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.opt.BaseOptimizeFrame
    public void bindInteractionForm(InterfaceC6815zc interfaceC6815zc) {
        super.bindInteractionForm(interfaceC6815zc);
        if (interfaceC6815zc instanceof C6795yk) {
            ((C6795yk) interfaceC6815zc).m26175a((C6795yk.b) new C6022a());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC6093bl abstractC6093bl = this.f22878e;
        if (abstractC6093bl != null) {
            abstractC6093bl.m20238g();
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.opt.BaseOptimizeFrame
    public void onViewHide() {
        super.onViewHide();
        removeFromParent();
    }

    /* JADX INFO: renamed from: a */
    private FrameLayout.LayoutParams m19660a() {
        ClickAreaParams clickAreaParams;
        int iM22447f;
        int iM22445d;
        if (this.f22883c == null || (clickAreaParams = this.f22877d) == null) {
            return null;
        }
        int reference = clickAreaParams.getReference();
        if (reference == 0) {
            iM22447f = this.f22883c.getWidth();
            iM22445d = this.f22883c.getHeight();
        } else {
            iM22447f = 0;
            iM22445d = 0;
        }
        if (reference == 1) {
            iM22447f = AbstractC6318jn.m22447f(this.f22883c.getContext());
            iM22445d = AbstractC6318jn.m22445d(this.f22883c.getContext());
        }
        int iM19659a = m19659a(iM22447f, this.f22877d.getWidth());
        int iM19659a2 = m19659a(iM22445d, this.f22877d.getHeight());
        if (iM19659a <= 0 || iM19659a2 <= 0) {
            return null;
        }
        Rect rect = new Rect();
        this.f22883c.getGlobalVisibleRect(rect);
        int[] iArrM19662a = m19662a(this.f22877d.getVerticalSpace(), this.f22877d.getHorizontalSpace(), rect, iM19659a, iM19659a2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM19659a, iM19659a2);
        layoutParams.topMargin = iArrM19662a[0];
        layoutParams.leftMargin = iArrM19662a[1];
        return layoutParams;
    }

    /* JADX INFO: renamed from: a */
    private int[] m19662a(String str, String str2, Rect rect, int i, int i2) {
        int[] iArr = new int[2];
        if (str.equalsIgnoreCase("top")) {
            iArr[0] = rect.top;
        }
        if (str.equalsIgnoreCase("bottom")) {
            iArr[0] = rect.bottom - i2;
        }
        if (str.equalsIgnoreCase("center")) {
            int i3 = rect.top;
            iArr[0] = (i3 + ((rect.bottom - i3) / 2)) - (i2 / 2);
        }
        if (str2.equalsIgnoreCase("left")) {
            iArr[1] = rect.left;
        }
        if (str2.equalsIgnoreCase("right")) {
            iArr[1] = rect.right - i;
        }
        if (str2.equalsIgnoreCase("center")) {
            int i4 = rect.left;
            iArr[1] = (i4 + ((rect.right - i4) / 2)) - (i / 2);
        }
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    private int m19659a(int i, String str) {
        if (AbstractC6531qo.m24042f(str)) {
            return (int) (i * AbstractC6531qo.m24047k(str));
        }
        return AbstractC6531qo.m24045i(str);
    }
}
