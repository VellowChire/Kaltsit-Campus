package p007cj.mobile.p012fw.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import p007cj.mobile._ad;
import p007cj.mobile._f2;
import p007cj.mobile._f5;
import p007cj.mobile._fc;
import p007cj.mobile._fe;
import p007cj.mobile._ff;
import p007cj.mobile._fg;
import p007cj.mobile._fi;
import p007cj.mobile._fv;
import p007cj.mobile._hh;
import p007cj.mobile._ib;
import p007cj.mobile._ja;
import p007cj.mobile._k1;
import p007cj.mobile._mt;
import p007cj.mobile._n8;
import p007cj.mobile.adsdk.lib.interf.PtgInteractionAd;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.p012fw.component.video.PtgVideoView;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class PtgInteractionPortraitActivity extends Activity {

    /* JADX INFO: renamed from: _f */
    public static final /* synthetic */ int f2733_f = 0;

    /* JADX INFO: renamed from: _a */
    public String f2734_a;

    /* JADX INFO: renamed from: _b */
    public _k1 f2735_b;

    /* JADX INFO: renamed from: _c */
    public _ad f2736_c;

    /* JADX INFO: renamed from: _d */
    public FrameLayout f2737_d;

    /* JADX INFO: renamed from: _e */
    public final C2061_a f2738_e = new C2061_a();

    /* JADX INFO: renamed from: cj.mobile.fw.activity.PtgInteractionPortraitActivity$_a */
    public class C2061_a implements _f2 {
        public C2061_a() {
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.activity.PtgInteractionPortraitActivity$_b */
    public class RunnableC2062_b implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.activity.PtgInteractionPortraitActivity$_c */
    public interface InterfaceC2063_c {
    }

    /* JADX INFO: renamed from: cj.mobile.fw.activity.PtgInteractionPortraitActivity$_d */
    public interface InterfaceC2064_d {
        /* JADX INFO: renamed from: _a */
        void mo1242_a();
    }

    /* JADX INFO: renamed from: _a */
    public void mo1241_a() {
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        _k1 _k1Var = this.f2735_b;
        if (_k1Var != null) {
            _fc _fcVar = _k1Var.f1571_a;
            if (_fcVar == null || _fcVar.f971_f) {
                super.onBackPressed();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x01b2  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        mo1241_a();
        super.onCreate(bundle);
        Window window = getWindow();
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        window.setAttributes(attributes);
        _hh.m738_a().getClass();
        _hh.m739_a(window);
        if (bundle != null) {
            finish();
            return;
        }
        Intent intent = getIntent();
        if (intent != null) {
            this.f2734_a = intent.getStringExtra("advert_hash_code_key");
            try {
                _fg _fgVarM667_a = _fg.m667_a();
                String str = this.f2734_a;
                C2070_c c2070_c = new C2070_c(this);
                _fgVarM667_a.getClass();
                if (!TextUtils.isEmpty(str)) {
                    if (_fgVarM667_a.f992_f.contains(str)) {
                        _fgVarM667_a.f992_f.remove(str);
                    }
                    _fgVarM667_a.f992_f.put(str, c2070_c);
                }
            } catch (Exception unused) {
            }
        }
        _k1 _k1Var = new _k1();
        this.f2735_b = _k1Var;
        String str2 = this.f2734_a;
        C2061_a c2061_a = this.f2738_e;
        _fc _fcVar = new _fc();
        _k1Var.f1571_a = _fcVar;
        _fcVar.f968_c = str2;
        if (c2061_a != null) {
            _fg _fgVarM667_a2 = _fg.m667_a();
            _fgVarM667_a2.getClass();
            _fcVar.f969_d = TextUtils.isEmpty(str2) ? null : _fgVarM667_a2.f988_b.get(str2);
            _fg _fgVarM667_a3 = _fg.m667_a();
            _fgVarM667_a3.getClass();
            AdSlot adSlot = TextUtils.isEmpty(str2) ? null : _fgVarM667_a3.f989_c.get(str2);
            _fcVar.f970_e = adSlot;
            if (_fcVar.f969_d == null || adSlot == null) {
                _fg.m667_a().m669_a(str2, "数据加载异常");
                if (!isFinishing()) {
                    finish();
                }
            } else {
                _fg _fgVarM667_a4 = _fg.m667_a();
                _fgVarM667_a4.getClass();
                _fi _fiVar = TextUtils.isEmpty(str2) ? null : _fgVarM667_a4.f987_a.get(str2);
                if (_fiVar != null) {
                    _fcVar.f966_a = _fiVar.f993_a;
                    _fcVar.f967_b = _fiVar.f994_b;
                }
                PtgInteractionPortraitActivity ptgInteractionPortraitActivity = PtgInteractionPortraitActivity.this;
                ptgInteractionPortraitActivity.setContentView(C1244R.layout.fw_activity_interaction);
                ptgInteractionPortraitActivity.f2737_d = (FrameLayout) ptgInteractionPortraitActivity.findViewById(C1244R.id.ptgRootAdvertLayout);
                try {
                    _f5 _f5Var = new _f5(this);
                    _fcVar.f977_l = _f5Var;
                    _f5Var.setScreenType(_fcVar.f966_a);
                    _fcVar.f977_l.setScreenMode(_fcVar.f967_b);
                    _fcVar.f977_l.setAdvertInfo(_fcVar.f969_d);
                    _fcVar.f977_l.setAdvertHashCode(_fcVar.f968_c);
                    _fcVar.f977_l.setInteractionCallback(c2061_a);
                    _fcVar.f977_l.setAdvertActionCallback(new _fe(_fcVar, c2061_a, this));
                    _fcVar.f978_m = _fcVar.f977_l.m658_a();
                    _ja _jaVar = new _ja(_fcVar.f969_d, _fcVar.f975_j);
                    _fcVar.f972_g = _jaVar;
                    View view = _fcVar.f978_m;
                    _jaVar.f1469_c = view;
                    _jaVar.f1470_d = view;
                    _mt.m975_a(view, view, (View) null);
                    FrameLayout frameLayout = PtgInteractionPortraitActivity.this.f2737_d;
                    _fcVar.f976_k = frameLayout;
                    frameLayout.removeAllViews();
                    _fcVar.f976_k.addView(_fcVar.f977_l);
                    _fv.f1043_a.post(new _ff(_fcVar));
                } catch (Exception e) {
                    StringBuilder sbM779_a = _ib.m779_a("页面加载异常：");
                    sbM779_a.append(e.getMessage());
                    try {
                        _fg.m667_a().m669_a(_fcVar.f968_c, sbM779_a.toString());
                        _fcVar.f971_f = true;
                        PtgInteractionPortraitActivity.this.onBackPressed();
                        _ja _jaVar2 = _fcVar.f972_g;
                        if (_jaVar2 != null) {
                            _jaVar2.m812_c();
                            _jaVar2.f1469_c = null;
                            _jaVar2.f1470_d = null;
                            _jaVar2.f1481_o = null;
                            _fcVar.f972_g = null;
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        } else {
            _fg.m667_a().m669_a(str2, "资源异常");
            _fg.m667_a().m668_a(str2);
            if (!isFinishing()) {
            }
        }
        _ad _adVar = new _ad();
        this.f2736_c = _adVar;
        _adVar.m394_a(this, new RunnableC2062_b());
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        _fc _fcVar;
        PtgInteractionAd.AdInteractionListener adInteractionListener;
        super.onDestroy();
        _fg _fgVarM667_a = _fg.m667_a();
        String str = this.f2734_a;
        _fgVarM667_a.getClass();
        if (!TextUtils.isEmpty(str) && _fgVarM667_a.f992_f.contains(str)) {
            _fgVarM667_a.f992_f.remove(str);
        }
        _fg _fgVarM667_a2 = _fg.m667_a();
        String str2 = this.f2734_a;
        _fgVarM667_a2.getClass();
        if (!TextUtils.isEmpty(str2) && (adInteractionListener = _fgVarM667_a2.f990_d.get(str2)) != null) {
            adInteractionListener.onAdDismiss();
        }
        _fg.m667_a().m668_a(this.f2734_a);
        _k1 _k1Var = this.f2735_b;
        if (_k1Var != null && (_fcVar = _k1Var.f1571_a) != null) {
            _ja _jaVar = _fcVar.f972_g;
            if (_jaVar != null) {
                _jaVar.m812_c();
                _jaVar.f1469_c = null;
                _jaVar.f1470_d = null;
                _jaVar.f1481_o = null;
                _fcVar.f972_g = null;
            }
            _f5 _f5Var = _fcVar.f977_l;
            if (_f5Var != null) {
                _f5Var.f937_a = null;
                PtgVideoView ptgVideoView = _f5Var.f944_h;
                if (ptgVideoView != null) {
                    ptgVideoView.m1252_b();
                    _f5Var.f944_h = null;
                }
                _fcVar.f977_l = null;
            }
            _fcVar.f976_k = null;
            _k1Var.f1571_a = null;
        }
        _ad _adVar = this.f2736_c;
        if (_adVar != null) {
            _adVar.m395_b();
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        _fc _fcVar;
        _ja _jaVar;
        super.onPause();
        _k1 _k1Var = this.f2735_b;
        if (_k1Var == null || (_fcVar = _k1Var.f1571_a) == null || (_jaVar = _fcVar.f972_g) == null) {
            return;
        }
        _n8.m999_a(_jaVar.f1468_b);
    }

    @Override // android.app.Activity
    public final void onResume() {
        _fc _fcVar;
        _ja _jaVar;
        super.onResume();
        _k1 _k1Var = this.f2735_b;
        if (_k1Var == null || (_fcVar = _k1Var.f1571_a) == null || (_jaVar = _fcVar.f972_g) == null) {
            return;
        }
        _jaVar.m809_a(_fcVar.f973_h);
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }
}
