package com.meishu.sdk.meishu_ad.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.meishu.sdk.meishu_ad.splash.C16272k;

/* JADX INFO: loaded from: classes5.dex */
public class ViewContainer extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public InterfaceC16285a f61012a;

    /* JADX INFO: renamed from: b */
    public Boolean f61013b;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.ViewContainer$a */
    public interface InterfaceC16285a {
    }

    public ViewContainer(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f61013b = Boolean.TRUE;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f61013b = Boolean.FALSE;
        InterfaceC16285a interfaceC16285a = this.f61012a;
        if (interfaceC16285a != null) {
            ((C16272k) interfaceC16285a).f60841a.m72140a();
        }
    }

    public void setWindowEventListener(InterfaceC16285a interfaceC16285a) {
        this.f61012a = interfaceC16285a;
    }

    public ViewContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
