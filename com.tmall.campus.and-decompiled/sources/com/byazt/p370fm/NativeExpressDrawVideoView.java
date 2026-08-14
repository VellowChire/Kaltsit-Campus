package com.byazt.p370fm;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.p271az.C7088k;
import com.byazt.p364fe.C7762a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 2146})
public class NativeExpressDrawVideoView extends NativeExpressVideoView {

    /* JADX INFO: renamed from: p */
    public int f33308p;

    public NativeExpressDrawVideoView(Context context, C7088k c7088k, C7762a c7762a, String str) {
        super(context, c7088k, c7762a, str);
        this.f33308p = getResources().getConfiguration().orientation;
    }

    @Override // com.byazt.p370fm.NativeExpressVideoView
    /* JADX INFO: renamed from: vf */
    public ExpressVideoView mo34372vf(Context context, C7088k c7088k, String str) {
        return new ExpressVideoView(context, c7088k, str, true);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m34369p();
    }

    /* JADX INFO: renamed from: p */
    private void m34369p() {
        int i = getResources().getConfiguration().orientation;
        if (this.f33308p != i) {
            this.f33308p = i;
            C11112ab.m54277vf(this, new C11112ab.vf() { // from class: com.byazt.fm.NativeExpressDrawVideoView.1
                @Override // com.byazt.p817zn.C11112ab.vf
                /* JADX INFO: renamed from: vf */
                public void mo29586vf(View view) {
                    int width = NativeExpressDrawVideoView.this.getWidth();
                    int height = NativeExpressDrawVideoView.this.getHeight();
                    NativeExpressDrawVideoView nativeExpressDrawVideoView = NativeExpressDrawVideoView.this;
                    nativeExpressDrawVideoView.m34370vf(nativeExpressDrawVideoView.f33351h, width, height);
                    View viewFindViewById = NativeExpressDrawVideoView.this.f33351h.findViewById(2114387714);
                    NativeExpressDrawVideoView.this.m34370vf(viewFindViewById, width, height);
                    if (viewFindViewById != null) {
                        viewFindViewById.requestLayout();
                    }
                    NativeExpressDrawVideoView nativeExpressDrawVideoView2 = NativeExpressDrawVideoView.this;
                    nativeExpressDrawVideoView2.m34370vf(nativeExpressDrawVideoView2.getWebView(), width, height);
                    ExpressVideoView expressVideoView = NativeExpressDrawVideoView.this.f33396z;
                    if (expressVideoView != null) {
                        expressVideoView.m51147vf(width, height);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m34370vf(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.width = i;
        layoutParams.height = i2;
        view.setLayoutParams(layoutParams);
    }

    @Override // com.byazt.p370fm.NativeExpressVideoView, com.byazt.p370fm.NativeExpressView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m34369p();
    }

    @Override // com.byazt.p370fm.NativeExpressView, android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        m34369p();
    }
}
