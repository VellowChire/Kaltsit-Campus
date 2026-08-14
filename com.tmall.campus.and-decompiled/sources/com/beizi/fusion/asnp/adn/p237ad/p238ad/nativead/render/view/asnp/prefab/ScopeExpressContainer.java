package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beizi.fusion.AbstractC6138da;
import com.beizi.fusion.C6252hc;
import com.beizi.fusion.InterfaceC6227gf;
import com.beizi.fusion.InterfaceC6280ic;
import com.beizi.fusion.InterfaceC6309je;
import com.beizi.fusion.InterfaceC6338kf;
import com.beizi.fusion.InterfaceC6366lf;
import com.beizi.fusion.InterfaceC6518qb;
import com.beizi.fusion.InterfaceC6604te;
import com.beizi.fusion.InterfaceC6685wb;
import com.beizi.fusion.InterfaceC6757xa;
import com.beizi.fusion.InterfaceC6813za;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.ReportModel3;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeVideoView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeExpressContainer extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private final C6252hc f22952a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6366lf f22953b;

    /* JADX INFO: renamed from: c */
    private final C6041e f22954c;

    /* JADX INFO: renamed from: d */
    private final ViewTreeObserver.OnGlobalLayoutListener f22955d;

    /* JADX INFO: renamed from: e */
    private final ViewTreeObserver.OnScrollChangedListener f22956e;

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeExpressContainer$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewTreeObserverOnGlobalLayoutListenerC6037a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC6037a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ScopeExpressContainer.this.m19735b();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeExpressContainer$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewTreeObserverOnScrollChangedListenerC6038b implements ViewTreeObserver.OnScrollChangedListener {
        public ViewTreeObserverOnScrollChangedListenerC6038b() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            ScopeExpressContainer.this.m19735b();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeExpressContainer$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6039c implements InterfaceC6280ic {

        /* JADX INFO: renamed from: a */
        private final InterfaceC6280ic f22959a;

        public /* synthetic */ C6039c(ScopeExpressContainer scopeExpressContainer, InterfaceC6280ic interfaceC6280ic, ViewTreeObserverOnGlobalLayoutListenerC6037a viewTreeObserverOnGlobalLayoutListenerC6037a) {
            this(interfaceC6280ic);
        }

        @Override // com.beizi.fusion.InterfaceC6280ic
        /* JADX INFO: renamed from: b */
        public void mo19745b(InterfaceC6813za interfaceC6813za, View view) {
            if (this.f22959a == null || ScopeExpressContainer.this.f22954c == null) {
                return;
            }
            if (ScopeExpressContainer.this.f22954c.f22964d == null) {
                this.f22959a.mo19745b(interfaceC6813za, view);
            } else if (ScopeExpressContainer.this.f22954c.f22964d.alreadyPlay()) {
                this.f22959a.mo19745b(interfaceC6813za, view);
            }
        }

        @Override // com.beizi.fusion.InterfaceC6280ic
        /* JADX INFO: renamed from: c */
        public void mo19746c(InterfaceC6813za interfaceC6813za, View view) {
            ScopeExpressContainer.this.m19740d(true);
            InterfaceC6280ic interfaceC6280ic = this.f22959a;
            if (interfaceC6280ic != null) {
                interfaceC6280ic.mo19746c(interfaceC6813za, view);
            }
        }

        private C6039c(InterfaceC6280ic interfaceC6280ic) {
            this.f22959a = interfaceC6280ic;
        }

        @Override // com.beizi.fusion.InterfaceC5998ab
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo19479a(C6252hc c6252hc) {
            this.f22959a.mo19479a(c6252hc);
        }

        @Override // com.beizi.fusion.InterfaceC6280ic
        /* JADX INFO: renamed from: a */
        public void mo19742a(View view) {
            ScopeExpressContainer.this.m19739c(true);
            InterfaceC6280ic interfaceC6280ic = this.f22959a;
            if (interfaceC6280ic != null) {
                interfaceC6280ic.mo19742a(view);
            }
        }

        @Override // com.beizi.fusion.InterfaceC6280ic
        /* JADX INFO: renamed from: b */
        public void mo19744b(View view) {
            InterfaceC6280ic interfaceC6280ic = this.f22959a;
            if (interfaceC6280ic != null) {
                interfaceC6280ic.mo19744b(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeExpressContainer$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class C6041e {

        /* JADX INFO: renamed from: a */
        private ViewGroup f22961a;

        /* JADX INFO: renamed from: b */
        private InterfaceC6685wb f22962b;

        /* JADX INFO: renamed from: c */
        private String f22963c;

        /* JADX INFO: renamed from: d */
        private ScopeVideoView f22964d;

        /* JADX INFO: renamed from: e */
        private InterfaceC6518qb f22965e;

        /* JADX INFO: renamed from: f */
        private final List f22966f;

        /* JADX INFO: renamed from: g */
        private final List f22967g;

        public /* synthetic */ C6041e(ViewTreeObserverOnGlobalLayoutListenerC6037a viewTreeObserverOnGlobalLayoutListenerC6037a) {
            this();
        }

        private C6041e() {
            this.f22966f = new ArrayList();
            this.f22967g = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m19773a() {
            this.f22963c = "";
            this.f22964d = null;
            this.f22965e = null;
            this.f22961a = null;
            this.f22966f.clear();
            this.f22967g.clear();
        }
    }

    public ScopeExpressContainer(@NonNull Context context) {
        super(context.getApplicationContext());
        this.f22955d = new ViewTreeObserverOnGlobalLayoutListenerC6037a();
        this.f22956e = new ViewTreeObserverOnScrollChangedListenerC6038b();
        this.f22952a = new C6252hc(this);
        this.f22953b = InterfaceC6366lf.a.m22733a();
        m19728a();
        this.f22954c = new C6041e(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m19740d(boolean z) {
        if (getChildCount() > 0) {
            for (int i = 0; i < getChildCount(); i++) {
                KeyEvent.Callback childAt = getChildAt(i);
                if (childAt instanceof InterfaceC6309je) {
                    ((InterfaceC6309je) childAt).onViewResume(z);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC6366lf getViewRecorder() {
        return this.f22953b;
    }

    public InterfaceC6757xa getMonitor() {
        return this.f22952a;
    }

    public void onActivityPause() {
        this.f22952a.m21815b();
        m19739c(false);
    }

    public void onActivityResume() {
        this.f22952a.mo21044a();
        m19740d(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f22952a.mo21044a();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        viewTreeObserver.addOnScrollChangedListener(this.f22956e);
        viewTreeObserver.addOnGlobalLayoutListener(this.f22955d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f22952a.m21815b();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        viewTreeObserver.removeOnScrollChangedListener(this.f22956e);
        viewTreeObserver.removeOnGlobalLayoutListener(this.f22955d);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f22953b.mo20786a(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void onViewDestroy() {
        if (getChildCount() > 0) {
            for (int i = 0; i < getChildCount(); i++) {
                KeyEvent.Callback childAt = getChildAt(i);
                if (childAt instanceof InterfaceC6309je) {
                    ((InterfaceC6309je) childAt).onViewDestroy();
                }
            }
        }
        C6041e c6041e = this.f22954c;
        if (c6041e != null) {
            c6041e.m19773a();
        }
    }

    public void removeFromParent() {
        C6040d.m19748a((View) this);
    }

    public <C extends AbstractC6138da> void setVideoConfig(C c) {
        if (this.f22954c.f22964d == null || c == null) {
            return;
        }
        this.f22954c.f22964d.setMediaConfig(c.m20685e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m19739c(boolean z) {
        if (getChildCount() > 0) {
            for (int i = 0; i < getChildCount(); i++) {
                KeyEvent.Callback childAt = getChildAt(i);
                if (childAt instanceof InterfaceC6309je) {
                    ((InterfaceC6309je) childAt).onViewPause(z);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeExpressContainer$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class C6040d {
        /* JADX INFO: renamed from: a */
        public static void m19748a(View view) {
            if (view != null) {
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(view);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC6685wb m19758b(ScopeExpressContainer scopeExpressContainer) {
            if (scopeExpressContainer == null || scopeExpressContainer.f22954c == null) {
                return null;
            }
            return scopeExpressContainer.f22954c.f22962b;
        }

        /* JADX INFO: renamed from: c */
        public static List m19759c(ScopeExpressContainer scopeExpressContainer) {
            return (scopeExpressContainer == null || scopeExpressContainer.f22954c == null) ? new ArrayList() : scopeExpressContainer.f22954c.f22966f;
        }

        /* JADX INFO: renamed from: d */
        public static List m19760d(ScopeExpressContainer scopeExpressContainer) {
            return (scopeExpressContainer == null || scopeExpressContainer.f22954c == null) ? new ArrayList() : scopeExpressContainer.f22954c.f22967g;
        }

        /* JADX INFO: renamed from: e */
        public static ScopeVideoView m19761e(ScopeExpressContainer scopeExpressContainer) {
            if (scopeExpressContainer == null || scopeExpressContainer.f22954c == null) {
                return null;
            }
            return scopeExpressContainer.f22954c.f22964d;
        }

        /* JADX INFO: renamed from: f */
        public static InterfaceC6366lf m19762f(ScopeExpressContainer scopeExpressContainer) {
            return scopeExpressContainer.getViewRecorder();
        }

        /* JADX INFO: renamed from: g */
        public static ViewGroup m19763g(ScopeExpressContainer scopeExpressContainer) {
            if (scopeExpressContainer == null || scopeExpressContainer.f22954c == null) {
                return null;
            }
            return scopeExpressContainer.f22954c.f22961a;
        }

        /* JADX INFO: renamed from: h */
        public static void m19764h(ScopeExpressContainer scopeExpressContainer) {
            if (scopeExpressContainer == null || scopeExpressContainer.f22954c == null || scopeExpressContainer.f22954c.f22965e == null) {
                return;
            }
            scopeExpressContainer.f22954c.f22965e.pauseCarousel();
        }

        /* JADX INFO: renamed from: i */
        public static void m19765i(ScopeExpressContainer scopeExpressContainer) {
            if (scopeExpressContainer == null || scopeExpressContainer.f22954c == null || scopeExpressContainer.f22954c.f22965e == null) {
                return;
            }
            scopeExpressContainer.f22954c.f22965e.startCarousel();
        }

        /* JADX INFO: renamed from: j */
        public static void m19766j(ScopeExpressContainer scopeExpressContainer) {
            if (scopeExpressContainer == null || scopeExpressContainer.f22954c == null || scopeExpressContainer.f22954c.f22965e == null) {
                return;
            }
            scopeExpressContainer.f22954c.f22965e.nextCarousel();
        }

        /* JADX INFO: renamed from: a */
        public static void m19752a(ScopeExpressContainer scopeExpressContainer, ReportModel3 reportModel3, InterfaceC6280ic interfaceC6280ic, InterfaceC6338kf interfaceC6338kf) {
            if (scopeExpressContainer != null) {
                scopeExpressContainer.mo19741a(reportModel3, interfaceC6280ic, interfaceC6338kf);
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m19751a(ScopeExpressContainer scopeExpressContainer, ScopeVideoView scopeVideoView) {
            if (scopeExpressContainer == null || scopeExpressContainer.f22954c == null || scopeVideoView == null) {
                return;
            }
            scopeExpressContainer.f22954c.f22964d = scopeVideoView;
        }

        /* JADX INFO: renamed from: a */
        public static void m19754a(ScopeExpressContainer scopeExpressContainer, InterfaceC6518qb interfaceC6518qb) {
            if (scopeExpressContainer == null || scopeExpressContainer.f22954c == null || interfaceC6518qb == null) {
                return;
            }
            scopeExpressContainer.f22954c.f22965e = interfaceC6518qb;
        }

        /* JADX INFO: renamed from: a */
        public static void m19750a(ScopeExpressContainer scopeExpressContainer, ViewGroup viewGroup) {
            if (scopeExpressContainer == null || scopeExpressContainer.f22954c == null || viewGroup == null) {
                return;
            }
            scopeExpressContainer.f22954c.f22961a = viewGroup;
        }

        /* JADX INFO: renamed from: a */
        public static void m19757a(ScopeExpressContainer scopeExpressContainer, String str) {
            if (scopeExpressContainer == null || scopeExpressContainer.f22954c == null) {
                return;
            }
            scopeExpressContainer.f22954c.f22963c = str;
        }

        /* JADX INFO: renamed from: a */
        public static String m19747a(ScopeExpressContainer scopeExpressContainer) {
            if (scopeExpressContainer != null && scopeExpressContainer.f22954c != null) {
                return scopeExpressContainer.f22954c.f22963c;
            }
            return "";
        }

        /* JADX INFO: renamed from: a */
        public static void m19749a(ScopeExpressContainer scopeExpressContainer, View view) {
            if (scopeExpressContainer == null || scopeExpressContainer.f22954c == null) {
                return;
            }
            scopeExpressContainer.m19729a(view);
        }

        /* JADX INFO: renamed from: a */
        public static void m19756a(ScopeExpressContainer scopeExpressContainer, InterfaceC6685wb interfaceC6685wb) {
            if (scopeExpressContainer == null || scopeExpressContainer.f22954c == null) {
                return;
            }
            scopeExpressContainer.f22954c.f22962b = interfaceC6685wb;
        }

        /* JADX INFO: renamed from: a */
        public static void m19755a(ScopeExpressContainer scopeExpressContainer, InterfaceC6604te interfaceC6604te) {
            if (scopeExpressContainer == null || scopeExpressContainer.f22954c == null) {
                return;
            }
            scopeExpressContainer.f22954c.f22966f.add(interfaceC6604te);
        }

        /* JADX INFO: renamed from: a */
        public static void m19753a(ScopeExpressContainer scopeExpressContainer, InterfaceC6227gf interfaceC6227gf) {
            if (scopeExpressContainer == null || scopeExpressContainer.f22954c == null) {
                return;
            }
            scopeExpressContainer.f22954c.f22967g.add(interfaceC6227gf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m19735b() {
        boolean z = false;
        if (!isShown()) {
            m19737b(false);
            return;
        }
        Rect rect = new Rect();
        if (getLocalVisibleRect(rect) && rect.width() > 0 && rect.height() > 0) {
            z = true;
        }
        m19737b(z);
    }

    /* JADX INFO: renamed from: a */
    public void mo19741a(ReportModel3 reportModel3, InterfaceC6280ic interfaceC6280ic, InterfaceC6338kf interfaceC6338kf) {
        this.f22952a.m21812a(reportModel3);
        this.f22952a.mo21045a((InterfaceC6280ic) new C6039c(this, interfaceC6280ic, null));
        if (this.f22954c.f22964d != null) {
            this.f22954c.f22964d.registerVideoObserver(interfaceC6338kf);
        }
        if (this.f22954c.f22965e != null) {
            this.f22954c.f22965e.registerAsVideoObserver(interfaceC6338kf);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m19728a() {
        getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeExpressContainer$$ExternalSyntheticLambda0
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                this.f$0.m19733a(z);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private void m19737b(boolean z) {
        if (z) {
            m19740d(true);
            this.f22952a.mo21044a();
        } else {
            m19739c(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m19733a(boolean z) {
        if (z) {
            onActivityResume();
        } else {
            onActivityPause();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19729a(View view) {
        if (this.f22954c.f22965e != null) {
            this.f22954c.f22965e.addCarouseItemView(view);
        }
    }

    public ScopeExpressContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context.getApplicationContext(), attributeSet);
        this.f22955d = new ViewTreeObserverOnGlobalLayoutListenerC6037a();
        this.f22956e = new ViewTreeObserverOnScrollChangedListenerC6038b();
        this.f22952a = new C6252hc(this);
        this.f22953b = InterfaceC6366lf.a.m22733a();
        m19728a();
        this.f22954c = new C6041e(null);
    }

    public ScopeExpressContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context.getApplicationContext(), attributeSet, i);
        this.f22955d = new ViewTreeObserverOnGlobalLayoutListenerC6037a();
        this.f22956e = new ViewTreeObserverOnScrollChangedListenerC6038b();
        this.f22952a = new C6252hc(this);
        this.f22953b = InterfaceC6366lf.a.m22733a();
        m19728a();
        this.f22954c = new C6041e(null);
    }

    public ScopeExpressContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context.getApplicationContext(), attributeSet, i, i2);
        this.f22955d = new ViewTreeObserverOnGlobalLayoutListenerC6037a();
        this.f22956e = new ViewTreeObserverOnScrollChangedListenerC6038b();
        this.f22952a = new C6252hc(this);
        this.f22953b = InterfaceC6366lf.a.m22733a();
        m19728a();
        this.f22954c = new C6041e(null);
    }
}
