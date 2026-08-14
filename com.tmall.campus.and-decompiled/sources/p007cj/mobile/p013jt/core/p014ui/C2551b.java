package p007cj.mobile.p013jt.core.p014ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.taobao.android.weex_framework.util.AtomString;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b;
import p007cj.mobile.p013jt.core.interstitial.api.C2447e;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2551b {

    /* JADX INFO: renamed from: a */
    public final WindowManager f3930a;

    /* JADX INFO: renamed from: b */
    public Context f3931b;

    /* JADX INFO: renamed from: c */
    public boolean f3932c;

    /* JADX INFO: renamed from: d */
    public View f3933d;

    /* JADX INFO: renamed from: e */
    public C2550a f3934e;

    /* JADX INFO: renamed from: f */
    public C2447e f3935f;

    public C2551b(View view) {
        if (view != null) {
            Context context = view.getContext();
            this.f3931b = context;
            this.f3930a = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        }
        m1746a(view);
    }

    /* JADX INFO: renamed from: a */
    public final void m1746a(View view) {
        if (this.f3932c) {
            return;
        }
        this.f3933d = view;
    }

    /* JADX INFO: renamed from: a */
    public final void m1745a() {
        InterfaceC2426b interfaceC2426b;
        if (this.f3932c) {
            this.f3932c = false;
            C2447e c2447e = this.f3935f;
            if (c2447e != null && (interfaceC2426b = c2447e.f3614a.f3594b) != null) {
                interfaceC2426b.onAdDismissed();
            }
            if (this.f3934e.getParent() != null) {
                this.f3930a.removeViewImmediate(this.f3934e);
            }
            ViewGroup viewGroup = this.f3933d.getParent() instanceof ViewGroup ? (ViewGroup) this.f3933d.getParent() : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.f3933d);
            }
            View view = this.f3933d;
            if (view instanceof ViewGroup) {
                ((ViewGroup) view).removeAllViews();
            }
            this.f3933d = null;
            this.f3934e = null;
            this.f3931b = null;
        }
    }
}
