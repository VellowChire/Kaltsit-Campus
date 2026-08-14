package p007cj.mobile.p012fw.activity;

import android.app.Activity;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import p007cj.mobile._ox;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;
import p007cj.mobile.p012fw.component.widgets.PlaceholderImageView;
import p007cj.mobile.p012fw.widget.PtgRoundLinearLayout;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public abstract class PtgBaseVideoActivity extends Activity {

    /* JADX INFO: renamed from: _A */
    public TextView f2700_A;

    /* JADX INFO: renamed from: _B */
    public TextView f2701_B;

    /* JADX INFO: renamed from: _C */
    public TextView f2702_C;

    /* JADX INFO: renamed from: _D */
    public TextView f2703_D;

    /* JADX INFO: renamed from: _E */
    public TextView f2704_E;

    /* JADX INFO: renamed from: _F */
    public TextView f2705_F;

    /* JADX INFO: renamed from: _G */
    public LinearLayout f2706_G;

    /* JADX INFO: renamed from: _a */
    public FrameLayout f2707_a;

    /* JADX INFO: renamed from: _b */
    public NiceVideoPlayer f2708_b;

    /* JADX INFO: renamed from: _c */
    public ProgressBar f2709_c;

    /* JADX INFO: renamed from: _d */
    public FrameLayout f2710_d;

    /* JADX INFO: renamed from: _e */
    public ImageView f2711_e;

    /* JADX INFO: renamed from: _f */
    public PtgRoundLinearLayout f2712_f;

    /* JADX INFO: renamed from: _g */
    public ImageView f2713_g;

    /* JADX INFO: renamed from: _h */
    public TextView f2714_h;

    /* JADX INFO: renamed from: _i */
    public ImageView f2715_i;

    /* JADX INFO: renamed from: _j */
    public LinearLayout f2716_j;

    /* JADX INFO: renamed from: _k */
    public PlaceholderImageView f2717_k;

    /* JADX INFO: renamed from: _l */
    public TextView f2718_l;

    /* JADX INFO: renamed from: _m */
    public TextView f2719_m;

    /* JADX INFO: renamed from: _n */
    public LinearLayout f2720_n;

    /* JADX INFO: renamed from: _o */
    public TextView f2721_o;

    /* JADX INFO: renamed from: _p */
    public TextView f2722_p;

    /* JADX INFO: renamed from: _q */
    public TextView f2723_q;

    /* JADX INFO: renamed from: _r */
    public TextView f2724_r;

    /* JADX INFO: renamed from: _s */
    public TextView f2725_s;

    /* JADX INFO: renamed from: _t */
    public TextView f2726_t;

    /* JADX INFO: renamed from: _u */
    public LinearLayout f2727_u;

    /* JADX INFO: renamed from: _v */
    public LinearLayout f2728_v;

    /* JADX INFO: renamed from: _w */
    public PlaceholderImageView f2729_w;

    /* JADX INFO: renamed from: _x */
    public TextView f2730_x;

    /* JADX INFO: renamed from: _y */
    public TextView f2731_y;

    /* JADX INFO: renamed from: _z */
    public LinearLayout f2732_z;

    /* JADX INFO: renamed from: _a */
    public void mo1239_a() {
    }

    /* JADX INFO: renamed from: _b */
    public final void m1240_b() {
        this.f2707_a = (FrameLayout) findViewById(C1244R.id.ptg_reward_root);
        this.f2709_c = (ProgressBar) findViewById(C1244R.id.ptg_reward_playable_loading);
        this.f2711_e = (ImageView) findViewById(C1244R.id.ptg_cover);
        this.f2710_d = (FrameLayout) findViewById(C1244R.id.ptg_video_reward_container);
        this.f2712_f = (PtgRoundLinearLayout) findViewById(C1244R.id.ptg_close_layout);
        this.f2713_g = (ImageView) findViewById(C1244R.id.ptg_reward_icon);
        this.f2714_h = (TextView) findViewById(C1244R.id.ptg_top_countdown);
        this.f2715_i = (ImageView) findViewById(C1244R.id.ptg_top_mute);
        this.f2708_b = (NiceVideoPlayer) findViewById(C1244R.id.ptgVideoNiceVideoPlayer);
        this.f2716_j = (LinearLayout) findViewById(C1244R.id.ptg_bottom_bar);
        this.f2717_k = (PlaceholderImageView) findViewById(C1244R.id.ptg_bottom_bar_icon);
        this.f2718_l = (TextView) findViewById(C1244R.id.ptg_bottom_bar_title);
        this.f2719_m = (TextView) findViewById(C1244R.id.ptg_bottom_bar_subtitle);
        this.f2720_n = (LinearLayout) findViewById(C1244R.id.ptg_app_layout);
        this.f2721_o = (TextView) findViewById(C1244R.id.ptg_app_company_tv);
        this.f2722_p = (TextView) findViewById(C1244R.id.ptg_app_version_tv);
        this.f2723_q = (TextView) findViewById(C1244R.id.ptg_app_function_tv);
        this.f2724_r = (TextView) findViewById(C1244R.id.ptg_app_authority_tv);
        this.f2725_s = (TextView) findViewById(C1244R.id.ptg_app_privacy_tv);
        this.f2726_t = (TextView) findViewById(C1244R.id.ptg_reward_ad_download);
        this.f2727_u = (LinearLayout) findViewById(C1244R.id.ptg_shake_layout);
        this.f2728_v = (LinearLayout) findViewById(C1244R.id.ptg_finished_layout);
        this.f2729_w = (PlaceholderImageView) findViewById(C1244R.id.ptg_finished_ad_icon);
        this.f2730_x = (TextView) findViewById(C1244R.id.ptg_finished_title);
        this.f2731_y = (TextView) findViewById(C1244R.id.ptg_finished_subtitle);
        this.f2732_z = (LinearLayout) findViewById(C1244R.id.ptg_finished_app_layout);
        this.f2700_A = (TextView) findViewById(C1244R.id.ptg_finished_app_company_tv);
        this.f2701_B = (TextView) findViewById(C1244R.id.ptg_finished_app_version_tv);
        this.f2702_C = (TextView) findViewById(C1244R.id.ptg_finished_app_function_tv);
        this.f2703_D = (TextView) findViewById(C1244R.id.ptg_finished_app_authority_tv);
        this.f2704_E = (TextView) findViewById(C1244R.id.ptg_finished_app_privacy_tv);
        this.f2705_F = (TextView) findViewById(C1244R.id.ptg_finished_download);
        this.f2705_F = (TextView) findViewById(C1244R.id.ptg_finished_download);
        this.f2706_G = (LinearLayout) findViewById(C1244R.id.ptg_finished_shake_layout);
        try {
            LinearLayout linearLayout = (LinearLayout) findViewById(C1244R.id.bar_logo_layout);
            LinearLayout linearLayout2 = (LinearLayout) findViewById(C1244R.id.end_logo_layout);
            ImageView imageView = (ImageView) linearLayout.findViewById(C1244R.id.ptg_sdk_ad_logo_iv);
            ImageView imageView2 = (ImageView) linearLayout2.findViewById(C1244R.id.ptg_sdk_ad_logo_iv);
            _ox.m1075_a(imageView);
            _ox.m1075_a(imageView2);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            requestWindowFeature(1);
            getWindow().addFlags(1024);
            getWindow().addFlags(16777216);
        } catch (Throwable unused) {
        }
    }
}
