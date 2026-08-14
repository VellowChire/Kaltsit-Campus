package com.byazt.p487kp;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.thn.DoubleColorBallAnimationView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.kp.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 375, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C8676g extends C8673a {

    /* JADX INFO: renamed from: h */
    public LinearLayout f38379h;

    /* JADX INFO: renamed from: lg */
    public ImageView f38380lg;

    /* JADX INFO: renamed from: qa */
    public DoubleColorBallAnimationView f38381qa;

    public C8676g(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k, boolean z) {
        super(tTBaseVideoActivity, c7088k, z);
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: vf */
    public void mo40138vf() {
        super.mo40138vf();
        this.f38380lg = new ImageView(this.f38351a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.f38380lg.setAdjustViewBounds(true);
        this.f38380lg.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f38380lg.setLayoutParams(layoutParams);
        this.f38358mj.addView(this.f38380lg);
        View view = new View(this.f38351a);
        view.setBackgroundColor(Color.parseColor("#A6000000"));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f38358mj.addView(view);
        LinearLayout linearLayout = new LinearLayout(this.f38351a);
        this.f38379h = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(this.f38351a);
        textView.setTextColor(-1);
        textView.setTextSize(14.0f);
        textView.setText("\"奖励发放中\"");
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = 24;
        textView.setLayoutParams(layoutParams2);
        this.f38381qa = new DoubleColorBallAnimationView(this.f38351a);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(C11112ab.m54256t(this.f38351a, 60.0f), C11112ab.m54256t(this.f38351a, 60.0f));
        layoutParams3.gravity = 17;
        this.f38381qa.setLayoutParams(layoutParams3);
        this.f38379h.addView(this.f38381qa);
        this.f38379h.addView(textView);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 17;
        this.f38379h.setLayoutParams(layoutParams4);
        this.f38358mj.addView(this.f38379h);
        this.f38379h.setVisibility(8);
        String strM28709a = C7104ox.m28709a(this.f38359t);
        if (TextUtils.isEmpty(strM28709a)) {
            return;
        }
        C8661a.m40084vf(strM28709a).width(this.f38358mj.getWidth()).height(this.f38358mj.getHeight()).mo35633to(this.f38380lg);
    }

    /* JADX INFO: renamed from: a */
    public void m40163a() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.f38381qa;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.m49245a();
            this.f38379h.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m40164t() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.f38381qa;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.m49246t();
            this.f38379h.setVisibility(8);
        }
    }
}
