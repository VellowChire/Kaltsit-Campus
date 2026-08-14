package com.byazt.p370fm;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p465jp.InterfaceC8550a;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p505ln.C8819lg;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p749wp.C10496t;
import com.byazt.p749wp.NativeVideoTsView;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 1383})
public class ExpressVideoView extends NativeVideoTsView implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public ImageView f33300a;

    /* JADX INFO: renamed from: cp */
    public boolean f33301cp;

    /* JADX INFO: renamed from: ot */
    public boolean f33302ot;

    /* JADX INFO: renamed from: p */
    public boolean f33303p;

    /* JADX INFO: renamed from: vf */
    public int f33304vf;

    public ExpressVideoView(Context context, C7088k c7088k, String str, boolean z) {
        super(context, c7088k, false, false, str, false, false);
        this.f33302ot = false;
        if ("draw_ad".equals(str)) {
            this.f33302ot = true;
        }
        this.f33301cp = z;
        setOnClickListener(this);
        setNeedNativeVideoPlayBtnVisible(false);
    }

    @Override // com.byazt.p749wp.NativeVideoTsView
    /* JADX INFO: renamed from: vf */
    public InterfaceC8551t mo34363vf(Context context, ViewGroup viewGroup, C7088k c7088k, String str, boolean z, boolean z2, boolean z3) {
        if (this.f33301cp) {
            return new C10496t(context, viewGroup, c7088k, str, z, z2, z3);
        }
        return super.mo34363vf(context, viewGroup, c7088k, str, z, z2, z3);
    }

    @Override // com.byazt.p749wp.NativeVideoTsView
    /* JADX INFO: renamed from: a */
    public void mo34360a() {
        if (this.f33302ot) {
            super.m51131a(this.f33304vf);
        }
    }

    public void setCanInterruptVideoPlay(boolean z) {
        this.f33302ot = z;
    }

    public void setVideoPlayStatus(int i) {
        this.f33304vf = i;
    }

    public void setShouldCheckNetChange(boolean z) {
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t != null) {
            interfaceC8551t.mo34015i(z);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m34362t() {
        ImageView imageView = this.f47711ju;
        if (imageView != null) {
            C11112ab.m54270vf((View) imageView, 8);
        }
    }

    /* JADX INFO: renamed from: E_ */
    public void m34357E_() {
        ImageView imageView = this.f47711ju;
        if (imageView != null) {
            C11112ab.m54270vf((View) imageView, 0);
        }
    }

    @Override // com.byazt.p749wp.NativeVideoTsView, android.view.View
    public void onWindowVisibilityChanged(int i) {
        ImageView imageView = this.f47713l;
        if (imageView != null && imageView.getVisibility() == 0) {
            m34355ot();
        } else {
            super.onWindowVisibilityChanged(i);
        }
    }

    @Override // com.byazt.p749wp.NativeVideoTsView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        ImageView imageView = this.f47713l;
        if (imageView != null && imageView.getVisibility() == 0) {
            m34355ot();
        } else {
            super.onWindowFocusChanged(z);
        }
    }

    /* JADX INFO: renamed from: y */
    private void m34356y() {
        C11112ab.m54270vf((View) this.f47703fo, 0);
        C11112ab.m54270vf((View) this.f47743z, 0);
        C11112ab.m54270vf((View) this.f47711ju, 8);
    }

    @Override // com.byazt.p749wp.NativeVideoTsView
    /* JADX INFO: renamed from: vf */
    public void mo34364vf(boolean z) {
        if (this.f33303p) {
            super.mo34364vf(z);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34361a(boolean z) {
        this.f33303p = z;
    }

    /* JADX INFO: renamed from: ot */
    private void m34355ot() {
        m51141l();
        RelativeLayout relativeLayout = this.f47703fo;
        if (relativeLayout != null) {
            if (relativeLayout.getVisibility() == 0) {
                return;
            }
            C8661a.m40084vf(C7104ox.m28709a(this.f47698dt)).mo35633to(this.f47743z);
            m51149vf(this.f47743z, C7104ox.m28709a(this.f47698dt));
        }
        m34356y();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ImageView imageView = this.f47713l;
        if (imageView != null && imageView.getVisibility() == 0) {
            C11112ab.m54246i(this.f47703fo);
        }
        m51131a(this.f33304vf);
    }

    public void setShowAdInteractionView(boolean z) {
        InterfaceC8550a interfaceC8550aMo33192jq;
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t == null || (interfaceC8550aMo33192jq = interfaceC8551t.mo33192jq()) == null) {
            return;
        }
        interfaceC8550aMo33192jq.mo39430vf(z);
    }

    /* JADX INFO: renamed from: F_ */
    public void m34358F_() {
        m51141l();
        C11112ab.m54270vf((View) this.f47703fo, 0);
    }

    /* JADX INFO: renamed from: w */
    public void m34365w() {
        ImageView imageView = this.f47713l;
        if (imageView != null) {
            C11112ab.m54270vf((View) imageView, 8);
        }
    }

    /* JADX INFO: renamed from: G_ */
    public boolean m34359G_() {
        InterfaceC8551t interfaceC8551t = this.f47707i;
        return (interfaceC8551t == null || interfaceC8551t.mo33183cz() == null || !this.f47707i.mo33183cz().isPlaying()) ? false : true;
    }

    public void setPauseIcon(boolean z) {
        if (this.f33300a == null) {
            this.f33300a = new ImageView(getContext());
            if (C9420y.m44864qa().m44891f() != null) {
                this.f33300a.setImageBitmap(C9420y.m44864qa().m44891f());
            } else {
                C8819lg.m41042vf(C9390c.getContext(), "tt_new_play_video", this.f33300a, 320);
            }
            this.f33300a.setScaleType(ImageView.ScaleType.FIT_XY);
            int iM54256t = C11112ab.m54256t(getContext(), this.f47726qa);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM54256t, iM54256t);
            layoutParams.gravity = 17;
            this.f47736w.addView(this.f33300a, layoutParams);
        }
        if (z) {
            this.f33300a.setVisibility(0);
        } else {
            this.f33300a.setVisibility(8);
        }
    }

    public InterfaceC8551t getVideoController() {
        return this.f47707i;
    }
}
