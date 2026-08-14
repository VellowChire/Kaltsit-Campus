package com.beizi.p235ad.p236v2.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.VideoView;
import com.beizi.fusion.AbstractC6181eq;
import com.beizi.fusion.AbstractC6440nh;
import com.beizi.fusion.AbstractC6523qg;
import com.beizi.fusion.AbstractC6555rl;
import com.beizi.fusion.AbstractC6605tf;
import com.beizi.fusion.AbstractC6743wo;
import com.beizi.fusion.AbstractC6776y1;
import com.beizi.fusion.AbstractC6826zn;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.C6012ap;
import com.beizi.fusion.C6077b5;
import com.beizi.fusion.C6147dj;
import com.beizi.fusion.C6217g5;
import com.beizi.fusion.C6245h5;
import com.beizi.fusion.C6328k5;
import com.beizi.fusion.C6372ll;
import com.beizi.fusion.C6373lm;
import com.beizi.fusion.C6387m8;
import com.beizi.fusion.C6442nj;
import com.beizi.fusion.C6444nl;
import com.beizi.fusion.C6446nn;
import com.beizi.fusion.C6470oj;
import com.beizi.fusion.C6508q1;
import com.beizi.fusion.C6513q6;
import com.beizi.fusion.C6549rf;
import com.beizi.fusion.C6557rn;
import com.beizi.fusion.C6569s7;
import com.beizi.fusion.C6641un;
import com.beizi.fusion.C6669vn;
import com.beizi.fusion.C6740wl;
import com.beizi.fusion.C6750x3;
import com.beizi.fusion.C6800yp;
import com.beizi.fusion.C6823zk;
import com.beizi.fusion.DialogC6679w5;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.widget.BZCarouselView;
import com.beizi.p235ad.internal.activity.DownloadAppInfoActivity;
import com.beizi.p235ad.internal.download.BeiZiWebView;
import com.beizi.p235ad.internal.view.CustomRoundImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes.dex */
public class BeiZiNewRewardVideoActivity extends Activity {

    /* JADX INFO: renamed from: A */
    private TextView f22495A;

    /* JADX INFO: renamed from: A0 */
    private boolean f22496A0;

    /* JADX INFO: renamed from: B */
    private FrameLayout f22497B;

    /* JADX INFO: renamed from: B0 */
    private boolean f22498B0;

    /* JADX INFO: renamed from: C */
    private CustomRoundImageView f22499C;

    /* JADX INFO: renamed from: C0 */
    private boolean f22500C0;

    /* JADX INFO: renamed from: D */
    private CustomRoundImageView f22501D;

    /* JADX INFO: renamed from: D0 */
    private boolean f22502D0;

    /* JADX INFO: renamed from: E */
    private VideoView f22503E;

    /* JADX INFO: renamed from: F */
    private ProgressBar f22505F;

    /* JADX INFO: renamed from: H */
    private boolean f22509H;

    /* JADX INFO: renamed from: H0 */
    private int f22510H0;

    /* JADX INFO: renamed from: I0 */
    private int f22512I0;

    /* JADX INFO: renamed from: J0 */
    private int f22514J0;

    /* JADX INFO: renamed from: K */
    private int f22515K;

    /* JADX INFO: renamed from: L */
    private int f22517L;

    /* JADX INFO: renamed from: L0 */
    private boolean f22518L0;

    /* JADX INFO: renamed from: M */
    private boolean f22519M;

    /* JADX INFO: renamed from: M0 */
    private List f22520M0;

    /* JADX INFO: renamed from: N */
    private MediaPlayer f22521N;

    /* JADX INFO: renamed from: N0 */
    private List f22522N0;

    /* JADX INFO: renamed from: P */
    private int f22525P;

    /* JADX INFO: renamed from: P0 */
    private BZCarouselView f22526P0;

    /* JADX INFO: renamed from: Q */
    private boolean f22527Q;

    /* JADX INFO: renamed from: Q0 */
    private C6328k5 f22528Q0;

    /* JADX INFO: renamed from: R */
    private int f22529R;

    /* JADX INFO: renamed from: R0 */
    private C6328k5 f22530R0;

    /* JADX INFO: renamed from: S0 */
    private int f22532S0;

    /* JADX INFO: renamed from: T */
    private String f22533T;

    /* JADX INFO: renamed from: T0 */
    private int f22534T0;

    /* JADX INFO: renamed from: U */
    private String f22535U;

    /* JADX INFO: renamed from: U0 */
    private C6012ap f22536U0;

    /* JADX INFO: renamed from: V */
    private String f22537V;

    /* JADX INFO: renamed from: V0 */
    private C6012ap f22538V0;

    /* JADX INFO: renamed from: W */
    private String f22539W;

    /* JADX INFO: renamed from: W0 */
    private C6012ap f22540W0;

    /* JADX INFO: renamed from: X */
    private String f22541X;

    /* JADX INFO: renamed from: X0 */
    private C6012ap f22542X0;

    /* JADX INFO: renamed from: Y */
    private AdSpacesBean.BuyerBean f22543Y;

    /* JADX INFO: renamed from: Y0 */
    private LinearLayout f22544Y0;

    /* JADX INFO: renamed from: Z */
    private C6740wl f22545Z;

    /* JADX INFO: renamed from: Z0 */
    private RelativeLayout f22546Z0;

    /* JADX INFO: renamed from: a */
    private C6147dj f22547a;

    /* JADX INFO: renamed from: a0 */
    private C6669vn f22548a0;

    /* JADX INFO: renamed from: a1 */
    private TextView f22549a1;

    /* JADX INFO: renamed from: b */
    private C6557rn f22550b;

    /* JADX INFO: renamed from: b0 */
    private C6446nn f22551b0;

    /* JADX INFO: renamed from: b1 */
    private TextView f22552b1;

    /* JADX INFO: renamed from: c */
    private RelativeLayout f22553c;

    /* JADX INFO: renamed from: c0 */
    private C6569s7 f22554c0;

    /* JADX INFO: renamed from: c1 */
    private TextView f22555c1;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f22556d;

    /* JADX INFO: renamed from: d0 */
    private C6387m8 f22557d0;

    /* JADX INFO: renamed from: d1 */
    private TextView f22558d1;

    /* JADX INFO: renamed from: e */
    private LinearLayout f22559e;

    /* JADX INFO: renamed from: e1 */
    private C6513q6 f22561e1;

    /* JADX INFO: renamed from: f */
    private LinearLayout f22562f;

    /* JADX INFO: renamed from: f0 */
    private boolean f22563f0;

    /* JADX INFO: renamed from: f1 */
    private boolean f22564f1;

    /* JADX INFO: renamed from: g */
    private LinearLayout f22565g;

    /* JADX INFO: renamed from: g0 */
    private String f22566g0;

    /* JADX INFO: renamed from: g1 */
    private boolean f22567g1;

    /* JADX INFO: renamed from: h */
    private LinearLayout f22568h;

    /* JADX INFO: renamed from: h0 */
    private String f22569h0;

    /* JADX INFO: renamed from: h1 */
    private FrameLayout f22570h1;

    /* JADX INFO: renamed from: i */
    private LinearLayout f22571i;

    /* JADX INFO: renamed from: i0 */
    private String f22572i0;

    /* JADX INFO: renamed from: i1 */
    private TextView f22573i1;

    /* JADX INFO: renamed from: j */
    private LinearLayout f22574j;

    /* JADX INFO: renamed from: j0 */
    private long f22575j0;

    /* JADX INFO: renamed from: j1 */
    private ImageView f22576j1;

    /* JADX INFO: renamed from: k */
    private View f22577k;

    /* JADX INFO: renamed from: k1 */
    private int f22579k1;

    /* JADX INFO: renamed from: l */
    private ImageView f22580l;

    /* JADX INFO: renamed from: l0 */
    private boolean f22581l0;

    /* JADX INFO: renamed from: l1 */
    private int f22582l1;

    /* JADX INFO: renamed from: m */
    private ImageView f22583m;

    /* JADX INFO: renamed from: m0 */
    private boolean f22584m0;

    /* JADX INFO: renamed from: m1 */
    private int f22585m1;

    /* JADX INFO: renamed from: n */
    private ImageView f22586n;

    /* JADX INFO: renamed from: n0 */
    private boolean f22587n0;

    /* JADX INFO: renamed from: o */
    private TextView f22589o;

    /* JADX INFO: renamed from: o0 */
    private boolean f22590o0;

    /* JADX INFO: renamed from: p */
    private TextView f22592p;

    /* JADX INFO: renamed from: p0 */
    private String f22593p0;

    /* JADX INFO: renamed from: q */
    private TextView f22595q;

    /* JADX INFO: renamed from: q0 */
    private int f22596q0;

    /* JADX INFO: renamed from: r */
    private TextView f22598r;

    /* JADX INFO: renamed from: r0 */
    private boolean f22599r0;

    /* JADX INFO: renamed from: s */
    private TextView f22601s;

    /* JADX INFO: renamed from: s0 */
    private boolean f22602s0;

    /* JADX INFO: renamed from: t */
    private TextView f22604t;

    /* JADX INFO: renamed from: t0 */
    private boolean f22605t0;

    /* JADX INFO: renamed from: u */
    private TextView f22607u;

    /* JADX INFO: renamed from: u0 */
    private boolean f22608u0;

    /* JADX INFO: renamed from: u1 */
    private int f22609u1;

    /* JADX INFO: renamed from: v */
    private TextView f22610v;

    /* JADX INFO: renamed from: v0 */
    private boolean f22611v0;

    /* JADX INFO: renamed from: v1 */
    private C6470oj f22612v1;

    /* JADX INFO: renamed from: w */
    private TextView f22613w;

    /* JADX INFO: renamed from: w0 */
    private C6373lm f22614w0;

    /* JADX INFO: renamed from: w1 */
    private boolean f22615w1;

    /* JADX INFO: renamed from: x */
    private TextView f22616x;

    /* JADX INFO: renamed from: x0 */
    private int f22617x0;

    /* JADX INFO: renamed from: y */
    private TextView f22618y;

    /* JADX INFO: renamed from: y0 */
    private C6372ll f22619y0;

    /* JADX INFO: renamed from: z */
    private TextView f22620z;

    /* JADX INFO: renamed from: z0 */
    private int f22621z0;

    /* JADX INFO: renamed from: G */
    private boolean f22507G = false;

    /* JADX INFO: renamed from: I */
    private boolean f22511I = false;

    /* JADX INFO: renamed from: J */
    private int f22513J = 30;

    /* JADX INFO: renamed from: O */
    private boolean f22523O = false;

    /* JADX INFO: renamed from: S */
    private boolean f22531S = true;

    /* JADX INFO: renamed from: e0 */
    private boolean f22560e0 = true;

    /* JADX INFO: renamed from: k0 */
    private boolean f22578k0 = false;

    /* JADX INFO: renamed from: E0 */
    private int f22504E0 = 0;

    /* JADX INFO: renamed from: F0 */
    private int f22506F0 = 0;

    /* JADX INFO: renamed from: G0 */
    private int f22508G0 = 1;

    /* JADX INFO: renamed from: K0 */
    private Handler f22516K0 = new HandlerC5969k(Looper.getMainLooper());

    /* JADX INFO: renamed from: O0 */
    private int f22524O0 = 0;

    /* JADX INFO: renamed from: n1 */
    private int f22588n1 = 1;

    /* JADX INFO: renamed from: o1 */
    private int f22591o1 = 2;

    /* JADX INFO: renamed from: p1 */
    private int f22594p1 = 0;

    /* JADX INFO: renamed from: q1 */
    private int f22597q1 = 5;

    /* JADX INFO: renamed from: r1 */
    private int f22600r1 = 15;

    /* JADX INFO: renamed from: s1 */
    private int f22603s1 = 15;

    /* JADX INFO: renamed from: t1 */
    private int f22606t1 = 0;

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5952a implements MediaPlayer.OnErrorListener {
        public C5952a() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                AbstractC6440nh.m23342a("BeiZisAd", "setOnErrorListener: 播放失败");
                C6800yp c6800ypM26184c = C6800yp.m26184c();
                BeiZiNewRewardVideoActivity beiZiNewRewardVideoActivity = BeiZiNewRewardVideoActivity.this;
                c6800ypM26184c.m26185a(beiZiNewRewardVideoActivity, beiZiNewRewardVideoActivity.f22539W);
                if (BeiZiNewRewardVideoActivity.this.f22567g1) {
                    return true;
                }
                BeiZiNewRewardVideoActivity.this.m19314k();
                BeiZiNewRewardVideoActivity.this.m19341t();
                BeiZiNewRewardVideoActivity.this.m19318l();
                BeiZiNewRewardVideoActivity.this.m19305i();
                BeiZiNewRewardVideoActivity.this.m19225X();
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5954b implements MediaPlayer.OnInfoListener {
        public C5954b() {
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            if (mediaPlayer == null || i != 701) {
                return false;
            }
            try {
                BeiZiNewRewardVideoActivity.this.m19261b(mediaPlayer.getCurrentPosition());
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$b0 */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5955b0 implements C6549rf.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CustomRoundImageView f22625a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f22626b;

        public C5955b0(CustomRoundImageView customRoundImageView, int i) {
            this.f22625a = customRoundImageView;
            this.f22626b = i;
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            try {
                CustomRoundImageView customRoundImageView = this.f22625a;
                if (customRoundImageView != null) {
                    customRoundImageView.setImageBitmap(bitmap);
                    this.f22625a.setRectRadius(this.f22626b / 2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5956c implements View.OnClickListener {
        public ViewOnClickListenerC5956c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                if (BeiZiNewRewardVideoActivity.this.f22511I) {
                    BeiZiNewRewardVideoActivity.this.f22580l.setImageResource(C5985R.drawable.beizi_voice_off);
                    if (BeiZiNewRewardVideoActivity.this.f22521N != null) {
                        BeiZiNewRewardVideoActivity.this.f22521N.setVolume(0.0f, 0.0f);
                    }
                } else {
                    BeiZiNewRewardVideoActivity.this.f22580l.setImageResource(C5985R.drawable.beizi_voice_on);
                    if (BeiZiNewRewardVideoActivity.this.f22521N != null) {
                        BeiZiNewRewardVideoActivity.this.f22521N.setVolume(0.0f, 1.0f);
                    }
                }
                BeiZiNewRewardVideoActivity.this.f22511I = !r3.f22511I;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5958d implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f22631a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f22632b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f22633c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f22634d;

        public ViewOnClickListenerC5958d(String str, String str2, String str3, String str4) {
            this.f22631a = str;
            this.f22632b = str2;
            this.f22633c = str3;
            this.f22634d = str4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                Intent intent = new Intent(BeiZiNewRewardVideoActivity.this, (Class<?>) DownloadAppInfoActivity.class);
                intent.putExtra("title_content_key", this.f22631a);
                intent.putExtra("privacy_content_key", this.f22632b);
                intent.putExtra("permission_content_key", this.f22633c);
                intent.putExtra("intro_content_key", this.f22634d);
                intent.setFlags(268435456);
                BeiZiNewRewardVideoActivity.this.startActivity(intent);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$d0 */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5959d0 implements BZCarouselView.InterfaceC6697e {
        public C5959d0() {
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x00ea A[Catch: Exception -> 0x0075, TryCatch #0 {Exception -> 0x0075, blocks: (B:2:0x0000, B:4:0x0022, B:6:0x002e, B:8:0x003a, B:10:0x004e, B:13:0x0078, B:15:0x0080, B:17:0x008a, B:18:0x00b0, B:20:0x00b8, B:22:0x00c4, B:24:0x00ca, B:25:0x00ce, B:27:0x00d4, B:29:0x00e0, B:34:0x00ea, B:36:0x00fc, B:38:0x0102, B:40:0x0108, B:42:0x011b, B:43:0x013f), top: B:47:0x0000 }] */
        @Override // com.beizi.fusion.widget.BZCarouselView.InterfaceC6697e
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo19178a(int i) {
            List listM25942k;
            C6444nl c6444nlM19232a;
            try {
                BeiZiNewRewardVideoActivity.this.f22524O0 = i;
                BeiZiNewRewardVideoActivity beiZiNewRewardVideoActivity = BeiZiNewRewardVideoActivity.this;
                beiZiNewRewardVideoActivity.m19236a(beiZiNewRewardVideoActivity.f22504E0, (AbstractC6776y1.d) BeiZiNewRewardVideoActivity.this.f22520M0.get(i));
                if (BeiZiNewRewardVideoActivity.this.f22522N0 == null || BeiZiNewRewardVideoActivity.this.f22522N0.size() <= 0 || BeiZiNewRewardVideoActivity.this.f22522N0.size() < i) {
                    return;
                }
                C6444nl c6444nl = (C6444nl) BeiZiNewRewardVideoActivity.this.f22522N0.get(i);
                if (!BeiZiNewRewardVideoActivity.this.f22518L0) {
                    BeiZiNewRewardVideoActivity beiZiNewRewardVideoActivity2 = BeiZiNewRewardVideoActivity.this;
                    beiZiNewRewardVideoActivity2.m19244a(beiZiNewRewardVideoActivity2.f22499C, 55, c6444nl.m23389h());
                    BeiZiNewRewardVideoActivity beiZiNewRewardVideoActivity3 = BeiZiNewRewardVideoActivity.this;
                    beiZiNewRewardVideoActivity3.m19242a(beiZiNewRewardVideoActivity3.f22592p, BeiZiNewRewardVideoActivity.this.f22595q, c6444nl.m23397l(), c6444nl.m23395k());
                }
                if (BeiZiNewRewardVideoActivity.this.f22584m0) {
                    if (BeiZiNewRewardVideoActivity.this.f22514J0 == 0) {
                        BeiZiNewRewardVideoActivity beiZiNewRewardVideoActivity4 = BeiZiNewRewardVideoActivity.this;
                        beiZiNewRewardVideoActivity4.m19244a(beiZiNewRewardVideoActivity4.f22501D, 47, c6444nl.m23389h());
                        BeiZiNewRewardVideoActivity beiZiNewRewardVideoActivity5 = BeiZiNewRewardVideoActivity.this;
                        beiZiNewRewardVideoActivity5.m19242a(beiZiNewRewardVideoActivity5.f22616x, BeiZiNewRewardVideoActivity.this.f22618y, c6444nl.m23397l(), c6444nl.m23395k());
                    } else if (BeiZiNewRewardVideoActivity.this.f22550b != null) {
                        List<AbstractC6776y1.d> listM24284e = BeiZiNewRewardVideoActivity.this.f22550b.m24284e();
                        if (listM24284e == null || listM24284e.size() <= 0) {
                            dVarM24258a = null;
                            if (dVarM24258a == null) {
                                dVarM24258a = BeiZiNewRewardVideoActivity.this.f22550b.m24258a(BeiZiNewRewardVideoActivity.this.f22504E0);
                            }
                            if (dVarM24258a != null && (listM25942k = dVarM24258a.m25942k()) != null && listM25942k.size() > 0 && (c6444nlM19232a = BeiZiNewRewardVideoActivity.this.m19232a(((AbstractC6776y1.a) listM25942k.get(0)).m25805d())) != null) {
                                BeiZiNewRewardVideoActivity beiZiNewRewardVideoActivity6 = BeiZiNewRewardVideoActivity.this;
                                beiZiNewRewardVideoActivity6.m19244a(beiZiNewRewardVideoActivity6.f22501D, 47, c6444nlM19232a.m23389h());
                                BeiZiNewRewardVideoActivity beiZiNewRewardVideoActivity7 = BeiZiNewRewardVideoActivity.this;
                                beiZiNewRewardVideoActivity7.m19242a(beiZiNewRewardVideoActivity7.f22616x, BeiZiNewRewardVideoActivity.this.f22618y, c6444nlM19232a.m23397l(), c6444nlM19232a.m23395k());
                            }
                        } else {
                            for (AbstractC6776y1.d dVarM24258a : listM24284e) {
                                if (dVarM24258a.m25906A() && !dVarM24258a.m25957z()) {
                                    break;
                                }
                            }
                            dVarM24258a = null;
                            if (dVarM24258a == null) {
                            }
                            if (dVarM24258a != null) {
                                BeiZiNewRewardVideoActivity beiZiNewRewardVideoActivity62 = BeiZiNewRewardVideoActivity.this;
                                beiZiNewRewardVideoActivity62.m19244a(beiZiNewRewardVideoActivity62.f22501D, 47, c6444nlM19232a.m23389h());
                                BeiZiNewRewardVideoActivity beiZiNewRewardVideoActivity72 = BeiZiNewRewardVideoActivity.this;
                                beiZiNewRewardVideoActivity72.m19242a(beiZiNewRewardVideoActivity72.f22616x, BeiZiNewRewardVideoActivity.this.f22618y, c6444nlM19232a.m23397l(), c6444nlM19232a.m23395k());
                            }
                        }
                    }
                }
                BeiZiNewRewardVideoActivity.this.m19208P();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5960e implements C6740wl.c {
        public C5960e() {
        }

        @Override // com.beizi.fusion.C6740wl.c
        /* JADX INFO: renamed from: a */
        public void mo19096a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
            AbstractC6440nh.m23342a("BeiZisAd", "handleRegionalClickViewContent click");
            BeiZiNewRewardVideoActivity.this.m19237a(0, str, str2, str3, str4, str5, str6, str7, str8, 0);
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$e0 */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnTouchListenerC5961e0 implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        float f22638a;

        /* JADX INFO: renamed from: b */
        float f22639b;

        /* JADX INFO: renamed from: c */
        float f22640c;

        /* JADX INFO: renamed from: d */
        float f22641d;

        public ViewOnTouchListenerC5961e0() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f22638a = motionEvent.getX();
                this.f22639b = motionEvent.getY();
                this.f22640c = motionEvent.getX();
                this.f22641d = motionEvent.getY();
            } else if (action == 1) {
                if (this.f22640c - this.f22638a < 0.0f) {
                    BeiZiNewRewardVideoActivity.this.m19280d0();
                    BeiZiNewRewardVideoActivity.this.m19228Z();
                }
                if (this.f22640c - this.f22638a > 0.0f && BeiZiNewRewardVideoActivity.this.f22524O0 > 0) {
                    BeiZiNewRewardVideoActivity.this.m19272c0();
                    BeiZiNewRewardVideoActivity.this.m19228Z();
                }
            } else if (action == 2) {
                this.f22640c = motionEvent.getX();
                this.f22641d = motionEvent.getY();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5962f implements C6669vn.f {
        public C5962f() {
        }

        @Override // com.beizi.fusion.C6669vn.f
        /* JADX INFO: renamed from: a */
        public void mo19097a() {
            AbstractC6440nh.m23342a("BeiZisAd", "handleShakeViewContent click");
            BeiZiNewRewardVideoActivity.this.m19237a(0, "", "", "", "", "", "", "", "", 2);
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$f0 */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5963f0 implements MediaPlayer.OnCompletionListener {
        public C5963f0() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            AbstractC6440nh.m23342a("BeiZisAd", "onCompletion: 播放完成");
            try {
                BeiZiNewRewardVideoActivity.this.f22599r0 = true;
                if (BeiZiNewRewardVideoActivity.this.f22505F != null) {
                    BeiZiNewRewardVideoActivity.this.f22505F.setVisibility(8);
                }
                BeiZiNewRewardVideoActivity.this.f22525P = 0;
                if (mediaPlayer != null) {
                    BeiZiNewRewardVideoActivity.this.m19284e(mediaPlayer.getDuration());
                }
                BeiZiNewRewardVideoActivity.this.m19199K();
                if (BeiZiNewRewardVideoActivity.this.f22567g1) {
                    return;
                }
                BeiZiNewRewardVideoActivity.this.m19309j();
                BeiZiNewRewardVideoActivity.this.m19305i();
                BeiZiNewRewardVideoActivity.this.m19225X();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5964g implements C6569s7.e {
        public C5964g() {
        }

        @Override // com.beizi.fusion.C6569s7.e
        /* JADX INFO: renamed from: a */
        public void mo19100a() {
            AbstractC6440nh.m23342a("BeiZisAd", "handleEulerAngleViewContent click");
            BeiZiNewRewardVideoActivity.this.m19237a(0, "", "", "", "", "", "", "", "", 2);
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$g0 */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5965g0 implements MediaPlayer.OnPreparedListener {
        public C5965g0() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            try {
                BeiZiNewRewardVideoActivity.this.f22521N = mediaPlayer;
                if (BeiZiNewRewardVideoActivity.this.f22511I) {
                    BeiZiNewRewardVideoActivity.this.f22521N.setVolume(0.0f, 1.0f);
                } else {
                    BeiZiNewRewardVideoActivity.this.f22521N.setVolume(0.0f, 0.0f);
                }
                BeiZiNewRewardVideoActivity.this.m19257a0();
                if (BeiZiNewRewardVideoActivity.this.f22560e0) {
                    int duration = mediaPlayer.getDuration() / 1000;
                    if (BeiZiNewRewardVideoActivity.this.f22513J > duration) {
                        BeiZiNewRewardVideoActivity.this.f22513J = duration;
                    }
                    BeiZiNewRewardVideoActivity beiZiNewRewardVideoActivity = BeiZiNewRewardVideoActivity.this;
                    beiZiNewRewardVideoActivity.f22515K = beiZiNewRewardVideoActivity.f22513J;
                    if (BeiZiNewRewardVideoActivity.this.f22505F != null) {
                        BeiZiNewRewardVideoActivity.this.f22505F.setMax(duration);
                    }
                    BeiZiNewRewardVideoActivity.this.m19233a();
                    BeiZiNewRewardVideoActivity.this.m19341t();
                    BeiZiNewRewardVideoActivity.this.m19318l();
                    if (BeiZiNewRewardVideoActivity.this.f22516K0 != null) {
                        BeiZiNewRewardVideoActivity.this.f22516K0.sendEmptyMessageDelayed(10010, 1000L);
                    }
                    BeiZiNewRewardVideoActivity.this.m19201L();
                }
                BeiZiNewRewardVideoActivity.this.f22560e0 = false;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5966h implements C6387m8.b {
        public C5966h() {
        }

        @Override // com.beizi.fusion.C6387m8.b
        /* JADX INFO: renamed from: a */
        public void mo19101a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
            AbstractC6440nh.m23342a("BeiZisAd", "handleFullScreenClickContent click");
            BeiZiNewRewardVideoActivity.this.m19237a(0, str, str2, str3, str4, str5, str6, str7, str8, 0);
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$i */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5967i implements C6549rf.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f22648a;

        public C5967i(ImageView imageView) {
            this.f22648a = imageView;
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            try {
                ImageView imageView = this.f22648a;
                if (imageView == null || bitmap == null) {
                    return;
                }
                imageView.setVisibility(0);
                this.f22648a.setImageBitmap(bitmap);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$j */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5968j implements C6549rf.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f22650a;

        public C5968j(ImageView imageView) {
            this.f22650a = imageView;
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            try {
                ImageView imageView = this.f22650a;
                if (imageView == null || bitmap == null) {
                    return;
                }
                imageView.setVisibility(0);
                this.f22650a.setImageBitmap(bitmap);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$k */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class HandlerC5969k extends Handler {
        public HandlerC5969k(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            try {
                int i = message.what;
                int currentPosition = 0;
                if (i == 10001) {
                    if (BeiZiNewRewardVideoActivity.this.f22523O) {
                        return;
                    }
                    BeiZiNewRewardVideoActivity.this.m19234a(0);
                    return;
                }
                if (i != 10010) {
                    return;
                }
                BeiZiNewRewardVideoActivity.this.f22516K0.sendEmptyMessageDelayed(10010, 1000L);
                BeiZiNewRewardVideoActivity.this.m19298g0();
                if (BeiZiNewRewardVideoActivity.this.f22519M && BeiZiNewRewardVideoActivity.this.f22503E != null && BeiZiNewRewardVideoActivity.this.f22503E.isPlaying()) {
                    int duration = BeiZiNewRewardVideoActivity.this.f22503E.getDuration();
                    currentPosition = BeiZiNewRewardVideoActivity.this.f22503E.getCurrentPosition();
                    BeiZiNewRewardVideoActivity.this.m19284e(currentPosition);
                    BeiZiNewRewardVideoActivity.this.m19235a(duration, currentPosition);
                }
                if (!BeiZiNewRewardVideoActivity.this.f22602s0 && !BeiZiNewRewardVideoActivity.this.f22584m0 && !BeiZiNewRewardVideoActivity.this.f22567g1 && !BeiZiNewRewardVideoActivity.this.f22502D0) {
                    if (!BeiZiNewRewardVideoActivity.this.f22519M) {
                        BeiZiNewRewardVideoActivity.m19281e(BeiZiNewRewardVideoActivity.this);
                        currentPosition = BeiZiNewRewardVideoActivity.this.f22621z0 * 1000;
                    }
                    int i2 = ((BeiZiNewRewardVideoActivity.this.f22513J * 1000) - currentPosition) / 1000;
                    BeiZiNewRewardVideoActivity beiZiNewRewardVideoActivity = BeiZiNewRewardVideoActivity.this;
                    beiZiNewRewardVideoActivity.f22515K = ((beiZiNewRewardVideoActivity.f22513J * 1000) - currentPosition) / 1000;
                    if (BeiZiNewRewardVideoActivity.this.f22515K <= BeiZiNewRewardVideoActivity.this.f22517L || BeiZiNewRewardVideoActivity.this.f22517L <= 0) {
                        BeiZiNewRewardVideoActivity beiZiNewRewardVideoActivity2 = BeiZiNewRewardVideoActivity.this;
                        beiZiNewRewardVideoActivity2.f22517L = beiZiNewRewardVideoActivity2.f22515K;
                        if (BeiZiNewRewardVideoActivity.this.f22585m1 == BeiZiNewRewardVideoActivity.this.f22588n1) {
                            BeiZiNewRewardVideoActivity beiZiNewRewardVideoActivity3 = BeiZiNewRewardVideoActivity.this;
                            beiZiNewRewardVideoActivity3.f22594p1 = (beiZiNewRewardVideoActivity3.f22597q1 * 1000) - currentPosition;
                        }
                        if (BeiZiNewRewardVideoActivity.this.f22585m1 != BeiZiNewRewardVideoActivity.this.f22588n1 || BeiZiNewRewardVideoActivity.this.f22594p1 > 0 || i2 <= 0) {
                            BeiZiNewRewardVideoActivity.this.m19277d(i2);
                        } else {
                            BeiZiNewRewardVideoActivity.this.m19212R();
                        }
                        if (!BeiZiNewRewardVideoActivity.this.f22519M && i2 <= 0) {
                            BeiZiNewRewardVideoActivity.this.m19225X();
                        }
                        if ((BeiZiNewRewardVideoActivity.this.f22597q1 * 1000) - currentPosition >= 0 || BeiZiNewRewardVideoActivity.this.f22585m1 != BeiZiNewRewardVideoActivity.this.f22591o1 || BeiZiNewRewardVideoActivity.this.f22581l0) {
                            return;
                        }
                        BeiZiNewRewardVideoActivity.this.m19226Y();
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$l */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnTouchListenerC5970l implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        float f22653a;

        /* JADX INFO: renamed from: b */
        float f22654b;

        /* JADX INFO: renamed from: c */
        float f22655c;

        /* JADX INFO: renamed from: d */
        float f22656d;

        /* JADX INFO: renamed from: e */
        float f22657e;

        /* JADX INFO: renamed from: f */
        float f22658f;

        public ViewOnTouchListenerC5970l() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f22653a = motionEvent.getX();
                this.f22654b = motionEvent.getY();
                this.f22655c = motionEvent.getRawX();
                this.f22656d = motionEvent.getRawY();
                this.f22657e = motionEvent.getX();
                this.f22658f = motionEvent.getY();
            } else if (action != 1) {
                if (action == 2) {
                    this.f22657e = motionEvent.getX();
                    this.f22658f = motionEvent.getY();
                }
            } else if (Math.abs(this.f22657e - this.f22653a) <= 15.0f && Math.abs(this.f22658f - this.f22654b) <= 15.0f) {
                BeiZiNewRewardVideoActivity.this.m19237a(0, String.valueOf(this.f22653a), String.valueOf(this.f22654b), String.valueOf(this.f22655c), String.valueOf(this.f22656d), String.valueOf(this.f22653a), String.valueOf(this.f22654b), String.valueOf(this.f22655c), String.valueOf(this.f22656d), 0);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$m */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class RunnableC5971m implements Runnable {
        public RunnableC5971m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BeiZiNewRewardVideoActivity.this.f22534T0 = 0;
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$n */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5972n implements View.OnClickListener {
        public ViewOnClickListenerC5972n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BeiZiNewRewardVideoActivity.this.f22532S0 == 1 || BeiZiNewRewardVideoActivity.this.f22534T0 > 0) {
                return;
            }
            BeiZiNewRewardVideoActivity.this.m19323n();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$o */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5973o implements View.OnClickListener {
        public ViewOnClickListenerC5973o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BeiZiNewRewardVideoActivity.this.m19260b();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$p */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5974p implements View.OnClickListener {
        public ViewOnClickListenerC5974p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BeiZiNewRewardVideoActivity.this.f22602s0 = false;
            BeiZiNewRewardVideoActivity.this.m19260b();
            BeiZiNewRewardVideoActivity.this.m19326o();
            BeiZiNewRewardVideoActivity.this.m19228Z();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$q */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5975q implements View.OnClickListener {
        public ViewOnClickListenerC5975q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$r */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5976r implements View.OnClickListener {
        public ViewOnClickListenerC5976r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BeiZiNewRewardVideoActivity.this.m19332q();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$s */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5977s implements C6549rf.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f22666a;

        public C5977s(ImageView imageView) {
            this.f22666a = imageView;
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            try {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(AbstractC6605tf.m24638a(BeiZiNewRewardVideoActivity.this, bitmap, 10.0f));
                ImageView imageView = this.f22666a;
                if (imageView == null || bitmap == null) {
                    return;
                }
                imageView.setBackground(bitmapDrawable);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$t */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5978t implements View.OnClickListener {
        public ViewOnClickListenerC5978t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$u */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5979u implements View.OnClickListener {
        public ViewOnClickListenerC5979u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BeiZiNewRewardVideoActivity beiZiNewRewardVideoActivity = BeiZiNewRewardVideoActivity.this;
            beiZiNewRewardVideoActivity.f22603s1 = beiZiNewRewardVideoActivity.f22600r1;
            BeiZiNewRewardVideoActivity.this.m19348x();
            BeiZiNewRewardVideoActivity.this.m19228Z();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$v */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5980v implements View.OnClickListener {
        public ViewOnClickListenerC5980v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BeiZiNewRewardVideoActivity.this.m19220V();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$w */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5981w implements View.OnClickListener {
        public ViewOnClickListenerC5981w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                Intent launchIntentForPackage = BeiZiNewRewardVideoActivity.this.getPackageManager().getLaunchIntentForPackage(BeiZiNewRewardVideoActivity.this.f22550b.m24252U());
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.setFlags(268435456);
                    BeiZiNewRewardVideoActivity.this.startActivity(launchIntentForPackage);
                }
                BeiZiNewRewardVideoActivity.this.f22590o0 = true;
                BeiZiNewRewardVideoActivity.this.m19346w();
                BeiZiNewRewardVideoActivity.this.m19293f0();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$x */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5982x implements C6470oj.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f22672a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC6776y1.d f22673b;

        public C5982x(int i, AbstractC6776y1.d dVar) {
            this.f22672a = i;
            this.f22673b = dVar;
        }

        @Override // com.beizi.fusion.C6470oj.e
        /* JADX INFO: renamed from: a */
        public void mo19102a() {
            if (BeiZiNewRewardVideoActivity.this.f22578k0) {
                BeiZiNewRewardVideoActivity.this.m19234a(this.f22672a);
            }
        }

        @Override // com.beizi.fusion.C6470oj.e
        /* JADX INFO: renamed from: b */
        public void mo19103b() {
            BeiZiNewRewardVideoActivity.this.m19236a(this.f22672a, this.f22673b);
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$y */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class RunnableC5983y implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bitmap f22675a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ImageView f22676b;

        /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$y$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ BitmapDrawable f22678a;

            public a(BitmapDrawable bitmapDrawable) {
                this.f22678a = bitmapDrawable;
            }

            @Override // java.lang.Runnable
            public void run() {
                ImageView imageView;
                try {
                    BitmapDrawable bitmapDrawable = this.f22678a;
                    if (bitmapDrawable == null || (imageView = RunnableC5983y.this.f22676b) == null) {
                        return;
                    }
                    imageView.setBackground(bitmapDrawable);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        public RunnableC5983y(Bitmap bitmap, ImageView imageView) {
            this.f22675a = bitmap;
            this.f22676b = imageView;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Bitmap bitmap = this.f22675a;
                if (bitmap != null) {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(AbstractC6605tf.m24638a(BeiZiNewRewardVideoActivity.this, bitmap, 20.0f));
                    if (BeiZiNewRewardVideoActivity.this.f22516K0 != null) {
                        BeiZiNewRewardVideoActivity.this.f22516K0.post(new a(bitmapDrawable));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$z */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5984z implements C6669vn.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f22680a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f22681b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ double f22682c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ double f22683d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ int f22684e;

        public C5984z(boolean z, int i, double d, double d2, int i2) {
            this.f22680a = z;
            this.f22681b = i;
            this.f22682c = d;
            this.f22683d = d2;
            this.f22684e = i2;
        }

        @Override // com.beizi.fusion.C6669vn.f
        /* JADX INFO: renamed from: a */
        public void mo19097a() {
            try {
                BeiZiNewRewardVideoActivity.this.f22615w1 = true;
                if (this.f22680a) {
                    AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean = new AdSpacesBean.BuyerBean.ShakeViewBean();
                    shakeViewBean.setShakeCount(this.f22681b);
                    shakeViewBean.setShakeStartAmplitude(this.f22682c);
                    shakeViewBean.setShakeEndAmplitude(this.f22683d);
                    shakeViewBean.setRegulatoryAngle(this.f22684e);
                    if (BeiZiNewRewardVideoActivity.this.f22548a0 != null) {
                        BeiZiNewRewardVideoActivity.this.f22548a0.m25082a(shakeViewBean);
                    }
                }
                AbstractC6440nh.m23342a("BeiZisAd", "handleShakeViewContent click");
                BeiZiNewRewardVideoActivity.this.m19237a(0, "", "", "", "", "", "", "", "", 2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m19281e(BeiZiNewRewardVideoActivity beiZiNewRewardVideoActivity) {
        int i = beiZiNewRewardVideoActivity.f22621z0;
        beiZiNewRewardVideoActivity.f22621z0 = i + 1;
        return i;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            setContentView(C5985R.layout.activity_beizi_reward_video);
            m19283e();
            m19296g();
            m19203M();
            m19207O();
            if (this.f22504E0 != this.f22506F0) {
                m19214S();
            } else if (this.f22519M) {
                m19218U();
            } else {
                m19217T();
            }
            int i = 3;
            AbstractC6776y1.d dVarM24258a = this.f22550b.m24258a(3);
            if (dVarM24258a == null) {
                dVarM24258a = this.f22550b.m24258a(this.f22504E0);
                i = this.f22504E0;
            } else {
                this.f22518L0 = true;
            }
            m19253a(dVarM24258a, i, this.f22518L0, this.f22499C, 55, this.f22592p, this.f22595q);
            m19189F();
            m19184C();
            m19182B();
            m19321m();
            m19205N();
            m19208P();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            C6740wl c6740wl = this.f22545Z;
            if (c6740wl != null) {
                c6740wl.m25488b();
            }
            this.f22545Z = null;
            C6669vn c6669vn = this.f22548a0;
            if (c6669vn != null) {
                c6669vn.m25093k();
            }
            this.f22548a0 = null;
            C6569s7 c6569s7 = this.f22554c0;
            if (c6569s7 != null) {
                c6569s7.m24463j();
            }
            this.f22554c0 = null;
            C6446nn c6446nn = this.f22551b0;
            if (c6446nn != null) {
                c6446nn.m23429b();
            }
            this.f22551b0 = null;
            C6387m8 c6387m8 = this.f22557d0;
            if (c6387m8 != null) {
                c6387m8.m22995b();
            }
            this.f22557d0 = null;
            Handler handler = this.f22516K0;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.f22516K0 = null;
            m19276d();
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
        this.f22578k0 = false;
        m19344v();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        try {
            if (this.f22550b == null || this.f22547a == null) {
                finish();
            }
            this.f22578k0 = true;
            m19342u();
            m19346w();
            m19293f0();
            this.f22575j0 = 0L;
            if (this.f22590o0) {
                return;
            }
            VideoView videoView = this.f22503E;
            if (videoView != null && this.f22519M && !this.f22599r0 && !this.f22602s0 && !this.f22584m0 && !this.f22567g1 && !videoView.isPlaying()) {
                this.f22503E.resume();
            }
            if (!this.f22531S) {
                m19228Z();
            }
            this.f22531S = false;
        } catch (Exception unused) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        if (this.f22584m0) {
            if (!this.f22523O) {
                this.f22575j0 = 0L;
            } else if (this.f22600r1 >= 0) {
                this.f22575j0 = System.currentTimeMillis();
            } else {
                this.f22575j0 = 0L;
            }
        }
    }

    /* JADX INFO: renamed from: A */
    private void m19180A() {
        this.f22584m0 = false;
        LinearLayout linearLayout = this.f22565g;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        if (this.f22567g1) {
            m19293f0();
        } else {
            if (this.f22578k0) {
                m19257a0();
            }
            m19241a(this.f22583m);
        }
        m19228Z();
    }

    /* JADX INFO: renamed from: B */
    private void m19182B() {
        try {
            C6373lm c6373lm = this.f22614w0;
            if (c6373lm == null) {
                return;
            }
            C6328k5 c6328k5M22819d = c6373lm.m22819d();
            this.f22528Q0 = c6328k5M22819d;
            if (c6328k5M22819d == null) {
                this.f22528Q0 = new C6328k5();
            }
            C6012ap c6012apM22529b = this.f22528Q0.m22529b();
            this.f22536U0 = c6012apM22529b;
            if (c6012apM22529b == null) {
                C6012ap c6012ap = new C6012ap();
                this.f22536U0 = c6012ap;
                c6012ap.m19570b("__TIME__秒后可领取奖励");
                this.f22536U0.m19572c("点击广告可提前领取奖励");
                this.f22536U0.m19568a("已经获得奖励");
                this.f22528Q0.m22531b(this.f22536U0);
            }
            C6012ap c6012apM22526a = this.f22528Q0.m22526a();
            this.f22538V0 = c6012apM22526a;
            if (c6012apM22526a == null) {
                C6012ap c6012ap2 = new C6012ap();
                this.f22538V0 = c6012ap2;
                c6012ap2.m19570b("跳过");
                this.f22538V0.m19568a("关闭");
                this.f22528Q0.m22528a(this.f22538V0);
            }
            C6328k5 c6328k5M22814b = this.f22614w0.m22814b();
            this.f22530R0 = c6328k5M22814b;
            if (c6328k5M22814b == null) {
                this.f22530R0 = new C6328k5();
            }
            C6012ap c6012apM22529b2 = this.f22530R0.m22529b();
            this.f22540W0 = c6012apM22529b2;
            if (c6012apM22529b2 == null) {
                C6012ap c6012ap3 = new C6012ap();
                this.f22540W0 = c6012ap3;
                c6012ap3.m19570b("点击广告领取奖励");
                this.f22540W0.m19572c("点击广告领取奖励");
                this.f22540W0.m19568a("已经获得奖励");
                this.f22530R0.m22531b(this.f22540W0);
            }
            C6012ap c6012apM22526a2 = this.f22530R0.m22526a();
            this.f22542X0 = c6012apM22526a2;
            if (c6012apM22526a2 == null) {
                C6012ap c6012ap4 = new C6012ap();
                this.f22542X0 = c6012ap4;
                c6012ap4.m19570b("跳过");
                this.f22542X0.m19572c("跳过");
                this.f22542X0.m19568a("关闭");
                this.f22530R0.m22528a(this.f22542X0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: C */
    private void m19184C() {
        try {
            C6373lm c6373lm = this.f22614w0;
            if (c6373lm == null) {
                return;
            }
            C6513q6 c6513q6M22821e = c6373lm.m22821e();
            this.f22561e1 = c6513q6M22821e;
            if (c6513q6M22821e == null) {
                this.f22561e1 = new C6513q6();
            }
            if (this.f22561e1.m23972f() == null) {
                C6012ap c6012ap = new C6012ap();
                c6012ap.m19570b("仅需再观看__TIME__秒即可获取奖励");
                this.f22561e1.m23970d(c6012ap);
            }
            if (this.f22561e1.m23967c() == null) {
                C6012ap c6012ap2 = new C6012ap();
                c6012ap2.m19570b("确定退出吗");
                this.f22561e1.m23968c(c6012ap2);
            }
            if (this.f22561e1.m23961a() == null) {
                C6012ap c6012ap3 = new C6012ap();
                c6012ap3.m19570b("继续观看");
                this.f22561e1.m23963a(c6012ap3);
            }
            if (this.f22561e1.m23964b() == null) {
                C6012ap c6012ap4 = new C6012ap();
                c6012ap4.m19570b("关闭广告");
                this.f22561e1.m23966b(c6012ap4);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: D */
    private void m19186D() {
        if (this.f22564f1) {
            return;
        }
        this.f22564f1 = true;
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C5985R.id.beizi_reward_video_ad_end_car_container_rl);
        relativeLayout.setVisibility(0);
        int iM25557h = AbstractC6743wo.m25557h(this);
        int iM25556g = AbstractC6743wo.m25556g(this);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
        layoutParams.width = iM25557h;
        layoutParams.height = iM25556g;
        relativeLayout.setLayoutParams(layoutParams);
        this.f22573i1 = (TextView) findViewById(C5985R.id.beizi_reward_video_ad_end_car_close_tv);
        m19240a((FrameLayout) findViewById(C5985R.id.beizi_reward_video_ad_end_car_logo_container_fl));
        this.f22570h1 = (FrameLayout) findViewById(C5985R.id.beizi_reward_video_ad_end_car_container_fl);
        if (this.f22573i1 != null) {
            int iM21113a = AbstractC6181eq.m21113a(this, 15.0f);
            int iM21113a2 = AbstractC6181eq.m21113a(this, 30.0f);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f22573i1.getLayoutParams();
            layoutParams2.width = -2;
            layoutParams2.height = iM21113a2;
            this.f22573i1.setLayoutParams(layoutParams2);
            this.f22573i1.setVisibility(0);
            AbstractC6826zn.m26387a(this.f22573i1, "#66000000", 1, "#66FFFFFF", iM21113a);
            this.f22573i1.setOnClickListener(new ViewOnClickListenerC5976r());
            m19210Q();
        }
    }

    /* JADX INFO: renamed from: E */
    private void m19187E() {
        AbstractC6776y1.d dVarM24258a;
        String strM24239H;
        C6557rn c6557rn;
        List listM25942k;
        C6444nl c6444nlM19232a;
        FrameLayout frameLayout;
        View viewInflate = LayoutInflater.from(this).inflate(C5985R.layout.beizi_reward_video_end_car_normal, (ViewGroup) null);
        if (viewInflate != null && (frameLayout = this.f22570h1) != null) {
            frameLayout.removeAllViews();
            this.f22570h1.addView(viewInflate);
        }
        ImageView imageView = (ImageView) viewInflate.findViewById(C5985R.id.beizi_reward_video_ad_end_car_image_iv);
        viewInflate.findViewById(C5985R.id.beizi_reward_video_ad_end_car_image_mask_view);
        C6557rn c6557rn2 = this.f22550b;
        boolean z = false;
        int i = 5;
        if (c6557rn2 != null) {
            dVarM24258a = c6557rn2.m24258a(5);
            strM24239H = (dVarM24258a == null || (listM25942k = dVarM24258a.m25942k()) == null || listM25942k.size() <= 0 || (c6444nlM19232a = m19232a(((AbstractC6776y1.a) listM25942k.get(0)).m25805d())) == null) ? null : c6444nlM19232a.m23391i();
        } else {
            dVarM24258a = null;
            strM24239H = null;
        }
        if (TextUtils.isEmpty(strM24239H) && (c6557rn = this.f22550b) != null) {
            strM24239H = c6557rn.m24239H();
        }
        if (imageView != null && !TextUtils.isEmpty(strM24239H)) {
            C6549rf.m24132a(this).m24138a(strM24239H, new C5977s(imageView));
            if (dVarM24258a != null) {
                m19236a(5, dVarM24258a);
            }
        }
        View view = (LinearLayout) viewInflate.findViewById(C5985R.id.beizi_reward_video_ad_end_car_interaction_container_ll);
        if (view != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = AbstractC6181eq.m21113a(this, 50.0f);
            view.setLayoutParams(layoutParams);
        }
        if (view != null) {
            AbstractC6826zn.m26387a(view, "#3976FF", 0, (String) null, AbstractC6181eq.m21113a(this, 25.0f));
        }
        CustomRoundImageView customRoundImageView = (CustomRoundImageView) viewInflate.findViewById(C5985R.id.beizi_reward_video_ad_end_car_app_icon_iv);
        TextView textView = (TextView) viewInflate.findViewById(C5985R.id.beizi_reward_video_ad_end_car_app_title_tv);
        TextView textView2 = (TextView) viewInflate.findViewById(C5985R.id.beizi_reward_video_ad_end_car_app_subtitle_tv);
        if (dVarM24258a == null) {
            dVarM24258a = this.f22550b.m24258a(this.f22504E0);
            i = this.f22504E0;
        } else {
            z = true;
        }
        m19253a(dVarM24258a, i, z, customRoundImageView, 89, textView, textView2);
        this.f22576j1 = (ImageView) viewInflate.findViewById(C5985R.id.beizi_reward_video_ad_end_car_interaction_iv);
        TextView textView3 = (TextView) viewInflate.findViewById(C5985R.id.beizi_reward_video_ad_end_car_interaction_title_tv);
        if (!TextUtils.isEmpty(this.f22566g0) && textView3 != null) {
            textView3.setText(this.f22566g0);
        }
        m19241a(this.f22576j1);
        m19239a(view);
        m19254a(dVarM24258a, this.f22576j1);
    }

    /* JADX INFO: renamed from: F */
    private void m19189F() {
        C6373lm c6373lm = this.f22614w0;
        if (c6373lm == null) {
            return;
        }
        C6372ll c6372llM22830j = c6373lm.m22830j();
        this.f22619y0 = c6372llM22830j;
        if (c6372llM22830j == null) {
            this.f22619y0 = new C6372ll();
            int iM22829i = this.f22614w0.m22829i();
            if (iM22829i > 0) {
                this.f22619y0.m22798h(iM22829i);
            }
            int iM22807a = this.f22614w0.m22807a();
            if (iM22807a > 0) {
                this.f22619y0.m22787d(iM22807a);
            }
            int iM22827h = this.f22614w0.m22827h();
            if (iM22827h > 0) {
                this.f22619y0.m22800i(iM22827h);
            }
            int iM22834n = this.f22614w0.m22834n();
            if (iM22834n > 0) {
                this.f22619y0.m22781b(iM22834n);
            }
        }
        this.f22597q1 = this.f22619y0.m22804m();
        int iM22780b = this.f22619y0.m22780b();
        this.f22606t1 = iM22780b;
        this.f22609u1 = iM22780b;
        int iM22786d = this.f22619y0.m22786d();
        this.f22600r1 = iM22786d;
        this.f22603s1 = iM22786d;
        this.f22585m1 = this.f22619y0.m22803l();
        this.f22582l1 = this.f22619y0.m22777a();
        this.f22512I0 = this.f22619y0.m22783c();
        if (this.f22619y0.m22806o() == null) {
            C6012ap c6012ap = new C6012ap();
            c6012ap.m19570b("恭喜获得特权");
            c6012ap.m19572c("恭喜获得特权");
            c6012ap.m19568a("恭喜获得特权");
            this.f22619y0.m22794f(c6012ap);
        }
        if (this.f22619y0.m22805n() == null) {
            C6012ap c6012ap2 = new C6012ap();
            c6012ap2.m19570b("打开并体验内容");
            c6012ap2.m19572c("只需再体验__TIME__秒");
            c6012ap2.m19568a("任务达成");
            this.f22619y0.m22791e(c6012ap2);
        }
        if (this.f22619y0.m22797h() == null) {
            C6012ap c6012ap3 = new C6012ap();
            c6012ap3.m19570b("__TIME__秒即可获得奖励");
            c6012ap3.m19572c("即可获得奖励");
            c6012ap3.m19568a("已经提前获取到奖励");
            this.f22619y0.m22788d(c6012ap3);
        }
        if (this.f22619y0.m22792f() == null) {
            C6012ap c6012ap4 = new C6012ap();
            c6012ap4.m19570b("浏览详情，获取奖励");
            c6012ap4.m19572c("继续浏览，获取奖励");
            c6012ap4.m19568a("已获得奖励，继续体验");
            this.f22619y0.m22782b(c6012ap4);
        }
        if (this.f22619y0.m22789e() == null) {
            C6012ap c6012ap5 = new C6012ap();
            c6012ap5.m19570b("__TIME__秒后继续播放");
            c6012ap5.m19572c("浏览时间不足，无法领取奖励");
            c6012ap5.m19568a("恭喜您！已提前获取奖励");
            this.f22619y0.m22779a(c6012ap5);
        }
        if (this.f22619y0.m22795g() == null) {
            C6012ap c6012ap6 = new C6012ap();
            c6012ap6.m19570b("放弃特权");
            c6012ap6.m19572c("放弃特权");
            c6012ap6.m19568a("关闭");
            this.f22619y0.m22785c(c6012ap6);
        }
    }

    /* JADX INFO: renamed from: H */
    private void m19193H() {
        C6823zk c6823zkM24250S;
        int iM26345a;
        C6557rn c6557rn = this.f22550b;
        if (c6557rn == null || this.f22516K0 == null) {
            return;
        }
        try {
            if (!this.f22523O && (c6823zkM24250S = c6557rn.m24250S()) != null && (iM26345a = c6823zkM24250S.m26345a()) > 0) {
                this.f22516K0.sendEmptyMessageDelayed(10001, iM26345a);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: I */
    private void m19195I() {
        VideoView videoView = this.f22503E;
        if (videoView == null) {
            return;
        }
        videoView.pause();
    }

    /* JADX INFO: renamed from: J */
    private void m19197J() {
        try {
            int[] iArr = new int[2];
            this.f22562f.getLocationOnScreen(iArr);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f22562f.getLayoutParams();
            int iM21113a = AbstractC6181eq.m21113a(this, 50.0f);
            int iM25558i = layoutParams != null ? layoutParams.width : 0;
            if (iM25558i <= 0) {
                iM25558i = AbstractC6743wo.m25558i(this) - AbstractC6181eq.m21113a(this, 30.0f);
            }
            int[] iArrM24190b = AbstractC6555rl.m24190b(iM25558i / 2, iM21113a / 2);
            String strM22690x = this.f22547a.m22690x();
            C6245h5 c6245h5 = new C6245h5();
            c6245h5.m21776g(String.valueOf(iArrM24190b[0]));
            c6245h5.m21768c(String.valueOf(iArrM24190b[0]));
            c6245h5.m21778h(String.valueOf(iArrM24190b[1]));
            c6245h5.m21770d(String.valueOf(iArrM24190b[1]));
            c6245h5.m21772e(String.valueOf(iArrM24190b[0] + iArr[0]));
            c6245h5.m21764a(String.valueOf(iArrM24190b[0] + iArr[0]));
            c6245h5.m21774f(String.valueOf(iArrM24190b[1] + iArr[1]));
            c6245h5.m21766b(String.valueOf(iArrM24190b[1] + iArr[1]));
            this.f22550b.m24278c(true);
            this.f22550b.m24260a(this.f22562f, c6245h5, String.valueOf(System.currentTimeMillis()), String.valueOf(System.currentTimeMillis() + 10), strM22690x, 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public void m19199K() {
        C6557rn c6557rnM22692z;
        try {
            C6147dj c6147dj = this.f22547a;
            if (c6147dj == null || (c6557rnM22692z = c6147dj.m22692z()) == null) {
                return;
            }
            c6557rnM22692z.m24262a(this.f22553c, this.f22547a.m22690x());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public void m19201L() {
        C6557rn c6557rnM22692z;
        try {
            C6147dj c6147dj = this.f22547a;
            if (c6147dj == null || (c6557rnM22692z = c6147dj.m22692z()) == null) {
                return;
            }
            c6557rnM22692z.m24285e(this.f22553c, this.f22547a.m22690x());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: M */
    private void m19203M() {
        try {
            int iM21113a = AbstractC6181eq.m21113a(this, 15.0f);
            int iM21113a2 = AbstractC6181eq.m21113a(this, 30.0f);
            ImageView imageView = this.f22580l;
            if (imageView != null && this.f22519M) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
                layoutParams.width = iM21113a2;
                layoutParams.height = iM21113a2;
                this.f22580l.setLayoutParams(layoutParams);
            }
            View view = this.f22577k;
            if (view != null) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view.getLayoutParams();
                layoutParams2.width = iM21113a2;
                layoutParams2.height = iM21113a2;
                this.f22577k.setLayoutParams(layoutParams2);
                AbstractC6826zn.m26387a(this.f22577k, (String) null, 1, "#66FFFFFF", iM21113a2 / 2);
            }
            LinearLayout linearLayout = this.f22559e;
            if (linearLayout != null) {
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams3.width = -2;
                layoutParams3.height = iM21113a2;
                this.f22559e.setLayoutParams(layoutParams3);
                AbstractC6826zn.m26387a(this.f22559e, "#66000000", 1, "#66FFFFFF", iM21113a);
            }
            LinearLayout linearLayout2 = this.f22562f;
            if (linearLayout2 != null) {
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) linearLayout2.getLayoutParams();
                layoutParams4.width = -1;
                layoutParams4.height = AbstractC6181eq.m21113a(this, 44.0f);
                this.f22562f.setLayoutParams(layoutParams4);
            }
            LinearLayout linearLayout3 = this.f22568h;
            if (linearLayout3 != null) {
                AbstractC6826zn.m26387a(linearLayout3, "#FFFFFF", 0, (String) null, iM21113a);
            }
            LinearLayout linearLayout4 = this.f22571i;
            if (linearLayout4 != null) {
                AbstractC6826zn.m26387a(linearLayout4, "#EBF1FF", 0, (String) null, iM21113a2 / 3);
            }
            LinearLayout linearLayout5 = this.f22574j;
            if (linearLayout5 != null) {
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) linearLayout5.getLayoutParams();
                layoutParams5.width = -1;
                layoutParams5.height = AbstractC6181eq.m21113a(this, 50.0f);
                this.f22574j.setLayoutParams(layoutParams5);
            }
            TextView textView = this.f22613w;
            if (textView != null) {
                LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) textView.getLayoutParams();
                int iM21113a3 = AbstractC6181eq.m21113a(this, 120.0f);
                int iM21113a4 = AbstractC6181eq.m21113a(this, 35.0f);
                layoutParams6.width = iM21113a3;
                layoutParams6.height = iM21113a4;
                this.f22613w.setLayoutParams(layoutParams6);
                AbstractC6826zn.m26387a(this.f22613w, "#4DFFFFFF", 0, (String) null, iM21113a4 / 2);
            }
            LinearLayout linearLayout6 = this.f22544Y0;
            if (linearLayout6 != null) {
                AbstractC6826zn.m26387a(linearLayout6, "#FFFFFF", 0, (String) null, iM21113a);
            }
            TextView textView2 = this.f22555c1;
            if (textView2 != null) {
                LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) textView2.getLayoutParams();
                layoutParams7.width = -1;
                int iM21113a5 = AbstractC6181eq.m21113a(this, 44.0f);
                layoutParams7.height = iM21113a5;
                AbstractC6826zn.m26387a(this.f22555c1, "#3976FF", 0, (String) null, iM21113a5 / 2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: N */
    private void m19205N() {
        ImageView imageView = this.f22580l;
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC5956c());
        }
    }

    /* JADX INFO: renamed from: O */
    private void m19207O() {
        try {
            TextView textView = (TextView) findViewById(C5985R.id.beizi_reward_video_complaint_tv);
            textView.setVisibility(0);
            textView.setOnClickListener(new ViewOnClickListenerC5980v());
            float fM21113a = AbstractC6181eq.m21113a(this, 5.0f);
            AbstractC6826zn.m26388a(textView, "#66000000", 1, "#66FFFFFF", new float[]{0.0f, 0.0f, fM21113a, fM21113a, fM21113a, fM21113a, 0.0f, 0.0f});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c4  */
    /* JADX INFO: renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m19208P() {
        String strM24298k;
        String str;
        String str2;
        String strM24307q;
        String strM24303o;
        String strM24305p;
        String str3;
        int iM24237F;
        String strM23387g;
        String strM24296j;
        String strM24302n;
        try {
            C6557rn c6557rn = this.f22550b;
            if (c6557rn == null) {
                return;
            }
            if (this.f22504E0 != this.f22506F0) {
                List list = this.f22522N0;
                if (list != null) {
                    int size = list.size();
                    int i = this.f22524O0;
                    if (size >= i) {
                        C6444nl c6444nl = (C6444nl) this.f22522N0.get(i);
                        if (c6444nl == null) {
                            this.f22495A.setVisibility(8);
                            return;
                        }
                        if (!c6444nl.m23400m()) {
                            this.f22495A.setVisibility(8);
                            return;
                        }
                        int iM23393j = c6444nl.m23393j();
                        String strM23377b = c6444nl.m23377b();
                        String strM23374a = c6444nl.m23374a();
                        String strM23385f = c6444nl.m23385f();
                        String strM23381d = c6444nl.m23381d();
                        String strM23379c = c6444nl.m23379c();
                        String strM23383e = c6444nl.m23383e();
                        strM23387g = c6444nl.m23387g();
                        iM24237F = iM23393j;
                        strM24296j = strM23377b;
                        strM24298k = strM23374a;
                        strM24307q = strM23385f;
                        strM24303o = strM23381d;
                        strM24302n = strM23379c;
                        strM24305p = strM23383e;
                    }
                }
                strM24298k = "";
                str = null;
                str2 = "";
                strM24307q = str2;
                strM24303o = strM24307q;
                strM24305p = strM24303o;
                str3 = strM24305p;
                iM24237F = 0;
                if (iM24237F == 2 && iM24237F != 5) {
                    this.f22495A.setVisibility(8);
                    return;
                }
                this.f22495A.setVisibility(0);
                String str4 = TextUtils.isEmpty(strM24303o) ? strM24303o : str2;
                this.f22495A.setText(Html.fromHtml("应用名称：" + str + " | 开发者：" + strM24298k + " | 应用版本：" + strM24307q + " | <u>权限详情</u> | <u>隐私协议</u> | <u>功能介绍</u>"));
                this.f22495A.setOnClickListener(new ViewOnClickListenerC5958d(str, strM24305p, str4, str3));
            }
            if (!this.f22563f0) {
                this.f22495A.setVisibility(8);
                return;
            }
            iM24237F = c6557rn.m24237F();
            strM24296j = this.f22550b.m24296j();
            strM24298k = this.f22550b.m24298k();
            strM24307q = this.f22550b.m24307q();
            strM24303o = this.f22550b.m24303o();
            strM24302n = this.f22550b.m24302n();
            strM24305p = this.f22550b.m24305p();
            strM23387g = this.f22550b.m24309r();
            str3 = strM23387g;
            String str5 = strM24302n;
            str = strM24296j;
            str2 = str5;
            if (iM24237F == 2) {
            }
            this.f22495A.setVisibility(0);
            if (TextUtils.isEmpty(strM24303o)) {
            }
            this.f22495A.setText(Html.fromHtml("应用名称：" + str + " | 开发者：" + strM24298k + " | 应用版本：" + strM24307q + " | <u>权限详情</u> | <u>隐私协议</u> | <u>功能介绍</u>"));
            this.f22495A.setOnClickListener(new ViewOnClickListenerC5958d(str, strM24305p, str4, str3));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: Q */
    private void m19210Q() {
        String strM19569b;
        try {
            C6012ap c6012ap = this.f22540W0;
            String strM19569b2 = null;
            if (c6012ap == null) {
                strM19569b = null;
            } else if (this.f22590o0) {
                strM19569b = c6012ap.m19567a();
            } else {
                strM19569b = c6012ap.m19569b();
                if (TextUtils.isEmpty(strM19569b)) {
                    strM19569b = this.f22540W0.m19571c();
                }
            }
            C6012ap c6012ap2 = this.f22542X0;
            if (c6012ap2 != null) {
                if (this.f22590o0) {
                    strM19569b2 = c6012ap2.m19567a();
                } else {
                    strM19569b2 = c6012ap2.m19569b();
                    if (TextUtils.isEmpty(strM19569b2)) {
                        strM19569b2 = this.f22542X0.m19571c();
                    }
                }
            }
            TextView textView = this.f22573i1;
            if (textView != null) {
                textView.setText(strM19569b + " ｜ " + strM19569b2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public void m19212R() {
        try {
            if (this.f22585m1 == this.f22588n1 && !this.f22590o0 && this.f22589o != null) {
                this.f22587n0 = true;
                C6012ap c6012ap = this.f22536U0;
                String strM19571c = c6012ap != null ? c6012ap.m19571c() : null;
                C6012ap c6012ap2 = this.f22538V0;
                String strM19569b = c6012ap2 != null ? c6012ap2.m19569b() : null;
                if (this.f22532S0 == 0 && this.f22534T0 == 0) {
                    if (TextUtils.isEmpty(strM19571c)) {
                        strM19571c = strM19569b;
                    } else {
                        strM19571c = strM19571c + " ｜ " + strM19569b;
                    }
                }
                if (this.f22589o == null || TextUtils.isEmpty(strM19571c)) {
                    return;
                }
                this.f22589o.setText(strM19571c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: S */
    private void m19214S() {
        C6557rn c6557rn;
        List<AbstractC6776y1.d> listM24284e;
        List listM25942k;
        C6444nl c6444nlM19232a;
        try {
            if (this.f22504E0 != this.f22506F0 && (c6557rn = this.f22550b) != null && (listM24284e = c6557rn.m24284e()) != null && !listM24284e.isEmpty()) {
                for (AbstractC6776y1.d dVar : listM24284e) {
                    if (dVar.m25956y() == 1) {
                        if (this.f22520M0 == null) {
                            this.f22520M0 = new ArrayList();
                        }
                        this.f22520M0.add(dVar);
                    }
                }
                List list = this.f22520M0;
                if (list != null && !list.isEmpty()) {
                    ArrayList arrayList = null;
                    for (AbstractC6776y1.d dVar2 : this.f22520M0) {
                        if (dVar2 != null && (listM25942k = dVar2.m25942k()) != null && listM25942k.size() > 0 && (c6444nlM19232a = m19232a(((AbstractC6776y1.a) listM25942k.get(0)).m25805d())) != null) {
                            String strM23391i = c6444nlM19232a.m23391i();
                            if (!TextUtils.isEmpty(strM23391i)) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(strM23391i);
                                if (this.f22522N0 == null) {
                                    this.f22522N0 = new ArrayList();
                                }
                                AbstractC6776y1.b bVarM25944m = dVar2.m25944m();
                                if (bVarM25944m != null) {
                                    c6444nlM19232a.m23380c(bVarM25944m.m25806a());
                                    c6444nlM19232a.m23375a(bVarM25944m.m25840n());
                                    c6444nlM19232a.m23376a(bVarM25944m.m25817c());
                                    c6444nlM19232a.m23388g(bVarM25944m.m25830i());
                                    c6444nlM19232a.m23382d(bVarM25944m.m25824f());
                                    c6444nlM19232a.m23384e(bVarM25944m.m25826g());
                                    c6444nlM19232a.m23386f(bVarM25944m.m25828h());
                                    c6444nlM19232a.m23390h(bVarM25944m.m25832j());
                                    c6444nlM19232a.m23392i(bVarM25944m.m25834k());
                                    c6444nlM19232a.m23378b(bVarM25944m.m25820d());
                                }
                                this.f22522N0.add(c6444nlM19232a);
                            }
                        }
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        m19277d(this.f22513J);
                        ProgressBar progressBar = this.f22505F;
                        if (progressBar != null) {
                            progressBar.setVisibility(8);
                        }
                        FrameLayout frameLayout = (FrameLayout) findViewById(C5985R.id.beizi_reward_video_group_image_container_fl);
                        BZCarouselView bZCarouselView = new BZCarouselView(this);
                        this.f22526P0 = bZCarouselView;
                        bZCarouselView.setOnContentChangeListener(new C5959d0());
                        this.f22526P0.setImageUrls(arrayList);
                        C6373lm c6373lm = this.f22614w0;
                        if (c6373lm != null) {
                            this.f22526P0.setScrollInterval(c6373lm.m22833m());
                        }
                        frameLayout.setVisibility(0);
                        frameLayout.addView(this.f22526P0);
                        frameLayout.setOnTouchListener(new ViewOnTouchListenerC5961e0());
                        m19228Z();
                        m19233a();
                        m19341t();
                        m19318l();
                        Handler handler = this.f22516K0;
                        if (handler != null) {
                            handler.sendEmptyMessageDelayed(10010, 1000L);
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: T */
    private void m19217T() {
        try {
            if (!this.f22519M && !TextUtils.isEmpty(this.f22593p0)) {
                m19277d(this.f22513J);
                ProgressBar progressBar = this.f22505F;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
                ImageView imageView = (ImageView) findViewById(C5985R.id.beizi_reward_video_ad_image_iv);
                imageView.setVisibility(0);
                C6549rf.m24132a(this).m24138a(this.f22593p0, new C5957c0(imageView));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: U */
    private void m19218U() {
        try {
            if (this.f22519M && this.f22503E != null && !TextUtils.isEmpty(this.f22539W)) {
                m19277d(this.f22513J);
                ImageView imageView = this.f22580l;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    if (this.f22511I) {
                        this.f22580l.setImageResource(C5985R.drawable.beizi_voice_on);
                    } else {
                        this.f22580l.setImageResource(C5985R.drawable.beizi_voice_off);
                    }
                }
                this.f22503E.setVisibility(0);
                if (this.f22509H) {
                    AbstractC6440nh.m23342a("BeiZisAd", "isVideoCacheSuccess: true");
                    m19261b(0);
                } else {
                    AbstractC6440nh.m23342a("BeiZisAd", "isVideoCacheSuccess: false");
                    this.f22503E.setVideoPath(this.f22539W);
                    this.f22503E.requestFocus();
                }
                this.f22503E.setOnCompletionListener(new C5963f0());
                this.f22503E.setOnPreparedListener(new C5965g0());
                this.f22503E.setOnErrorListener(new C5952a());
                this.f22503E.setOnInfoListener(new C5954b());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public void m19220V() {
        try {
            m19344v();
            DialogC6679w5.a aVar = new DialogC6679w5.a(this);
            aVar.m25213a(new C5953a0());
            aVar.m25214a().show();
            this.f22502D0 = true;
        } catch (Exception e) {
            e.printStackTrace();
            this.f22502D0 = false;
        }
    }

    /* JADX INFO: renamed from: W */
    private void m19222W() {
        try {
            if (this.f22546Z0 == null) {
                return;
            }
            m19266b0();
            if (this.f22590o0) {
                m19225X();
                return;
            }
            this.f22602s0 = true;
            m19344v();
            this.f22546Z0.setVisibility(0);
            C6513q6 c6513q6 = this.f22561e1;
            if (c6513q6 != null) {
                C6012ap c6012apM23972f = c6513q6.m23972f();
                strM19569b = c6012apM23972f != null ? c6012apM23972f.m19569b() : null;
                m19243a(this.f22552b1, this.f22561e1.m23967c());
                m19243a(this.f22555c1, this.f22561e1.m23961a());
                m19243a(this.f22558d1, this.f22561e1.m23964b());
            }
            if (this.f22549a1 != null && !TextUtils.isEmpty(strM19569b)) {
                this.f22549a1.setText(strM19569b.replace("__TIME__", this.f22515K + ""));
            }
            TextView textView = this.f22555c1;
            if (textView != null) {
                textView.setOnClickListener(new ViewOnClickListenerC5973o());
            }
            TextView textView2 = this.f22558d1;
            if (textView2 != null) {
                textView2.setOnClickListener(new ViewOnClickListenerC5974p());
            }
            this.f22546Z0.setOnClickListener(new ViewOnClickListenerC5975q());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public void m19225X() {
        AbstractC6776y1.d dVarM24258a;
        try {
            if (this.f22614w0 == null) {
                return;
            }
            m19266b0();
            if (this.f22567g1) {
                return;
            }
            this.f22567g1 = true;
            C6077b5 c6077b5M22817c = this.f22614w0.m22817c();
            if (c6077b5M22817c == null) {
                c6077b5M22817c = new C6077b5();
                c6077b5M22817c.m20103a(0);
            }
            this.f22579k1 = c6077b5M22817c.m20102a();
            String strM24238G = this.f22550b.m24238G();
            if (TextUtils.isEmpty(strM24238G)) {
                this.f22579k1 = 0;
            }
            RelativeLayout relativeLayout = this.f22556d;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            m19186D();
            C6557rn c6557rn = this.f22550b;
            if (c6557rn != null && (dVarM24258a = c6557rn.m24258a(7)) != null) {
                m19252a(dVarM24258a, 7);
            }
            int i = this.f22579k1;
            if (i != 0 && i != 1) {
                if (i != 2 || this.f22550b == null) {
                    return;
                }
                m19344v();
                m19197J();
                HashMap map = new HashMap();
                if (this.f22550b != null) {
                    map = new HashMap();
                    map.put("isRedirectionCanJump", Boolean.valueOf(this.f22550b.m24295i0()));
                    map.put("isDownload", Boolean.valueOf(this.f22563f0));
                    map.put("landingPageUrl", strM24238G);
                    map.put("deeplinkUrl", this.f22550b.m24232A());
                    map.put("webDeepLink", Boolean.valueOf(this.f22550b.m24308q0()));
                }
                BeiZiWebView beiZiWebView = new BeiZiWebView(this, map);
                beiZiWebView.loadUrl(strM24238G);
                this.f22570h1.addView(beiZiWebView);
                return;
            }
            m19330p();
            m19187E();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public void m19226Y() {
        AbstractC6776y1.d dVarM24258a;
        try {
            if (this.f22619y0 != null && this.f22565g != null) {
                m19266b0();
                if (this.f22584m0) {
                    return;
                }
                m19342u();
                this.f22581l0 = true;
                this.f22584m0 = true;
                if (this.f22585m1 == 1) {
                    this.f22587n0 = true;
                }
                this.f22597q1 = this.f22619y0.m22804m();
                int iM22780b = this.f22619y0.m22780b();
                this.f22606t1 = iM22780b;
                this.f22609u1 = iM22780b;
                int iM22786d = this.f22619y0.m22786d();
                this.f22600r1 = iM22786d;
                this.f22603s1 = iM22786d;
                this.f22565g.setVisibility(0);
                this.f22565g.setOnClickListener(new ViewOnClickListenerC5978t());
                m19243a(this.f22601s, this.f22619y0.m22806o());
                m19243a(this.f22604t, this.f22619y0.m22805n());
                C6012ap c6012apM22797h = this.f22619y0.m22797h();
                if (c6012apM22797h != null) {
                    String strM19569b = c6012apM22797h.m19569b();
                    if (this.f22607u != null && !TextUtils.isEmpty(strM19569b)) {
                        if (strM19569b.contains("__TIME__秒")) {
                            String str = this.f22603s1 + "秒";
                            String strReplace = strM19569b.replace("__TIME__秒", str);
                            int iIndexOf = strReplace.indexOf(str);
                            SpannableString spannableString = new SpannableString(strReplace);
                            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#3976FF")), iIndexOf, str.length() + iIndexOf, 33);
                            this.f22607u.setText(spannableString);
                        } else {
                            this.f22607u.setText(strM19569b);
                        }
                    }
                }
                m19243a(this.f22620z, this.f22619y0.m22792f());
                C6012ap c6012apM22789e = this.f22619y0.m22789e();
                if (c6012apM22789e != null) {
                    String strM19569b2 = c6012apM22789e.m19569b();
                    if (this.f22610v != null && !TextUtils.isEmpty(strM19569b2)) {
                        this.f22610v.setText(strM19569b2.replace("__TIME__", this.f22609u1 + ""));
                    }
                }
                m19243a(this.f22613w, this.f22619y0.m22795g());
                m19195I();
                if (this.f22571i != null) {
                    if (TextUtils.isEmpty(this.f22533T) && TextUtils.isEmpty(this.f22535U) && TextUtils.isEmpty(this.f22537V)) {
                        this.f22571i.setVisibility(8);
                    } else {
                        this.f22571i.setVisibility(0);
                    }
                }
                AbstractC6776y1.d dVarM24258a2 = null;
                if (this.f22514J0 == 0) {
                    C6557rn c6557rn = this.f22550b;
                    if (c6557rn != null) {
                        dVarM24258a2 = c6557rn.m24258a(this.f22504E0);
                        List list = this.f22520M0;
                        if (list != null) {
                            int size = list.size();
                            int i = this.f22524O0;
                            if (size > i) {
                                dVarM24258a = (AbstractC6776y1.d) this.f22520M0.get(i);
                                dVarM24258a2 = dVarM24258a;
                            }
                        }
                    }
                } else {
                    C6557rn c6557rn2 = this.f22550b;
                    if (c6557rn2 != null) {
                        List listM24284e = c6557rn2.m24284e();
                        if (listM24284e != null && listM24284e.size() > 0) {
                            Iterator it = listM24284e.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                AbstractC6776y1.d dVar = (AbstractC6776y1.d) it.next();
                                if (dVar.m25906A() && !dVar.m25957z()) {
                                    dVarM24258a2 = dVar;
                                    break;
                                }
                            }
                        }
                        if (dVarM24258a2 == null) {
                            dVarM24258a = this.f22550b.m24258a(this.f22504E0);
                            dVarM24258a2 = dVarM24258a;
                        }
                    }
                }
                m19253a(dVarM24258a2, this.f22504E0, false, this.f22501D, 47, this.f22616x, this.f22618y);
                m19241a(this.f22586n);
                m19239a(this.f22574j);
                if (this.f22613w != null) {
                    if (this.f22619y0.m22802k() == 1) {
                        this.f22613w.setVisibility(8);
                    } else {
                        this.f22613w.setVisibility(0);
                    }
                    this.f22613w.setOnClickListener(new ViewOnClickListenerC5979u());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public void m19228Z() {
        BZCarouselView bZCarouselView;
        try {
            if (this.f22602s0 || this.f22567g1 || this.f22584m0 || (bZCarouselView = this.f22526P0) == null) {
                return;
            }
            bZCarouselView.startCarousel();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public void m19257a0() {
        MediaPlayer mediaPlayer;
        try {
            if (this.f22503E != null && this.f22519M && !this.f22584m0 && !this.f22602s0 && !this.f22567g1) {
                int i = this.f22525P;
                if (i > 0 && (mediaPlayer = this.f22521N) != null) {
                    mediaPlayer.seekTo(i, 3);
                }
                this.f22503E.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b0 */
    private void m19266b0() {
        try {
            BZCarouselView bZCarouselView = this.f22526P0;
            if (bZCarouselView != null) {
                bZCarouselView.stopCarousel();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public void m19272c0() {
        try {
            BZCarouselView bZCarouselView = this.f22526P0;
            if (bZCarouselView != null) {
                bZCarouselView.performLastCarousel();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public void m19280d0() {
        try {
            BZCarouselView bZCarouselView = this.f22526P0;
            if (bZCarouselView != null) {
                bZCarouselView.performNextCarousel();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e0 */
    private void m19287e0() {
        try {
            LinearLayout linearLayout = this.f22562f;
            if (linearLayout == null) {
                return;
            }
            int[] iArr = new int[2];
            linearLayout.getLocationOnScreen(iArr);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f22562f.getLayoutParams();
            int iM21113a = AbstractC6181eq.m21113a(this, 50.0f);
            int iM25558i = layoutParams != null ? layoutParams.width : 0;
            if (iM25558i <= 0) {
                iM25558i = AbstractC6743wo.m25558i(this) - AbstractC6181eq.m21113a(this, 30.0f);
            }
            int[] iArrM24190b = AbstractC6555rl.m24190b(iM25558i / 2, iM21113a / 2);
            m19237a(0, String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1]), String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1]), 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public void m19293f0() {
        try {
            if (this.f22567g1) {
                m19210Q();
                if (!this.f22584m0) {
                    m19241a(this.f22576j1);
                }
                m19330p();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public void m19298g0() {
        int i;
        try {
            C6372ll c6372ll = this.f22619y0;
            if (c6372ll != null && c6372ll.m22780b() != 0 && this.f22584m0 && this.f22578k0 && !this.f22602s0 && (i = this.f22609u1) != -999 && !this.f22502D0) {
                if (i <= 0) {
                    if (i == 0) {
                        m19180A();
                        return;
                    }
                    return;
                }
                C6012ap c6012apM22789e = this.f22619y0.m22789e();
                if (c6012apM22789e != null) {
                    String strM19569b = c6012apM22789e.m19569b();
                    if (this.f22610v != null && !TextUtils.isEmpty(strM19569b)) {
                        this.f22610v.setText(strM19569b.replace("__TIME__", this.f22609u1 + ""));
                    }
                }
                this.f22609u1--;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: m */
    private void m19321m() {
        C6328k5 c6328k5;
        try {
            if (this.f22614w0 != null && (c6328k5 = this.f22528Q0) != null) {
                this.f22532S0 = c6328k5.m22538f();
                this.f22534T0 = this.f22528Q0.m22541h();
                C6012ap c6012apM22529b = this.f22528Q0.m22529b();
                this.f22536U0 = c6012apM22529b;
                String strReplace = null;
                String strM19569b = c6012apM22529b != null ? c6012apM22529b.m19569b() : null;
                C6012ap c6012apM22526a = this.f22528Q0.m22526a();
                this.f22538V0 = c6012apM22526a;
                String strM19569b2 = c6012apM22526a != null ? c6012apM22526a.m19569b() : null;
                if (!TextUtils.isEmpty(strM19569b)) {
                    strReplace = strM19569b.replace("__TIME__", this.f22513J + "");
                }
                if (this.f22532S0 != 0 || this.f22534T0 != 0) {
                    strM19569b2 = strReplace;
                } else if (!TextUtils.isEmpty(strReplace)) {
                    strM19569b2 = strReplace + " ｜ " + strM19569b2;
                }
                if (this.f22589o != null && !TextUtils.isEmpty(strM19569b2)) {
                    this.f22589o.setText(strM19569b2);
                }
                if (this.f22532S0 == 0 && this.f22534T0 > 0) {
                    new Handler().postDelayed(new RunnableC5971m(), this.f22534T0 * 1000);
                }
                TextView textView = this.f22589o;
                if (textView != null) {
                    textView.setOnClickListener(new ViewOnClickListenerC5972n());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public void m19323n() {
        C6328k5 c6328k5;
        try {
            if (this.f22614w0 != null && (c6328k5 = this.f22528Q0) != null) {
                int iM22532c = c6328k5.m22532c();
                if (!AbstractC6555rl.m24188a(this.f22528Q0.m22534d())) {
                    iM22532c = 0;
                }
                if (this.f22590o0) {
                    iM22532c = 0;
                }
                int iM22536e = this.f22528Q0.m22536e();
                if (iM22532c != 0) {
                    if (iM22532c == 1) {
                        this.f22528Q0.m22530b(0);
                        m19226Y();
                        return;
                    } else {
                        if (iM22532c != 2) {
                            return;
                        }
                        this.f22528Q0.m22530b(0);
                        m19287e0();
                        return;
                    }
                }
                if (this.f22528Q0.m22532c() == 1 && iM22536e == 1 && this.f22584m0) {
                    return;
                }
                if (this.f22590o0) {
                    m19302h();
                } else {
                    m19222W();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public void m19326o() {
        try {
            if (this.f22614w0 == null) {
                m19302h();
                return;
            }
            C6513q6 c6513q6 = this.f22561e1;
            if (c6513q6 == null) {
                m19302h();
                return;
            }
            int iM23969d = c6513q6.m23969d();
            if (!AbstractC6555rl.m24188a(this.f22561e1.m23971e())) {
                iM23969d = 0;
            }
            if (this.f22590o0) {
                iM23969d = 0;
            }
            if (iM23969d == 0) {
                m19302h();
                return;
            }
            if (iM23969d == 1) {
                m19260b();
                this.f22561e1.m23965b(0);
                if (this.f22584m0) {
                    m19180A();
                }
                m19225X();
                return;
            }
            if (iM23969d == 2) {
                m19260b();
                this.f22561e1.m23965b(0);
                m19226Y();
            } else if (iM23969d == 3) {
                m19260b();
                this.f22561e1.m23965b(0);
                m19287e0();
            } else {
                if (iM23969d != 4) {
                    return;
                }
                this.f22561e1.m23965b(0);
                m19260b();
            }
        } catch (Exception e) {
            e.printStackTrace();
            m19302h();
        }
    }

    /* JADX INFO: renamed from: p */
    private void m19330p() {
        MediaPlayer mediaPlayer;
        try {
            if (this.f22579k1 != 1 || this.f22599r0) {
                m19195I();
                return;
            }
            if (this.f22503E == null || !this.f22519M) {
                return;
            }
            int i = this.f22525P;
            if (i > 0 && (mediaPlayer = this.f22521N) != null) {
                mediaPlayer.seekTo(i, 3);
            }
            ImageView imageView = this.f22580l;
            if (imageView != null) {
                imageView.setImageResource(C5985R.drawable.beizi_voice_off);
            }
            this.f22511I = false;
            this.f22521N.setVolume(0.0f, 0.0f);
            this.f22503E.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m19332q() {
        try {
            if (this.f22614w0 == null) {
                m19268c();
                return;
            }
            C6328k5 c6328k5 = this.f22530R0;
            if (c6328k5 == null) {
                m19268c();
                return;
            }
            int iM22532c = c6328k5.m22532c();
            if (!AbstractC6555rl.m24188a(this.f22530R0.m22534d())) {
                iM22532c = 0;
            }
            if (this.f22590o0) {
                iM22532c = 0;
            }
            if (iM22532c == 0) {
                m19268c();
                return;
            }
            if (iM22532c == 1) {
                this.f22530R0.m22530b(0);
                m19226Y();
            } else {
                if (iM22532c != 2) {
                    return;
                }
                this.f22530R0.m22530b(0);
                m19287e0();
            }
        } catch (Exception e) {
            e.printStackTrace();
            m19268c();
        }
    }

    /* JADX INFO: renamed from: r */
    private void m19335r() {
        AdSpacesBean.BuyerBean.EulerAngleViewBean eulerAngleRule;
        try {
            if (this.f22543Y != null && !m19354G() && !C6508q1.m23854i().m23881v() && (eulerAngleRule = this.f22543Y.getEulerAngleRule()) != null) {
                C6569s7 c6569s7 = new C6569s7(this, eulerAngleRule, this.f22543Y.getSpaceId(), this.f22541X);
                this.f22554c0 = c6569s7;
                c6569s7.m24460a(new C5964g());
                this.f22572i0 = "eulerAngle";
                this.f22569h0 = this.f22554c0.m24462c();
                m19241a(this.f22583m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: s */
    private void m19338s() {
        AdSpacesBean.BuyerBean.FullScreenClickBean fullScreenClick;
        try {
            AdSpacesBean.BuyerBean buyerBean = this.f22543Y;
            if (buyerBean == null || (fullScreenClick = buyerBean.getFullScreenClick()) == null) {
                return;
            }
            C6387m8 c6387m8 = new C6387m8(this, fullScreenClick, this.f22541X);
            this.f22557d0 = c6387m8;
            c6387m8.m22993a(this.f22553c, new C5966h());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m19341t() {
        try {
            if (this.f22543Y == null) {
                return;
            }
            LinearLayout linearLayout = this.f22562f;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            m19338s();
            m19350y();
            m19352z();
            m19335r();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public void m19342u() {
        try {
            C6669vn c6669vn = this.f22548a0;
            if (c6669vn != null) {
                c6669vn.m25095m();
            }
            C6569s7 c6569s7 = this.f22554c0;
            if (c6569s7 != null) {
                c6569s7.m24465l();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: v */
    private void m19344v() {
        try {
            VideoView videoView = this.f22503E;
            if (videoView != null && this.f22519M) {
                int currentPosition = videoView.getCurrentPosition();
                if (currentPosition > 0) {
                    this.f22525P = currentPosition;
                }
                m19195I();
            }
            C6669vn c6669vn = this.f22548a0;
            if (c6669vn != null) {
                c6669vn.m25094l();
            }
            C6569s7 c6569s7 = this.f22554c0;
            if (c6569s7 != null) {
                c6569s7.m24464k();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m19346w() {
        C6012ap c6012apM22805n;
        try {
            if (this.f22531S) {
                return;
            }
            if (this.f22584m0) {
                m19241a(this.f22586n);
            }
            if (this.f22523O && !this.f22602s0 && this.f22584m0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = this.f22575j0;
                long j2 = jCurrentTimeMillis - j;
                if (this.f22617x0 != 3) {
                    if (j <= 0) {
                        return;
                    }
                    if (this.f22585m1 == this.f22588n1 && !this.f22587n0) {
                        return;
                    }
                    if ((j2 > this.f22603s1 * 1000 && this.f22582l1 == 0) || (this.f22582l1 == 1 && this.f22590o0)) {
                        m19305i();
                        m19277d(0);
                    }
                } else {
                    if (j <= 0 && this.f22600r1 > 0) {
                        return;
                    }
                    int i = this.f22512I0;
                    if ((i > 0 && this.f22510H0 >= i) || j2 > this.f22603s1 * 1000) {
                        m19305i();
                        m19277d(0);
                    }
                }
                m19262b(this.f22601s, this.f22619y0.m22806o());
                int i2 = ((int) (((long) (this.f22603s1 * 1000)) - j2)) / 1000;
                this.f22603s1 = i2;
                if (i2 <= 0) {
                    this.f22603s1 = 1;
                }
                if (this.f22604t != null && (c6012apM22805n = this.f22619y0.m22805n()) != null) {
                    String strM19571c = c6012apM22805n.m19571c();
                    if (this.f22590o0) {
                        strM19571c = c6012apM22805n.m19567a();
                    }
                    if (!TextUtils.isEmpty(strM19571c)) {
                        if (strM19571c.contains("__TIME__秒")) {
                            String str = this.f22603s1 + "秒";
                            String strReplace = strM19571c.replace("__TIME__秒", str);
                            SpannableString spannableString = new SpannableString(strReplace);
                            int iIndexOf = strReplace.indexOf(str);
                            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#3976FF")), iIndexOf, str.length() + iIndexOf, 33);
                            this.f22604t.setText(spannableString);
                        } else {
                            this.f22604t.setText(strM19571c);
                        }
                    }
                }
                m19262b(this.f22607u, this.f22619y0.m22797h());
                m19262b(this.f22620z, this.f22619y0.m22792f());
                this.f22609u1 = -999;
                m19262b(this.f22610v, this.f22619y0.m22789e());
                m19262b(this.f22613w, this.f22619y0.m22795g());
                if (this.f22582l1 == 1) {
                    this.f22610v.setOnClickListener(new ViewOnClickListenerC5981w());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public void m19348x() {
        try {
            C6372ll c6372ll = this.f22619y0;
            if (c6372ll == null) {
                return;
            }
            int iM22799i = c6372ll.m22799i();
            if (!AbstractC6555rl.m24188a(this.f22619y0.m22801j())) {
                iM22799i = 0;
            }
            boolean z = this.f22590o0;
            if (z) {
                iM22799i = 0;
            }
            if (iM22799i != 0) {
                if (iM22799i != 1) {
                    return;
                }
                this.f22619y0.m22793f(0);
                m19287e0();
                return;
            }
            if (z) {
                m19302h();
            } else {
                m19180A();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: y */
    private void m19350y() {
        try {
            AdSpacesBean.BuyerBean buyerBean = this.f22543Y;
            if (buyerBean == null) {
                return;
            }
            AdSpacesBean.BuyerBean.RegionalClickViewBean regionalClickView = buyerBean.getRegionalClickView();
            String str = "#3976FF";
            if (regionalClickView == null) {
                regionalClickView = new AdSpacesBean.BuyerBean.RegionalClickViewBean();
                regionalClickView.setBackgroundAlpha(1.0d);
                regionalClickView.setBackgroundColor("#3976FF");
                regionalClickView.setTitle("点击跳转网页或第三方应用");
                regionalClickView.setTitleColor("#FFFFFF");
            }
            this.f22566g0 = regionalClickView.getTitle();
            C6740wl c6740wl = new C6740wl(this, regionalClickView, this.f22541X, this.f22563f0);
            this.f22545Z = c6740wl;
            String strM25485a = c6740wl.m25485a();
            if (!TextUtils.isEmpty(strM25485a)) {
                str = strM25485a;
            }
            LinearLayout linearLayout = this.f22562f;
            if (linearLayout != null) {
                AbstractC6826zn.m26387a(linearLayout, str, 0, (String) null, AbstractC6181eq.m21113a(this, 5.0f));
                this.f22545Z.m25486a(this.f22562f, this.f22598r);
                this.f22545Z.m25487a(new C5960e());
            }
            LinearLayout linearLayout2 = this.f22574j;
            if (linearLayout2 != null) {
                AbstractC6826zn.m26387a(linearLayout2, "#2A8BEF", 0, (String) null, AbstractC6181eq.m21113a(this, 25.0f));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: z */
    private void m19352z() {
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView;
        try {
            if (this.f22543Y != null && !m19354G() && !C6508q1.m23854i().m23881v() && (shakeView = this.f22543Y.getShakeView()) != null) {
                C6669vn c6669vn = new C6669vn(this, shakeView, this.f22543Y.getSpaceId(), this.f22541X);
                this.f22548a0 = c6669vn;
                c6669vn.m25083a(new C5962f());
                this.f22572i0 = "shake";
                this.f22569h0 = this.f22548a0.m25086c();
                m19241a(this.f22583m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: G */
    public boolean m19354G() {
        C6217g5 c6217g5M24314w;
        try {
            C6557rn c6557rn = this.f22550b;
            if (c6557rn != null && (c6217g5M24314w = c6557rn.m24314w()) != null) {
                if (c6217g5M24314w.m21447d() == 1) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private void m19302h() {
        C6328k5 c6328k5 = this.f22528Q0;
        if (c6328k5 != null && c6328k5.m22540g() == 1) {
            if (this.f22584m0) {
                m19180A();
            }
            m19225X();
            return;
        }
        m19268c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m19305i() {
        C6147dj c6147dj;
        C6557rn c6557rnM22692z;
        try {
            if (this.f22590o0 || (c6147dj = this.f22547a) == null || (c6557rnM22692z = c6147dj.m22692z()) == null) {
                return;
            }
            this.f22590o0 = true;
            c6557rnM22692z.m24266a(this.f22547a.m22690x(), this.f22547a.m22672f(), this.f22547a.m22647A());
            this.f22547a.m20745a((String) null, 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m19309j() {
        C6147dj c6147dj;
        try {
            if (this.f22498B0 || (c6147dj = this.f22547a) == null || c6147dj.m22692z() == null) {
                return;
            }
            this.f22498B0 = true;
            this.f22547a.m20740R();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m19314k() {
        C6147dj c6147dj;
        try {
            if (this.f22500C0 || (c6147dj = this.f22547a) == null || c6147dj.m22692z() == null) {
                return;
            }
            this.f22500C0 = true;
            this.f22547a.m20741S();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m19318l() {
        C6557rn c6557rnM22692z;
        AbstractC6776y1.d dVarM24258a;
        try {
            C6147dj c6147dj = this.f22547a;
            if (c6147dj == null || this.f22496A0 || (c6557rnM22692z = c6147dj.m22692z()) == null) {
                return;
            }
            this.f22496A0 = true;
            String strM22690x = this.f22547a.m22690x();
            int i = this.f22504E0;
            if (i == this.f22506F0) {
                dVarM24258a = c6557rnM22692z.m24258a(i);
            } else {
                List list = this.f22520M0;
                dVarM24258a = (list == null || list.size() <= 0) ? null : (AbstractC6776y1.d) this.f22520M0.get(this.f22524O0);
            }
            c6557rnM22692z.m24265a(dVarM24258a, this.f22553c, strM22690x);
            this.f22547a.m20742T();
            AbstractC6776y1.d dVarM24258a2 = c6557rnM22692z.m24258a(2);
            if (dVarM24258a2 != null) {
                m19252a(dVarM24258a2, 2);
            } else {
                m19252a(dVarM24258a, this.f22504E0);
            }
            m19193H();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m19261b(int i) {
        try {
            String strM19289f = m19289f();
            if (TextUtils.isEmpty(strM19289f)) {
                return;
            }
            this.f22503E.setVideoPath(strM19289f);
            if (i == 0) {
                this.f22503E.requestFocus();
            } else {
                this.f22503E.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m19268c() {
        Handler handler = this.f22516K0;
        if (handler != null) {
            handler.removeCallbacks(null);
        }
        C6147dj c6147dj = this.f22547a;
        if (c6147dj != null) {
            c6147dj.m20739Q();
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m19277d(int i) {
        try {
            if (this.f22589o == null) {
                return;
            }
            if (this.f22513J > 0 && i <= 0) {
                C6012ap c6012ap = this.f22536U0;
                String strM19567a = c6012ap != null ? c6012ap.m19567a() : null;
                C6012ap c6012ap2 = this.f22538V0;
                strReplace = c6012ap2 != null ? c6012ap2.m19567a() : null;
                if (this.f22532S0 == 0 && this.f22534T0 == 0) {
                    strM19567a = strM19567a + " ｜ " + strReplace;
                }
                this.f22589o.setText(strM19567a);
                m19305i();
                return;
            }
            if (this.f22590o0) {
                return;
            }
            C6012ap c6012ap3 = this.f22536U0;
            String strM19569b = c6012ap3 != null ? c6012ap3.m19569b() : null;
            C6012ap c6012ap4 = this.f22538V0;
            String strM19569b2 = c6012ap4 != null ? c6012ap4.m19569b() : null;
            if (!TextUtils.isEmpty(strM19569b)) {
                strReplace = strM19569b.replace("__TIME__", i + "");
            }
            if (this.f22532S0 != 0 || this.f22534T0 != 0) {
                strM19569b2 = strReplace;
            } else if (!TextUtils.isEmpty(strReplace)) {
                strM19569b2 = strReplace + " ｜ " + strM19569b2;
            }
            if (this.f22589o != null && !TextUtils.isEmpty(strM19569b2)) {
                this.f22589o.setText(strM19569b2);
            }
            if (i <= 0) {
                m19305i();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m19283e() {
        this.f22553c = (RelativeLayout) findViewById(C5985R.id.beizi_reward_video_ad_container_rl);
        this.f22503E = (VideoView) findViewById(C5985R.id.beizi_reward_video_ad_video_vv);
        this.f22505F = (ProgressBar) findViewById(C5985R.id.beizi_reward_video_progress_bar);
        this.f22556d = (RelativeLayout) findViewById(C5985R.id.beizi_reward_video_ad_voice_close_container_rl);
        this.f22580l = (ImageView) findViewById(C5985R.id.beizi_reward_video_ad_voice_iv);
        this.f22577k = findViewById(C5985R.id.beizi_reward_video_ad_voice_outline_view);
        this.f22559e = (LinearLayout) findViewById(C5985R.id.beizi_reward_video_ad_get_rewards_container_ll);
        this.f22589o = (TextView) findViewById(C5985R.id.beizi_reward_video_ad_get_rewards_close_tv);
        this.f22499C = (CustomRoundImageView) findViewById(C5985R.id.beizi_reward_video_ad_app_icon_iv);
        this.f22592p = (TextView) findViewById(C5985R.id.beizi_reward_video_ad_app_title_tv);
        this.f22595q = (TextView) findViewById(C5985R.id.beizi_reward_video_ad_app_subtitle_tv);
        this.f22497B = (FrameLayout) findViewById(C5985R.id.beizi_reward_video_ad_logo_container_fl);
        this.f22562f = (LinearLayout) findViewById(C5985R.id.beizi_reward_video_ad_interaction_container_ll);
        this.f22583m = (ImageView) findViewById(C5985R.id.beizi_reward_video_ad_interaction_iv);
        this.f22598r = (TextView) findViewById(C5985R.id.beizi_reward_video_ad_interaction_title_tv);
        this.f22495A = (TextView) findViewById(C5985R.id.beizi_reward_video_ad_app_download_info_tv);
        this.f22565g = (LinearLayout) findViewById(C5985R.id.beizi_reward_video_privilege_dialog_container_ll);
        this.f22568h = (LinearLayout) findViewById(C5985R.id.beizi_reward_video_privilege_dialog_content_container_ll);
        this.f22601s = (TextView) findViewById(C5985R.id.beizi_reward_video_privilege_dialog_tip_title_tv);
        this.f22604t = (TextView) findViewById(C5985R.id.beizi_reward_video_privilege_dialog_tip_sub_title_tv);
        this.f22571i = (LinearLayout) findViewById(C5985R.id.beizi_reward_video_privilege_dialog_app_info_ll);
        this.f22501D = (CustomRoundImageView) findViewById(C5985R.id.beizi_reward_video_privilege_dialog_app_icon_iv);
        this.f22616x = (TextView) findViewById(C5985R.id.beizi_reward_video_privilege_dialog_app_title_tv);
        this.f22618y = (TextView) findViewById(C5985R.id.beizi_reward_video_privilege_dialog_app_subtitle_tv);
        this.f22607u = (TextView) findViewById(C5985R.id.beizi_reward_video_privilege_dialog_tip_detail_tv);
        this.f22574j = (LinearLayout) findViewById(C5985R.id.beizi_reward_video_privilege_dialog_interaction_container_ll);
        this.f22620z = (TextView) findViewById(C5985R.id.beizi_reward_video_privilege_dialog_interaction_title_tv);
        this.f22586n = (ImageView) findViewById(C5985R.id.beizi_reward_video_privilege_dialog_interaction_iv);
        this.f22610v = (TextView) findViewById(C5985R.id.beizi_reward_video_privilege_dialog_countdown_tv);
        this.f22613w = (TextView) findViewById(C5985R.id.beizi_reward_video_cancel_privilege_dialog_tv);
        this.f22546Z0 = (RelativeLayout) findViewById(C5985R.id.beizi_reward_video_quit_dialog_container_rl);
        this.f22544Y0 = (LinearLayout) findViewById(C5985R.id.beizi_reward_video_quit_dialog_content_container_ll);
        this.f22549a1 = (TextView) findViewById(C5985R.id.beizi_reward_video_quit_dialog_get_reward_tv);
        this.f22552b1 = (TextView) findViewById(C5985R.id.beizi_reward_video_quit_dialog_quit_tv);
        this.f22555c1 = (TextView) findViewById(C5985R.id.beizi_reward_video_quit_dialog_continue_play_tv);
        this.f22558d1 = (TextView) findViewById(C5985R.id.beizi_reward_video_quit_dialog_close_ad_tv);
    }

    /* JADX INFO: renamed from: f */
    private String m19289f() {
        C6147dj c6147dj = this.f22547a;
        if (c6147dj == null) {
            return null;
        }
        return c6147dj.m20736M();
    }

    /* JADX INFO: renamed from: g */
    private void m19296g() {
        try {
            C6147dj c6147dj = C6147dj.f23605S;
            this.f22547a = c6147dj;
            this.f22543Y = c6147dj.m22674g();
            this.f22563f0 = this.f22547a.m22649C();
            this.f22509H = this.f22547a.m20737O();
            AdSpacesBean.BuyerBean buyerBean = this.f22543Y;
            if (buyerBean == null) {
                return;
            }
            if (buyerBean.getTemplate() == 1) {
                this.f22507G = true;
            } else {
                this.f22507G = false;
            }
            C6557rn c6557rnM22692z = this.f22547a.m22692z();
            this.f22550b = c6557rnM22692z;
            if (c6557rnM22692z == null) {
                return;
            }
            this.f22541X = c6557rnM22692z.m24276c();
            boolean zM24306p0 = this.f22550b.m24306p0();
            this.f22519M = zM24306p0;
            if (zM24306p0) {
                this.f22539W = this.f22550b.m24290f0();
            }
            this.f22596q0 = this.f22550b.m24287e0();
            this.f22533T = this.f22550b.m24300m();
            this.f22527Q = this.f22550b.m24293h0();
            this.f22529R = this.f22550b.m24243L();
            this.f22535U = this.f22550b.m24279c0();
            this.f22537V = this.f22550b.m24257Z();
            this.f22511I = !this.f22550b.m24301m0();
            this.f22593p0 = this.f22550b.m24239H();
            C6373lm c6373lmM24255X = this.f22550b.m24255X();
            this.f22614w0 = c6373lmM24255X;
            if (c6373lmM24255X == null) {
                C6373lm c6373lm = new C6373lm();
                this.f22614w0 = c6373lm;
                c6373lm.m22818c(30);
            }
            int iM22825g = this.f22614w0.m22825g();
            this.f22513J = iM22825g;
            if (iM22825g <= 0) {
                int iM24244M = this.f22550b.m24244M();
                if (iM24244M > 0) {
                    this.f22513J = iM24244M;
                } else {
                    this.f22513J = 30;
                }
            }
            int i = this.f22596q0;
            if (i > 0 && this.f22513J > i) {
                this.f22513J = i;
            }
            this.f22617x0 = this.f22614w0.m22831k();
            this.f22515K = this.f22513J;
            this.f22504E0 = this.f22550b.m24288f();
            this.f22514J0 = this.f22614w0.m22823f();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$a0 */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5953a0 implements DialogC6679w5.b {
        public C5953a0() {
        }

        @Override // com.beizi.fusion.DialogC6679w5.b
        /* JADX INFO: renamed from: a */
        public void mo19105a(String str) {
            try {
                if (BeiZiNewRewardVideoActivity.this.f22547a == null) {
                    return;
                }
                BeiZiNewRewardVideoActivity.this.f22547a.m20746g(str);
                BeiZiNewRewardVideoActivity.this.f22547a.m20739Q();
                BeiZiNewRewardVideoActivity.this.finish();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.beizi.fusion.DialogC6679w5.b
        /* JADX INFO: renamed from: a */
        public void mo19104a() {
            BeiZiNewRewardVideoActivity.this.f22502D0 = false;
            BeiZiNewRewardVideoActivity.this.m19342u();
            BeiZiNewRewardVideoActivity.this.m19257a0();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m19269c(int i) {
        C6557rn c6557rnM22692z;
        C6147dj c6147dj = this.f22547a;
        if (c6147dj == null || (c6557rnM22692z = c6147dj.m22692z()) == null) {
            return;
        }
        String strM22690x = this.f22547a.m22690x();
        if (i == 25) {
            c6557rnM22692z.m24271b(this.f22553c, strM22690x);
        } else if (i == 50) {
            c6557rnM22692z.m24277c(this.f22553c, strM22690x);
        } else if (i == 75) {
            c6557rnM22692z.m24281d(this.f22553c, strM22690x);
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiNewRewardVideoActivity$c0 */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5957c0 implements C6549rf.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f22629a;

        public C5957c0(ImageView imageView) {
            this.f22629a = imageView;
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            try {
                BeiZiNewRewardVideoActivity.this.m19238a(bitmap, this.f22629a);
                BeiZiNewRewardVideoActivity.this.m19233a();
                BeiZiNewRewardVideoActivity.this.m19341t();
                BeiZiNewRewardVideoActivity.this.m19318l();
                if (BeiZiNewRewardVideoActivity.this.f22516K0 != null) {
                    BeiZiNewRewardVideoActivity.this.f22516K0.sendEmptyMessageDelayed(10010, 1000L);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
            BeiZiNewRewardVideoActivity.this.m19318l();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m19253a(AbstractC6776y1.d dVar, int i, boolean z, CustomRoundImageView customRoundImageView, int i2, TextView textView, TextView textView2) {
        C6444nl c6444nlM19232a;
        String strM23397l;
        String strM23395k;
        String strM23389h;
        if (dVar != null) {
            try {
                List listM25942k = dVar.m25942k();
                if (listM25942k == null || listM25942k.size() <= 0 || (c6444nlM19232a = m19232a(((AbstractC6776y1.a) listM25942k.get(0)).m25805d())) == null) {
                    strM23397l = null;
                    strM23389h = null;
                    strM23395k = null;
                } else {
                    strM23397l = c6444nlM19232a.m23397l();
                    strM23395k = c6444nlM19232a.m23395k();
                    if (z) {
                        strM23389h = c6444nlM19232a.m23391i();
                    } else {
                        strM23389h = c6444nlM19232a.m23389h();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        m19244a(customRoundImageView, i2, strM23389h);
        m19242a(textView, textView2, strM23397l, strM23395k);
        m19236a(i, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m19260b() {
        try {
            this.f22602s0 = false;
            RelativeLayout relativeLayout = this.f22546Z0;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            m19342u();
            m19257a0();
            m19228Z();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m19262b(TextView textView, C6012ap c6012ap) {
        if (textView == null || c6012ap == null) {
            return;
        }
        try {
            String strM19571c = c6012ap.m19571c();
            if (this.f22590o0) {
                strM19571c = c6012ap.m19567a();
            }
            if (TextUtils.isEmpty(strM19571c)) {
                return;
            }
            textView.setText(strM19571c);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public C6444nl m19232a(String str) {
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith("{")) {
                JSONObject jSONObject = new JSONObject(str);
                String strM23993e = jSONObject.has("title") ? AbstractC6523qg.m23993e(jSONObject, "title") : null;
                String strM23993e2 = jSONObject.has("desc") ? AbstractC6523qg.m23993e(jSONObject, "desc") : null;
                String strM23993e3 = jSONObject.has("appIcon") ? AbstractC6523qg.m23993e(jSONObject, "appIcon") : null;
                String strM23993e4 = jSONObject.has("lauchImageUrl") ? AbstractC6523qg.m23993e(jSONObject, "lauchImageUrl") : null;
                C6444nl c6444nl = new C6444nl();
                c6444nl.m23399m(strM23993e);
                c6444nl.m23398l(strM23993e2);
                c6444nl.m23394j(strM23993e3);
                c6444nl.m23396k(strM23993e4);
                return c6444nl;
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private void m19276d() {
        try {
            C6470oj c6470oj = this.f22612v1;
            if (c6470oj != null) {
                c6470oj.m23531b();
            }
            this.f22612v1 = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19244a(CustomRoundImageView customRoundImageView, int i, String str) {
        try {
            if (this.f22550b == null || customRoundImageView == null) {
                return;
            }
            if (TextUtils.isEmpty(str)) {
                customRoundImageView.setVisibility(8);
                return;
            }
            int iM21113a = AbstractC6181eq.m21113a(this, i);
            customRoundImageView.setVisibility(0);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) customRoundImageView.getLayoutParams();
            layoutParams.width = iM21113a;
            layoutParams.height = iM21113a;
            customRoundImageView.setLayoutParams(layoutParams);
            C6549rf.m24132a(this).m24138a(str, new C5955b0(customRoundImageView, iM21113a));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m19284e(int i) {
        try {
            ProgressBar progressBar = this.f22505F;
            if (progressBar == null) {
                return;
            }
            progressBar.setProgress(i / 1000);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19242a(TextView textView, TextView textView2, String str, String str2) {
        if (textView != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    textView.setVisibility(0);
                    textView.setText(str);
                } else {
                    textView.setVisibility(8);
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (textView2 != null) {
            if (!TextUtils.isEmpty(str2)) {
                textView2.setVisibility(0);
                textView2.setText(str2);
            } else {
                textView2.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19233a() {
        try {
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
            FrameLayout frameLayoutM21117b = AbstractC6181eq.m21117b(this, this.f22550b.m24240I());
            frameLayoutM21117b.setVisibility(0);
            linearLayout.addView(frameLayoutM21117b, new LinearLayout.LayoutParams(-2, -2, 17.0f));
            View viewM21114a = AbstractC6181eq.m21114a(this, this.f22550b.m24292h());
            viewM21114a.setVisibility(0);
            linearLayout.addView(viewM21114a, new LinearLayout.LayoutParams(-2, -2, 17.0f));
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewM21114a.getLayoutParams();
            layoutParams.setMargins(5, 0, 0, 0);
            layoutParams.gravity = 17;
            viewM21114a.setLayoutParams(layoutParams);
            if (this.f22497B != null) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 85);
                int iM21113a = AbstractC6181eq.m21113a(this, 8.0f);
                layoutParams2.setMargins(0, 0, iM21113a, iM21113a);
                this.f22497B.addView(linearLayout, layoutParams2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010b  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m19237a(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2) {
        C6557rn c6557rnM22692z;
        AbstractC6776y1.d dVarM24258a;
        try {
            if (this.f22547a != null && !this.f22602s0 && hasWindowFocus() && (c6557rnM22692z = this.f22547a.m22692z()) != null) {
                if (this.f22585m1 == this.f22588n1 && this.f22587n0 && this.f22600r1 > 0 && !this.f22590o0) {
                    m19226Y();
                }
                String strM22690x = this.f22547a.m22690x();
                C6245h5 c6245h5 = new C6245h5();
                c6245h5.m21776g(str);
                c6245h5.m21768c(str5);
                c6245h5.m21778h(str2);
                c6245h5.m21770d(str6);
                c6245h5.m21772e(str3);
                c6245h5.m21764a(str7);
                c6245h5.m21774f(str4);
                c6245h5.m21766b(str8);
                c6557rnM22692z.m24278c(true);
                m19266b0();
                if (this.f22514J0 != 0) {
                    List<AbstractC6776y1.d> listM24284e = c6557rnM22692z.m24284e();
                    if (listM24284e != null && listM24284e.size() > 0) {
                        for (AbstractC6776y1.d dVar : listM24284e) {
                            if (dVar.m25906A() && !dVar.m25957z()) {
                                dVarM24258a = dVar;
                                break;
                            }
                        }
                    }
                } else if (i != 2 && i != 7) {
                    if (this.f22504E0 == this.f22506F0) {
                        dVarM24258a = this.f22567g1 ? c6557rnM22692z.m24258a(5) : null;
                    } else {
                        List list = this.f22520M0;
                        if (list != null && list.size() > 0) {
                            if (!this.f22567g1) {
                                dVarM24258a = (AbstractC6776y1.d) this.f22520M0.get(this.f22524O0);
                            } else {
                                dVarM24258a = c6557rnM22692z.m24258a(5);
                                if (dVarM24258a == null) {
                                    dVarM24258a = (AbstractC6776y1.d) this.f22520M0.get(0);
                                }
                            }
                        }
                    }
                } else {
                    AbstractC6776y1.d dVarM24258a2 = c6557rnM22692z.m24258a(i);
                    if (dVarM24258a2 != null) {
                        dVarM24258a = dVarM24258a2;
                    } else if (this.f22504E0 == this.f22506F0) {
                        if (this.f22567g1) {
                            dVarM24258a = c6557rnM22692z.m24258a(5);
                        }
                    } else {
                        List list2 = this.f22520M0;
                        if (list2 != null && list2.size() > 0) {
                            if (i == 2) {
                                dVarM24258a = (AbstractC6776y1.d) this.f22520M0.get(this.f22524O0);
                            } else if (i == 7) {
                                dVarM24258a = (AbstractC6776y1.d) this.f22520M0.get(0);
                            }
                        }
                    }
                }
                if (dVarM24258a == null) {
                    dVarM24258a = c6557rnM22692z.m24258a(this.f22504E0);
                }
                c6557rnM22692z.m24264a(dVarM24258a, this.f22553c, c6245h5, String.valueOf(System.currentTimeMillis()), String.valueOf(System.currentTimeMillis() + 10), this.f22523O, strM22690x, i2);
                this.f22523O = true;
                if (this.f22584m0 && this.f22617x0 == 3) {
                    this.f22510H0++;
                }
                this.f22547a.m20738P();
                if (this.f22584m0) {
                    m19280d0();
                }
                C6470oj c6470oj = this.f22612v1;
                if (c6470oj != null) {
                    c6470oj.m23532c();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m19241a(ImageView imageView) {
        if (imageView == null) {
            return;
        }
        try {
            if ("shake".equals(this.f22572i0)) {
                imageView.setVisibility(0);
                imageView.setImageResource(C5985R.mipmap.beizi_interaction_icon_shake);
                if (!TextUtils.isEmpty(this.f22569h0)) {
                    C6549rf.m24132a(this).m24140b(this.f22569h0, new C5967i(imageView));
                }
                C6669vn c6669vn = this.f22548a0;
                if (c6669vn != null) {
                    c6669vn.m25081a(imageView);
                    return;
                }
                return;
            }
            if ("eulerAngle".equals(this.f22572i0)) {
                imageView.setVisibility(0);
                imageView.setImageResource(C5985R.mipmap.beizi_interaction_icon_euler_angle);
                if (!TextUtils.isEmpty(this.f22569h0)) {
                    C6549rf.m24132a(this).m24140b(this.f22569h0, new C5968j(imageView));
                }
                C6569s7 c6569s7 = this.f22554c0;
                if (c6569s7 != null) {
                    c6569s7.m24459a(imageView);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m19239a(View view) {
        if (view == null) {
            return;
        }
        view.setOnTouchListener(new ViewOnTouchListenerC5970l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19235a(int i, int i2) {
        double d = i2;
        double d2 = i;
        if (d >= 0.25d * d2 && !this.f22605t0) {
            this.f22605t0 = true;
            m19269c(25);
        }
        if (d >= 0.5d * d2 && !this.f22608u0) {
            this.f22608u0 = true;
            m19269c(50);
        }
        if (d < d2 * 0.75d || this.f22611v0) {
            return;
        }
        this.f22611v0 = true;
        m19269c(75);
    }

    /* JADX INFO: renamed from: a */
    private void m19240a(FrameLayout frameLayout) {
        try {
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
            FrameLayout frameLayoutM21117b = AbstractC6181eq.m21117b(this, this.f22550b.m24240I());
            frameLayoutM21117b.setVisibility(0);
            linearLayout.addView(frameLayoutM21117b, new LinearLayout.LayoutParams(-2, -2, 17.0f));
            View viewM21114a = AbstractC6181eq.m21114a(this, this.f22550b.m24292h());
            viewM21114a.setVisibility(0);
            linearLayout.addView(viewM21114a, new LinearLayout.LayoutParams(-2, -2, 17.0f));
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewM21114a.getLayoutParams();
            layoutParams.setMargins(5, 0, 0, 0);
            layoutParams.gravity = 17;
            viewM21114a.setLayoutParams(layoutParams);
            if (frameLayout != null) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 85);
                layoutParams2.setMargins(0, 0, AbstractC6181eq.m21113a(this, 12.0f), AbstractC6181eq.m21113a(this, 30.0f));
                frameLayout.addView(linearLayout, layoutParams2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m19243a(TextView textView, C6012ap c6012ap) {
        if (textView == null || c6012ap == null) {
            return;
        }
        try {
            String strM19569b = c6012ap.m19569b();
            if (TextUtils.isEmpty(strM19569b)) {
                return;
            }
            textView.setText(strM19569b);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m19252a(AbstractC6776y1.d dVar, int i) {
        C6442nj c6442njM24249R;
        List listM25942k;
        C6444nl c6444nlM19232a;
        try {
            C6557rn c6557rn = this.f22550b;
            if (c6557rn != null && this.f22553c != null) {
                if (i == 7) {
                    c6442njM24249R = c6557rn.m24234C();
                } else {
                    c6442njM24249R = c6557rn.m24249R();
                }
                C6442nj c6442nj = c6442njM24249R;
                if (c6442nj == null) {
                    return;
                }
                if (dVar != null && (listM25942k = dVar.m25942k()) != null && listM25942k.size() > 0 && (c6444nlM19232a = m19232a(((AbstractC6776y1.a) listM25942k.get(0)).m25805d())) != null) {
                    String strM23391i = c6444nlM19232a.m23391i();
                    if (!TextUtils.isEmpty(strM23391i)) {
                        c6442nj.m23355c(strM23391i);
                    }
                    String strM23397l = c6444nlM19232a.m23397l();
                    if (!TextUtils.isEmpty(strM23397l)) {
                        c6442nj.m23358d(strM23397l);
                    }
                    String strM23395k = c6444nlM19232a.m23395k();
                    if (!TextUtils.isEmpty(strM23395k)) {
                        c6442nj.m23352b(strM23395k);
                    }
                }
                C6470oj c6470oj = this.f22612v1;
                if (c6470oj != null) {
                    c6470oj.m23531b();
                    this.f22612v1 = null;
                }
                this.f22612v1 = new C6470oj();
                this.f22612v1.m23530a(this.f22553c, AbstractC6743wo.m25557h(this), AbstractC6743wo.m25556g(this), c6442nj, new C5982x(i, dVar));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19234a(int i) {
        try {
            int[] iArr = new int[2];
            int width = this.f22562f.getWidth();
            int height = this.f22562f.getHeight();
            this.f22562f.getLocationOnScreen(iArr);
            int[] iArrM24190b = AbstractC6555rl.m24190b(width / 2, height / 2);
            m19237a(i, String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1]), String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1]), 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19236a(int i, AbstractC6776y1.d dVar) {
        if (i == 0 || dVar == null) {
            return;
        }
        try {
            C6147dj c6147dj = this.f22547a;
            if (c6147dj == null) {
                return;
            }
            String strM22690x = c6147dj.m22690x();
            C6557rn c6557rn = this.f22550b;
            if (c6557rn == null) {
                return;
            }
            c6557rn.m24265a(dVar, this.f22553c, strM22690x);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19238a(Bitmap bitmap, ImageView imageView) {
        try {
            float fAbs = Math.abs(((float) ((((double) AbstractC6743wo.m25557h(this)) * 1.0d) / ((double) AbstractC6743wo.m25556g(this)))) - ((float) ((((double) bitmap.getWidth()) * 1.0d) / ((double) bitmap.getHeight()))));
            if (fAbs > 0.1f) {
                C6750x3.m25674c().m25679e().execute(new RunnableC5983y(bitmap, imageView));
            } else if (fAbs > 0.07d) {
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            } else {
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            imageView.setImageBitmap(bitmap);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m19254a(AbstractC6776y1.d dVar, ImageView imageView) {
        C6641un c6641unM25955x;
        try {
            if (!m19354G() && !C6508q1.m23854i().m23881v() && dVar != null && (c6641unM25955x = dVar.m25955x()) != null) {
                C6669vn c6669vn = this.f22548a0;
                if (c6669vn != null) {
                    c6669vn.m25093k();
                    this.f22548a0 = null;
                }
                int iM24800i = c6641unM25955x.m24800i();
                double dM24802k = c6641unM25955x.m24802k();
                double dM24801j = c6641unM25955x.m24801j();
                int iM24799h = c6641unM25955x.m24799h();
                int iM24784b = c6641unM25955x.m24784b();
                double dM24790d = c6641unM25955x.m24790d();
                double dM24787c = c6641unM25955x.m24787c();
                int iM24781a = c6641unM25955x.m24781a();
                boolean z = true;
                if (c6641unM25955x.m24793e() != 1 || iM24784b <= 0 || dM24790d <= 0.0d || dM24787c <= 0.0d) {
                    z = false;
                }
                AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean = new AdSpacesBean.BuyerBean.ShakeViewBean();
                if (this.f22615w1 && z) {
                    shakeViewBean.setShakeCount(iM24784b);
                    shakeViewBean.setShakeStartAmplitude(dM24790d);
                    shakeViewBean.setShakeEndAmplitude(dM24787c);
                    shakeViewBean.setRegulatoryAngle(iM24781a);
                } else {
                    shakeViewBean.setShakeCount(iM24800i);
                    shakeViewBean.setShakeStartAmplitude(dM24802k);
                    shakeViewBean.setShakeEndAmplitude(dM24801j);
                    shakeViewBean.setRegulatoryAngle(iM24799h);
                }
                C6669vn c6669vn2 = new C6669vn(this, shakeViewBean, null, null);
                this.f22548a0 = c6669vn2;
                c6669vn2.m25083a(new C5984z(z, iM24784b, dM24790d, dM24787c, iM24781a));
                this.f22572i0 = "shake";
                this.f22569h0 = this.f22548a0.m25086c();
                m19241a(imageView);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
