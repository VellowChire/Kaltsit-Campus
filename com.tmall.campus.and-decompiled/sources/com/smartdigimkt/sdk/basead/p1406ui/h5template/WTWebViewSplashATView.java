package com.smartdigimkt.sdk.basead.p1406ui.h5template;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1324f2.C17863e;
import com.smartdigimkt.p1324f2.C17864f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1396r1.C18706r;
import com.smartdigimkt.p1422v2.C19103a;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1443z.AbstractC19283s;
import com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebContainerView;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class WTWebViewSplashATView extends BaseSdkSplashATView {

    /* JADX INFO: renamed from: j0 */
    public static final /* synthetic */ int f69797j0 = 0;

    /* JADX INFO: renamed from: i0 */
    public WTWebContainerView f69798i0;

    public WTWebViewSplashATView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView, com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView, com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo77722a(int i) {
        super.mo77722a(i);
        WTWebContainerView wTWebContainerView = this.f69798i0;
        if (wTWebContainerView != null) {
            C18706r c18706r = this.f69051o;
            wTWebContainerView.notifyInnerAdEvent(i, c18706r != null ? c18706r.f66455f : null);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: d */
    public final void mo77712d() {
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_h5_template_splash", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        mo77775n();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView, com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    public void destroy() {
        super.destroy();
        WTWebContainerView wTWebContainerView = this.f69798i0;
        if (wTWebContainerView != null) {
            wTWebContainerView.release();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView, com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    public int getATViewType() {
        return 100;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView
    /* JADX INFO: renamed from: n */
    public final void mo77775n() {
        AbstractC18074c abstractC18074c;
        super.mo77775n();
        WTWebContainerView wTWebContainerView = new WTWebContainerView(getContext(), this.f69039c, this.f69038b, new C17863e(this));
        this.f69798i0 = wTWebContainerView;
        C19221d c19221d = this.f69050n;
        if (c19221d != null) {
            c19221d.f70828q = wTWebContainerView;
        }
        Object c19103a = null;
        try {
            abstractC18074c = this.f69039c;
        } catch (Throwable unused) {
        }
        if (abstractC18074c != null) {
            ConcurrentHashMap concurrentHashMap = AbstractC19283s.f71091c;
            if (concurrentHashMap.containsKey(AbstractC19283s.m78382a(3, (C18016a) null, abstractC18074c))) {
                WTWebView wTWebView = (WTWebView) concurrentHashMap.get(AbstractC19283s.m78382a(3, (C18016a) null, this.f69039c));
                if (wTWebView != null) {
                    c19103a = wTWebView.getJsCommunicationObject();
                }
            }
            if (c19103a != null && (c19103a instanceof C19103a)) {
                ((C19103a) c19103a).f70046b = this.f69050n;
                ((C19103a) c19103a).f70045a = new C17864f(this);
            }
            if (c19103a != null || !(c19103a instanceof C19103a)) {
                m77781a(new C17633f(C4691b.f13856k, "Adx template show fail without exception:empty jsCommunication"));
                mo77742a(10, true);
            } else {
                this.f69798i0.init(c19103a);
                this.f69798i0.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                addView(this.f69798i0, 1);
                return;
            }
        }
        HashMap map = AbstractC19283s.f71089a;
        c19103a = new C19103a();
        if (c19103a != null) {
            ((C19103a) c19103a).f70046b = this.f69050n;
            ((C19103a) c19103a).f70045a = new C17864f(this);
        }
        if (c19103a != null) {
        }
        m77781a(new C17633f(C4691b.f13856k, "Adx template show fail without exception:empty jsCommunication"));
        mo77742a(10, true);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView
    public boolean needShowSplashEndCard() {
        return false;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView
    /* JADX INFO: renamed from: o */
    public final void mo77714o() {
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView
    /* JADX INFO: renamed from: p */
    public final void mo77715p() {
    }

    public WTWebViewSplashATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, InterfaceC18164a interfaceC18164a) {
        super(context, c18016a, abstractC18074c, interfaceC18164a);
    }
}
