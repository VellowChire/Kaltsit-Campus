package com.byazt.p487kp;

import android.widget.FrameLayout;
import com.byazt.p271az.C7088k;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p630rl.C9779vf;
import com.byazt.p630rl.FullSwiperView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.kp.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 375, 88})
public class C8675fo extends C8673a {

    /* JADX INFO: renamed from: h */
    public float f38376h;

    /* JADX INFO: renamed from: lg */
    public float f38377lg;

    /* JADX INFO: renamed from: qa */
    public FullSwiperView f38378qa;

    public C8675fo(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k, boolean z) {
        super(tTBaseVideoActivity, c7088k, z);
    }

    /* JADX INFO: renamed from: vf */
    public void m40161vf(float[] fArr) {
        this.f38376h = fArr[0];
        this.f38377lg = fArr[1];
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: vf */
    public void mo40138vf() {
        super.mo40138vf();
        this.f38358mj.setBackgroundColor(0);
        this.f38378qa = new FullSwiperView(this.f38351a);
    }

    /* JADX INFO: renamed from: vf */
    public void m40160vf(List<C9779vf> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f38378qa.m47130vf(list).m47128vf(this.f38376h).m47122a(this.f38377lg).m47129vf(String.valueOf(C11136po.m54514l(this.f38359t))).m47131vf();
        this.f38358mj.addView(this.f38378qa, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: renamed from: a */
    public void m40156a() {
        FullSwiperView fullSwiperView = this.f38378qa;
        if (fullSwiperView != null) {
            fullSwiperView.m47123a();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m40159t() {
        FullSwiperView fullSwiperView = this.f38378qa;
        if (fullSwiperView != null) {
            fullSwiperView.m47127t();
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m40157dt() {
        FullSwiperView fullSwiperView = this.f38378qa;
        if (fullSwiperView != null) {
            fullSwiperView.m47124dt();
        }
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: fo */
    public void mo40129fo() {
        super.mo40129fo();
        FullSwiperView fullSwiperView = this.f38378qa;
        if (fullSwiperView != null) {
            fullSwiperView.m47125i();
        }
    }

    /* JADX INFO: renamed from: i */
    public int m40158i() {
        FullSwiperView fullSwiperView = this.f38378qa;
        if (fullSwiperView != null) {
            return fullSwiperView.getCurrentPosition();
        }
        return 0;
    }

    /* JADX INFO: renamed from: w */
    public void m40162w() {
        FullSwiperView fullSwiperView = this.f38378qa;
        if (fullSwiperView != null) {
            fullSwiperView.m47126mj();
        }
    }
}
