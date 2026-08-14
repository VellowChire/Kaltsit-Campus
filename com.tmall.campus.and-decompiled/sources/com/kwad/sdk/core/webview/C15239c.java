package com.kwad.sdk.core.webview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.webview.p1133a.C15226a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15527e;
import com.kwad.sdk.utils.C15611cd;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.c */
/* JADX INFO: loaded from: classes5.dex */
public class C15239c extends WebView {
    private boolean bca;
    private C15226a bcb;

    public C15239c(Context context) {
        super(m69572co(context));
        this.bca = true;
        init();
    }

    public C15239c(Context context, AttributeSet attributeSet) {
        super(m69572co(context), attributeSet);
        this.bca = true;
        init();
    }

    public C15239c(Context context, AttributeSet attributeSet, int i) {
        super(m69572co(context), attributeSet, i);
        this.bca = true;
        init();
    }

    @RequiresApi(api = 21)
    public C15239c(Context context, AttributeSet attributeSet, int i, int i2) {
        super(m69572co(context), attributeSet, i, i2);
        this.bca = true;
        init();
    }

    public C15239c(Context context, AttributeSet attributeSet, int i, boolean z) {
        super(m69572co(context), attributeSet, i, z);
        this.bca = true;
        init();
    }

    public void setNeedHybridLoad(boolean z) {
        this.bcb.setNeedHybridLoad(z);
    }

    private void init() {
        C15611cd.m71323b(this);
        C15226a c15226a = new C15226a();
        this.bcb = c15226a;
        setWebViewClient(c15226a);
    }

    /* JADX INFO: renamed from: co */
    private static Context m69572co(Context context) {
        Context contextM71596eP = C15668m.m71596eP(context);
        if (C15668m.m71599eS(contextM71596eP)) {
            return contextM71596eP;
        }
        ((InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class)).gatherException(new IllegalArgumentException("KSApiWebView context not except--context:" + contextM71596eP.getClass().getName() + "--classloader:" + contextM71596eP.getClass().getClassLoader() + "--context2:" + C15668m.m71596eP(ServiceProvider.m70651Ud()).getClass().getName()));
        return C15668m.m71596eP(ServiceProvider.m70651Ud());
    }

    public void setEnableDestroy(boolean z) {
        this.bca = z;
    }

    @Override // android.webkit.WebView
    public void destroy() {
        if (this.bca) {
            release();
        }
    }

    public final void release() {
        try {
            ViewParent parent = getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this);
            }
            removeAllViews();
            super.destroy();
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }
}
