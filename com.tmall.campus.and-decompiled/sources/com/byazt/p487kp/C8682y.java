package com.byazt.p487kp;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.kmn.C8661a;
import com.byazt.ogx.C9285a;
import com.byazt.p271az.C7061b;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7096mp;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p419hr.C8154vf;
import com.byazt.p440im.RoundImageView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.sto.C10008a;
import com.byazt.wuj.C10554vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;

/* JADX INFO: renamed from: com.byazt.kp.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 375, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C8682y extends C8673a {

    /* JADX INFO: renamed from: c */
    public TextView f38450c;

    /* JADX INFO: renamed from: cp */
    public RelativeLayout f38451cp;

    /* JADX INFO: renamed from: cz */
    public TextView f38452cz;

    /* JADX INFO: renamed from: e */
    public TextView f38453e;

    /* JADX INFO: renamed from: h */
    public RoundImageView f38454h;

    /* JADX INFO: renamed from: jq */
    public ImageView f38455jq;

    /* JADX INFO: renamed from: lg */
    public RelativeLayout f38456lg;

    /* JADX INFO: renamed from: ot */
    public RelativeLayout f38457ot;

    /* JADX INFO: renamed from: p */
    public TextView f38458p;

    /* JADX INFO: renamed from: pw */
    public boolean f38459pw;

    /* JADX INFO: renamed from: qa */
    public TextView f38460qa;

    /* JADX INFO: renamed from: tn */
    public TextView f38461tn;

    public C8682y(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k, boolean z) {
        super(tTBaseVideoActivity, c7088k, z);
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: vf */
    public void mo40138vf() {
        String strValueOf;
        String strValueOf2;
        super.mo40138vf();
        this.f38362y = (RelativeLayout) this.f38351a.findViewById(2114387662);
        this.f38354g = (FrameLayout) this.f38351a.findViewById(2114387754);
        this.f38353fo = (TextView) this.f38351a.findViewById(2114387658);
        this.f38454h = (RoundImageView) this.f38351a.findViewById(2114387882);
        this.f38456lg = (RelativeLayout) this.f38351a.findViewById(2114387911);
        this.f38460qa = (TextView) this.f38351a.findViewById(2114387921);
        this.f38452cz = (TextView) this.f38351a.findViewById(2114387850);
        this.f38455jq = (ImageView) this.f38351a.findViewById(2114387881);
        this.f38461tn = (TextView) this.f38351a.findViewById(2114387781);
        this.f38450c = (TextView) this.f38351a.findViewById(2114387640);
        this.f38457ot = (RelativeLayout) this.f38351a.findViewById(2114387663);
        this.f38451cp = (RelativeLayout) this.f38351a.findViewById(2114387835);
        this.f38363z = (RelativeLayout) this.f38351a.findViewById(2114387717);
        this.f38458p = (TextView) this.f38351a.findViewById(2114387752);
        this.f38453e = (TextView) this.f38351a.findViewById(2114387716);
        C11112ab.m54280vf(this.f38353fo, this.f38359t);
        m40143z();
        if (C10554vf.m51549vf(this.f38359t)) {
            String strM28590g = C7096mp.m28590g(this.f38359t);
            if (!TextUtils.isEmpty(strM28590g) && this.f38454h != null) {
                C11112ab.m54270vf((View) this.f38456lg, 0);
                C8661a.m40084vf(strM28590g).mo35633to(this.f38454h);
            } else {
                C11112ab.m54270vf((View) this.f38456lg, 8);
            }
            if (this.f38460qa != null) {
                this.f38460qa.setText(C7096mp.m28596t(this.f38359t));
            }
            if (this.f38452cz != null) {
                int iM28588dt = C7096mp.m28588dt(this.f38359t);
                if (iM28588dt < 0) {
                    this.f38452cz.setVisibility(4);
                    C11112ab.m54270vf((View) this.f38455jq, 4);
                } else {
                    if (iM28588dt > 10000) {
                        strValueOf2 = (iM28588dt / 10000.0f) + "w";
                    } else {
                        strValueOf2 = String.valueOf(iM28588dt);
                    }
                    this.f38452cz.setText(String.format("粉丝 %1$s", strValueOf2));
                }
            }
            if (this.f38461tn != null) {
                int iM28592i = C7096mp.m28592i(this.f38359t);
                if (iM28592i < 0) {
                    this.f38461tn.setVisibility(4);
                    C11112ab.m54270vf((View) this.f38455jq, 4);
                } else {
                    if (iM28592i > 10000) {
                        strValueOf = (iM28592i / 10000.0f) + "w";
                    } else {
                        strValueOf = String.valueOf(iM28592i);
                    }
                    this.f38461tn.setText(String.format("观看 %1$s", strValueOf));
                }
            }
            if (this.f38450c != null) {
                this.f38450c.setText(C7096mp.m28598w(this.f38359t));
            }
        }
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: vf */
    public void mo40141vf(C10008a c10008a, C10008a c10008a2) {
        C11112ab.m54273vf((View) this.f38458p, (View.OnTouchListener) c10008a, "TTBaseVideoActivity#mLiveLoadingBtn");
        C11112ab.m54272vf((View) this.f38458p, (View.OnClickListener) c10008a, "TTBaseVideoActivity#mLiveLoadingBtn");
        C11112ab.m54272vf((View) this.f38453e, (View.OnClickListener) c10008a, "TTBaseVideoActivity#mLiveVideoBtn");
        C11112ab.m54272vf((View) this.f38453e, (View.OnClickListener) c10008a, "TTBaseVideoActivity#mLiveVideoBtn");
        m40249vf(c10008a2);
        m40247vf((View.OnTouchListener) c10008a2);
    }

    /* JADX INFO: renamed from: vf */
    private void m40247vf(View.OnTouchListener onTouchListener) {
        C11112ab.m54273vf(this.f38362y, onTouchListener, "TTBaseVideoActivity#mRlDownloadBar");
        C11112ab.m54273vf(this.f38354g, onTouchListener, "TTBaseVideoActivity#mVideoNativeFrame");
        C11112ab.m54273vf(this.f38450c, onTouchListener, "TTBaseVideoActivity#mLiveDesc");
        C11112ab.m54273vf(this.f38452cz, onTouchListener, "TTBaseVideoActivity#mLiveFans");
        C11112ab.m54273vf(this.f38461tn, onTouchListener, "TTBaseVideoActivity#mLiveWatch");
        C11112ab.m54273vf(this.f38460qa, onTouchListener, "TTBaseVideoActivity#mLiveName");
        C11112ab.m54273vf(this.f38454h, onTouchListener, "TTBaseVideoActivity#mLiveIcon");
        C11112ab.m54273vf(this.f38363z, onTouchListener, "TTBaseVideoActivity#mLiveBtnLayout");
    }

    /* JADX INFO: renamed from: vf */
    private void m40249vf(C10008a c10008a) {
        m40248vf(this.f38354g, c10008a, "click_live_feed");
        m40248vf(this.f38450c, c10008a, "click_live_author_description");
        m40248vf(this.f38452cz, c10008a, "click_live_author_follower_count");
        m40248vf(this.f38461tn, c10008a, "click_live_author_following_count");
        m40248vf(this.f38460qa, c10008a, "click_live_author_nickname");
        m40248vf(this.f38454h, c10008a, "click_live_avata");
        m40248vf(this.f38362y, c10008a, "click_live_button");
        m40248vf(this.f38363z, c10008a, "click_live_btn_layout");
    }

    /* JADX INFO: renamed from: vf */
    private void m40248vf(View view, final C10008a c10008a, final String str) {
        if (view == null || c10008a == null || TextUtils.isEmpty(str)) {
            return;
        }
        TTBaseVideoActivity tTBaseVideoActivity = this.f38351a;
        C7088k c7088k = this.f38359t;
        boolean z = this.f38361w;
        view.setOnClickListener(new C10008a(tTBaseVideoActivity, c7088k, z ? "rewarded_video" : "fullscreen_interstitial_ad", z ? 7 : 5) { // from class: com.byazt.kp.y.1
            @Override // com.byazt.sto.C10008a, com.byazt.sto.AbstractViewOnClickListenerC10009dt
            /* JADX INFO: renamed from: vf */
            public void mo30494vf(View view2, C7076fo c7076fo) {
                HashMap map = new HashMap();
                map.put("click_live_element", str);
                ((C8154vf) c10008a.m48344vf(C8154vf.class)).m36853vf(map);
                c10008a.mo30494vf(view2, c7076fo);
            }
        });
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: t */
    public void mo40136t(int i) {
        C11112ab.m54270vf((View) this.f38457ot, i);
        C11112ab.m54270vf((View) this.f38451cp, i);
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: dt */
    public void mo40128dt(int i) {
        if (this.f38459pw) {
            return;
        }
        C11112ab.m54270vf((View) this.f38363z, i);
    }

    /* JADX INFO: renamed from: vf */
    public void m40250vf(int i, int i2) {
        TextView textView;
        if (i != 0) {
            this.f38459pw = true;
            C11112ab.m54270vf((View) this.f38363z, 8);
            return;
        }
        C11112ab.m54270vf((View) this.f38363z, 0);
        if (i2 >= 0 && C9285a.m43852vf().m43854a(this.f38359t) && C7061b.m27605vf(this.f38359t) && C7061b.m27600i(this.f38359t) == 3 && (textView = (TextView) this.f38351a.findViewById(2114387716)) != null) {
            textView.setText(String.format("%1$s后自动进入直播间", i2 + "s"));
        }
    }
}
