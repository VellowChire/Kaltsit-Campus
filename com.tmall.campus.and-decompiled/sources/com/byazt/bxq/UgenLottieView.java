package com.byazt.bxq;

import android.content.Context;
import com.byazt.p283bm.InterfaceC7246dt;
import com.byazt.p433if.LottieAnimationView;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 587, 2006})
public class UgenLottieView extends LottieAnimationView {

    /* JADX INFO: renamed from: vf */
    public InterfaceC7246dt f30747vf;

    public UgenLottieView(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m30602vf(InterfaceC7246dt interfaceC7246dt) {
        this.f30747vf = interfaceC7246dt;
    }

    @Override // com.byazt.p433if.LottieAnimationView, android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC7246dt interfaceC7246dt = this.f30747vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29948i();
        }
    }

    @Override // com.byazt.p433if.LottieAnimationView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC7246dt interfaceC7246dt = this.f30747vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29956w();
        }
    }
}
