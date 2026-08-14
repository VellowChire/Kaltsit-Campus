package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.beizi.fusion.AbstractC6093bl;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.C6310jf;
import com.beizi.fusion.InterfaceC6309je;
import com.beizi.fusion.InterfaceC6338kf;
import com.beizi.fusion.InterfaceC6518qb;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeCarouselView2 extends ScopeViewGroup implements InterfaceC6518qb {

    /* JADX INFO: renamed from: n */
    private static final int f22931n = C5985R.id.scope_animator_tag;

    /* JADX INFO: renamed from: e */
    private final List f22932e;

    /* JADX INFO: renamed from: f */
    private int f22933f;

    /* JADX INFO: renamed from: g */
    private long f22934g;

    /* JADX INFO: renamed from: h */
    private final long f22935h;

    /* JADX INFO: renamed from: i */
    private boolean f22936i;

    /* JADX INFO: renamed from: j */
    private final HandlerC6036e f22937j;

    /* JADX INFO: renamed from: k */
    private final C6310jf f22938k;

    /* JADX INFO: renamed from: l */
    private int f22939l;

    /* JADX INFO: renamed from: m */
    private final AbstractC6093bl f22940m;

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeCarouselView2$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6032a extends AbstractC6093bl {
        public C6032a(long j, long j2) {
            super(j, j2);
        }

        @Override // com.beizi.fusion.AbstractC6093bl
        /* JADX INFO: renamed from: a */
        public void mo19589a(long j) {
            ScopeCarouselView2.m19713b(ScopeCarouselView2.this, 1000);
            C6310jf c6310jf = ScopeCarouselView2.this.f22938k;
            InterfaceC6338kf.a aVar = InterfaceC6338kf.a.VIDEO_PROCESS;
            ScopeCarouselView2 scopeCarouselView2 = ScopeCarouselView2.this;
            c6310jf.m22421a(aVar, scopeCarouselView2, Integer.valueOf(scopeCarouselView2.f22939l));
        }

        @Override // com.beizi.fusion.AbstractC6093bl
        /* JADX INFO: renamed from: c */
        public void mo19590c() {
            ScopeCarouselView2.this.f22939l = 0;
        }

        @Override // com.beizi.fusion.AbstractC6093bl
        /* JADX INFO: renamed from: d */
        public void mo19591d() {
            ScopeCarouselView2.this.f22939l = 0;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeCarouselView2$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC6033b implements View.OnClickListener {
        public ViewOnClickListenerC6033b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ScopeCarouselView2.this.nextCarousel();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeCarouselView2$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6034c implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f22943a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ View f22944b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ View f22945c;

        public C6034c(int i, View view, View view2) {
            this.f22943a = i;
            this.f22944b = view;
            this.f22945c = view2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ScopeCarouselView2.this.f22933f = this.f22943a;
            ScopeCarouselView2.this.m19726f();
            ScopeCarouselView2.this.m19711a(this.f22944b);
            ScopeCarouselView2.this.m19711a(this.f22945c);
            if (ScopeCarouselView2.this.f22936i) {
                ScopeCarouselView2.this.startCarousel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeCarouselView2$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6035d implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f22947a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ View f22948b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ View f22949c;

        public C6035d(int i, View view, View view2) {
            this.f22947a = i;
            this.f22948b = view;
            this.f22949c = view2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ScopeCarouselView2.this.f22933f = this.f22947a;
            ScopeCarouselView2.this.m19726f();
            ScopeCarouselView2.this.m19711a(this.f22948b);
            ScopeCarouselView2.this.m19711a(this.f22949c);
            if (ScopeCarouselView2.this.f22936i) {
                ScopeCarouselView2.this.m19723e();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeCarouselView2$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class HandlerC6036e extends Handler {

        /* JADX INFO: renamed from: a */
        private final WeakReference f22951a;

        public HandlerC6036e(WeakReference weakReference) {
            super(Looper.getMainLooper());
            this.f22951a = weakReference;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            ScopeCarouselView2 scopeCarouselView2 = (ScopeCarouselView2) this.f22951a.get();
            if (scopeCarouselView2 == null || scopeCarouselView2.f22932e.isEmpty()) {
                removeCallbacksAndMessages(null);
            } else if (message.what == 1001) {
                scopeCarouselView2.m19708a();
            }
        }
    }

    public ScopeCarouselView2(Context context) {
        super(context);
        this.f22932e = new ArrayList();
        this.f22933f = 0;
        this.f22934g = C3774b.f5560a;
        this.f22935h = 500L;
        this.f22936i = false;
        this.f22937j = new HandlerC6036e(new WeakReference(this));
        this.f22938k = new C6310jf();
        this.f22939l = 0;
        this.f22940m = new C6032a(100000L, 1000L);
        m19715b();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m19713b(ScopeCarouselView2 scopeCarouselView2, int i) {
        int i2 = scopeCarouselView2.f22939l + i;
        scopeCarouselView2.f22939l = i2;
        return i2;
    }

    private View getCurrentView() {
        int i;
        if (this.f22932e.isEmpty() || (i = this.f22933f) < 0 || i >= this.f22932e.size()) {
            return null;
        }
        return (View) this.f22932e.get(this.f22933f);
    }

    @Override // com.beizi.fusion.InterfaceC6518qb
    public synchronized void addCarouseItemView(View view) {
        if (view != null) {
            if (!this.f22932e.contains(view)) {
                view.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                view.setDrawingCacheEnabled(true);
                view.setVisibility(4);
                this.f22932e.add(view);
                addView(view);
                if (this.f22932e.size() == 1) {
                    post(new Runnable() { // from class: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeCarouselView2$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m19718c();
                        }
                    });
                }
            }
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void bindRenderModel(RenderModel renderModel) {
        super.bindRenderModel(renderModel);
        if (renderModel.getViewModel() == null || renderModel.getViewModel().getScrollInterval() <= 0) {
            return;
        }
        this.f22934g = renderModel.getViewModel().getScrollInterval();
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void fillContent(InterfaceC6309je.a aVar) {
        aVar.mo20500b(this.f23048b.getId());
    }

    @Override // com.beizi.fusion.InterfaceC6518qb
    public void nextCarousel() {
        int i = this.f22933f + 1;
        if (i >= this.f22932e.size()) {
            i = 0;
        }
        m19709a(i);
        m19723e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f22936i = false;
        this.f22937j.removeCallbacksAndMessages(null);
        for (View view : this.f22932e) {
            m19719c(view);
            m19711a(view);
        }
        setDrawingCacheEnabled(false);
        setChildrenDrawingCacheEnabled(false);
        this.f22932e.clear();
        removeAllViews();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f22932e.size() > 0) {
            post(new Runnable() { // from class: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeCarouselView2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m19726f();
                }
            });
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void onViewPause(boolean z) {
        super.onViewPause(z);
        this.f22938k.m22422b();
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void onViewResume(boolean z) {
        super.onViewResume(z);
        this.f22938k.mo21044a();
    }

    @Override // com.beizi.fusion.InterfaceC6518qb
    public synchronized void pauseCarousel() {
        if (!this.f22936i) {
            this.f22940m.m20236e();
            return;
        }
        this.f22936i = false;
        this.f22937j.removeMessages(1001);
        Iterator it = this.f22932e.iterator();
        while (it.hasNext()) {
            m19719c((View) it.next());
        }
        m19726f();
        this.f22940m.m20236e();
    }

    @Override // com.beizi.fusion.InterfaceC6518qb
    public void registerAsVideoObserver(InterfaceC6338kf interfaceC6338kf) {
        C6310jf c6310jf = this.f22938k;
        if (c6310jf != null) {
            c6310jf.mo21045a(interfaceC6338kf);
        }
    }

    /* JADX INFO: renamed from: seekToItemPosition, reason: merged with bridge method [inline-methods] */
    public void m19709a(final int i) {
        if (this.f22932e.isEmpty() || i < 0 || i >= this.f22932e.size() || this.f22933f == i) {
            return;
        }
        if (getWidth() == 0 || getHeight() == 0) {
            post(new Runnable() { // from class: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeCarouselView2$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m19709a(i);
                }
            });
            return;
        }
        pauseCarousel();
        View currentView = getCurrentView();
        View view = (View) this.f22932e.get(i);
        if (currentView == null || view == null) {
            return;
        }
        m19716b(view);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(currentView, "translationX", 0.0f, -getWidth());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", getWidth(), 0.0f);
        m19710a(objectAnimatorOfFloat, currentView);
        m19710a(objectAnimatorOfFloat2, view);
        objectAnimatorOfFloat2.addListener(new C6034c(i, currentView, view));
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat2.start();
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void setExpressRoot(ScopeExpressContainer scopeExpressContainer) {
        super.setExpressRoot(scopeExpressContainer);
        ScopeExpressContainer.C6040d.m19754a(scopeExpressContainer, (InterfaceC6518qb) this);
    }

    @Override // com.beizi.fusion.InterfaceC6518qb
    public synchronized void startCarousel() {
        try {
            AbstractC6093bl abstractC6093bl = this.f22940m;
            if (abstractC6093bl != null) {
                if (abstractC6093bl.m20235b()) {
                    this.f22940m.m20237f();
                } else {
                    this.f22940m.m20238g();
                }
            }
            if (this.f22932e.size() >= 2 && !this.f22936i) {
                if (getWidth() != 0 && getHeight() != 0) {
                    this.f22936i = true;
                    m19723e();
                    return;
                }
                post(new Runnable() { // from class: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeCarouselView2$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m19721d();
                    }
                });
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void m19721d() {
        this.f22936i = true;
        m19723e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m19723e() {
        this.f22937j.removeMessages(1001);
        this.f22937j.sendEmptyMessageDelayed(1001, this.f22934g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m19726f() {
        if (this.f22932e.isEmpty() || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        int i = 0;
        while (i < this.f22932e.size()) {
            View view = (View) this.f22932e.get(i);
            if (view != null) {
                m19719c(view);
                m19711a(view);
                view.setTranslationX(0.0f);
                view.setVisibility(i == this.f22933f ? 0 : 4);
                view.invalidate();
            }
            i++;
        }
        invalidate();
    }

    /* JADX INFO: renamed from: b */
    private void m19715b() {
        setWillNotDraw(false);
        setDrawingCacheEnabled(true);
        setDrawingCacheQuality(1048576);
        setChildrenDrawingCacheEnabled(true);
        setOnClickListener(new ViewOnClickListenerC6033b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m19718c() {
        this.f22933f = 0;
        m19726f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19708a() {
        if (this.f22932e.size() < 2 || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        int size = (this.f22933f + 1) % this.f22932e.size();
        View currentView = getCurrentView();
        View view = (View) this.f22932e.get(size);
        if (currentView == null || view == null) {
            return;
        }
        m19716b(view);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(currentView, "translationX", 0.0f, -getWidth());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", getWidth(), 0.0f);
        m19710a(objectAnimatorOfFloat, currentView);
        m19710a(objectAnimatorOfFloat2, view);
        objectAnimatorOfFloat2.addListener(new C6035d(size, currentView, view));
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat2.start();
    }

    /* JADX INFO: renamed from: c */
    private void m19719c(View view) {
        if (view == null) {
            return;
        }
        Object tag = view.getTag(f22931n);
        if (tag instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) tag;
            if (valueAnimator.isRunning()) {
                valueAnimator.end();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m19716b(View view) {
        if (view == null || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        m19719c(view);
        view.setTranslationX(getWidth());
        view.setVisibility(0);
        if (view.getMeasuredWidth() <= 0 || view.getMeasuredHeight() <= 0) {
            try {
                view.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
                view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            } catch (Exception unused) {
            }
        }
        view.invalidate();
    }

    public ScopeCarouselView2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22932e = new ArrayList();
        this.f22933f = 0;
        this.f22934g = C3774b.f5560a;
        this.f22935h = 500L;
        this.f22936i = false;
        this.f22937j = new HandlerC6036e(new WeakReference(this));
        this.f22938k = new C6310jf();
        this.f22939l = 0;
        this.f22940m = new C6032a(100000L, 1000L);
        m19715b();
    }

    /* JADX INFO: renamed from: a */
    private void m19710a(ObjectAnimator objectAnimator, View view) {
        if (objectAnimator == null || view == null) {
            return;
        }
        objectAnimator.setDuration(500L);
        objectAnimator.setTarget(view);
        view.setTag(f22931n, objectAnimator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19711a(View view) {
        if (view == null) {
            return;
        }
        view.setTag(f22931n, null);
    }

    public ScopeCarouselView2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22932e = new ArrayList();
        this.f22933f = 0;
        this.f22934g = C3774b.f5560a;
        this.f22935h = 500L;
        this.f22936i = false;
        this.f22937j = new HandlerC6036e(new WeakReference(this));
        this.f22938k = new C6310jf();
        this.f22939l = 0;
        this.f22940m = new C6032a(100000L, 1000L);
        m19715b();
    }
}
