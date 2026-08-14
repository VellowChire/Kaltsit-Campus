package p007cj.mobile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._ja;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.constants.PtgRewardConstant;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener;
import p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.model.AppInfo;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.adsdk.lib.utils.TextUtil;
import p007cj.mobile.p012fw.activity.PtgBaseVideoActivity;
import p007cj.mobile.p012fw.activity.PtgRewardVideoPortraitActivity;
import p007cj.mobile.p012fw.activity.PtgWebActivity;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;
import p007cj.mobile.p012fw.component.widgets.PlaceholderImageView;
import p007cj.mobile.p012fw.component.widgets.PtgShakeView;
import p007cj.mobile.p012fw.provider.PtgApiProvider;
import p007cj.mobile.p012fw.widget.PtgRoundLinearLayout;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _m7 implements _m6 {
    public static int _ae;

    /* JADX INFO: renamed from: _0 */
    public TextView f1868_0;

    /* JADX INFO: renamed from: _1 */
    public TextView f1869_1;

    /* JADX INFO: renamed from: _2 */
    public LinearLayout f1870_2;

    /* JADX INFO: renamed from: _3 */
    public TextView f1871_3;

    /* JADX INFO: renamed from: _4 */
    public TextView f1872_4;

    /* JADX INFO: renamed from: _5 */
    public TextView f1873_5;

    /* JADX INFO: renamed from: _6 */
    public TextView f1874_6;

    /* JADX INFO: renamed from: _7 */
    public TextView f1875_7;

    /* JADX INFO: renamed from: _8 */
    public TextView f1876_8;

    /* JADX INFO: renamed from: _9 */
    public LinearLayout f1877_9;

    /* JADX INFO: renamed from: _B */
    public FrameLayout f1879_B;

    /* JADX INFO: renamed from: _C */
    public _kw f1880_C;

    /* JADX INFO: renamed from: _D */
    public NiceVideoPlayer f1881_D;

    /* JADX INFO: renamed from: _E */
    public _ky f1882_E;

    /* JADX INFO: renamed from: _F */
    public _ja f1883_F;

    /* JADX INFO: renamed from: _G */
    public ProgressBar f1884_G;

    /* JADX INFO: renamed from: _H */
    public FrameLayout f1885_H;

    /* JADX INFO: renamed from: _I */
    public ImageView f1886_I;

    /* JADX INFO: renamed from: _J */
    public TextView f1887_J;

    /* JADX INFO: renamed from: _K */
    public ImageView f1888_K;

    /* JADX INFO: renamed from: _L */
    public PtgRoundLinearLayout f1889_L;

    /* JADX INFO: renamed from: _M */
    public ImageView f1890_M;

    /* JADX INFO: renamed from: _N */
    public LinearLayout f1891_N;

    /* JADX INFO: renamed from: _O */
    public PlaceholderImageView f1892_O;

    /* JADX INFO: renamed from: _P */
    public TextView f1893_P;

    /* JADX INFO: renamed from: _Q */
    public TextView f1894_Q;

    /* JADX INFO: renamed from: _R */
    public LinearLayout f1895_R;

    /* JADX INFO: renamed from: _S */
    public TextView f1896_S;

    /* JADX INFO: renamed from: _T */
    public TextView f1897_T;

    /* JADX INFO: renamed from: _U */
    public TextView f1898_U;

    /* JADX INFO: renamed from: _V */
    public TextView f1899_V;

    /* JADX INFO: renamed from: _W */
    public TextView f1900_W;

    /* JADX INFO: renamed from: _X */
    public TextView f1901_X;

    /* JADX INFO: renamed from: _Y */
    public LinearLayout f1902_Y;

    /* JADX INFO: renamed from: _Z */
    public PlaceholderImageView f1903_Z;

    /* JADX INFO: renamed from: _a */
    public _f0 f1904_a;
    public LinearLayout _a0;
    public PtgShakeView _a1;
    public PtgShakeView _a2;
    public boolean _a3;
    public String _a4;
    public boolean _a6;
    public AtomicBoolean _a7;
    public HandlerC1658_i _a9;
    public boolean _ab;
    public _b9 _ad;

    /* JADX INFO: renamed from: _b */
    public C1522_f f1905_b;

    /* JADX INFO: renamed from: _c */
    public AdSlot f1906_c;

    /* JADX INFO: renamed from: _d */
    public int f1907_d;

    /* JADX INFO: renamed from: _e */
    public int f1908_e;

    /* JADX INFO: renamed from: _g */
    public int f1910_g;

    /* JADX INFO: renamed from: _h */
    public String f1911_h;

    /* JADX INFO: renamed from: _i */
    public String f1912_i;

    /* JADX INFO: renamed from: _j */
    public String f1913_j;

    /* JADX INFO: renamed from: _k */
    public String f1914_k;

    /* JADX INFO: renamed from: _l */
    public String f1915_l;

    /* JADX INFO: renamed from: _m */
    public String f1916_m;

    /* JADX INFO: renamed from: _n */
    public String f1917_n;

    /* JADX INFO: renamed from: _o */
    public String f1918_o;

    /* JADX INFO: renamed from: _p */
    public String f1919_p;

    /* JADX INFO: renamed from: _q */
    public String f1920_q;

    /* JADX INFO: renamed from: _r */
    public boolean f1921_r;

    /* JADX INFO: renamed from: _u */
    public int f1924_u;

    /* JADX INFO: renamed from: _v */
    public int f1925_v;

    /* JADX INFO: renamed from: _w */
    public String f1926_w;

    /* JADX INFO: renamed from: _f */
    public boolean f1909_f = true;

    /* JADX INFO: renamed from: _s */
    public int f1922_s = 0;

    /* JADX INFO: renamed from: _t */
    public int f1923_t = 0;

    /* JADX INFO: renamed from: _x */
    public boolean f1927_x = false;

    /* JADX INFO: renamed from: _y */
    public boolean f1928_y = false;

    /* JADX INFO: renamed from: _z */
    public boolean f1929_z = false;

    /* JADX INFO: renamed from: _A */
    public boolean f1878_A = false;
    public int _a5 = 0;
    public final C1650_a _a8 = new C1650_a();
    public final AtomicBoolean _aa = new AtomicBoolean();
    public final C1652_c _ac = new C1652_c();

    /* JADX INFO: renamed from: cj.mobile._m7$_a */
    public class C1650_a implements _ja.InterfaceC1602_b {
        public C1650_a() {
        }

        @Override // p007cj.mobile._ja.InterfaceC1602_b
        /* JADX INFO: renamed from: _a */
        public final void mo663_a(View view, int i, _ob _obVar) {
            _m7.this.m948_a(view, i, _obVar, false);
        }

        @Override // p007cj.mobile._ja.InterfaceC1602_b
        /* JADX INFO: renamed from: _b */
        public final void mo665_b(View view, int i, _ob _obVar) {
            _m7 _m7Var = _m7.this;
            _m7Var.m948_a(view, i, _obVar, true);
            _mt.m975_a(_m7Var.f1879_B, view, (View) null);
        }

        @Override // p007cj.mobile._ja.InterfaceC1602_b
        /* JADX INFO: renamed from: _a */
        public final void mo664_a(boolean z) {
            _m7 _m7Var = _m7.this;
            _m7Var._ab = z;
            _m7Var.m957_f();
        }
    }

    /* JADX INFO: renamed from: cj.mobile._m7$_b */
    public class C1651_b implements _b4<Boolean> {
        public C1651_b() {
        }

        @Override // p007cj.mobile._b4
        /* JADX INFO: renamed from: _a */
        public final void mo369_a(Boolean bool) {
            PtgRewardConstant.ServerErr serverErr;
            String msg;
            boolean z;
            int code;
            Boolean bool2 = bool;
            _m7 _m7Var = _m7.this;
            _m7Var.f1878_A = false;
            if (bool2 == null) {
                serverErr = PtgRewardConstant.ServerErr.ERR_DATA;
            } else {
                if (bool2.booleanValue()) {
                    _m7Var = _m7.this;
                    PtgRewardConstant.ServerErr serverErr2 = PtgRewardConstant.ServerErr.SUC;
                    code = serverErr2.getCode();
                    msg = serverErr2.getMsg();
                    z = true;
                    _m7Var.m946_a(code, msg, z);
                }
                _m7Var = _m7.this;
                serverErr = PtgRewardConstant.ServerErr.SUC_ERR;
            }
            int code2 = serverErr.getCode();
            msg = serverErr.getMsg();
            z = false;
            code = code2;
            _m7Var.m946_a(code, msg, z);
        }

        @Override // p007cj.mobile._b4
        public final void onError(AdError adError) {
            _m7 _m7Var = _m7.this;
            _m7Var.f1878_A = false;
            _m7Var.m946_a(adError.getErrorCode(), adError.getMessage(), false);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._m7$_c */
    public class C1652_c implements PtgAppDownloadListener {
        public C1652_c() {
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener
        public final void onDownloadActive(long j, long j2, String str) {
            Logger.m1203d("RewardVideoManagerTag", "onDownloadActive totalBytes:" + j + " currBytes: " + j2 + " appName: " + str);
            _m1.m922_a().m926_a(_m7.this._a4, j, j2, str);
            _m7.m945_a(_m7.this, j, j2);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener
        public final void onDownloadCancel() {
            Logger.m1203d("RewardVideoManagerTag", "onDownloadCancel");
            _m1.m922_a().m932_c(_m7.this._a4);
            _m7 _m7Var = _m7.this;
            _m7Var.m949_a(_m7Var.f1901_X);
            _m7 _m7Var2 = _m7.this;
            _m7Var2.m949_a(_m7Var2.f1876_8);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener
        public final void onDownloadFailed(String str) {
            Logger.m1203d("RewardVideoManagerTag", "onDownloadFailed: " + str);
            _m1.m922_a().m928_a(_m7.this._a4, str);
            _m7 _m7Var = _m7.this;
            _m7Var.m949_a(_m7Var.f1901_X);
            _m7 _m7Var2 = _m7.this;
            _m7Var2.m949_a(_m7Var2.f1876_8);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener
        public final void onDownloadFinished(String str) {
            Logger.m1203d("RewardVideoManagerTag", "onDownloadFinished appName: " + str);
            _m1.m922_a().m931_b(_m7.this._a4, str);
            _m7 _m7Var = _m7.this;
            _m7Var.m949_a(_m7Var.f1901_X);
            _m7 _m7Var2 = _m7.this;
            _m7Var2.m949_a(_m7Var2.f1876_8);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener
        public final void onDownloadPaused(long j, long j2, String str) {
            Logger.m1203d("RewardVideoManagerTag", "onDownloadPaused totalBytes:" + j + " currBytes: " + j2 + " appName: " + str);
            _m1.m922_a().m930_b(_m7.this._a4, j, j2, str);
            _m7.m945_a(_m7.this, j, j2);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener
        public final void onIdle() {
            Logger.m1203d("RewardVideoManagerTag", "onIdle");
            _m1.m922_a().m934_d(_m7.this._a4);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener
        public final void onInstalled(String str) {
            Logger.m1203d("RewardVideoManagerTag", "onInstalled");
            _m1.m922_a().m933_c(_m7.this._a4, str);
            _m7 _m7Var = _m7.this;
            _m7Var.m949_a(_m7Var.f1901_X);
            _m7 _m7Var2 = _m7.this;
            _m7Var2.m949_a(_m7Var2.f1876_8);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._m7$_e */
    public class ViewOnClickListenerC1654_e implements View.OnClickListener {
        public ViewOnClickListenerC1654_e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (C1973_a.m1224_f() || _m7.this.f1905_b == null) {
                return;
            }
            int iM1073_a = _ox.m1073_a(view);
            if (iM1073_a != 6 && iM1073_a != 4) {
                _m7.this.m948_a(view, 0, null, false);
                return;
            }
            _m7 _m7Var = _m7.this;
            _m7Var.m948_a(view, _ox.m1073_a(view), null, true);
            _mt.m975_a(_m7Var.f1879_B, view, (View) null);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._m7$_f */
    public class ViewOnClickListenerC1655_f implements View.OnClickListener {
        public ViewOnClickListenerC1655_f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Context context = view.getContext();
            String str = _m7.this.f1919_p;
            int i = PtgWebActivity.f2751_g;
            C1692_s c1692_s = new C1692_s();
            c1692_s.f2367_a = str;
            try {
                Intent intent = new Intent(context, (Class<?>) PtgWebActivity.class);
                intent.setFlags(268435456);
                intent.putExtra("playerInfo", c1692_s);
                context.startActivity(intent);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._m7$_g */
    public class ViewOnClickListenerC1656_g implements View.OnClickListener {
        public ViewOnClickListenerC1656_g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Context context = view.getContext();
            String str = _m7.this.f1918_o;
            int i = PtgWebActivity.f2751_g;
            C1692_s c1692_s = new C1692_s();
            c1692_s.f2367_a = str;
            try {
                Intent intent = new Intent(context, (Class<?>) PtgWebActivity.class);
                intent.setFlags(268435456);
                intent.putExtra("playerInfo", c1692_s);
                context.startActivity(intent);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._m7$_h */
    public class ViewOnClickListenerC1657_h implements View.OnClickListener {
        public ViewOnClickListenerC1657_h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Context context = view.getContext();
            String str = _m7.this.f1920_q;
            int i = PtgWebActivity.f2751_g;
            C1692_s c1692_s = new C1692_s();
            c1692_s.f2367_a = str;
            try {
                Intent intent = new Intent(context, (Class<?>) PtgWebActivity.class);
                intent.setFlags(268435456);
                intent.putExtra("playerInfo", c1692_s);
                context.startActivity(intent);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._m7$_i */
    public static class HandlerC1658_i extends Handler {

        /* JADX INFO: renamed from: _a */
        public final WeakReference<_m7> f1938_a;

        /* JADX INFO: renamed from: _b */
        public int f1939_b;

        public HandlerC1658_i(_m7 _m7Var, int i) {
            super(Looper.getMainLooper());
            this.f1938_a = new WeakReference<>(_m7Var);
            this.f1939_b = i;
            _m7._ae = (int) (Math.floor(((double) i) / 1000.0d) * 1000.0d);
            Logger.m1203d("RewardVideo", "SafeHandler countDownTime:" + this.f1939_b);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            _m7 _m7Var = this.f1938_a.get();
            if (_m7Var != null) {
                int i = this.f1939_b;
                int i2 = _m7._ae;
                if (i2 > 0) {
                    long j = i - i2;
                    _ky _kyVar = _m7Var.f1882_E;
                    if (_kyVar != null) {
                        _kyVar.m869_a(_m7Var.f1905_b, j);
                    }
                    long j2 = i;
                    _m7Var.m947_a(j2, i - _m7._ae);
                    if (!_m7Var.f1921_r) {
                        _m1.m922_a().m923_a(j2, i - _m7._ae, _m7Var._a4);
                    }
                    HandlerC1658_i handlerC1658_i = _m7Var._a9;
                    if (handlerC1658_i != null) {
                        handlerC1658_i.sendEmptyMessageDelayed(0, 1000L);
                    }
                } else {
                    long j3 = i;
                    _m7Var.m947_a(j3, j3);
                    _ky _kyVar2 = _m7Var.f1882_E;
                    if (_kyVar2 != null) {
                        _kyVar2.m869_a(_m7Var.f1905_b, -1L);
                    }
                    if (!_m7Var.f1921_r) {
                        _m1.m922_a().m923_a(j3, i - _m7._ae, _m7Var._a4);
                        _m1.m922_a().m935_e(_m7Var._a4);
                        _m7Var.f1927_x = true;
                        _m7Var.m956_e();
                    }
                }
                _m7._ae -= 1000;
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m945_a(_m7 _m7Var, long j, long j2) {
        if (_m7Var.f1901_X == null || _m7Var.f1876_8 == null) {
            return;
        }
        String str = (j <= 0 || j2 <= 0) ? "已下载 0%" : String.format(Locale.CHINA, "已下载 %d%%", Integer.valueOf((int) ((j2 / j) * 100.0f)));
        _m7Var.f1901_X.setText(str);
        _m7Var.f1876_8.setText(str);
    }

    @Override // p007cj.mobile._m6
    /* JADX INFO: renamed from: _a */
    public final void mo939_a() {
        _ja _jaVar = this.f1883_F;
        if (_jaVar != null) {
            _jaVar.m809_a(this._a6);
        }
        _cv.m541_a(PtgAdSdk.getContext(), this.f1905_b);
    }

    @Override // p007cj.mobile._m6
    /* JADX INFO: renamed from: _b */
    public final void mo941_b() {
    }

    /* JADX INFO: renamed from: _b */
    public final void m953_b(int i) {
        int rewardAmount;
        if (i != 0 || this.f1928_y || this.f1878_A) {
            return;
        }
        if (1 != this.f1925_v) {
            PtgRewardConstant.ServerErr serverErr = PtgRewardConstant.ServerErr.DEF;
            m946_a(serverErr.getCode(), serverErr.getMsg(), true);
            return;
        }
        this.f1878_A = true;
        AdSlot adSlot = this.f1906_c;
        _f0 _f0Var = this.f1904_a;
        String rewardName = (adSlot == null || TextUtils.isEmpty(adSlot.getRewardName())) ? (_f0Var == null || TextUtils.isEmpty(_f0Var.f921_d)) ? "" : _f0Var.f921_d : adSlot.getRewardName();
        AdSlot adSlot2 = this.f1906_c;
        _f0 _f0Var2 = this.f1904_a;
        if (adSlot2 != null && adSlot2.getRewardAmount() > 0) {
            rewardAmount = adSlot2.getRewardAmount();
        } else if (_f0Var2 == null || (rewardAmount = _f0Var2.f922_e) <= 0) {
            rewardAmount = 0;
        }
        _m0.m921_a(this.f1926_w, this.f1906_c, rewardName, rewardAmount, new C1651_b());
    }

    /* JADX INFO: renamed from: _b */
    public final void m955_b(boolean z) {
        ImageView imageView;
        int i;
        NiceVideoPlayer niceVideoPlayer = this.f1881_D;
        if (niceVideoPlayer != null) {
            this.f1909_f = z;
            if (z) {
                niceVideoPlayer.setMediaVolume(0);
                imageView = this.f1890_M;
                if (imageView == null) {
                    return;
                } else {
                    i = C1244R.drawable.fw_ic_player_mute;
                }
            } else {
                niceVideoPlayer.setMediaVolume(7);
                imageView = this.f1890_M;
                if (imageView == null) {
                    return;
                } else {
                    i = C1244R.drawable.fw_ic_player_unmute;
                }
            }
            imageView.setImageResource(i);
        }
    }

    @Override // p007cj.mobile._m6
    /* JADX INFO: renamed from: _c */
    public final void mo942_c() {
        _ja _jaVar = this.f1883_F;
        if (_jaVar != null) {
            _n8.m999_a(_jaVar.f1468_b);
        }
    }

    @Override // p007cj.mobile._m6
    /* JADX INFO: renamed from: _d */
    public final void mo943_d() {
        _ja _jaVar = this.f1883_F;
        if (_jaVar != null) {
            _jaVar.m812_c();
            _jaVar.f1469_c = null;
            _jaVar.f1470_d = null;
            _jaVar.f1481_o = null;
            this.f1883_F = null;
        }
        _ae = 0;
        C1522_f c1522_f = this.f1905_b;
        if (c1522_f != null && c1522_f.f892_a == 0) {
            String str = c1522_f.f900_i;
            HashMap map = _cv.f649_a;
            if (!TextUtils.isEmpty(str)) {
                _cv.f649_a.remove(C1973_a.m1220_c(str));
            }
        }
        if (_hg.f1319_a == null) {
            synchronized (_hg.class) {
                try {
                    if (_hg.f1319_a == null) {
                        _hg.f1319_a = new _hg();
                    }
                } finally {
                }
            }
        }
        _hg.f1319_a.getClass();
        this.f1879_B = null;
        this.f1880_C = null;
        NiceVideoPlayer niceVideoPlayer = this.f1881_D;
        if (niceVideoPlayer != null) {
            niceVideoPlayer.m1259_c();
            this.f1881_D = null;
        }
        this.f1884_G = null;
        this.f1885_H = null;
        this.f1886_I = null;
        this.f1887_J = null;
        this.f1889_L = null;
        this.f1890_M = null;
        this.f1891_N = null;
        this.f1892_O = null;
        this.f1893_P = null;
        this.f1894_Q = null;
        this.f1895_R = null;
        this.f1896_S = null;
        this.f1897_T = null;
        this.f1898_U = null;
        this.f1899_V = null;
        this.f1900_W = null;
        this.f1901_X = null;
        this.f1902_Y = null;
        this.f1903_Z = null;
        this.f1868_0 = null;
        this.f1869_1 = null;
        this.f1870_2 = null;
        this.f1871_3 = null;
        this.f1872_4 = null;
        this.f1873_5 = null;
        this.f1874_6 = null;
        this.f1875_7 = null;
        this.f1876_8 = null;
        this.f1877_9 = null;
        this._a0 = null;
        this.f1888_K = null;
        PtgShakeView ptgShakeView = this._a1;
        if (ptgShakeView != null) {
            ImageView imageView = ptgShakeView.f2889_a;
            if (imageView != null) {
                imageView.clearAnimation();
            }
            _mr _mrVar = ptgShakeView.f2892_d;
            if (_mrVar != null) {
                _mrVar.cancel();
                ptgShakeView.f2892_d = null;
            }
            this._a1 = null;
        }
        PtgShakeView ptgShakeView2 = this._a2;
        if (ptgShakeView2 != null) {
            ImageView imageView2 = ptgShakeView2.f2889_a;
            if (imageView2 != null) {
                imageView2.clearAnimation();
            }
            _mr _mrVar2 = ptgShakeView2.f2892_d;
            if (_mrVar2 != null) {
                _mrVar2.cancel();
                ptgShakeView2.f2892_d = null;
            }
            this._a2 = null;
        }
        HandlerC1658_i handlerC1658_i = this._a9;
        if (handlerC1658_i != null) {
            handlerC1658_i.removeCallbacksAndMessages(null);
        }
        _m1 _m1VarM922_a = _m1.m922_a();
        String str2 = this._a4;
        if (str2 == null) {
            _m1VarM922_a.getClass();
        } else {
            List list = (List) _m1VarM922_a.f1856_c.get(str2);
            if (list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((PtgRewardVideoAd.RewardAdInteractionListener) it.next()).onAdClose();
                }
            }
        }
        _m1.m922_a().m929_b(this._a4);
    }

    /* JADX INFO: renamed from: _e */
    public final void m956_e() {
        ImageView imageView = this.f1886_I;
        if (imageView == null || this.f1891_N == null || this.f1902_Y == null) {
            return;
        }
        imageView.setVisibility(0);
        this.f1891_N.setVisibility(8);
        this.f1902_Y.setVisibility(0);
        PlaceholderImageView placeholderImageView = this.f1903_Z;
        if (placeholderImageView != null) {
            _ev.m635_a(this.f1913_j, placeholderImageView);
        }
        TextView textView = this.f1868_0;
        if (textView != null) {
            textView.setText(this.f1914_k);
        }
        TextView textView2 = this.f1869_1;
        if (textView2 != null) {
            textView2.setText(this.f1915_l);
        }
        m949_a(this.f1876_8);
        if (this.f1910_g == 0) {
            LinearLayout linearLayout = this.f1870_2;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            TextView textView3 = this.f1871_3;
            if (textView3 != null) {
                textView3.setText(this.f1916_m);
            }
            TextView textView4 = this.f1872_4;
            if (textView4 != null) {
                textView4.setText(this.f1917_n);
            }
            TextView textView5 = this.f1873_5;
            if (textView5 != null) {
                textView5.setOnClickListener(new ViewOnClickListenerC1656_g());
            }
            TextView textView6 = this.f1874_6;
            if (textView6 != null) {
                textView6.setOnClickListener(new ViewOnClickListenerC1655_f());
            }
            TextView textView7 = this.f1875_7;
            if (textView7 != null) {
                textView7.setOnClickListener(new ViewOnClickListenerC1657_h());
            }
        } else {
            LinearLayout linearLayout2 = this.f1870_2;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
        }
        TextView textView8 = this.f1876_8;
        if (textView8 != null) {
            textView8.setOnClickListener(new ViewOnClickListenerC1654_e());
            _mt.m975_a(this.f1879_B, this.f1876_8, (View) null);
        }
        this._a3 = true;
        m957_f();
    }

    /* JADX INFO: renamed from: _f */
    public final void m957_f() {
        LinearLayout linearLayout;
        if (!this._ab) {
            LinearLayout linearLayout2 = this.f1877_9;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            linearLayout = this._a0;
            if (linearLayout == null) {
                return;
            }
        } else if (this.f1922_s != 0) {
            LinearLayout linearLayout3 = this.f1877_9;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
            linearLayout = this._a0;
            if (linearLayout == null) {
                return;
            }
        } else {
            if (this._a3) {
                LinearLayout linearLayout4 = this.f1877_9;
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(8);
                }
                LinearLayout linearLayout5 = this._a0;
                if (linearLayout5 != null) {
                    linearLayout5.setVisibility(0);
                    return;
                }
                return;
            }
            LinearLayout linearLayout6 = this.f1877_9;
            if (linearLayout6 != null) {
                linearLayout6.setVisibility(0);
            }
            linearLayout = this._a0;
            if (linearLayout == null) {
                return;
            }
        }
        linearLayout.setVisibility(8);
    }

    @Override // p007cj.mobile._m6
    public final void onWindowFocusChanged(boolean z) {
        NiceVideoPlayer niceVideoPlayer;
        NiceVideoPlayer niceVideoPlayer2;
        if (z) {
            if (this.f1921_r && (niceVideoPlayer2 = this.f1881_D) != null && !this.f1927_x) {
                NiceVideoPlayer.m1256_a(new _he(niceVideoPlayer2));
            }
            m951_a(false);
            return;
        }
        if (this.f1921_r && (niceVideoPlayer = this.f1881_D) != null) {
            NiceVideoPlayer.m1256_a(new _hd(niceVideoPlayer));
        }
        if (_ae > 0 && !this.f1921_r) {
            _m1.m922_a().m936_f(this._a4);
        }
        HandlerC1658_i handlerC1658_i = this._a9;
        if (handlerC1658_i != null) {
            handlerC1658_i.removeMessages(0);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._m7$_d */
    public class C1653_d implements _eq {
        public C1653_d() {
        }

        @Override // p007cj.mobile._eq
        /* JADX INFO: renamed from: _a */
        public final void mo626_a() {
        }

        @Override // p007cj.mobile._eq
        /* JADX INFO: renamed from: _a */
        public final void mo627_a(int i) {
            _m7 _m7Var = _m7.this;
            _ja _jaVar = _m7Var.f1883_F;
            if (_jaVar != null) {
                _jaVar.m809_a(_m7Var._a6);
            }
        }

        @Override // p007cj.mobile._eq
        /* JADX INFO: renamed from: _a */
        public final void mo628_a(String str) {
            _m1.m922_a().m925_a(_m7.this._a4, PtgErrorCode.SDK_RESOURCE_ERROR, str);
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m946_a(int i, String str, boolean z) {
        int rewardAmount;
        String rewardName;
        _m1 _m1VarM922_a = _m1.m922_a();
        String str2 = this._a4;
        Bundle bundle = new Bundle();
        bundle.putInt(PtgRewardConstant.REWARD_PARAMS.SERVER_CODE, i);
        bundle.putString(PtgRewardConstant.REWARD_PARAMS.SERVER_MSG, str);
        AdSlot adSlot = this.f1906_c;
        _f0 _f0Var = this.f1904_a;
        if (adSlot != null && adSlot.getRewardAmount() > 0) {
            rewardAmount = adSlot.getRewardAmount();
        } else if (_f0Var == null || (rewardAmount = _f0Var.f922_e) <= 0) {
            rewardAmount = 0;
        }
        bundle.putInt("reward_amount", rewardAmount);
        AdSlot adSlot2 = this.f1906_c;
        _f0 _f0Var2 = this.f1904_a;
        if (adSlot2 == null || TextUtils.isEmpty(adSlot2.getRewardName())) {
            rewardName = (_f0Var2 == null || TextUtils.isEmpty(_f0Var2.f921_d)) ? "" : _f0Var2.f921_d;
        } else {
            rewardName = adSlot2.getRewardName();
        }
        bundle.putString("reward_name", rewardName);
        bundle.putInt("reward_type", this.f1929_z ? 3 : 1);
        AdSlot adSlot3 = this.f1906_c;
        if (adSlot3 != null) {
            bundle.putString("extra", adSlot3.getMediaExtra());
            bundle.putString("user_id", this.f1906_c.getUserID());
        } else {
            bundle.putString("extra", "");
            bundle.putString("user_id", "");
        }
        if (str2 == null) {
            _m1VarM922_a.getClass();
        } else {
            List list = (List) _m1VarM922_a.f1856_c.get(str2);
            if (list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((PtgRewardVideoAd.RewardAdInteractionListener) it.next()).onRewardVerify(z, bundle);
                }
            }
        }
        this.f1928_y = true;
    }

    /* JADX INFO: renamed from: _b */
    public final void m954_b(Activity activity) {
        ProgressBar progressBar = this.f1884_G;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        if (!this.f1921_r) {
            String str = this.f1911_h;
            _mk _mkVar = new _mk(this, activity);
            AtomicBoolean atomicBoolean = _ev.f853_a;
            if (!TextUtil.isEmpty(str)) {
                C1976_d.m1230_b(new _ey(_mkVar, str));
            }
        } else {
            _kw _kwVar = new _kw(activity);
            this.f1880_C = _kwVar;
            NiceVideoPlayer niceVideoPlayer = this.f1881_D;
            int i = this.f1922_s;
            int i2 = this.f1907_d;
            int i3 = this.f1908_e;
            niceVideoPlayer.f2818_u = i;
            niceVideoPlayer.f2819_v = i2;
            niceVideoPlayer.f2820_w = i3;
            niceVideoPlayer.setController(_kwVar);
            String strM604_a = _i2.m773_a(activity.getApplicationContext()).m604_a(this.f1911_h, true);
            this.f1880_C.setVisibility(8);
            this.f1880_C.setUrl(strM604_a);
            this.f1880_C.setPlayStateChanged(new _mf(this));
            this.f1880_C.setProgressListener(new _mg(this));
            this.f1881_D.setOnPreparedListener(new _mh(this, activity));
            this.f1881_D.setOnCompletionListener(new _mi(this));
            this.f1881_D.setOnErrorListener(new _mj(this));
            this.f1881_D.m1260_d();
            String str2 = TextUtil.isNotEmpty(this.f1912_i) ? this.f1912_i : this.f1911_h;
            _m9 _m9Var = new _m9(this, activity);
            AtomicBoolean atomicBoolean2 = _ev.f853_a;
            if (!TextUtil.isEmpty(str2)) {
                C1976_d.m1230_b(new _ex(str2, _m9Var));
            }
        }
        LinearLayout linearLayout = this.f1891_N;
        if (linearLayout == null || this.f1902_Y == null) {
            return;
        }
        linearLayout.setVisibility(0);
        this.f1902_Y.setVisibility(8);
        if (TextUtils.isEmpty(this.f1913_j)) {
            PlaceholderImageView placeholderImageView = this.f1892_O;
            if (placeholderImageView != null) {
                placeholderImageView.setVisibility(8);
            }
        } else {
            PlaceholderImageView placeholderImageView2 = this.f1892_O;
            if (placeholderImageView2 != null) {
                placeholderImageView2.setVisibility(0);
            }
            PlaceholderImageView placeholderImageView3 = this.f1892_O;
            if (placeholderImageView3 != null) {
                _ev.m635_a(this.f1913_j, placeholderImageView3);
            }
        }
        TextView textView = this.f1893_P;
        if (textView != null) {
            textView.setText(this.f1914_k);
        }
        TextView textView2 = this.f1894_Q;
        if (textView2 != null) {
            textView2.setText(this.f1915_l);
        }
        m949_a(this.f1901_X);
        if (this.f1910_g == 0) {
            LinearLayout linearLayout2 = this.f1895_R;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            TextView textView3 = this.f1896_S;
            if (textView3 != null) {
                textView3.setText(this.f1916_m);
            }
            TextView textView4 = this.f1897_T;
            if (textView4 != null) {
                textView4.setText(this.f1917_n);
            }
            TextView textView5 = this.f1898_U;
            if (textView5 != null) {
                textView5.setOnClickListener(new ViewOnClickListenerC1656_g());
            }
            TextView textView6 = this.f1899_V;
            if (textView6 != null) {
                textView6.setOnClickListener(new ViewOnClickListenerC1655_f());
            }
            TextView textView7 = this.f1900_W;
            if (textView7 != null) {
                textView7.setOnClickListener(new ViewOnClickListenerC1657_h());
            }
        } else {
            LinearLayout linearLayout3 = this.f1895_R;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
        }
        TextView textView8 = this.f1901_X;
        if (textView8 != null) {
            textView8.setOnClickListener(new ViewOnClickListenerC1654_e());
            _mt.m975_a(this.f1879_B, this.f1901_X, (View) null);
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m951_a(boolean z) {
        HandlerC1658_i handlerC1658_i;
        if (!z && _ae > 0 && !this.f1921_r) {
            _m1 _m1VarM922_a = _m1.m922_a();
            String str = this._a4;
            if (str == null) {
                _m1VarM922_a.getClass();
            } else {
                List list = (List) _m1VarM922_a.f1856_c.get(str);
                if (list != null && !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((PtgRewardVideoAd.RewardAdInteractionListener) it.next()).onVideoResume();
                    }
                }
            }
        }
        HandlerC1658_i handlerC1658_i2 = this._a9;
        if (handlerC1658_i2 != null) {
            handlerC1658_i2.removeMessages(0);
        }
        C1522_f c1522_f = this.f1905_b;
        if (c1522_f == null || !c1522_f.f869_A || (handlerC1658_i = this._a9) == null) {
            return;
        }
        handlerC1658_i.sendEmptyMessage(0);
    }

    /* JADX INFO: renamed from: _a */
    public final void m948_a(View view, int i, _ob _obVar, boolean z) {
        C1522_f c1522_f;
        if (view == null || this.f1905_b == null) {
            return;
        }
        AdSlot adSlot = this.f1906_c;
        if (adSlot != null) {
            adSlot.mo1123_e(i);
        }
        C1522_f c1522_f2 = this.f1905_b;
        if (c1522_f2 != null) {
            c1522_f2.f913_v = _obVar;
        }
        this._a6 = true;
        _de.m560_a(c1522_f2);
        boolean z2 = z && (c1522_f = this.f1905_b) != null && c1522_f.m653_q();
        C1522_f c1522_f3 = this.f1905_b;
        if (z2) {
            i = 0;
        }
        _mt.m977_a(view, c1522_f3, i);
        _m1 _m1VarM922_a = _m1.m922_a();
        String str = this._a4;
        if (str == null) {
            _m1VarM922_a.getClass();
        } else {
            List list = (List) _m1VarM922_a.f1856_c.get(str);
            if (list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((PtgRewardVideoAd.RewardAdInteractionListener) it.next()).onAdVideoBarClick();
                }
            }
        }
        _b3.m449_a(view.getContext(), this.f1905_b, this.f1906_c, new C1653_d());
        _ja _jaVar = this.f1883_F;
        if (_jaVar != null) {
            _kj.m844_a(_jaVar.f1476_j, _jaVar.f1478_l);
            this.f1883_F.m812_c();
        }
    }

    @Override // p007cj.mobile._m6
    /* JADX INFO: renamed from: _a */
    public final void mo940_a(PtgBaseVideoActivity ptgBaseVideoActivity, PtgRewardVideoPortraitActivity.C2065_a c2065_a, AtomicBoolean atomicBoolean) {
        _m1 _m1VarM922_a;
        AdErrorImpl adErrorImpl;
        String str;
        this._a7 = atomicBoolean;
        if (ptgBaseVideoActivity == null || c2065_a == null) {
            return;
        }
        try {
            if (m952_a(ptgBaseVideoActivity)) {
                PtgRewardVideoPortraitActivity ptgRewardVideoPortraitActivity = PtgRewardVideoPortraitActivity.this;
                if (ptgRewardVideoPortraitActivity.f2744_I instanceof _m7) {
                    ptgRewardVideoPortraitActivity.m1240_b();
                }
                m950_a(c2065_a);
                if (this.f1889_L != null) {
                    _ja _jaVar = new _ja(this.f1905_b, this._a8);
                    this.f1883_F = _jaVar;
                    FrameLayout frameLayout = this.f1879_B;
                    _jaVar.f1469_c = frameLayout;
                    _jaVar.f1470_d = frameLayout;
                    _mt.m975_a(frameLayout, frameLayout, (View) null);
                    m955_b(this.f1923_t == 0);
                    PtgRoundLinearLayout ptgRoundLinearLayout = this.f1889_L;
                    if (ptgRoundLinearLayout != null) {
                        ptgRoundLinearLayout.setOnClickListener(new _md(this, c2065_a, ptgBaseVideoActivity));
                    }
                    ImageView imageView = this.f1890_M;
                    if (imageView != null) {
                        imageView.setOnClickListener(new _me(this, ptgBaseVideoActivity));
                    }
                    m954_b(ptgBaseVideoActivity);
                    return;
                }
                _m1VarM922_a = _m1.m922_a();
                str = this._a4;
                adErrorImpl = new AdErrorImpl();
                adErrorImpl.f2472_c = PtgApiProvider.providerName;
                adErrorImpl.f2473_d = 10016;
                adErrorImpl.f2474_e = PtgErrorCode.SDK_RENDER_ERROR_9;
                adErrorImpl.f2470_a = 10016;
                adErrorImpl.f2471_b = PtgErrorCode.SDK_RENDER_ERROR_9;
            } else {
                _m1VarM922_a = _m1.m922_a();
                String str2 = this._a4;
                adErrorImpl = new AdErrorImpl();
                adErrorImpl.f2472_c = PtgApiProvider.providerName;
                adErrorImpl.f2473_d = 10016;
                adErrorImpl.f2474_e = PtgErrorCode.SDK_RENDER_ERROR_4;
                adErrorImpl.f2470_a = 10016;
                adErrorImpl.f2471_b = PtgErrorCode.SDK_RENDER_ERROR_4;
                str = str2;
            }
            _m1VarM922_a.m927_a(str, adErrorImpl);
            ptgBaseVideoActivity.mo1239_a();
        } catch (Exception e) {
            _m1 _m1VarM922_a2 = _m1.m922_a();
            String str3 = this._a4;
            AdErrorImpl adErrorImpl2 = new AdErrorImpl();
            adErrorImpl2.f2472_c = PtgApiProvider.providerName;
            adErrorImpl2.f2473_d = 10016;
            adErrorImpl2.f2474_e = PtgErrorCode.SDK_RENDER_ERROR_1;
            adErrorImpl2.f2470_a = 10016;
            adErrorImpl2.f2471_b = e.getMessage();
            _m1VarM922_a2.m927_a(str3, adErrorImpl2);
            ptgBaseVideoActivity.mo1239_a();
        }
    }

    /* JADX INFO: renamed from: _a */
    public final boolean m952_a(Activity activity) {
        _m1 _m1VarM922_a;
        String str;
        String str2;
        this._a4 = activity.getIntent().getStringExtra("VIDEO_ADVERT_ID");
        this.f1905_b = (C1522_f) _m1.m922_a().f1854_a.get(this._a4);
        this.f1906_c = (AdSlot) _m1.m922_a().f1855_b.get(this._a4);
        C1522_f c1522_f = this.f1905_b;
        boolean z = false;
        if (c1522_f != null) {
            _f0 _f0Var = c1522_f.f873_E;
            this.f1904_a = _f0Var;
            if (_f0Var != null) {
                this.f1922_s = _f0Var.f918_a;
                this.f1923_t = _f0Var.f919_b;
                this.f1924_u = _f0Var.f920_c;
                this.f1925_v = _f0Var.f923_f;
                this.f1926_w = _f0Var.f924_g;
            }
            this.f1882_E = new _ky();
            this._a4 = String.valueOf(this.f1905_b.hashCode());
            C1522_f c1522_f2 = this.f1905_b;
            this.f1910_g = c1522_f2.f892_a;
            this.f1921_r = c1522_f2.m656_t();
            this.f1914_k = this.f1905_b.m648_l();
            this.f1915_l = this.f1905_b.m640_d();
            if (this.f1921_r) {
                _kv _kvVarM649_m = this.f1905_b.m649_m();
                if (_kvVarM649_m != null) {
                    this.f1907_d = _kvVarM649_m.f1718_c;
                    this.f1908_e = _kvVarM649_m.f1719_d;
                    this.f1911_h = _kvVarM649_m.f1716_a;
                    this.f1912_i = _kvVarM649_m.f1717_b;
                }
            } else {
                _jw _jwVarM642_f = this.f1905_b.m642_f();
                if (_jwVarM642_f != null) {
                    this.f1907_d = _jwVarM642_f.f1548_b;
                    this.f1908_e = _jwVarM642_f.f1549_c;
                    String str3 = _jwVarM642_f.f1547_a;
                    this.f1911_h = str3;
                    this.f1912_i = str3;
                }
                this.f1923_t = 0;
            }
            this.f1913_j = this.f1905_b.m645_i();
            AppInfo appInfo = this.f1905_b.f894_c;
            if (appInfo != null) {
                if (!TextUtils.isEmpty(appInfo.getName())) {
                    this.f1914_k = appInfo.getName();
                }
                if (!TextUtils.isEmpty(appInfo.getIcon_url())) {
                    this.f1913_j = appInfo.getIcon_url();
                }
                this.f1916_m = appInfo.getDevelopers();
                StringBuilder sbM779_a = _ib.m779_a("版本号：");
                sbM779_a.append(appInfo.getAppVersion());
                this.f1917_n = sbM779_a.toString();
                this.f1918_o = appInfo.getFunctionDescUrl();
                this.f1919_p = appInfo.getPermissionProtocolUrl();
                this.f1920_q = appInfo.getPrivacyProtocolUrl();
            }
            float fM641_e = this.f1905_b.m641_e() * 0.7f;
            if (this.f1924_u > fM641_e) {
                this.f1924_u = (int) Math.floor(fM641_e);
            }
            C1522_f c1522_f3 = this.f1905_b;
            if (c1522_f3 != null && c1522_f3.f892_a == 0) {
                String str4 = c1522_f3.f900_i;
                C1652_c c1652_c = this._ac;
                HashMap map = _cv.f649_a;
                if (!TextUtils.isEmpty(str4) && c1652_c != null) {
                    String strM1220_c = C1973_a.m1220_c(str4);
                    HashMap map2 = _cv.f649_a;
                    if (map2.containsKey(strM1220_c)) {
                        map2.remove(strM1220_c);
                    }
                    map2.put(strM1220_c, c1652_c);
                }
            }
        }
        if (this.f1904_a == null) {
            _m1VarM922_a = _m1.m922_a();
            str = this._a4;
            str2 = "advert params exception![videoConfig]";
        } else if (this.f1905_b == null) {
            _m1VarM922_a = _m1.m922_a();
            str = this._a4;
            str2 = "advert params exception![advertInfo]";
        } else {
            if (this.f1906_c != null) {
                if (TextUtils.isEmpty(this.f1911_h)) {
                    _m1VarM922_a = _m1.m922_a();
                    str = this._a4;
                    str2 = "advert params exception![videoUrl]";
                }
                return !z;
            }
            _m1VarM922_a = _m1.m922_a();
            str = this._a4;
            str2 = "advert params exception![adSlot]";
        }
        _m1VarM922_a.m925_a(str, 10018, str2);
        z = true;
        return !z;
    }

    /* JADX INFO: renamed from: _a */
    public final void m950_a(PtgRewardVideoPortraitActivity.C2065_a c2065_a) {
        try {
            PtgRewardVideoPortraitActivity ptgRewardVideoPortraitActivity = PtgRewardVideoPortraitActivity.this;
            this.f1879_B = ptgRewardVideoPortraitActivity.f2707_a;
            this.f1881_D = ptgRewardVideoPortraitActivity.f2708_b;
            this.f1884_G = ptgRewardVideoPortraitActivity.f2709_c;
            this.f1885_H = ptgRewardVideoPortraitActivity.f2710_d;
            this.f1886_I = ptgRewardVideoPortraitActivity.f2711_e;
            this.f1889_L = ptgRewardVideoPortraitActivity.f2712_f;
            this.f1888_K = ptgRewardVideoPortraitActivity.f2713_g;
            this.f1887_J = ptgRewardVideoPortraitActivity.f2714_h;
            this.f1890_M = ptgRewardVideoPortraitActivity.f2715_i;
            this.f1891_N = ptgRewardVideoPortraitActivity.f2716_j;
            this.f1892_O = ptgRewardVideoPortraitActivity.f2717_k;
            this.f1893_P = ptgRewardVideoPortraitActivity.f2718_l;
            this.f1894_Q = ptgRewardVideoPortraitActivity.f2719_m;
            this.f1895_R = ptgRewardVideoPortraitActivity.f2720_n;
            this.f1896_S = ptgRewardVideoPortraitActivity.f2721_o;
            this.f1897_T = ptgRewardVideoPortraitActivity.f2722_p;
            this.f1898_U = ptgRewardVideoPortraitActivity.f2723_q;
            this.f1899_V = ptgRewardVideoPortraitActivity.f2724_r;
            this.f1900_W = ptgRewardVideoPortraitActivity.f2725_s;
            this.f1901_X = ptgRewardVideoPortraitActivity.f2726_t;
            this.f1902_Y = ptgRewardVideoPortraitActivity.f2728_v;
            this.f1903_Z = ptgRewardVideoPortraitActivity.f2729_w;
            this.f1868_0 = ptgRewardVideoPortraitActivity.f2730_x;
            this.f1869_1 = ptgRewardVideoPortraitActivity.f2731_y;
            this.f1870_2 = ptgRewardVideoPortraitActivity.f2732_z;
            PtgRewardVideoPortraitActivity ptgRewardVideoPortraitActivity2 = PtgRewardVideoPortraitActivity.this;
            this.f1871_3 = ptgRewardVideoPortraitActivity2.f2700_A;
            this.f1872_4 = ptgRewardVideoPortraitActivity2.f2701_B;
            this.f1873_5 = ptgRewardVideoPortraitActivity2.f2702_C;
            this.f1874_6 = ptgRewardVideoPortraitActivity2.f2703_D;
            this.f1875_7 = ptgRewardVideoPortraitActivity2.f2704_E;
            this.f1876_8 = ptgRewardVideoPortraitActivity2.f2705_F;
            LinearLayout linearLayout = ptgRewardVideoPortraitActivity2.f2727_u;
            this.f1877_9 = linearLayout;
            this._a0 = ptgRewardVideoPortraitActivity2.f2706_G;
            if (linearLayout != null) {
                this._a1 = (PtgShakeView) linearLayout.findViewById(C1244R.id.ptgShakeIv);
            }
            LinearLayout linearLayout2 = this._a0;
            if (linearLayout2 != null) {
                this._a2 = (PtgShakeView) linearLayout2.findViewById(C1244R.id.ptgShakeIv);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m947_a(long j, long j2) {
        if (j < j2 || this.f1887_J == null) {
            return;
        }
        int iFloor = ((int) Math.floor((j - j2) / 1000.0f)) - ((int) ((j - Math.min((int) (j * 0.7f), 30000L)) / 1000.0f));
        if (iFloor < 0) {
            iFloor = 0;
        }
        this.f1887_J.setText("奖励发放时长倒计时 " + iFloor + "s");
        this.f1887_J.setTag(Integer.valueOf(iFloor));
        ImageView imageView = this.f1888_K;
        if (imageView != null && this.f1887_J != null) {
            int i = iFloor <= 0 ? 8 : 0;
            imageView.setVisibility(i);
            this.f1887_J.setVisibility(i);
        }
        m953_b(iFloor);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m949_a(TextView textView) {
        String str;
        if (textView == null) {
            return;
        }
        if (this.f1910_g == 0) {
            Context context = textView.getContext();
            C1522_f c1522_f = this.f1905_b;
            if (context != null && c1522_f != null) {
                try {
                    AppInfo appInfo = c1522_f.f894_c;
                    if (_c9.m493_a(context, (appInfo == null || TextUtils.isEmpty(appInfo.getPackage_name())) ? "" : c1522_f.f894_c.getPackage_name())) {
                        str = "查看详情";
                    }
                } catch (Exception unused) {
                }
            }
            Context context2 = textView.getContext();
            C1522_f c1522_f2 = this.f1905_b;
            if (context2 == null || c1522_f2 == null) {
                str = "立即下载";
            } else {
                try {
                    AppInfo appInfo2 = c1522_f2.f894_c;
                    if (_d6.m556_a(_d6.m553_a(context2, _d6.m555_a((appInfo2 == null || TextUtils.isEmpty(appInfo2.getName())) ? "应用" : c1522_f2.f894_c.getName(), ".apk")))) {
                        str = "立即安装";
                    }
                } catch (Exception unused2) {
                }
            }
        }
        textView.setText(str);
    }
}
