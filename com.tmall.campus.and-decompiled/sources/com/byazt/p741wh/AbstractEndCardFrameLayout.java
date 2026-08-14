package com.byazt.p741wh;

import android.widget.FrameLayout;
import com.byazt.lrx.SSWebView;
import com.byazt.p271az.C7088k;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.sto.C10008a;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1199, 2154})
public abstract class AbstractEndCardFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final C7088k f47500a;

    /* JADX INFO: renamed from: vf */
    public final TTBaseVideoActivity f47501vf;

    /* JADX INFO: renamed from: a */
    public void mo50978a() {
    }

    public abstract SSWebView getEndCardWebView();

    public abstract SSWebView getPlayableWebView();

    public abstract FrameLayout getVideoArea();

    public abstract void setClickListener(C10008a c10008a);

    /* JADX INFO: renamed from: vf */
    public abstract void mo50979vf();

    public AbstractEndCardFrameLayout(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k) {
        super(tTBaseVideoActivity);
        this.f47501vf = tTBaseVideoActivity;
        this.f47500a = c7088k;
        mo50979vf();
    }
}
