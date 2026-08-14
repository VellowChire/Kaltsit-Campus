package com.smartdigimkt.sdk.basead.p1406ui.h5template;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1324f2.C17859a;
import com.smartdigimkt.p1324f2.C17860b;
import com.smartdigimkt.p1324f2.ViewOnClickListenerC17861c;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1396r1.C18706r;
import com.smartdigimkt.p1416u2.C19021a;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1443z.AbstractC19283s;
import com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView;
import com.smartdigimkt.sdk.basead.p1406ui.CloseImageView;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebContainerView;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class WTWebViewBaseScreenATView extends BaseScreenATView {

    /* JADX INFO: renamed from: B0 */
    public static final /* synthetic */ int f69795B0 = 0;

    /* JADX INFO: renamed from: A0 */
    public WTWebContainerView f69796A0;

    public WTWebViewBaseScreenATView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: E */
    public final void mo77747E() {
        mo77773z();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: F */
    public final void mo77748F() {
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: G */
    public final void mo77749G() {
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: a */
    public final void mo77754a(List list) {
        super.mo77754a(list);
        BasePlayerView basePlayerView = this.f69050n.f70819h;
        if (basePlayerView != null) {
            basePlayerView.setVisibility(4);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: b */
    public final boolean mo77756b(int i) {
        return false;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: c */
    public final void mo77757c(int i) {
        m77751I();
        WTWebContainerView wTWebContainerView = this.f69796A0;
        if (wTWebContainerView != null) {
            wTWebContainerView.release();
        }
        super.mo77757c(i);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: d */
    public final void mo77712d() {
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_h5_template_half_screen", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: e */
    public final boolean mo77733e() {
        return false;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    public int getATViewType() {
        return 100;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    public CloseImageView getCloseView() {
        return null;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    public int getPanelViewTypeForShowEndCard() {
        return 108;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: n */
    public final void mo77761n() {
        CloseImageView closeImageView = this.f69115k0;
        if (closeImageView != null) {
            closeImageView.setVisibility(0);
            this.f69115k0.setAlpha(0.2f);
            this.f69115k0.animate().alpha(1.0f).setDuration(1000L).start();
            this.f69115k0.setOnClickListener(new ViewOnClickListenerC17861c(this));
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: r */
    public final void mo77765r() {
        AbstractC18074c abstractC18074c;
        super.mo77765r();
        WTWebContainerView wTWebContainerView = new WTWebContainerView(getContext(), this.f69039c, this.f69038b, new C17859a(this));
        this.f69796A0 = wTWebContainerView;
        C19221d c19221d = this.f69050n;
        if (c19221d != null) {
            c19221d.f70828q = wTWebContainerView;
            c19221d.f70829r = true;
            c19221d.m78202b();
        }
        Object c19021a = null;
        try {
            abstractC18074c = this.f69039c;
        } catch (Throwable unused) {
        }
        if (abstractC18074c != null) {
            ConcurrentHashMap concurrentHashMap = AbstractC19283s.f71091c;
            if (concurrentHashMap.containsKey(AbstractC19283s.m78382a(3, (C18016a) null, abstractC18074c))) {
                WTWebView wTWebView = (WTWebView) concurrentHashMap.get(AbstractC19283s.m78382a(3, (C18016a) null, this.f69039c));
                if (wTWebView != null) {
                    c19021a = wTWebView.getJsCommunicationObject();
                }
            }
            if (c19021a != null && (c19021a instanceof C19021a)) {
                ((C19021a) c19021a).f70046b = this.f69050n;
                ((C19021a) c19021a).f70045a = new C17860b(this);
            }
            if (c19021a != null || !(c19021a instanceof C19021a)) {
                m77753a(new C17633f(C4691b.f13856k, "Adx template show fail without exception:empty jsCommunication"));
                mo77757c(10);
            }
            this.f69796A0.init(c19021a);
            if (this.f69109e0 != null) {
                this.f69796A0.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.f69109e0.addView(this.f69796A0, 1);
                return;
            }
            return;
        }
        HashMap map = AbstractC19283s.f71089a;
        c19021a = new C19021a();
        if (c19021a != null) {
            ((C19021a) c19021a).f70046b = this.f69050n;
            ((C19021a) c19021a).f70045a = new C17860b(this);
        }
        if (c19021a != null) {
        }
        m77753a(new C17633f(C4691b.f13856k, "Adx template show fail without exception:empty jsCommunication"));
        mo77757c(10);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: u */
    public final void mo77768u() {
        mo77757c(9);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: y */
    public final void mo77772y() {
    }

    public WTWebViewBaseScreenATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, String str, int i, int i2) {
        super(context, c18016a, abstractC18074c, str, i, i2);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo77722a(int i) {
        super.mo77722a(i);
        WTWebContainerView wTWebContainerView = this.f69796A0;
        if (wTWebContainerView != null) {
            C18706r c18706r = this.f69051o;
            wTWebContainerView.notifyInnerAdEvent(i, c18706r != null ? c18706r.f66455f : null);
        }
    }
}
