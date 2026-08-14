package com.smartdigimkt.sdk.basead.webtemplet;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1403s2.AbstractC18863y;
import com.smartdigimkt.p1403s2.C18847i;
import com.smartdigimkt.p1403s2.C18848j;
import com.smartdigimkt.p1403s2.C18850l;
import com.smartdigimkt.p1403s2.InterfaceC18849k;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1443z.AbstractC19283s;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class WTWebContainerView extends FrameLayout {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f69890g = 0;

    /* JADX INFO: renamed from: a */
    public final AbstractC18074c f69891a;

    /* JADX INFO: renamed from: b */
    public final C18016a f69892b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18849k f69893c;

    /* JADX INFO: renamed from: d */
    public WTWebView f69894d;

    /* JADX INFO: renamed from: e */
    public final List f69895e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f69896f;

    public WTWebContainerView(@NonNull Context context) {
        super(context);
        this.f69895e = Collections.synchronizedList(new ArrayList());
        this.f69896f = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m77856a(WTWebView wTWebView) {
        if (this.f69894d == null) {
            if (wTWebView != null) {
                this.f69894d = wTWebView;
            } else {
                this.f69894d = (WTWebView) AbstractC19283s.f71091c.remove(AbstractC19283s.m78382a(3, (C18016a) null, this.f69891a));
            }
        }
        if (this.f69894d != null) {
            this.f69896f = true;
            synchronized (this.f69895e) {
                try {
                    if (!this.f69895e.isEmpty()) {
                        for (C18850l c18850l : this.f69895e) {
                            notifyInnerAdEvent(c18850l.f68844a, c18850l.f68845b);
                        }
                        this.f69895e.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f69894d.prepare(new C18848j(this));
            this.f69894d.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            addView(this.f69894d);
        }
    }

    public Object getJsCommunicationObject() {
        WTWebView wTWebView = this.f69894d;
        if (wTWebView != null) {
            return wTWebView.getJsCommunicationObject();
        }
        return null;
    }

    public void init(Object obj) {
        WTWebView wTWebView = (WTWebView) AbstractC19283s.f71091c.remove(AbstractC19283s.m78382a(3, (C18016a) null, this.f69891a));
        if (wTWebView != null) {
            m77856a(wTWebView);
            return;
        }
        String strM78390c = AbstractC19283s.m78390c(this.f69891a);
        String strM78382a = AbstractC19283s.m78382a(3, (C18016a) null, this.f69891a);
        try {
            this.f69894d = new WTWebView(C19229g.m78213f().m78225d());
            String string = new File(strM78390c).toURI().toString();
            WTWebView wTWebView2 = this.f69894d;
            AbstractC18863y.m77601a(2, this.f69892b, this.f69891a, new C18847i(this), wTWebView2, obj, strM78382a, string);
        } catch (Throwable th) {
            InterfaceC18849k interfaceC18849k = this.f69893c;
            if (interfaceC18849k != null) {
                interfaceC18849k.mo76834a(new C17633f(C4691b.f13847b, "wtWebView create fail with " + th.getMessage()));
            }
        }
    }

    public void notifyInnerAdEvent(int i, Map<String, Object> map) {
        if (!this.f69896f) {
            synchronized (this.f69895e) {
                this.f69895e.add(new C18850l(i, map));
            }
        } else {
            WTWebView wTWebView = this.f69894d;
            if (wTWebView != null) {
                wTWebView.notifyInnerAdEvent(i, map);
            }
        }
    }

    public void release() {
        WTWebView wTWebView = this.f69894d;
        if (wTWebView != null) {
            wTWebView.release();
        }
    }

    public WTWebContainerView(@NonNull Context context, AbstractC18074c abstractC18074c, C18016a c18016a, InterfaceC18849k interfaceC18849k) {
        super(context);
        this.f69895e = Collections.synchronizedList(new ArrayList());
        this.f69896f = false;
        this.f69891a = abstractC18074c;
        AbstractC18075d abstractC18075d = c18016a.f66605r;
        this.f69892b = c18016a;
        this.f69893c = interfaceC18849k;
    }
}
