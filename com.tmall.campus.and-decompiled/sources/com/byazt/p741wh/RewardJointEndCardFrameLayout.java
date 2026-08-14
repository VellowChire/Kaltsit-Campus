package com.byazt.p741wh;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.kmn.C8661a;
import com.byazt.lrx.SSWebView;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7109r;
import com.byazt.p273ba.RewardJointBottomView;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p399gv.C8075y;
import com.byazt.p440im.TTRoundRectImageView;
import com.byazt.p505ln.C8819lg;
import com.byazt.p563oi.InterfaceC9305w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11134ot;
import com.byazt.p823zt.C11192a;
import com.byazt.sto.C10008a;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
@InterfaceC10114vf(m49241vf = {0, 1, 1199, 1933})
public class RewardJointEndCardFrameLayout extends AbstractEndCardFrameLayout implements InterfaceC9305w {

    /* JADX INFO: renamed from: dt */
    public View f47507dt;

    /* JADX INFO: renamed from: i */
    public RewardJointBottomView f47508i;

    /* JADX INFO: renamed from: t */
    public FrameLayout f47509t;

    /* JADX INFO: renamed from: w */
    public FrameLayout f47510w;

    @Override // com.byazt.p741wh.AbstractEndCardFrameLayout
    public SSWebView getEndCardWebView() {
        return null;
    }

    public RewardJointEndCardFrameLayout(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k) {
        super(tTBaseVideoActivity, c7088k);
    }

    @Override // com.byazt.p741wh.AbstractEndCardFrameLayout
    /* JADX INFO: renamed from: vf */
    public void mo50979vf() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        m50989vf(linearLayout);
        m50983a(linearLayout);
        m50986t(linearLayout);
        addView(linearLayout, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.byazt.p741wh.AbstractEndCardFrameLayout
    public SSWebView getPlayableWebView() {
        return this.f47508i.getWebView();
    }

    @Override // com.byazt.p741wh.AbstractEndCardFrameLayout
    public FrameLayout getVideoArea() {
        return this.f47510w;
    }

    @Override // com.byazt.p741wh.AbstractEndCardFrameLayout
    public void setClickListener(C10008a c10008a) {
        C11112ab.m54272vf(this.f47507dt, (View.OnClickListener) c10008a, "bar_view");
        this.f47508i.setClickListener(c10008a);
    }

    /* JADX INFO: renamed from: vf */
    private void m50989vf(ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f47509t = frameLayout;
        if (m50984dt()) {
            viewGroup.addView(frameLayout, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        } else {
            viewGroup.addView(frameLayout, new LinearLayout.LayoutParams(-1, C11112ab.m54256t(getContext(), 200.0f)));
        }
        m50985t();
        if (!C7088k.m28108t(this.f47500a)) {
            final ImageView imageView = new ImageView(getContext());
            frameLayout.addView(imageView, -1, -1);
            C8661a.m40082vf(this.f47500a.m28346pv().get(0)).config(Bitmap.Config.ARGB_4444).type(2).mo35634to(new InterfaceC10782e<Bitmap>() { // from class: com.byazt.wh.RewardJointEndCardFrameLayout.1
                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onFailed(int i, String str, Throwable th) {
                }

                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
                    imageView.setImageBitmap(interfaceC10800qa.getResult());
                }
            });
        } else {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
            this.f47510w = frameLayout2;
        }
    }

    /* JADX INFO: renamed from: t */
    private void m50985t() {
        if (!C7088k.m28108t(this.f47500a)) {
            C8661a.m40082vf(this.f47500a.m28346pv().get(0)).config(Bitmap.Config.ARGB_4444).type(2).mo35635to(new InterfaceC10782e<Bitmap>() { // from class: com.byazt.wh.RewardJointEndCardFrameLayout.2
                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onFailed(int i, String str, Throwable th) {
                }

                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
                    Bitmap bitmapM54927vf = C11192a.m54927vf(RewardJointEndCardFrameLayout.this.getContext(), interfaceC10800qa.getResult(), 25);
                    if (bitmapM54927vf == null) {
                        return;
                    }
                    final BitmapDrawable bitmapDrawable = new BitmapDrawable(RewardJointEndCardFrameLayout.this.getContext().getResources(), bitmapM54927vf);
                    C8075y.m36205vf(new Runnable() { // from class: com.byazt.wh.RewardJointEndCardFrameLayout.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (RewardJointEndCardFrameLayout.this.f47509t != null) {
                                RewardJointEndCardFrameLayout.this.f47509t.setBackground(bitmapDrawable);
                            }
                        }
                    });
                }
            }, 4);
        } else {
            C8661a.m40084vf(C7104ox.m28709a(this.f47500a)).config(Bitmap.Config.ARGB_4444).type(2).mo35635to(new InterfaceC10782e<Bitmap>() { // from class: com.byazt.wh.RewardJointEndCardFrameLayout.3
                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onFailed(int i, String str, Throwable th) {
                }

                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
                    Bitmap bitmapM54927vf = C11192a.m54927vf(RewardJointEndCardFrameLayout.this.getContext(), interfaceC10800qa.getResult(), 25);
                    if (bitmapM54927vf == null) {
                        return;
                    }
                    final BitmapDrawable bitmapDrawable = new BitmapDrawable(RewardJointEndCardFrameLayout.this.getContext().getResources(), bitmapM54927vf);
                    C8075y.m36205vf(new Runnable() { // from class: com.byazt.wh.RewardJointEndCardFrameLayout.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (RewardJointEndCardFrameLayout.this.f47510w != null) {
                                RewardJointEndCardFrameLayout.this.f47510w.setBackground(bitmapDrawable);
                            }
                        }
                    });
                }
            }, 4);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m50983a(ViewGroup viewGroup) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setBackgroundColor(-1);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setPadding(C11112ab.m54256t(getContext(), 15.0f), 0, 0, 0);
        TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(getContext());
        tTRoundRectImageView.setBackgroundColor(0);
        linearLayout.addView(tTRoundRectImageView, new RelativeLayout.LayoutParams(C11112ab.m54256t(getContext(), 40.0f), C11112ab.m54256t(getContext(), 40.0f)));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setGravity(16);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(getContext());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(16);
        textView.setMaxWidth(C11112ab.m54256t(getContext(), 153.0f));
        textView.setSingleLine(true);
        textView.setTextColor(-16777216);
        textView.setTextSize(2, 17.0f);
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(-2, C11112ab.m54256t(getContext(), 27.0f)));
        TextView textView2 = new TextView(getContext());
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextColor(Color.parseColor("#4A4A4A"));
        textView2.setTextSize(2, 11.0f);
        linearLayout2.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
        layoutParams.setMarginStart(C11112ab.m54256t(getContext(), 14.0f));
        linearLayout.addView(linearLayout2, layoutParams);
        TextView textView3 = new TextView(getContext());
        textView3.setBackgroundColor(Color.parseColor("#1A73E8"));
        textView3.setGravity(17);
        textView3.setTextColor(-1);
        textView3.setTextSize(2, 13.0f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(C11112ab.m54256t(getContext(), 70.0f), C11112ab.m54256t(getContext(), 24.0f));
        layoutParams2.setMarginEnd(C11112ab.m54256t(getContext(), 15.0f));
        linearLayout.addView(textView3, layoutParams2);
        viewGroup.addView(linearLayout, new LinearLayout.LayoutParams(-1, C11112ab.m54256t(getContext(), 60.0f)));
        this.f47507dt = linearLayout;
        C7109r c7109rM28385su = this.f47500a.m28385su();
        if (c7109rM28385su != null && !TextUtils.isEmpty(c7109rM28385su.m28759vf())) {
            C8661a.m40082vf(c7109rM28385su).mo35633to(tTRoundRectImageView);
        } else {
            C8819lg.m41042vf(getContext(), "tt_ad_logo_small", (ImageView) tTRoundRectImageView, 320);
        }
        if (this.f47500a.mo28284lg() != null && !TextUtils.isEmpty(this.f47500a.mo28284lg().m28041t())) {
            textView.setText(this.f47500a.mo28284lg().m28041t());
        } else {
            textView.setText(this.f47500a.m28340pe());
        }
        textView2.setText(this.f47500a.mo28422v_());
        textView3.setText(this.f47500a.m28526yr());
    }

    /* JADX INFO: renamed from: t */
    private void m50986t(ViewGroup viewGroup) {
        RewardJointBottomView rewardJointBottomView = new RewardJointBottomView(getContext(), this.f47500a);
        this.f47508i = rewardJointBottomView;
        if (m50984dt()) {
            viewGroup.addView(rewardJointBottomView, new LinearLayout.LayoutParams(-1, C11112ab.m54256t(getContext(), 160.0f)));
        } else {
            viewGroup.addView(rewardJointBottomView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
        rewardJointBottomView.m29235vf(C11134ot.m54452vf(this.f47500a));
    }

    /* JADX INFO: renamed from: dt */
    private boolean m50984dt() {
        if (this.f47500a.m28539zc() == 15) {
            return true;
        }
        if (this.f47500a.m28539zc() == 5) {
            return false;
        }
        if (this.f47500a.m28346pv() == null || this.f47500a.m28346pv().isEmpty()) {
            return true;
        }
        C7109r c7109r = this.f47500a.m28346pv().get(0);
        return c7109r.m28758t() > c7109r.m28752a();
    }

    @Override // com.byazt.p563oi.InterfaceC9305w
    /* JADX INFO: renamed from: vf */
    public boolean mo43970vf(View view, View view2, int i, int i2) {
        return m50984dt();
    }

    @Override // com.byazt.p563oi.InterfaceC9305w
    /* JADX INFO: renamed from: vf */
    public void mo43969vf(View view, int i, int i2, int[] iArr, int i3) {
        int iM50987vf = m50987vf(i2);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f47508i.getLayoutParams();
        layoutParams.height -= iM50987vf;
        this.f47508i.setLayoutParams(layoutParams);
        if (iM50987vf != 0) {
            this.f47501vf.m35895if().m32639mp();
        }
        iArr[1] = iArr[1] + iM50987vf;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.byazt.p563oi.InterfaceC9301i
    public boolean onNestedPreFling(View view, float f, float f2) {
        return super.onNestedPreFling(view, f, f2);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0016  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m50987vf(int i) {
        if (i > 0) {
            int height = this.f47508i.getHeight() - C11112ab.m54256t(getContext(), 200.0f);
            if (height <= 0) {
                i = 0;
            } else if (height < Math.abs(i)) {
                i = height;
            }
        } else {
            int height2 = this.f47509t.getHeight() - C11112ab.m54256t(getContext(), 160.0f);
            if (height2 > 0) {
                if (height2 < Math.abs(i)) {
                    i = -height2;
                }
            }
        }
        if (Math.abs(i) > 400) {
            return 0;
        }
        return i;
    }

    @Override // com.byazt.p741wh.AbstractEndCardFrameLayout
    /* JADX INFO: renamed from: a */
    public void mo50978a() {
        super.mo50978a();
        RewardJointBottomView rewardJointBottomView = this.f47508i;
        if (rewardJointBottomView != null) {
            rewardJointBottomView.m29232a();
        }
    }
}
