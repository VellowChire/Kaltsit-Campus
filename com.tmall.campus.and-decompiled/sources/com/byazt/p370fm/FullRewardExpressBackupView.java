package com.byazt.p370fm;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7088k;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 2476})
public class FullRewardExpressBackupView extends BackupView {

    /* JADX INFO: renamed from: h */
    public NativeExpressView f33305h;

    /* JADX INFO: renamed from: ju */
    public View f33306ju;

    /* JADX INFO: renamed from: lg */
    public FrameLayout f33307lg;

    public FullRewardExpressBackupView(Context context) {
        super(context);
        this.f33291vf = context;
    }

    /* JADX INFO: renamed from: vf */
    public void m34368vf(C7088k c7088k, NativeExpressView nativeExpressView) {
        setBackgroundColor(-1);
        this.f33282a = c7088k;
        this.f33305h = nativeExpressView;
        if (C11136po.m54586z(c7088k) == 7) {
            this.f33286i = "rewarded_video";
        } else {
            this.f33286i = "fullscreen_interstitial_ad";
        }
        m34366a();
        this.f33305h.addView(this, new ViewGroup.LayoutParams(-2, -2));
    }

    /* JADX INFO: renamed from: a */
    private void m34366a() {
        this.f33292w = C11112ab.m54256t(this.f33291vf, this.f33305h.getExpectExpressWidth());
        this.f33289mj = C11112ab.m54256t(this.f33291vf, this.f33305h.getExpectExpressWidth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.f33292w, this.f33289mj);
        }
        layoutParams.width = this.f33292w;
        layoutParams.height = this.f33289mj;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        m34367t();
    }

    /* JADX INFO: renamed from: t */
    private void m34367t() {
        FrameLayout frameLayout = new FrameLayout(this.f33291vf);
        this.f33306ju = frameLayout;
        frameLayout.setId(2114387734);
        addView(this.f33306ju);
        FrameLayout frameLayout2 = (FrameLayout) this.f33306ju.findViewById(2114387734);
        this.f33307lg = frameLayout2;
        frameLayout2.removeAllViews();
    }

    public FrameLayout getVideoContainer() {
        return this.f33307lg;
    }

    @Override // com.byazt.p370fm.BackupView
    /* JADX INFO: renamed from: vf */
    public void mo34352vf(View view, int i, C7072e c7072e) {
        NativeExpressView nativeExpressView = this.f33305h;
        if (nativeExpressView != null) {
            nativeExpressView.mo30416vf(view, i, c7072e, -1);
        }
    }
}
