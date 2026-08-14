package p007cj.mobile;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alipay.sdk.p048m.p087u.C3774b;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.doodle.Doodle;
import p007cj.mobile.adsdk.lib.utils.dev.ScreenUtils;
import p007cj.mobile.p012fw.activity.PtgInteractionPortraitActivity;
import p007cj.mobile.p012fw.component.video.PtgVideoView;
import p007cj.mobile.p012fw.component.widgets.PlaceholderImageView;
import p007cj.mobile.p012fw.component.widgets.PtgConfirmBtn;
import p007cj.mobile.p012fw.component.widgets.PtgShakeView;
import p007cj.mobile.p012fw.widget.PtgRoundFrameLayout;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _f5 extends FrameLayout {

    /* JADX INFO: renamed from: _a */
    public InterfaceC1443_4 f937_a;

    /* JADX INFO: renamed from: _b */
    public String f938_b;

    /* JADX INFO: renamed from: _c */
    public C1522_f f939_c;

    /* JADX INFO: renamed from: _d */
    public int f940_d;

    /* JADX INFO: renamed from: _e */
    public int f941_e;

    /* JADX INFO: renamed from: _f */
    public View f942_f;

    /* JADX INFO: renamed from: _g */
    public FrameLayout f943_g;

    /* JADX INFO: renamed from: _h */
    public PtgVideoView f944_h;

    /* JADX INFO: renamed from: _i */
    public RelativeLayout f945_i;

    /* JADX INFO: renamed from: _j */
    public ImageView f946_j;

    /* JADX INFO: renamed from: _k */
    public LinearLayout f947_k;

    /* JADX INFO: renamed from: _l */
    public PtgShakeView f948_l;

    /* JADX INFO: renamed from: _m */
    public TextView f949_m;

    /* JADX INFO: renamed from: _n */
    public TextView f950_n;

    /* JADX INFO: renamed from: _o */
    public PlaceholderImageView f951_o;

    /* JADX INFO: renamed from: _p */
    public int f952_p;

    /* JADX INFO: renamed from: _q */
    public int f953_q;

    /* JADX INFO: renamed from: _r */
    public float f954_r;

    /* JADX INFO: renamed from: cj.mobile._f5$_a */
    public class ViewOnClickListenerC1526_a implements View.OnClickListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ PtgConfirmBtn f955_a;

        public ViewOnClickListenerC1526_a(PtgConfirmBtn ptgConfirmBtn) {
            this.f955_a = ptgConfirmBtn;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InterfaceC1443_4 interfaceC1443_4 = _f5.this.f937_a;
            if (interfaceC1443_4 != null) {
                PtgConfirmBtn ptgConfirmBtn = this.f955_a;
                _fc _fcVar = ((_fe) interfaceC1443_4).f984_c;
                C1522_f c1522_f = _fcVar.f969_d;
                if (c1522_f != null && c1522_f.f869_A) {
                    _fcVar.m662_a(ptgConfirmBtn, 0, null, false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._f5$_b */
    public class ViewOnClickListenerC1527_b implements View.OnClickListener {
        public ViewOnClickListenerC1527_b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InterfaceC1443_4 interfaceC1443_4 = _f5.this.f937_a;
            if (interfaceC1443_4 != null) {
                _fe _feVar = (_fe) interfaceC1443_4;
                _feVar.f984_c.f971_f = true;
                _f2 _f2Var = _feVar.f982_a;
                if (_f2Var != null) {
                    PtgInteractionPortraitActivity.this.onBackPressed();
                }
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._f5$_c */
    public class RunnableC1528_c implements Runnable {
        public RunnableC1528_c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Exception exc;
            _f5 _f5Var = _f5.this;
            _f5Var.f952_p = _f5Var.f943_g.getWidth();
            _f5 _f5Var2 = _f5.this;
            _f5Var2.f953_q = _f5Var2.f943_g.getHeight();
            _f5.this.m660_c();
            _f5 _f5Var3 = _f5.this;
            if (!_f5Var3.f939_c.m656_t()) {
                List<_jw> listM644_h = _f5Var3.f939_c.m644_h();
                String str = (listM644_h == null || listM644_h.isEmpty()) ? "" : listM644_h.get(0).f1547_a;
                _f7 _f7Var = new _f7(_f5Var3, str);
                AtomicBoolean atomicBoolean = _ev.f853_a;
                _lv _lvVarLoad = Doodle.load(str);
                _lvVarLoad.f1824_h = false;
                _lvVarLoad.f1830_n = new _et(_f7Var);
                _lvVarLoad.m913_a(_lvVarLoad.f1820_d, _lvVarLoad.f1821_e);
                return;
            }
            C1522_f c1522_f = _f5Var3.f939_c;
            float f = _f5Var3.f954_r;
            _f6 _f6Var = new _f6(_f5Var3);
            if (c1522_f == null || _f5Var3.f944_h == null) {
                exc = new Exception("广告数据异常");
            } else {
                if (c1522_f.m656_t()) {
                    _f5Var3.f944_h.m1250_a(c1522_f, f, new _f8(_f5Var3));
                    _f5Var3.f944_h.setOnErrorListener(new _f9(_f5Var3));
                    _f5Var3.f944_h.setOnCompletionListener(new _fa(_f5Var3));
                    _f5Var3.f944_h.setVideoStateListener(new _fb(_f5Var3));
                    _f5Var3.f944_h.m1249_a(_f6Var);
                    _f5Var3.f944_h.setShowPlayButton(true);
                    return;
                }
                exc = new Exception("广告类型异常");
            }
            _f6Var.mo398_a(exc);
        }
    }

    public _f5(Context context) {
        super(context);
        this.f940_d = 0;
        this.f941_e = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x013a  */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View m658_a() {
        int screenRealWidth;
        int screenRealWidth2;
        FrameLayout.LayoutParams layoutParams;
        int iDp2px;
        try {
            setVisibility(4);
            View viewInflate = LayoutInflater.from(getContext()).inflate(C1244R.layout.fw_layout_interaction, (ViewGroup) null);
            this.f942_f = viewInflate;
            this.f945_i = (RelativeLayout) viewInflate.findViewById(C1244R.id.iconTextLayout);
            PtgConfirmBtn ptgConfirmBtn = (PtgConfirmBtn) this.f942_f.findViewById(C1244R.id.advertBtn);
            _mt.m975_a(this.f942_f, ptgConfirmBtn, (View) null);
            ptgConfirmBtn.setOnClickListener(new ViewOnClickListenerC1526_a(ptgConfirmBtn));
            PtgRoundFrameLayout ptgRoundFrameLayout = (PtgRoundFrameLayout) this.f942_f.findViewById(C1244R.id.closeAdvertLayout);
            ptgRoundFrameLayout.setOnClickListener(new ViewOnClickListenerC1527_b());
            this.f943_g = (FrameLayout) this.f942_f.findViewById(C1244R.id.imageLayout);
            this.f946_j = (ImageView) this.f942_f.findViewById(C1244R.id.advertIv);
            LinearLayout linearLayout = (LinearLayout) this.f942_f.findViewById(C1244R.id.ptg_shake_layout);
            this.f947_k = linearLayout;
            this.f948_l = (PtgShakeView) linearLayout.findViewById(C1244R.id.ptgShakeIv);
            this.f949_m = (TextView) this.f942_f.findViewById(C1244R.id.titleTv);
            this.f950_n = (TextView) this.f942_f.findViewById(C1244R.id.subtitleTv);
            this.f951_o = (PlaceholderImageView) this.f942_f.findViewById(C1244R.id.sourceIv);
            PtgVideoView ptgVideoView = (PtgVideoView) this.f942_f.findViewById(C1244R.id.ptgVideoView);
            this.f944_h = ptgVideoView;
            ptgVideoView.setSoundMarginTop(ScreenUtils.dp2px(6.0f));
            if (this.f941_e == 1 && (layoutParams = (FrameLayout.LayoutParams) ptgRoundFrameLayout.getLayoutParams()) != null) {
                if (this.f940_d == 0) {
                    PtgVideoView ptgVideoView2 = this.f944_h;
                    if (ptgVideoView2 != null) {
                        ptgVideoView2.setSoundMarginTop(ScreenUtils.dp2px(6.0f));
                    }
                    layoutParams.topMargin = ScreenUtils.dp2px(15.0f);
                    iDp2px = ScreenUtils.dp2px(15.0f);
                } else {
                    PtgVideoView ptgVideoView3 = this.f944_h;
                    if (ptgVideoView3 != null) {
                        ptgVideoView3.setSoundMarginTop(ScreenUtils.dp2px(11.0f));
                    }
                    layoutParams.topMargin = ScreenUtils.dp2px(30.0f);
                    iDp2px = ScreenUtils.dp2px(38.0f);
                }
                layoutParams.rightMargin = iDp2px;
                ptgRoundFrameLayout.setLayoutParams(layoutParams);
            }
            _ox.m1075_a((ImageView) this.f942_f.findViewById(C1244R.id.ptg_sdk_ad_logo_iv));
            screenRealWidth = -1;
        } catch (Exception e) {
            InterfaceC1443_4 interfaceC1443_4 = this.f937_a;
            if (interfaceC1443_4 != null) {
                StringBuilder sbM779_a = _ib.m779_a("布局初始失败：");
                sbM779_a.append(e.getMessage());
                ((_fe) interfaceC1443_4).m666_a(sbM779_a.toString());
            }
        }
        if (this.f941_e == 1) {
            screenRealWidth2 = -1;
        } else {
            if (this.f940_d == 0) {
                screenRealWidth = (int) (ScreenUtils.getScreenRealWidth(getContext()) * 0.8f);
                this.f952_p = screenRealWidth;
                C1522_f c1522_f = this.f939_c;
                if (c1522_f != null) {
                    int iM643_g = (int) (((double) screenRealWidth) * (((double) c1522_f.m643_g()) / ((double) this.f939_c.m651_o())));
                    if (iM643_g > screenRealWidth) {
                        iM643_g = screenRealWidth;
                    }
                    this.f953_q = iM643_g;
                    this.f943_g.setLayoutParams(new LinearLayout.LayoutParams(this.f952_p, this.f953_q));
                    screenRealWidth2 = -2;
                }
                return this.f942_f;
            }
            screenRealWidth2 = (int) (ScreenUtils.getScreenRealWidth(getContext()) * 0.85f);
            ((LinearLayout) this.f942_f.findViewById(C1244R.id.advertRootLayout)).setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            screenRealWidth = (int) (screenRealWidth2 * 1.0f);
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(screenRealWidth, screenRealWidth2);
        layoutParams2.gravity = 17;
        addView(this.f942_f, layoutParams2);
        m659_b();
        m660_c();
        this.f943_g.post(new RunnableC1528_c());
        return this.f942_f;
    }

    /* JADX INFO: renamed from: _b */
    public final void m659_b() {
        try {
            String strM648_l = this.f939_c.m648_l();
            String strM640_d = this.f939_c.m640_d();
            String strM645_i = this.f939_c.m645_i();
            boolean z = TextUtils.isEmpty(strM648_l) && TextUtils.isEmpty(strM640_d);
            if (this.f949_m != null) {
                if (TextUtils.isEmpty(strM648_l)) {
                    this.f949_m.setVisibility(8);
                } else {
                    this.f949_m.setText(strM648_l);
                    this.f949_m.setVisibility(0);
                }
            }
            if (this.f950_n != null) {
                if (TextUtils.isEmpty(strM640_d)) {
                    this.f950_n.setVisibility(8);
                } else {
                    this.f950_n.setText(strM640_d);
                    this.f950_n.setVisibility(0);
                }
            }
            if (this.f951_o != null) {
                if (TextUtils.isEmpty(strM645_i)) {
                    this.f951_o.setVisibility(8);
                } else {
                    _ev.m635_a(strM645_i, this.f951_o);
                    this.f951_o.setVisibility(0);
                }
            }
            RelativeLayout relativeLayout = this.f945_i;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(z ? 8 : 0);
            }
        } catch (Exception e) {
            InterfaceC1443_4 interfaceC1443_4 = this.f937_a;
            if (interfaceC1443_4 != null) {
                StringBuilder sbM779_a = _ib.m779_a("渲染失败：");
                sbM779_a.append(e.getMessage());
                ((_fe) interfaceC1443_4).m666_a(sbM779_a.toString());
            }
        }
    }

    /* JADX INFO: renamed from: _c */
    public final void m660_c() {
        int i;
        _i6 _i6VarM917_a;
        int i2 = this.f952_p;
        if (i2 <= 0 || (i = this.f953_q) <= 0) {
            return;
        }
        this.f954_r = i / i2;
        if (this.f946_j != null && (_i6VarM917_a = _lx.m917_a(this.f939_c, i2, i)) != null) {
            this.f946_j.setLayoutParams(_i6VarM917_a.f1377_a);
            if (_i6VarM917_a.f1378_b) {
                List<_jw> listM644_h = this.f939_c.m644_h();
                _lv _lvVarLoad = Doodle.load((listM644_h == null || listM644_h.isEmpty()) ? "" : listM644_h.get(0).f1547_a);
                _lvVarLoad.f1825_i = true;
                _lvVarLoad.f1824_h = false;
                _ax.m426_a(getContext(), _lvVarLoad.m911_a(C3774b.f5560a), this.f943_g);
            }
        }
        PtgShakeView ptgShakeView = this.f948_l;
        if (ptgShakeView != null) {
            int i3 = this.f952_p;
            int i4 = this.f953_q;
            ImageView imageView = ptgShakeView.f2889_a;
            if (imageView == null) {
                return;
            }
            imageView.post(new _kl(ptgShakeView, i3, i4));
        }
    }

    public void setAdvertActionCallback(InterfaceC1443_4 interfaceC1443_4) {
        this.f937_a = interfaceC1443_4;
    }

    public void setAdvertHashCode(String str) {
        this.f938_b = str;
    }

    public void setAdvertInfo(C1522_f c1522_f) {
        this.f939_c = c1522_f;
    }

    public void setInteractionCallback(_f2 _f2Var) {
    }

    public void setScreenMode(int i) {
        this.f941_e = i;
    }

    public void setScreenType(int i) {
        this.f940_d = i;
    }

    public void setShakeLayoutVisible(boolean z) {
        LinearLayout linearLayout = this.f947_k;
        if (linearLayout != null) {
            linearLayout.setVisibility(z ? 0 : 8);
        }
    }
}
