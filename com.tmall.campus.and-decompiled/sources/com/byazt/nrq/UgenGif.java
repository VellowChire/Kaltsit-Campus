package com.byazt.nrq;

import android.content.Context;
import com.byazt.p283bm.InterfaceC7246dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p797yu.GifView;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 858, 859})
public class UgenGif extends GifView {

    /* JADX INFO: renamed from: vf */
    public InterfaceC7246dt f41013vf;

    public UgenGif(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m43473vf(InterfaceC7246dt interfaceC7246dt) {
        this.f41013vf = interfaceC7246dt;
    }

    @Override // com.byazt.p797yu.GifView, android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        InterfaceC7246dt interfaceC7246dt = this.f41013vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29949t();
        }
    }

    @Override // com.byazt.p797yu.GifView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        InterfaceC7246dt interfaceC7246dt = this.f41013vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29950vf(i, i2, i3, i4);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC7246dt interfaceC7246dt = this.f41013vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29948i();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC7246dt interfaceC7246dt = this.f41013vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29956w();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        InterfaceC7246dt interfaceC7246dt = this.f41013vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29954vf(z);
        }
    }
}
