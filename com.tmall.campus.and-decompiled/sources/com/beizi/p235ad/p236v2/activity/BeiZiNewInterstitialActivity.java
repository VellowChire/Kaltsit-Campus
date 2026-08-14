package com.beizi.p235ad.p236v2.activity;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Html;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.VideoView;
import com.beizi.fusion.AbstractC6181eq;
import com.beizi.fusion.AbstractC6440nh;
import com.beizi.fusion.AbstractC6555rl;
import com.beizi.fusion.AbstractC6605tf;
import com.beizi.fusion.AbstractC6670vo;
import com.beizi.fusion.AbstractC6743wo;
import com.beizi.fusion.AbstractC6826zn;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.C6006aj;
import com.beizi.fusion.C6097bp;
import com.beizi.fusion.C6205fl;
import com.beizi.fusion.C6217g5;
import com.beizi.fusion.C6245h5;
import com.beizi.fusion.C6387m8;
import com.beizi.fusion.C6442nj;
import com.beizi.fusion.C6446nn;
import com.beizi.fusion.C6470oj;
import com.beizi.fusion.C6508q1;
import com.beizi.fusion.C6549rf;
import com.beizi.fusion.C6551rh;
import com.beizi.fusion.C6557rn;
import com.beizi.fusion.C6569s7;
import com.beizi.fusion.C6669vn;
import com.beizi.fusion.C6740wl;
import com.beizi.fusion.C6800yp;
import com.beizi.fusion.C6823zk;
import com.beizi.fusion.DialogC6679w5;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.widget.BZLpView;
import com.beizi.p235ad.internal.activity.DownloadAppInfoActivity;
import com.beizi.p235ad.internal.view.CustomRoundImageView;
import com.taobao.android.dinamic.property.DAttrConstant;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes.dex */
public class BeiZiNewInterstitialActivity extends Activity {

    /* JADX INFO: renamed from: A */
    private View f22307A;

    /* JADX INFO: renamed from: D */
    private boolean f22310D;

    /* JADX INFO: renamed from: E */
    private MediaPlayer f22311E;

    /* JADX INFO: renamed from: G */
    private int f22313G;

    /* JADX INFO: renamed from: H */
    private boolean f22314H;

    /* JADX INFO: renamed from: I */
    private int f22315I;

    /* JADX INFO: renamed from: J */
    private CountDownTimer f22316J;

    /* JADX INFO: renamed from: L */
    private String f22318L;

    /* JADX INFO: renamed from: M */
    private String f22319M;

    /* JADX INFO: renamed from: N */
    private String f22320N;

    /* JADX INFO: renamed from: O */
    private String f22321O;

    /* JADX INFO: renamed from: P */
    private String f22322P;

    /* JADX INFO: renamed from: Q */
    private AdSpacesBean.BuyerBean f22323Q;

    /* JADX INFO: renamed from: R */
    private C6740wl f22324R;

    /* JADX INFO: renamed from: S */
    private C6669vn f22325S;

    /* JADX INFO: renamed from: T */
    private C6446nn f22326T;

    /* JADX INFO: renamed from: U */
    private C6569s7 f22327U;

    /* JADX INFO: renamed from: V */
    private C6387m8 f22328V;

    /* JADX INFO: renamed from: X */
    private Timer f22330X;

    /* JADX INFO: renamed from: Y */
    private TimerTask f22331Y;

    /* JADX INFO: renamed from: Z */
    private boolean f22332Z;

    /* JADX INFO: renamed from: a */
    private C6006aj f22333a;

    /* JADX INFO: renamed from: b */
    private C6557rn f22335b;

    /* JADX INFO: renamed from: b0 */
    private C6470oj f22336b0;

    /* JADX INFO: renamed from: c */
    private RelativeLayout f22337c;

    /* JADX INFO: renamed from: c0 */
    private C6217g5 f22338c0;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f22339d;

    /* JADX INFO: renamed from: d0 */
    private int f22340d0;

    /* JADX INFO: renamed from: e */
    private LinearLayout f22341e;

    /* JADX INFO: renamed from: e0 */
    private int f22342e0;

    /* JADX INFO: renamed from: f */
    private LinearLayout f22343f;

    /* JADX INFO: renamed from: f0 */
    private String f22344f0;

    /* JADX INFO: renamed from: g */
    private LinearLayout f22345g;

    /* JADX INFO: renamed from: h */
    private TextView f22347h;

    /* JADX INFO: renamed from: h0 */
    private BZLpView f22348h0;

    /* JADX INFO: renamed from: i */
    private TextView f22349i;

    /* JADX INFO: renamed from: i0 */
    private boolean f22350i0;

    /* JADX INFO: renamed from: j */
    private TextView f22351j;

    /* JADX INFO: renamed from: j0 */
    private boolean f22352j0;

    /* JADX INFO: renamed from: k */
    private TextView f22353k;

    /* JADX INFO: renamed from: l */
    private TextView f22355l;

    /* JADX INFO: renamed from: l0 */
    private boolean f22356l0;

    /* JADX INFO: renamed from: m */
    private RelativeLayout f22357m;

    /* JADX INFO: renamed from: m0 */
    private boolean f22358m0;

    /* JADX INFO: renamed from: n */
    private RelativeLayout f22359n;

    /* JADX INFO: renamed from: n0 */
    private boolean f22360n0;

    /* JADX INFO: renamed from: o */
    private RelativeLayout f22361o;

    /* JADX INFO: renamed from: p */
    private RelativeLayout f22362p;

    /* JADX INFO: renamed from: q */
    private RelativeLayout f22363q;

    /* JADX INFO: renamed from: r */
    private RelativeLayout f22364r;

    /* JADX INFO: renamed from: s */
    private FrameLayout f22365s;

    /* JADX INFO: renamed from: t */
    private CustomRoundImageView f22366t;

    /* JADX INFO: renamed from: u */
    private CustomRoundImageView f22367u;

    /* JADX INFO: renamed from: v */
    private ImageView f22368v;

    /* JADX INFO: renamed from: w */
    private ImageView f22369w;

    /* JADX INFO: renamed from: x */
    private ImageView f22370x;

    /* JADX INFO: renamed from: y */
    private VideoView f22371y;

    /* JADX INFO: renamed from: z */
    private View f22372z;

    /* JADX INFO: renamed from: B */
    private boolean f22308B = false;

    /* JADX INFO: renamed from: C */
    private boolean f22309C = false;

    /* JADX INFO: renamed from: F */
    private boolean f22312F = false;

    /* JADX INFO: renamed from: K */
    private boolean f22317K = true;

    /* JADX INFO: renamed from: W */
    private boolean f22329W = true;

    /* JADX INFO: renamed from: a0 */
    protected Handler f22334a0 = new HandlerC5920k(Looper.getMainLooper());

    /* JADX INFO: renamed from: g0 */
    private ViewGroup f22346g0 = null;

    /* JADX INFO: renamed from: k0 */
    private boolean f22354k0 = true;

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5910a implements MediaPlayer.OnPreparedListener {
        public C5910a() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            try {
                BeiZiNewInterstitialActivity.this.f22311E = mediaPlayer;
                AbstractC6440nh.m23342a("BeiZisAd", "onPrepared: 准备完成");
                if (BeiZiNewInterstitialActivity.this.f22309C) {
                    BeiZiNewInterstitialActivity.this.f22311E.setVolume(0.0f, 1.0f);
                } else {
                    BeiZiNewInterstitialActivity.this.f22311E.setVolume(0.0f, 0.0f);
                }
                if (BeiZiNewInterstitialActivity.this.f22371y != null) {
                    if (BeiZiNewInterstitialActivity.this.f22313G > 0) {
                        BeiZiNewInterstitialActivity.this.f22311E.seekTo(BeiZiNewInterstitialActivity.this.f22313G, 3);
                    } else {
                        BeiZiNewInterstitialActivity.this.f22311E.seekTo(2L, 3);
                    }
                    if (BeiZiNewInterstitialActivity.this.f22362p != null && BeiZiNewInterstitialActivity.this.f22362p.getVisibility() == 8) {
                        BeiZiNewInterstitialActivity.this.f22371y.start();
                    }
                }
                if (BeiZiNewInterstitialActivity.this.f22329W) {
                    if (!BeiZiNewInterstitialActivity.this.f22314H || BeiZiNewInterstitialActivity.this.f22315I <= 0) {
                        int duration = mediaPlayer.getDuration() / 1000;
                        if (BeiZiNewInterstitialActivity.this.f22349i != null) {
                            BeiZiNewInterstitialActivity.this.f22349i.setText(String.valueOf(duration));
                        }
                    }
                    BeiZiNewInterstitialActivity.this.m19022F();
                    BeiZiNewInterstitialActivity.this.m19034a();
                    BeiZiNewInterstitialActivity.this.m19068o();
                    BeiZiNewInterstitialActivity.this.m19061k();
                    Handler handler = BeiZiNewInterstitialActivity.this.f22334a0;
                    if (handler != null) {
                        handler.sendEmptyMessageDelayed(10010, 1000L);
                    }
                    BeiZiNewInterstitialActivity.this.m19014B();
                }
                BeiZiNewInterstitialActivity.this.f22329W = false;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5911b implements MediaPlayer.OnErrorListener {
        public C5911b() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                C6800yp c6800ypM26184c = C6800yp.m26184c();
                BeiZiNewInterstitialActivity beiZiNewInterstitialActivity = BeiZiNewInterstitialActivity.this;
                c6800ypM26184c.m26185a(beiZiNewInterstitialActivity, beiZiNewInterstitialActivity.f22321O);
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5912c implements View.OnClickListener {
        public ViewOnClickListenerC5912c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                BeiZiNewInterstitialActivity.this.m19049e();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5913d implements View.OnClickListener {
        public ViewOnClickListenerC5913d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                if (BeiZiNewInterstitialActivity.this.f22309C) {
                    BeiZiNewInterstitialActivity.this.f22368v.setImageResource(C5985R.drawable.beizi_voice_off);
                    if (BeiZiNewInterstitialActivity.this.f22311E != null) {
                        BeiZiNewInterstitialActivity.this.f22311E.setVolume(0.0f, 0.0f);
                    }
                } else {
                    BeiZiNewInterstitialActivity.this.f22368v.setImageResource(C5985R.drawable.beizi_voice_on);
                    if (BeiZiNewInterstitialActivity.this.f22311E != null) {
                        BeiZiNewInterstitialActivity.this.f22311E.setVolume(0.0f, 1.0f);
                    }
                }
                BeiZiNewInterstitialActivity.this.f22309C = !r3.f22309C;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5914e implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f22377a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f22378b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f22379c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f22380d;

        public ViewOnClickListenerC5914e(String str, String str2, String str3, String str4) {
            this.f22377a = str;
            this.f22378b = str2;
            this.f22379c = str3;
            this.f22380d = str4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                Intent intent = new Intent(BeiZiNewInterstitialActivity.this, (Class<?>) DownloadAppInfoActivity.class);
                intent.putExtra("title_content_key", this.f22377a);
                intent.putExtra("privacy_content_key", this.f22378b);
                intent.putExtra("permission_content_key", this.f22379c);
                intent.putExtra("intro_content_key", this.f22380d);
                intent.setFlags(268435456);
                BeiZiNewInterstitialActivity.this.startActivity(intent);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5915f implements C6740wl.c {
        public C5915f() {
        }

        @Override // com.beizi.fusion.C6740wl.c
        /* JADX INFO: renamed from: a */
        public void mo19096a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
            AbstractC6440nh.m23342a("BeiZisAd", "handleRegionalClickViewContent click");
            BeiZiNewInterstitialActivity.this.m19040a(str, str2, str3, str4, str5, str6, str7, str8, 0);
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5916g implements C6669vn.f {
        public C5916g() {
        }

        @Override // com.beizi.fusion.C6669vn.f
        /* JADX INFO: renamed from: a */
        public void mo19097a() {
            AbstractC6440nh.m23342a("BeiZisAd", "handleShakeViewContent click");
            BeiZiNewInterstitialActivity.this.m19047d();
            BeiZiNewInterstitialActivity.this.m19040a("", "", "", "", "", "", "", "", 2);
            BeiZiNewInterstitialActivity.this.m19090C();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5917h implements C6446nn.d {
        public C5917h() {
        }

        @Override // com.beizi.fusion.C6446nn.d
        /* JADX INFO: renamed from: a */
        public void mo19098a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
            if (BeiZiNewInterstitialActivity.this.f22328V == null || !BeiZiNewInterstitialActivity.this.f22328V.m22994a()) {
                return;
            }
            AbstractC6440nh.m23342a("BeiZisAd", "handleScrollViewContent scroll click");
            BeiZiNewInterstitialActivity.this.m19040a(str, str2, str3, str4, str5, str6, str7, str8, 0);
        }

        @Override // com.beizi.fusion.C6446nn.d
        /* JADX INFO: renamed from: b */
        public void mo19099b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
            AbstractC6440nh.m23342a("BeiZisAd", "handleScrollViewContent scroll");
            BeiZiNewInterstitialActivity.this.m19040a(str, str2, str3, str4, str5, str6, str7, str8, 1);
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$i */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5918i implements C6569s7.e {
        public C5918i() {
        }

        @Override // com.beizi.fusion.C6569s7.e
        /* JADX INFO: renamed from: a */
        public void mo19100a() {
            AbstractC6440nh.m23342a("BeiZisAd", "handleEulerAngleViewContent click");
            BeiZiNewInterstitialActivity.this.m19040a("", "", "", "", "", "", "", "", 2);
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$j */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5919j implements C6387m8.b {
        public C5919j() {
        }

        @Override // com.beizi.fusion.C6387m8.b
        /* JADX INFO: renamed from: a */
        public void mo19101a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
            AbstractC6440nh.m23342a("BeiZisAd", "handleFullScreenClickContent click");
            BeiZiNewInterstitialActivity.this.m19040a(str, str2, str3, str4, str5, str6, str7, str8, 0);
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$k */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class HandlerC5920k extends Handler {
        public HandlerC5920k(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 10001) {
                BeiZiNewInterstitialActivity.this.m19063l();
                return;
            }
            if (i != 10010) {
                return;
            }
            try {
                Handler handler = BeiZiNewInterstitialActivity.this.f22334a0;
                if (handler != null) {
                    handler.sendEmptyMessageDelayed(10010, 1000L);
                }
                if (BeiZiNewInterstitialActivity.this.f22310D && BeiZiNewInterstitialActivity.this.f22371y != null && BeiZiNewInterstitialActivity.this.f22371y.isPlaying()) {
                    BeiZiNewInterstitialActivity.this.m19036a(BeiZiNewInterstitialActivity.this.f22371y.getDuration(), BeiZiNewInterstitialActivity.this.f22371y.getCurrentPosition());
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$l */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5921l extends TimerTask {

        /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$l$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int duration;
                try {
                    if (BeiZiNewInterstitialActivity.this.f22349i == null || (duration = (BeiZiNewInterstitialActivity.this.f22371y.getDuration() - BeiZiNewInterstitialActivity.this.f22371y.getCurrentPosition()) / 1000) <= 0) {
                        return;
                    }
                    BeiZiNewInterstitialActivity.this.f22349i.setText(String.valueOf(duration));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public C5921l() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                if (BeiZiNewInterstitialActivity.this.f22371y == null || !BeiZiNewInterstitialActivity.this.f22371y.isPlaying()) {
                    return;
                }
                BeiZiNewInterstitialActivity.this.runOnUiThread(new a());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$m */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5922m implements C6470oj.e {
        public C5922m() {
        }

        @Override // com.beizi.fusion.C6470oj.e
        /* JADX INFO: renamed from: a */
        public void mo19102a() {
            BeiZiNewInterstitialActivity.this.m19063l();
        }

        @Override // com.beizi.fusion.C6470oj.e
        /* JADX INFO: renamed from: b */
        public void mo19103b() {
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$n */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class RunnableC5923n implements Runnable {
        public RunnableC5923n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BeiZiNewInterstitialActivity.this.f22312F) {
                return;
            }
            BeiZiNewInterstitialActivity.this.f22342e0 = 2;
            BeiZiNewInterstitialActivity.this.m19063l();
            BeiZiNewInterstitialActivity.this.m19090C();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$o */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5924o implements BZLpView.InterfaceC6701d {
        public C5924o() {
        }

        @Override // com.beizi.fusion.widget.BZLpView.InterfaceC6701d
        public void onDetachedFromWindow() {
            BeiZiNewInterstitialActivity.this.m19095x();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$p */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class RunnableC5925p implements Runnable {
        public RunnableC5925p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (BeiZiNewInterstitialActivity.this.f22354k0) {
                    BeiZiNewInterstitialActivity.this.m19088z();
                    BeiZiNewInterstitialActivity.this.m19095x();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$q */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class CountDownTimerC5926q extends CountDownTimer {
        public CountDownTimerC5926q(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            try {
                AbstractC6440nh.m23342a("BeiZisAd", DAttrConstant.VIEW_EVENT_FINISH);
                if (!BeiZiNewInterstitialActivity.this.f22314H || BeiZiNewInterstitialActivity.this.f22315I <= 0) {
                    return;
                }
                BeiZiNewInterstitialActivity.this.m19049e();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            try {
                int i = (int) ((j / 1000) + 1);
                if (BeiZiNewInterstitialActivity.this.f22349i != null) {
                    BeiZiNewInterstitialActivity.this.f22349i.setText(String.valueOf(i));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$s */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5928s implements View.OnClickListener {
        public ViewOnClickListenerC5928s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BeiZiNewInterstitialActivity.this.m19029M();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$u */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5930u implements C6549rf.f {
        public C5930u() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            try {
                if (BeiZiNewInterstitialActivity.this.f22367u != null) {
                    BeiZiNewInterstitialActivity.this.f22367u.setImageBitmap(bitmap);
                }
                BeiZiNewInterstitialActivity.this.f22367u.setRectRadius(AbstractC6181eq.m21113a(BeiZiNewInterstitialActivity.this, 6.0f));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$v */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5931v implements View.OnClickListener {
        public ViewOnClickListenerC5931v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                if (BeiZiNewInterstitialActivity.this.f22362p != null) {
                    BeiZiNewInterstitialActivity.this.f22362p.setVisibility(8);
                }
                if (BeiZiNewInterstitialActivity.this.f22371y != null) {
                    BeiZiNewInterstitialActivity.this.f22311E.seekTo(0L, 3);
                    BeiZiNewInterstitialActivity.this.f22371y.start();
                }
                int duration = BeiZiNewInterstitialActivity.this.f22311E.getDuration() / 1000;
                if (BeiZiNewInterstitialActivity.this.f22349i != null) {
                    BeiZiNewInterstitialActivity.this.f22349i.setText(String.valueOf(duration));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$x */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5933x implements MediaPlayer.OnCompletionListener {
        public C5933x() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            AbstractC6440nh.m23342a("BeiZisAd", "onCompletion: 播放完成");
            try {
                BeiZiNewInterstitialActivity.this.f22313G = 0;
                if (BeiZiNewInterstitialActivity.this.f22362p != null) {
                    BeiZiNewInterstitialActivity.this.f22362p.setVisibility(0);
                }
                if (!BeiZiNewInterstitialActivity.this.f22314H || BeiZiNewInterstitialActivity.this.f22315I <= 0) {
                    if (BeiZiNewInterstitialActivity.this.f22314H) {
                        BeiZiNewInterstitialActivity.this.m19049e();
                    } else if (BeiZiNewInterstitialActivity.this.f22349i != null) {
                        BeiZiNewInterstitialActivity.this.f22349i.setText("0");
                    }
                }
                BeiZiNewInterstitialActivity.this.m19013A();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: G */
    private void m19023G() {
        try {
            if (this.f22335b == null) {
                return;
            }
            if (TextUtils.isEmpty(this.f22318L)) {
                View view = this.f22372z;
                if (view != null) {
                    view.setVisibility(8);
                }
                CustomRoundImageView customRoundImageView = this.f22367u;
                if (customRoundImageView != null) {
                    customRoundImageView.setVisibility(8);
                    return;
                }
                return;
            }
            int iM21113a = AbstractC6181eq.m21113a(this, 20.0f);
            CustomRoundImageView customRoundImageView2 = this.f22367u;
            if (customRoundImageView2 != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) customRoundImageView2.getLayoutParams();
                int i = iM21113a * 2;
                layoutParams.width = i;
                layoutParams.height = i;
                this.f22367u.setLayoutParams(layoutParams);
                this.f22367u.setVisibility(0);
            }
            View view2 = this.f22372z;
            if (view2 != null) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view2.getLayoutParams();
                layoutParams2.width = -1;
                layoutParams2.height = iM21113a;
                this.f22372z.setLayoutParams(layoutParams2);
                this.f22372z.setVisibility(0);
            }
            C6549rf.m24132a(this).m24138a(this.f22318L, new C5930u());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: H */
    private void m19024H() {
        RelativeLayout relativeLayout = this.f22359n;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new ViewOnClickListenerC5912c());
        }
        ImageView imageView = this.f22368v;
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC5913d());
        }
    }

    /* JADX INFO: renamed from: I */
    private void m19025I() {
        AdSpacesBean.ComplainBean complain;
        TextView textView;
        try {
            AdSpacesBean.BuyerBean buyerBean = this.f22323Q;
            if (buyerBean == null || (complain = buyerBean.getComplain()) == null || complain.getOpen() != 1 || (textView = this.f22347h) == null) {
                return;
            }
            textView.setVisibility(0);
            this.f22347h.setOnClickListener(new ViewOnClickListenerC5928s());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: J */
    private void m19026J() {
        try {
            C6557rn c6557rn = this.f22335b;
            if (c6557rn == null) {
                return;
            }
            int iM24237F = c6557rn.m24237F();
            if (iM24237F != 2 && iM24237F != 5) {
                return;
            }
            this.f22351j.setVisibility(0);
            String strM24296j = this.f22335b.m24296j();
            String strM24298k = this.f22335b.m24298k();
            String strM24307q = this.f22335b.m24307q();
            String strM24303o = this.f22335b.m24303o();
            String strM24302n = !TextUtils.isEmpty(strM24303o) ? strM24303o : this.f22335b.m24302n();
            String strM24305p = this.f22335b.m24305p();
            String strM24309r = this.f22335b.m24309r();
            this.f22351j.setText(Html.fromHtml("应用名称：" + strM24296j + " | 开发者：" + strM24298k + " | 应用版本：" + strM24307q + " | <u>权限详情</u> | <u>隐私协议</u> | <u>功能介绍</u>"));
            this.f22351j.setOnClickListener(new ViewOnClickListenerC5914e(strM24296j, strM24305p, strM24302n, strM24309r));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: K */
    private void m19027K() {
        try {
            if (!this.f22310D && this.f22366t != null && !TextUtils.isEmpty(this.f22321O)) {
                this.f22366t.setVisibility(0);
                C6549rf.m24132a(this).m24138a(this.f22321O, new C5927r());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: L */
    private void m19028L() {
        try {
            if (this.f22310D && this.f22371y != null && !TextUtils.isEmpty(this.f22321O)) {
                RelativeLayout relativeLayout = this.f22361o;
                if (relativeLayout != null) {
                    AbstractC6826zn.m26387a(relativeLayout, "#000000", 0, (String) null, AbstractC6181eq.m21113a(this, 6.0f));
                }
                ImageView imageView = this.f22368v;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    if (this.f22309C) {
                        this.f22368v.setImageResource(C5985R.drawable.beizi_voice_on);
                    } else {
                        this.f22368v.setImageResource(C5985R.drawable.beizi_voice_off);
                    }
                }
                RelativeLayout relativeLayout2 = this.f22362p;
                if (relativeLayout2 != null) {
                    AbstractC6826zn.m26387a(relativeLayout2, "#66303030", 0, (String) null, AbstractC6181eq.m21113a(this, 6.0f));
                    this.f22362p.setOnClickListener(new ViewOnClickListenerC5931v());
                }
                if (this.f22370x != null) {
                    int iM21113a = AbstractC6181eq.m21113a(this, 54.0f);
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f22370x.getLayoutParams();
                    layoutParams.width = iM21113a;
                    layoutParams.height = iM21113a;
                    this.f22370x.setLayoutParams(layoutParams);
                }
                this.f22371y.setVisibility(0);
                C6800yp.m26184c().m26186a(this, this.f22321O, new C5932w());
                this.f22371y.setOnCompletionListener(new C5933x());
                this.f22371y.setOnPreparedListener(new C5910a());
                this.f22371y.setOnErrorListener(new C5911b());
                if (!this.f22314H || this.f22315I <= 0) {
                    m19091P();
                } else {
                    m19031O();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public void m19029M() {
        try {
            m19070p();
            DialogC6679w5.a aVar = new DialogC6679w5.a(this);
            aVar.m25213a(new C5929t());
            aVar.m25214a().show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: N */
    private void m19030N() {
        C6442nj c6442njM24249R;
        try {
            C6557rn c6557rn = this.f22335b;
            if (c6557rn != null && this.f22337c != null && (c6442njM24249R = c6557rn.m24249R()) != null) {
                this.f22336b0 = new C6470oj();
                this.f22336b0.m23530a(this.f22337c, AbstractC6743wo.m25557h(this), AbstractC6743wo.m25556g(this), c6442njM24249R, new C5922m());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public void m19031O() {
        try {
            this.f22316J = null;
            int i = this.f22315I;
            TextView textView = this.f22349i;
            if (textView != null) {
                try {
                    String string = textView.getText().toString();
                    if (!TextUtils.isEmpty(string) && !"0".equals(string)) {
                        i = Integer.parseInt(string);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.f22349i.setText(String.valueOf(i));
            }
            CountDownTimerC5926q countDownTimerC5926q = new CountDownTimerC5926q(i * 1000, 1000L);
            this.f22316J = countDownTimerC5926q;
            countDownTimerC5926q.start();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: P */
    public void m19091P() {
        try {
            if (this.f22330X == null) {
                this.f22330X = new Timer();
            }
            if (this.f22331Y == null) {
                this.f22331Y = new C5921l();
            }
            this.f22330X.scheduleAtFixedRate(this.f22331Y, 0L, 1000L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            setContentView(C5985R.layout.activity_beizi_interstitial);
            m19053g();
            m19056i();
            m19017D();
            m19025I();
            m19023G();
            m19027K();
            m19028L();
            m19059j();
            m19020E();
            m19024H();
            m19026J();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            C6740wl c6740wl = this.f22324R;
            if (c6740wl != null) {
                c6740wl.m25488b();
            }
            this.f22324R = null;
            C6669vn c6669vn = this.f22325S;
            if (c6669vn != null) {
                c6669vn.m25093k();
            }
            this.f22325S = null;
            C6569s7 c6569s7 = this.f22327U;
            if (c6569s7 != null) {
                c6569s7.m24463j();
            }
            this.f22327U = null;
            C6446nn c6446nn = this.f22326T;
            if (c6446nn != null) {
                c6446nn.m23429b();
            }
            this.f22326T = null;
            C6387m8 c6387m8 = this.f22328V;
            if (c6387m8 != null) {
                c6387m8.m22995b();
            }
            this.f22328V = null;
            Timer timer = this.f22330X;
            if (timer != null) {
                timer.cancel();
            }
            this.f22330X = null;
            TimerTask timerTask = this.f22331Y;
            if (timerTask != null) {
                timerTask.cancel();
            }
            this.f22331Y = null;
            Handler handler = this.f22334a0;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.f22334a0 = null;
            m19051f();
            m19088z();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 || i == 3) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        m19070p();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        m19072q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public void m19013A() {
        C6557rn c6557rnM22692z;
        try {
            C6006aj c6006aj = this.f22333a;
            if (c6006aj == null || (c6557rnM22692z = c6006aj.m22692z()) == null) {
                return;
            }
            c6557rnM22692z.m24262a(this.f22357m, this.f22333a.m22690x());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public void m19014B() {
        C6557rn c6557rnM22692z;
        try {
            C6006aj c6006aj = this.f22333a;
            if (c6006aj == null || (c6557rnM22692z = c6006aj.m22692z()) == null) {
                return;
            }
            c6557rnM22692z.m24285e(this.f22357m, this.f22333a.m22690x());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: D */
    private void m19017D() {
        RelativeLayout.LayoutParams layoutParams;
        double d;
        double d2;
        RelativeLayout.LayoutParams layoutParams2;
        LinearLayout.LayoutParams layoutParams3;
        try {
            int iM21113a = AbstractC6181eq.m21113a(this, 10.0f);
            AbstractC6826zn.m26387a(this.f22341e, "#FFFFFF", 0, (String) null, iM21113a);
            int iM21113a2 = AbstractC6181eq.m21113a(this, 49.0f);
            int iM21113a3 = AbstractC6181eq.m21113a(this, 19.0f);
            int iM21113a4 = AbstractC6181eq.m21113a(this, 8.0f);
            int iM21113a5 = AbstractC6181eq.m21113a(this, 52.0f);
            TextView textView = this.f22347h;
            if (textView != null) {
                AbstractC6826zn.m26387a(textView, "#66303030", 0, (String) null, iM21113a);
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.f22347h.getLayoutParams();
                layoutParams4.width = iM21113a2;
                layoutParams4.height = iM21113a3;
                layoutParams4.setMargins(iM21113a4, iM21113a4, 0, 0);
                layoutParams4.addRule(17);
                this.f22347h.setLayoutParams(layoutParams4);
            }
            ImageView imageView = this.f22368v;
            if (imageView != null && this.f22310D) {
                RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
                layoutParams5.width = iM21113a3;
                layoutParams5.height = iM21113a3;
                layoutParams5.setMargins(0, iM21113a4, iM21113a, 0);
                this.f22368v.setLayoutParams(layoutParams5);
            }
            LinearLayout linearLayout = this.f22343f;
            if (linearLayout != null) {
                RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams6.width = iM21113a5;
                layoutParams6.height = iM21113a3;
                layoutParams6.setMargins(0, iM21113a4, iM21113a4, 0);
                this.f22343f.setLayoutParams(layoutParams6);
                AbstractC6826zn.m26387a(this.f22343f, "#66303030", 0, (String) null, iM21113a);
            }
            TextView textView2 = this.f22349i;
            if (textView2 != null) {
                LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) textView2.getLayoutParams();
                layoutParams7.width = iM21113a3;
                layoutParams7.height = iM21113a3;
                this.f22349i.setLayoutParams(layoutParams7);
                AbstractC6826zn.m26387a(this.f22349i, "#66303030", 0, (String) null, iM21113a * 2);
            }
            ImageView imageView2 = this.f22369w;
            if (imageView2 != null) {
                RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
                layoutParams8.width = iM21113a3;
                layoutParams8.height = iM21113a3;
                layoutParams8.setMargins(0, iM21113a4, iM21113a4, 0);
                this.f22369w.setLayoutParams(layoutParams8);
            }
            int iM25557h = AbstractC6743wo.m25557h(this);
            int iM25556g = AbstractC6743wo.m25556g(this);
            double d3 = iM25557h;
            int i = (int) (0.65d * d3);
            int iM21113a6 = AbstractC6181eq.m21113a(this, 5.0f);
            if (this.f22308B) {
                i = (int) (d3 * 0.85d);
                iM21113a6 = AbstractC6181eq.m21113a(this, 10.0f);
                this.f22364r.setVisibility(0);
                RelativeLayout relativeLayout = this.f22364r;
                if (relativeLayout != null && (layoutParams3 = (LinearLayout.LayoutParams) relativeLayout.getLayoutParams()) != null) {
                    layoutParams3.width = i - (iM21113a6 * 3);
                    layoutParams3.height = -2;
                    if (!TextUtils.isEmpty(this.f22318L) && TextUtils.isEmpty(this.f22319M) && TextUtils.isEmpty(this.f22320N)) {
                        layoutParams3.setMargins(0, iM21113a6, 0, AbstractC6181eq.m21113a(this, 5.0f));
                    } else {
                        layoutParams3.setMargins(0, (int) (((double) iM21113a6) * 1.5d), 0, AbstractC6181eq.m21113a(this, 5.0f));
                    }
                    this.f22364r.setLayoutParams(layoutParams3);
                }
            } else {
                this.f22363q.setVisibility(0);
                RelativeLayout relativeLayout2 = this.f22363q;
                if (relativeLayout2 != null && (layoutParams = (RelativeLayout.LayoutParams) relativeLayout2.getLayoutParams()) != null) {
                    layoutParams.width = i;
                    layoutParams.height = -2;
                    layoutParams.setMargins(0, iM21113a6 * 3, 0, 0);
                    this.f22363q.setLayoutParams(layoutParams);
                }
            }
            LinearLayout linearLayout2 = this.f22341e;
            if (linearLayout2 != null && (layoutParams2 = (RelativeLayout.LayoutParams) linearLayout2.getLayoutParams()) != null) {
                layoutParams2.width = i;
                layoutParams2.height = -2;
                this.f22341e.setLayoutParams(layoutParams2);
                this.f22341e.setPadding(iM21113a6, iM21113a6, iM21113a6, iM21113a6);
            }
            RelativeLayout relativeLayout3 = this.f22361o;
            if (relativeLayout3 != null) {
                int i2 = i - (iM21113a6 * 2);
                if (this.f22308B) {
                    d = i2;
                    d2 = 0.56d;
                } else {
                    d = i2;
                    d2 = 1.78d;
                }
                int i3 = (int) (d * d2);
                double d4 = iM25556g;
                if (i3 > 0.7d * d4) {
                    i3 = (int) (d4 * 0.5d);
                }
                RelativeLayout.LayoutParams layoutParams9 = (RelativeLayout.LayoutParams) relativeLayout3.getLayoutParams();
                if (layoutParams9 != null) {
                    layoutParams9.width = i2;
                    layoutParams9.height = i3;
                    this.f22361o.setLayoutParams(layoutParams9);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: E */
    private void m19020E() {
        try {
            if (TextUtils.isEmpty(this.f22319M) && TextUtils.isEmpty(this.f22320N)) {
                this.f22345g.setVisibility(8);
            } else {
                this.f22345g.setVisibility(0);
            }
            if (this.f22353k != null) {
                if (TextUtils.isEmpty(this.f22319M)) {
                    this.f22353k.setVisibility(8);
                } else {
                    this.f22353k.setVisibility(0);
                    this.f22353k.setText(this.f22319M);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f22353k.getLayoutParams();
                    if (layoutParams != null) {
                        if (TextUtils.isEmpty(this.f22320N)) {
                            layoutParams.setMargins(0, AbstractC6181eq.m21113a(this, 13.0f), 0, 0);
                        } else {
                            layoutParams.setMargins(0, AbstractC6181eq.m21113a(this, 10.0f), 0, 0);
                        }
                        this.f22353k.setLayoutParams(layoutParams);
                    }
                    this.f22353k.setPadding(0, 0, 0, 0);
                }
            }
            if (this.f22355l != null) {
                if (TextUtils.isEmpty(this.f22320N)) {
                    this.f22355l.setVisibility(8);
                } else {
                    this.f22355l.setVisibility(0);
                    this.f22355l.setText(this.f22320N);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f22355l.getLayoutParams();
                    if (TextUtils.isEmpty(this.f22319M)) {
                        layoutParams2.setMargins(0, AbstractC6181eq.m21113a(this, 13.0f), 0, 0);
                    } else {
                        layoutParams2.setMargins(0, AbstractC6181eq.m21113a(this, 8.0f), 0, 0);
                    }
                    if (layoutParams2 != null) {
                        this.f22355l.setLayoutParams(layoutParams2);
                    }
                    this.f22355l.setPadding(0, 0, 0, 0);
                }
            }
            if (this.f22308B) {
                View view = this.f22307A;
                if (view != null) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            if (this.f22307A != null) {
                if (TextUtils.isEmpty(this.f22319M) && TextUtils.isEmpty(this.f22320N) && TextUtils.isEmpty(this.f22318L)) {
                    this.f22307A.setVisibility(8);
                    return;
                }
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f22307A.getLayoutParams();
                layoutParams3.width = -2;
                if (TextUtils.isEmpty(this.f22319M) && TextUtils.isEmpty(this.f22320N) && !TextUtils.isEmpty(this.f22318L)) {
                    layoutParams3.height = AbstractC6181eq.m21113a(this, 5.0f);
                } else {
                    layoutParams3.height = AbstractC6181eq.m21113a(this, 10.0f);
                }
                this.f22307A.setLayoutParams(layoutParams3);
                this.f22307A.setVisibility(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public void m19022F() {
        try {
            if (this.f22371y == null) {
                return;
            }
            int width = this.f22361o.getWidth();
            int height = this.f22361o.getHeight();
            this.f22371y.measure(0, 0);
            int measuredWidth = this.f22371y.getMeasuredWidth();
            int measuredHeight = this.f22371y.getMeasuredHeight();
            float f = (float) ((((double) measuredWidth) * 1.0d) / ((double) measuredHeight));
            ViewGroup.LayoutParams layoutParams = this.f22371y.getLayoutParams();
            int i = -2;
            int i2 = -1;
            if (measuredWidth < width && (measuredHeight > height || width - measuredWidth > height - measuredHeight)) {
                i2 = -2;
                i = -1;
            }
            if (layoutParams != null) {
                layoutParams.width = i2;
                layoutParams.height = i;
                this.f22371y.setLayoutParams(layoutParams);
            }
            if (Math.abs((this.f22308B ? 1.78f : 0.56f) - f) < 0.0f || Math.abs(r0) > 0.15d) {
                return;
            }
            this.f22371y.setOutlineProvider(new C6097bp(AbstractC6181eq.m21113a(this, 6.0f)));
            this.f22371y.setClipToOutline(true);
            RelativeLayout relativeLayout = this.f22361o;
            if (relativeLayout != null) {
                AbstractC6826zn.m26387a(relativeLayout, "#FFFFFF", 0, (String) null, AbstractC6181eq.m21113a(this, 6.0f));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m19045c() {
        Handler handler;
        try {
            int iM19093h = m19093h();
            if (iM19093h > 0 && (handler = this.f22334a0) != null) {
                handler.postDelayed(new RunnableC5923n(), iM19093h);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m19047d() {
        try {
            C6217g5 c6217g5 = this.f22338c0;
            if (c6217g5 != null && this.f22325S != null && this.f22342e0 == 1) {
                double dM21442b = c6217g5.m21442b();
                double dM21438a = this.f22338c0.m21438a();
                double dM25089d = this.f22325S.m25089d();
                double dM25092e = this.f22325S.m25092e();
                if (dM21438a > 0.0d && dM25089d > 0.0d && dM25089d < dM21438a) {
                    this.f22342e0 = 2;
                } else {
                    if (dM21442b <= 0.0d || dM25092e <= 0.0d || dM25092e >= dM21442b) {
                        return;
                    }
                    this.f22342e0 = 2;
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m19049e() {
        CountDownTimer countDownTimer = this.f22316J;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f22316J = null;
        }
        C6006aj c6006aj = this.f22333a;
        if (c6006aj != null) {
            c6006aj.m19527O();
        }
        finish();
    }

    /* JADX INFO: renamed from: f */
    private void m19051f() {
        try {
            C6470oj c6470oj = this.f22336b0;
            if (c6470oj != null) {
                c6470oj.m23531b();
            }
            this.f22336b0 = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: g */
    private void m19053g() {
        this.f22337c = (RelativeLayout) findViewById(C5985R.id.beizi_interstitial_root_container_rl);
        this.f22357m = (RelativeLayout) findViewById(C5985R.id.beizi_interstitial_ad_content_rl);
        this.f22341e = (LinearLayout) findViewById(C5985R.id.beizi_interstitial_ad_container_ll);
        this.f22339d = (RelativeLayout) findViewById(C5985R.id.beizi_interstitial_ad_content_container_rl);
        this.f22347h = (TextView) findViewById(C5985R.id.beizi_interstitial_ad_complain_tv);
        this.f22359n = (RelativeLayout) findViewById(C5985R.id.beizi_interstitial_ad_close_container_rl);
        this.f22343f = (LinearLayout) findViewById(C5985R.id.beizi_interstitial_ad_close_text_container_ll);
        this.f22369w = (ImageView) findViewById(C5985R.id.beizi_interstitial_ad_close_iv);
        this.f22349i = (TextView) findViewById(C5985R.id.beizi_interstitial_ad_countdown_tv);
        this.f22361o = (RelativeLayout) findViewById(C5985R.id.beizi_interstitial_ad_material_container_rl);
        this.f22362p = (RelativeLayout) findViewById(C5985R.id.beizi_interstitial_ad_video_replay_container_rl);
        this.f22370x = (ImageView) findViewById(C5985R.id.beizi_interstitial_ad_video_replay_iv);
        this.f22365s = (FrameLayout) findViewById(C5985R.id.beizi_interstitial_ad_logo_container_fl);
        this.f22366t = (CustomRoundImageView) findViewById(C5985R.id.beizi_interstitial_ad_img_iv);
        this.f22371y = (VideoView) findViewById(C5985R.id.beizi_interstitial_ad_video_vv);
        this.f22367u = (CustomRoundImageView) findViewById(C5985R.id.beizi_interstitial_ad_app_icon_iv);
        this.f22372z = findViewById(C5985R.id.beizi_interstitial_ad_divide_view);
        this.f22368v = (ImageView) findViewById(C5985R.id.beizi_interstitial_ad_voice_iv);
        this.f22345g = (LinearLayout) findViewById(C5985R.id.beizi_interstitial_ad_title_container_ll);
        this.f22353k = (TextView) findViewById(C5985R.id.beizi_interstitial_ad_title_tv);
        this.f22355l = (TextView) findViewById(C5985R.id.beizi_interstitial_ad_subtitle_tv);
        this.f22307A = findViewById(C5985R.id.beizi_interstitial_ad_title_divider_view);
        this.f22364r = (RelativeLayout) findViewById(C5985R.id.beizi_interstitial_ad_interaction_container_landscape_rl);
        this.f22363q = (RelativeLayout) findViewById(C5985R.id.beizi_interstitial_ad_interaction_container_portrait_rl);
        this.f22351j = (TextView) findViewById(C5985R.id.beizi_interstitial_ad_app_download_info_tv);
    }

    /* JADX INFO: renamed from: i */
    private void m19056i() {
        try {
            C6006aj c6006aj = C6006aj.f22784Q;
            this.f22333a = c6006aj;
            this.f22323Q = c6006aj.m22674g();
            this.f22332Z = this.f22333a.m22649C();
            AdSpacesBean.BuyerBean buyerBean = this.f22323Q;
            if (buyerBean == null) {
                return;
            }
            if (buyerBean.getTemplate() == 1) {
                this.f22308B = true;
            } else {
                this.f22308B = false;
            }
            C6557rn c6557rnM22692z = this.f22333a.m22692z();
            this.f22335b = c6557rnM22692z;
            if (c6557rnM22692z == null) {
                return;
            }
            this.f22322P = c6557rnM22692z.m24276c();
            boolean zM24306p0 = this.f22335b.m24306p0();
            this.f22310D = zM24306p0;
            if (zM24306p0) {
                this.f22321O = this.f22335b.m24290f0();
            } else {
                this.f22321O = this.f22335b.m24236E();
            }
            this.f22318L = this.f22335b.m24300m();
            this.f22314H = this.f22335b.m24293h0();
            this.f22315I = this.f22335b.m24243L();
            this.f22319M = this.f22335b.m24279c0();
            this.f22320N = this.f22335b.m24257Z();
            this.f22309C = !this.f22335b.m24301m0();
            C6217g5 c6217g5M24314w = this.f22335b.m24314w();
            this.f22338c0 = c6217g5M24314w;
            if (c6217g5M24314w != null) {
                int iM21445c = c6217g5M24314w.m21445c();
                this.f22340d0 = iM21445c;
                if (iM21445c != 0) {
                    this.f22342e0 = this.f22338c0.m21449f() + 1;
                }
            }
            this.f22344f0 = this.f22335b.m24238G();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: j */
    private void m19059j() {
        try {
            if (!m19084w()) {
                this.f22343f.setVisibility(8);
                this.f22369w.setVisibility(0);
            } else {
                this.f22343f.setVisibility(0);
                this.f22369w.setVisibility(8);
                this.f22343f.measure(0, 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m19061k() {
        C6557rn c6557rnM22692z;
        try {
            C6006aj c6006aj = this.f22333a;
            if (c6006aj == null || (c6557rnM22692z = c6006aj.m22692z()) == null) {
                return;
            }
            c6557rnM22692z.m24289f(this.f22341e, this.f22333a.m22690x());
            this.f22333a.m19528P();
            m19030N();
            m19086y();
            m19045c();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m19063l() {
        int width;
        int height;
        try {
            if (this.f22312F) {
                return;
            }
            int[] iArr = new int[2];
            if (this.f22308B) {
                width = this.f22364r.getWidth();
                height = this.f22364r.getHeight();
                this.f22364r.getLocationOnScreen(iArr);
            } else {
                width = this.f22363q.getWidth();
                height = this.f22363q.getHeight();
                this.f22363q.getLocationOnScreen(iArr);
            }
            int[] iArrM24190b = AbstractC6555rl.m24190b(width / 2, height / 2);
            m19040a(String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1]), String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1]), 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: m */
    private void m19065m() {
        AdSpacesBean.BuyerBean.EulerAngleViewBean eulerAngleRule;
        try {
            if (this.f22323Q != null && !m19094u() && !C6508q1.m23854i().m23881v() && (eulerAngleRule = this.f22323Q.getEulerAngleRule()) != null) {
                C6569s7 c6569s7 = new C6569s7(this, eulerAngleRule, this.f22323Q.getSpaceId(), this.f22322P);
                this.f22327U = c6569s7;
                if (this.f22308B) {
                    c6569s7.m24461b(this.f22364r);
                } else {
                    c6569s7.m24461b(this.f22363q);
                }
                this.f22327U.m24460a(new C5918i());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: n */
    private void m19067n() {
        AdSpacesBean.BuyerBean.FullScreenClickBean fullScreenClick;
        try {
            AdSpacesBean.BuyerBean buyerBean = this.f22323Q;
            if (buyerBean == null || (fullScreenClick = buyerBean.getFullScreenClick()) == null) {
                return;
            }
            C6387m8 c6387m8 = new C6387m8(this, fullScreenClick, this.f22322P);
            this.f22328V = c6387m8;
            c6387m8.m22993a(this.f22357m, new C5919j());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public void m19068o() {
        try {
            if (this.f22323Q == null) {
                return;
            }
            m19067n();
            m19074r();
            m19079t();
            m19076s();
            m19065m();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: p */
    private void m19070p() {
        try {
            if (this.f22371y != null && this.f22310D) {
                if (this.f22362p.getVisibility() == 0) {
                    this.f22313G = 0;
                } else {
                    int currentPosition = this.f22371y.getCurrentPosition();
                    if (currentPosition > 0) {
                        this.f22313G = currentPosition;
                    }
                }
                this.f22371y.pause();
            }
            C6669vn c6669vn = this.f22325S;
            if (c6669vn != null) {
                c6669vn.m25094l();
            }
            C6569s7 c6569s7 = this.f22327U;
            if (c6569s7 != null) {
                c6569s7.m24464k();
            }
            CountDownTimer countDownTimer = this.f22316J;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.f22316J = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m19072q() {
        try {
            VideoView videoView = this.f22371y;
            if (videoView != null && this.f22310D && !videoView.isPlaying()) {
                this.f22371y.resume();
            }
            C6669vn c6669vn = this.f22325S;
            if (c6669vn != null) {
                c6669vn.m25095m();
            }
            C6569s7 c6569s7 = this.f22327U;
            if (c6569s7 != null) {
                c6569s7.m24465l();
            }
            if (!this.f22317K && this.f22314H && this.f22315I > 0) {
                m19031O();
            }
            this.f22317K = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: r */
    private void m19074r() {
        try {
            AdSpacesBean.BuyerBean buyerBean = this.f22323Q;
            if (buyerBean == null) {
                return;
            }
            AdSpacesBean.BuyerBean.RegionalClickViewBean regionalClickView = buyerBean.getRegionalClickView();
            if (regionalClickView == null) {
                regionalClickView = new AdSpacesBean.BuyerBean.RegionalClickViewBean();
                regionalClickView.setBackgroundAlpha(1.0d);
                regionalClickView.setBackgroundColor("#3976FF");
                regionalClickView.setTitle("点击跳转网页或第三方应用");
                regionalClickView.setTitleColor("#FFFFFF");
            }
            C6740wl c6740wl = new C6740wl(this, regionalClickView, this.f22322P, this.f22332Z);
            this.f22324R = c6740wl;
            if (this.f22308B) {
                c6740wl.m25489b(this.f22364r);
            } else {
                c6740wl.m25489b(this.f22363q);
            }
            this.f22324R.m25487a(new C5915f());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: s */
    private void m19076s() {
        AdSpacesBean.BuyerBean.ScrollClickBean scrollClick;
        try {
            AdSpacesBean.BuyerBean buyerBean = this.f22323Q;
            if (buyerBean == null || (scrollClick = buyerBean.getScrollClick()) == null) {
                return;
            }
            C6446nn c6446nn = new C6446nn(this, scrollClick, this.f22323Q.getSpaceId(), this.f22322P);
            this.f22326T = c6446nn;
            c6446nn.m23428a(m19082v());
            if (this.f22308B) {
                this.f22326T.m23430b(this.f22364r);
            } else {
                this.f22326T.m23430b(this.f22363q);
            }
            this.f22326T.m23427a(this.f22357m, new C5917h());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: t */
    private void m19079t() {
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView;
        try {
            if (this.f22323Q != null && !m19094u() && !C6508q1.m23854i().m23881v() && (shakeView = this.f22323Q.getShakeView()) != null) {
                C6669vn c6669vn = new C6669vn(this, shakeView, this.f22323Q.getSpaceId(), this.f22322P);
                this.f22325S = c6669vn;
                if (this.f22308B) {
                    c6669vn.m25091d(this.f22364r);
                } else {
                    c6669vn.m25091d(this.f22363q);
                }
                C6217g5 c6217g5 = this.f22338c0;
                if (c6217g5 != null) {
                    this.f22325S.m25079a(c6217g5.m21442b());
                }
                this.f22325S.m25083a(new C5916g());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: v */
    private boolean m19082v() {
        C6823zk c6823zkM24250S;
        try {
            C6557rn c6557rn = this.f22335b;
            if (c6557rn == null || (c6823zkM24250S = c6557rn.m24250S()) == null) {
                return false;
            }
            return c6823zkM24250S.m26351d() == 1;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: w */
    private boolean m19084w() {
        if (this.f22310D) {
            return true;
        }
        return this.f22314H && this.f22315I > 0;
    }

    /* JADX INFO: renamed from: y */
    private void m19086y() {
        C6823zk c6823zkM24250S;
        int iM26345a;
        C6557rn c6557rn = this.f22335b;
        if (c6557rn == null || this.f22334a0 == null) {
            return;
        }
        try {
            if (!this.f22312F && (c6823zkM24250S = c6557rn.m24250S()) != null && (iM26345a = c6823zkM24250S.m26345a()) > 0) {
                this.f22334a0.sendEmptyMessageDelayed(10001, iM26345a);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public void m19088z() {
        BZLpView bZLpView;
        BZLpView bZLpView2;
        try {
            ViewGroup viewGroup = this.f22346g0;
            if (viewGroup != null && (bZLpView2 = this.f22348h0) != null) {
                viewGroup.removeView(bZLpView2);
            }
            this.f22346g0 = null;
            RelativeLayout relativeLayout = this.f22339d;
            if (relativeLayout != null && (bZLpView = this.f22348h0) != null) {
                relativeLayout.removeView(bZLpView);
            }
            this.f22348h0 = null;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: C */
    public void m19090C() {
        try {
            C6217g5 c6217g5 = this.f22338c0;
            if (c6217g5 != null) {
                int iM21445c = c6217g5.m21445c();
                this.f22340d0 = iM21445c;
                if (iM21445c != 0) {
                    this.f22342e0 = this.f22338c0.m21449f() + 1;
                } else {
                    this.f22342e0 = 0;
                }
            } else {
                this.f22342e0 = 0;
            }
            C6557rn c6557rn = this.f22335b;
            if (c6557rn != null) {
                c6557rn.m24270b(this.f22342e0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: h */
    public int m19093h() {
        C6551rh c6551rhM21448e;
        try {
            C6217g5 c6217g5 = this.f22338c0;
            if (c6217g5 == null || (c6551rhM21448e = c6217g5.m21448e()) == null) {
                return 0;
            }
            int iM24174a = c6551rhM21448e.m24174a();
            if (iM24174a > 0) {
                if (c6551rhM21448e.m24183e() != 2) {
                    return 0;
                }
            }
            return iM24174a;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: u */
    public boolean m19094u() {
        try {
            C6217g5 c6217g5 = this.f22338c0;
            if (c6217g5 != null) {
                if (c6217g5.m21447d() == 1) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public void m19095x() {
        try {
            if (!this.f22352j0) {
                m19072q();
                return;
            }
            C6669vn c6669vn = this.f22325S;
            if (c6669vn != null) {
                c6669vn.m25095m();
                this.f22325S.m25080a(1.9d, 1.5d);
            }
            if (this.f22327U != null) {
                this.f22325S.m25095m();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0153 A[Catch: Exception -> 0x0058, TryCatch #3 {Exception -> 0x0058, blocks: (B:3:0x0006, B:6:0x0010, B:9:0x0016, B:12:0x001e, B:15:0x0026, B:17:0x002f, B:20:0x005b, B:24:0x0076, B:55:0x0131, B:57:0x0153, B:64:0x017e, B:66:0x0184, B:68:0x0188, B:70:0x0193, B:80:0x01a6, B:82:0x01aa, B:83:0x01ae, B:85:0x01b2, B:86:0x01c1, B:88:0x01c5, B:78:0x01a1, B:79:0x01a4, B:59:0x015d, B:60:0x0165, B:63:0x016e, B:53:0x0128, B:25:0x007f), top: B:97:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[Catch: Exception -> 0x0058, TryCatch #3 {Exception -> 0x0058, blocks: (B:3:0x0006, B:6:0x0010, B:9:0x0016, B:12:0x001e, B:15:0x0026, B:17:0x002f, B:20:0x005b, B:24:0x0076, B:55:0x0131, B:57:0x0153, B:64:0x017e, B:66:0x0184, B:68:0x0188, B:70:0x0193, B:80:0x01a6, B:82:0x01aa, B:83:0x01ae, B:85:0x01b2, B:86:0x01c1, B:88:0x01c5, B:78:0x01a1, B:79:0x01a4, B:59:0x015d, B:60:0x0165, B:63:0x016e, B:53:0x0128, B:25:0x007f), top: B:97:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01aa A[Catch: Exception -> 0x0058, TryCatch #3 {Exception -> 0x0058, blocks: (B:3:0x0006, B:6:0x0010, B:9:0x0016, B:12:0x001e, B:15:0x0026, B:17:0x002f, B:20:0x005b, B:24:0x0076, B:55:0x0131, B:57:0x0153, B:64:0x017e, B:66:0x0184, B:68:0x0188, B:70:0x0193, B:80:0x01a6, B:82:0x01aa, B:83:0x01ae, B:85:0x01b2, B:86:0x01c1, B:88:0x01c5, B:78:0x01a1, B:79:0x01a4, B:59:0x015d, B:60:0x0165, B:63:0x016e, B:53:0x0128, B:25:0x007f), top: B:97:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ae A[Catch: Exception -> 0x0058, TryCatch #3 {Exception -> 0x0058, blocks: (B:3:0x0006, B:6:0x0010, B:9:0x0016, B:12:0x001e, B:15:0x0026, B:17:0x002f, B:20:0x005b, B:24:0x0076, B:55:0x0131, B:57:0x0153, B:64:0x017e, B:66:0x0184, B:68:0x0188, B:70:0x0193, B:80:0x01a6, B:82:0x01aa, B:83:0x01ae, B:85:0x01b2, B:86:0x01c1, B:88:0x01c5, B:78:0x01a1, B:79:0x01a4, B:59:0x015d, B:60:0x0165, B:63:0x016e, B:53:0x0128, B:25:0x007f), top: B:97:0x0006 }] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m19092b() {
        C6217g5 c6217g5;
        C6551rh c6551rhM21448e;
        int width;
        int height;
        int iM25097a;
        int iM25097a2;
        int iM25097a3;
        int iM25097a4;
        int iM24181d;
        Handler handler;
        try {
            if (!TextUtils.isEmpty(this.f22344f0) && (c6217g5 = this.f22338c0) != null && (c6551rhM21448e = c6217g5.m21448e()) != null && c6551rhM21448e.m24183e() != 0) {
                m19088z();
                if (this.f22350i0) {
                    C6205fl c6205fl = new C6205fl();
                    c6205fl.m21231f("0");
                    c6205fl.m21233g("0");
                    c6205fl.m21229e("100%");
                    c6205fl.m21225c("100%");
                    c6551rhM21448e.m24178b(2);
                    c6551rhM21448e.m24182d(1);
                    c6551rhM21448e.m24180c(0);
                    c6551rhM21448e.m24175a(0);
                    c6551rhM21448e.m24176a(c6205fl);
                    this.f22338c0.m21441a(c6551rhM21448e);
                    this.f22354k0 = false;
                }
                this.f22350i0 = true;
                BZLpView bZLpView = new BZLpView(this);
                this.f22348h0 = bZLpView;
                bZLpView.setData(this.f22344f0);
                int iM24177b = c6551rhM21448e.m24177b();
                C6205fl c6205flM24179c = c6551rhM21448e.m24179c();
                if (iM24177b != 0 && iM24177b != 1) {
                    width = AbstractC6670vo.m25116j(this);
                    height = AbstractC6670vo.m25113g(this);
                } else {
                    width = this.f22339d.getWidth();
                    height = this.f22339d.getHeight();
                }
                if (c6205flM24179c != null) {
                    try {
                        String strM21228e = c6205flM24179c.m21228e();
                        String strM21224c = c6205flM24179c.m21224c();
                        String strM21230f = c6205flM24179c.m21230f();
                        String strM21232g = c6205flM24179c.m21232g();
                        if (strM21228e.endsWith("%")) {
                            iM25097a = (Integer.parseInt(strM21228e.substring(0, strM21228e.indexOf("%"))) * width) / 100;
                        } else {
                            iM25097a = AbstractC6670vo.m25097a(this, Integer.parseInt(strM21228e));
                        }
                        try {
                            if (strM21224c.endsWith("%")) {
                                iM25097a2 = (Integer.parseInt(strM21224c.substring(0, strM21224c.indexOf("%"))) * height) / 100;
                            } else {
                                iM25097a2 = AbstractC6670vo.m25097a(this, Integer.parseInt(strM21224c));
                            }
                            try {
                                if (strM21230f.endsWith("%")) {
                                    iM25097a3 = (Integer.parseInt(strM21230f.substring(0, strM21230f.indexOf("%"))) * width) / 100;
                                } else {
                                    iM25097a3 = AbstractC6670vo.m25097a(this, Integer.parseInt(strM21230f));
                                }
                                try {
                                    if (strM21232g.endsWith("%")) {
                                        iM25097a4 = (Integer.parseInt(strM21232g.substring(0, strM21232g.indexOf("%"))) * height) / 100;
                                    } else {
                                        iM25097a4 = AbstractC6670vo.m25097a(this, Integer.parseInt(strM21232g));
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    e.printStackTrace();
                                    iM25097a4 = 0;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                iM25097a3 = 0;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            iM25097a2 = 0;
                            iM25097a3 = iM25097a2;
                            e.printStackTrace();
                            iM25097a4 = 0;
                            this.f22348h0.setLayoutParams(new FrameLayout.LayoutParams(iM25097a, iM25097a2));
                            this.f22348h0.setX(iM25097a3);
                            this.f22348h0.setY(iM25097a4);
                            this.f22348h0.setOnDetachedFromWindowListener(new C5924o());
                            if (iM24177b != 0) {
                            }
                            iM24181d = c6551rhM21448e.m24181d();
                            if (iM24181d > 0) {
                                handler.postDelayed(new RunnableC5925p(), iM24181d);
                            }
                            if (iM24177b != 0) {
                            }
                            if (this.f22352j0) {
                            }
                        }
                    } catch (Exception e4) {
                        e = e4;
                        iM25097a = 0;
                        iM25097a2 = 0;
                    }
                } else {
                    iM25097a4 = 0;
                    iM25097a = 0;
                    iM25097a2 = 0;
                    iM25097a3 = 0;
                }
                this.f22348h0.setLayoutParams(new FrameLayout.LayoutParams(iM25097a, iM25097a2));
                this.f22348h0.setX(iM25097a3);
                this.f22348h0.setY(iM25097a4);
                this.f22348h0.setOnDetachedFromWindowListener(new C5924o());
                if (iM24177b != 0) {
                    this.f22339d.addView(this.f22348h0, 0);
                } else if (iM24177b == 1) {
                    this.f22339d.addView(this.f22348h0);
                } else {
                    View rootView = this.f22339d.getRootView();
                    if (rootView == null) {
                        return;
                    }
                    ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.content);
                    this.f22346g0 = viewGroup;
                    viewGroup.addView(this.f22348h0);
                }
                iM24181d = c6551rhM21448e.m24181d();
                if (iM24181d > 0 && (handler = this.f22334a0) != null) {
                    handler.postDelayed(new RunnableC5925p(), iM24181d);
                }
                if (iM24177b != 0) {
                    this.f22352j0 = true;
                } else if ((iM25097a3 < width && iM25097a3 > (-width)) || (iM25097a4 < height && iM25097a4 > (-height))) {
                    this.f22352j0 = false;
                } else {
                    this.f22352j0 = true;
                }
                if (this.f22352j0) {
                    m19070p();
                    return;
                }
                C6669vn c6669vn = this.f22325S;
                if (c6669vn != null) {
                    c6669vn.m25095m();
                    this.f22325S.m25080a(1.9d, 1.5d);
                }
                if (this.f22327U != null) {
                    this.f22325S.m25095m();
                }
            }
        } catch (Exception e5) {
            e5.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$w */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5932w implements C6800yp.e {
        public C5932w() {
        }

        @Override // com.beizi.fusion.C6800yp.e
        /* JADX INFO: renamed from: a */
        public void mo19107a(String str) {
            try {
                AbstractC6440nh.m23342a("BeiZisAd", "onVideoLoaded: 加载成功");
                BeiZiNewInterstitialActivity.this.f22371y.setVideoPath(str);
                BeiZiNewInterstitialActivity.this.f22371y.requestFocus();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.beizi.fusion.C6800yp.e
        /* JADX INFO: renamed from: a */
        public void mo19106a() {
            BeiZiNewInterstitialActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19034a() {
        try {
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
            FrameLayout frameLayoutM21117b = AbstractC6181eq.m21117b(this, this.f22335b.m24240I());
            frameLayoutM21117b.setVisibility(0);
            linearLayout.addView(frameLayoutM21117b, new LinearLayout.LayoutParams(-2, -2, 17.0f));
            View viewM21114a = AbstractC6181eq.m21114a(this, this.f22335b.m24292h());
            viewM21114a.setVisibility(0);
            linearLayout.addView(viewM21114a, new LinearLayout.LayoutParams(-2, -2, 17.0f));
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewM21114a.getLayoutParams();
            layoutParams.setMargins(5, 0, 0, 0);
            layoutParams.gravity = 17;
            viewM21114a.setLayoutParams(layoutParams);
            if (this.f22365s != null) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 85);
                int iM21113a = AbstractC6181eq.m21113a(this, 8.0f);
                layoutParams2.setMargins(0, 0, iM21113a, iM21113a);
                this.f22365s.addView(linearLayout, layoutParams2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$t */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5929t implements DialogC6679w5.b {
        public C5929t() {
        }

        @Override // com.beizi.fusion.DialogC6679w5.b
        /* JADX INFO: renamed from: a */
        public void mo19105a(String str) {
            try {
                if (BeiZiNewInterstitialActivity.this.f22333a == null) {
                    return;
                }
                BeiZiNewInterstitialActivity.this.f22333a.m19534g(str);
                BeiZiNewInterstitialActivity.this.f22333a.m19527O();
                BeiZiNewInterstitialActivity.this.finish();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.beizi.fusion.DialogC6679w5.b
        /* JADX INFO: renamed from: a */
        public void mo19104a() {
            BeiZiNewInterstitialActivity.this.m19072q();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewInterstitialActivity$r */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5927r implements C6549rf.f {
        public C5927r() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            try {
                if (BeiZiNewInterstitialActivity.this.f22366t != null) {
                    if (BeiZiNewInterstitialActivity.this.f22361o != null) {
                        BeiZiNewInterstitialActivity.this.f22361o.measure(0, 0);
                        ViewGroup.LayoutParams layoutParams = BeiZiNewInterstitialActivity.this.f22366t.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = BeiZiNewInterstitialActivity.this.f22361o.getMeasuredWidth();
                            layoutParams.height = BeiZiNewInterstitialActivity.this.f22361o.getMeasuredHeight();
                            BeiZiNewInterstitialActivity.this.f22366t.setLayoutParams(layoutParams);
                        }
                    }
                    BeiZiNewInterstitialActivity.this.f22366t.setRectRadius(AbstractC6181eq.m21113a(BeiZiNewInterstitialActivity.this, 6.0f));
                    BeiZiNewInterstitialActivity.this.f22366t.setBackground(new BitmapDrawable(AbstractC6605tf.m24638a(BeiZiNewInterstitialActivity.this, bitmap, 20.0f)));
                    BeiZiNewInterstitialActivity.this.f22366t.setImageBitmap(bitmap);
                    BeiZiNewInterstitialActivity.this.m19034a();
                    BeiZiNewInterstitialActivity.this.m19068o();
                    BeiZiNewInterstitialActivity.this.m19061k();
                    if (!BeiZiNewInterstitialActivity.this.f22314H || BeiZiNewInterstitialActivity.this.f22315I <= 0) {
                        return;
                    }
                    BeiZiNewInterstitialActivity.this.m19031O();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
            BeiZiNewInterstitialActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19040a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i) {
        C6557rn c6557rnM22692z;
        try {
            if (this.f22333a != null && hasWindowFocus() && (c6557rnM22692z = this.f22333a.m22692z()) != null) {
                String strM22690x = this.f22333a.m22690x();
                C6245h5 c6245h5 = new C6245h5();
                c6245h5.m21776g(str);
                c6245h5.m21768c(str5);
                c6245h5.m21778h(str2);
                c6245h5.m21770d(str6);
                c6245h5.m21772e(str3);
                c6245h5.m21764a(str7);
                c6245h5.m21774f(str4);
                c6245h5.m21766b(str8);
                c6245h5.m21763a(this.f22342e0);
                c6557rnM22692z.m24278c(true);
                c6557rnM22692z.m24270b(this.f22342e0);
                c6557rnM22692z.m24261a(this.f22341e, c6245h5, String.valueOf(System.currentTimeMillis()), String.valueOf(System.currentTimeMillis() + 10), this.f22312F, strM22690x, i);
                this.f22312F = true;
                m19092b();
                this.f22333a.m19526N();
                C6470oj c6470oj = this.f22336b0;
                if (c6470oj != null) {
                    c6470oj.m23532c();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19036a(int i, int i2) {
        double d = i2;
        double d2 = i;
        if (d >= 0.25d * d2 && !this.f22356l0) {
            this.f22356l0 = true;
            m19035a(25);
        }
        if (d >= 0.5d * d2 && !this.f22358m0) {
            this.f22358m0 = true;
            m19035a(50);
        }
        if (d < d2 * 0.75d || this.f22360n0) {
            return;
        }
        this.f22360n0 = true;
        m19035a(75);
    }

    /* JADX INFO: renamed from: a */
    private void m19035a(int i) {
        C6557rn c6557rnM22692z;
        C6006aj c6006aj = this.f22333a;
        if (c6006aj == null || (c6557rnM22692z = c6006aj.m22692z()) == null) {
            return;
        }
        String strM22690x = this.f22333a.m22690x();
        if (i == 25) {
            c6557rnM22692z.m24271b(this.f22357m, strM22690x);
        } else if (i == 50) {
            c6557rnM22692z.m24277c(this.f22357m, strM22690x);
        } else if (i == 75) {
            c6557rnM22692z.m24281d(this.f22357m, strM22690x);
        }
    }
}
