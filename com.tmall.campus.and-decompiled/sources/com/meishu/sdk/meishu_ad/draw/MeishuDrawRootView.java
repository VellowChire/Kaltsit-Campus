package com.meishu.sdk.meishu_ad.draw;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.meishu.sdk.core.p1175ad.draw.InterfaceC15908a;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import com.meishu.sdk.platform.p1179ms.draw.C16468b;

/* JADX INFO: loaded from: classes5.dex */
public class MeishuDrawRootView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public InterfaceC15908a f60510a;

    /* JADX INFO: renamed from: b */
    public InterfaceC16194a f60511b;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.draw.MeishuDrawRootView$a */
    public interface InterfaceC16194a {
    }

    public MeishuDrawRootView(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        InterfaceC15908a interfaceC15908a;
        super.onVisibilityChanged(view, i);
        InterfaceC16194a interfaceC16194a = this.f60511b;
        if (interfaceC16194a != null) {
            View view2 = ((C16468b) interfaceC16194a).f61172a;
            if (view2 instanceof NormalMediaView) {
                if (i == 0) {
                    ((NormalMediaView) view2).resume();
                } else {
                    ((NormalMediaView) view2).pause();
                }
            }
        }
        if (i == 0 && isShown() && (interfaceC15908a = this.f60510a) != null) {
            interfaceC15908a.onAdExposure();
        }
    }

    public void setAdListener(InterfaceC15908a interfaceC15908a) {
        this.f60510a = interfaceC15908a;
    }

    public void setOnVisibilityChangeListener(InterfaceC16194a interfaceC16194a) {
        this.f60511b = interfaceC16194a;
    }

    public MeishuDrawRootView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MeishuDrawRootView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
