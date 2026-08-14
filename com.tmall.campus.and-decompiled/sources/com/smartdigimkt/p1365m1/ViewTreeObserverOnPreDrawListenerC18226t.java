package com.smartdigimkt.p1365m1;

import android.view.ViewTreeObserver;
import com.smartdigimkt.p1396r1.C18696p3;
import com.smartdigimkt.p1396r1.InterfaceC18731u3;
import com.smartdigimkt.sdk.basead.mraid.MraidWebView;

/* JADX INFO: renamed from: com.smartdigimkt.m1.t */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewTreeObserverOnPreDrawListenerC18226t implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MraidWebView f67667a;

    public ViewTreeObserverOnPreDrawListenerC18226t(MraidWebView mraidWebView) {
        this.f67667a = mraidWebView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        InterfaceC18731u3 interfaceC18731u3;
        try {
            MraidWebView mraidWebView = this.f67667a;
            if (!mraidWebView.f68989p) {
                mraidWebView.getViewTreeObserver().removeOnPreDrawListener(this);
                MraidWebView mraidWebView2 = this.f67667a;
                mraidWebView2.f68989p = true;
                int[] iArr = new int[2];
                mraidWebView2.getLocationInWindow(iArr);
                AbstractC18210d.m77274a(this.f67667a, iArr[0], iArr[1]);
                MraidWebView mraidWebView3 = this.f67667a;
                AbstractC18210d.m77275a(mraidWebView3, iArr[0], iArr[1], mraidWebView3.getWidth(), this.f67667a.getHeight());
                MraidWebView.m77709a(this.f67667a);
                MraidWebView mraidWebView4 = this.f67667a;
                if (mraidWebView4.f68991r) {
                    MraidWebView.m77710b(mraidWebView4);
                }
                AbstractC18213g abstractC18213g = this.f67667a.f68988o;
                if (abstractC18213g != null && (interfaceC18731u3 = ((C18696p3) abstractC18213g).f68677a.f69301g) != null) {
                    interfaceC18731u3.mo77554c();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }
}
