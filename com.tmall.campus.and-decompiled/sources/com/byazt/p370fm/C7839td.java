package com.byazt.p370fm;

import android.view.ViewGroup;
import com.byazt.lrx.SSWebView;
import com.byazt.p271az.C7088k;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9411r;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11140s;
import com.byazt.sto.InterfaceC10011t;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.fm.td */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 84})
public class C7839td implements SSWebView.InterfaceC8859a {

    /* JADX INFO: renamed from: a */
    public C7088k f33598a;

    /* JADX INFO: renamed from: t */
    public C9397gn f33599t;

    /* JADX INFO: renamed from: vf */
    public SSWebView f33600vf;

    public C7839td(SSWebView sSWebView, C9397gn c9397gn, C7088k c7088k) {
        this.f33600vf = sSWebView;
        this.f33598a = c7088k;
        this.f33599t = c9397gn;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m34600vf() {
        SSWebView sSWebView = this.f33600vf;
        if (sSWebView == null) {
            return false;
        }
        return C9411r.m44710a(sSWebView, 50, C11136po.m54586z(this.f33598a));
    }

    @Override // com.byazt.lrx.SSWebView.InterfaceC8859a
    /* JADX INFO: renamed from: vf */
    public void mo34601vf(final int i) {
        boolean zM34600vf = m34600vf();
        C8826qa.m41121a("xeasy", "wv:".concat(String.valueOf(zM34600vf)));
        if (zM34600vf) {
            if (C9390c.m44357a().m52303jq()) {
                SSWebView sSWebView = this.f33600vf;
                if (sSWebView != null) {
                    C11140s.m54623vf((WeakReference<ViewGroup>) new WeakReference((ViewGroup) sSWebView.getParent()), new InterfaceC10011t() { // from class: com.byazt.fm.td.1
                        @Override // com.byazt.sto.InterfaceC10011t
                        /* JADX INFO: renamed from: vf */
                        public void mo34602vf() {
                            if (C7839td.this.f33599t != null) {
                                C7839td.this.f33599t.m44605vf(i);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            C9397gn c9397gn = this.f33599t;
            if (c9397gn != null) {
                c9397gn.m44605vf(i);
            }
        }
    }
}
