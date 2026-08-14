package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import com.smartdigimkt.p1316e1.AbstractC17784b;
import com.smartdigimkt.p1316e1.C17785c;
import com.smartdigimkt.p1316e1.C17788f;
import com.smartdigimkt.p1316e1.C17789g;
import com.smartdigimkt.p1330g2.C17967q;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1396r1.C18586b5;
import com.smartdigimkt.p1396r1.C18594c5;
import com.smartdigimkt.p1396r1.C18602d5;
import com.smartdigimkt.p1396r1.InterfaceC18736v1;
import com.smartdigimkt.p1429w3.C19178f;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1444z0.C19291a;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ShakeNativeBorderThumbView extends ShakeBorderThumbView {

    /* JADX INFO: renamed from: n */
    public final String f69398n;

    /* JADX INFO: renamed from: o */
    public AbstractC17784b f69399o;

    /* JADX INFO: renamed from: p */
    public C19178f f69400p;

    /* JADX INFO: renamed from: q */
    public final C18586b5 f69401q;

    /* JADX INFO: renamed from: r */
    public final C18594c5 f69402r;

    public ShakeNativeBorderThumbView(Context context) {
        super(context);
        this.f69398n = "ShakeNativeBorderThumbView";
        this.f69401q = new C18586b5(this);
        this.f69402r = new C18594c5(this);
        this.f69400p = new C19178f(1);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.ShakeBorderThumbView, com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView
    /* JADX INFO: renamed from: a */
    public final void mo77777a() {
        super.mo77777a();
        setBackgroundResource(AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "myoffer_bg_shake_native_border_thumb", "drawable"));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView
    /* JADX INFO: renamed from: b */
    public final void mo77778b() {
        C17967q c17967qM76943a = C17967q.m76943a();
        C18594c5 c18594c5 = this.f69402r;
        synchronized (c17967qM76943a.f66497b) {
            try {
                if (c17967qM76943a.f66498c.contains(c18594c5)) {
                    return;
                }
                c17967qM76943a.f66498c.add(c18594c5);
                c18594c5.getClass();
                c17967qM76943a.f66498c.size();
                if (c17967qM76943a.f66498c.size() == 1) {
                    c17967qM76943a.f66499d = true;
                    C19291a.m78395a().m78396a(c17967qM76943a.f66507l);
                }
            } finally {
            }
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView
    /* JADX INFO: renamed from: c */
    public final void mo77779c() {
        C17967q c17967qM76943a = C17967q.m76943a();
        C18594c5 c18594c5 = this.f69402r;
        synchronized (c17967qM76943a.f66497b) {
            try {
                c17967qM76943a.f66498c.remove(c18594c5);
                c18594c5.getClass();
                c17967qM76943a.f66498c.size();
                if (c17967qM76943a.f66498c.size() == 0) {
                    C19291a.m78395a().m78397b(c17967qM76943a.f66507l);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void changeBackground() {
        int iM78321a = AbstractC19247k.m78321a(getContext(), 10.0f);
        int iM78321a2 = AbstractC19247k.m78321a(getContext(), 10.0f);
        int iM78321a3 = AbstractC19247k.m78321a(getContext(), 6.0f);
        setPadding(iM78321a, iM78321a3, iM78321a2, iM78321a3);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1725553114);
        gradientDrawable.setCornerRadius(AbstractC19247k.m78321a(getContext(), 20.0f));
        setBackground(gradientDrawable);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.ShakeBorderThumbView
    public int getLayoutId() {
        return AbstractC19247k.m78322a(getContext(), "myoffer_shake_native_border_thumb", DinamicConstant.DEFAULT_TEMPLATE_TYPE);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView
    public void setOnShakeListener(InterfaceC18736v1 interfaceC18736v1, AbstractC18075d abstractC18075d) {
        List list;
        if (abstractC18075d != null) {
            this.f69400p = new C19178f(abstractC18075d.m77098a());
        }
        C17788f c17788f = new C17788f(abstractC18075d);
        if (c17788f.f65875a != 1 || (list = c17788f.f65877c) == null || list.size() <= 0) {
            this.f69399o = new C17789g();
        } else {
            this.f69399o = new C17785c();
        }
        c17788f.toString();
        this.f69399o.getClass();
        this.f69399o.mo76773a(new C17788f(abstractC18075d));
        this.f69399o.mo76772a(new C18602d5(this, interfaceC18736v1));
        this.f69148k = interfaceC18736v1;
    }
}
