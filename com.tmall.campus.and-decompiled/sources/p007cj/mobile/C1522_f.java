package p007cj.mobile;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import p007cj.mobile.adsdk.lib.model.AppInfo;

/* JADX INFO: renamed from: cj.mobile._f */
/* JADX INFO: loaded from: classes.dex */
public final class C1522_f implements Serializable {

    /* JADX INFO: renamed from: _B */
    public int f870_B;

    /* JADX INFO: renamed from: _C */
    public _ig f871_C;

    /* JADX INFO: renamed from: _D */
    public String f872_D;

    /* JADX INFO: renamed from: _E */
    public _f0 f873_E;

    /* JADX INFO: renamed from: _F */
    public _fi f874_F;

    /* JADX INFO: renamed from: _G */
    public _ba f875_G;

    /* JADX INFO: renamed from: _H */
    public List<String> f876_H;

    /* JADX INFO: renamed from: _I */
    public List<String> f877_I;

    /* JADX INFO: renamed from: _J */
    public boolean f878_J;

    /* JADX INFO: renamed from: _K */
    public long f879_K;

    /* JADX INFO: renamed from: _L */
    public boolean f880_L;

    /* JADX INFO: renamed from: _M */
    public String f881_M;

    /* JADX INFO: renamed from: _N */
    public String f882_N;

    /* JADX INFO: renamed from: _O */
    public String f883_O;

    /* JADX INFO: renamed from: _P */
    public boolean f884_P;

    /* JADX INFO: renamed from: _Q */
    public boolean f885_Q;

    /* JADX INFO: renamed from: _R */
    public boolean f886_R;

    /* JADX INFO: renamed from: _S */
    public double f887_S;

    /* JADX INFO: renamed from: _T */
    public int f888_T;

    /* JADX INFO: renamed from: _W */
    public String f891_W;

    /* JADX INFO: renamed from: _a */
    public int f892_a;

    /* JADX INFO: renamed from: _b */
    public String f893_b;

    /* JADX INFO: renamed from: _c */
    public AppInfo f894_c;

    /* JADX INFO: renamed from: _d */
    public String f895_d;

    /* JADX INFO: renamed from: _e */
    public String f896_e;

    /* JADX INFO: renamed from: _f */
    public List<String> f897_f;

    /* JADX INFO: renamed from: _g */
    public List<String> f898_g;

    /* JADX INFO: renamed from: _h */
    public Map<String, List<String>> f899_h;

    /* JADX INFO: renamed from: _i */
    public String f900_i;

    /* JADX INFO: renamed from: _j */
    public int f901_j;

    /* JADX INFO: renamed from: _k */
    public int f902_k;

    /* JADX INFO: renamed from: _l */
    public String f903_l;

    /* JADX INFO: renamed from: _m */
    public int f904_m;

    /* JADX INFO: renamed from: _n */
    public int f905_n;

    /* JADX INFO: renamed from: _o */
    public List<String> f906_o;

    /* JADX INFO: renamed from: _p */
    public Map<Long, List<String>> f907_p;

    /* JADX INFO: renamed from: _q */
    public C1634_l f908_q;

    /* JADX INFO: renamed from: _r */
    public String f909_r;

    /* JADX INFO: renamed from: _s */
    public C1587_i f910_s;

    /* JADX INFO: renamed from: _t */
    public Map<String, String> f911_t;

    /* JADX INFO: renamed from: _u */
    public _ll f912_u;

    /* JADX INFO: renamed from: _v */
    public _ob f913_v;

    /* JADX INFO: renamed from: _w */
    public String f914_w;

    /* JADX INFO: renamed from: _x */
    public String f915_x;

    /* JADX INFO: renamed from: _y */
    public long f916_y;

    /* JADX INFO: renamed from: _z */
    public long f917_z;

    /* JADX INFO: renamed from: _A */
    public boolean f869_A = false;

    /* JADX INFO: renamed from: _U */
    public float f889_U = 0.1f;

    /* JADX INFO: renamed from: _V */
    public int f890_V = 0;

    /* JADX INFO: renamed from: _a */
    public final String m637_a() {
        return String.valueOf(hashCode());
    }

    /* JADX INFO: renamed from: _b */
    public final AppInfo m638_b() {
        return this.f894_c;
    }

    /* JADX INFO: renamed from: _c */
    public final String m639_c() {
        AppInfo appInfo = this.f894_c;
        return (appInfo == null || TextUtils.isEmpty(appInfo.getName())) ? "" : this.f894_c.getName();
    }

    /* JADX INFO: renamed from: _d */
    public final String m640_d() {
        _ig _igVar = this.f871_C;
        return _igVar != null ? _igVar.f1397_b : "";
    }

    /* JADX INFO: renamed from: _e */
    public final int m641_e() {
        _ig _igVar = this.f871_C;
        if (_igVar != null && _igVar.m783_a() && _igVar.m783_a()) {
            return _igVar.f1401_f.f1720_e;
        }
        return 0;
    }

    /* JADX INFO: renamed from: _f */
    public final _jw m642_f() {
        List<_jw> listM644_h = m644_h();
        if (listM644_h == null || listM644_h.isEmpty()) {
            return null;
        }
        return listM644_h.get(0);
    }

    /* JADX INFO: renamed from: _g */
    public final int m643_g() {
        _ig _igVar = this.f871_C;
        if (_igVar.m783_a()) {
            _kv _kvVar = _igVar.f1401_f;
            if (_kvVar != null) {
                return _kvVar.f1719_d;
            }
            return 0;
        }
        List<_jw> listM644_h = m644_h();
        if (listM644_h == null || listM644_h.isEmpty()) {
            return 0;
        }
        return listM644_h.get(0).f1549_c;
    }

    /* JADX INFO: renamed from: _h */
    public final List<_jw> m644_h() {
        _ig _igVar = this.f871_C;
        if (_igVar != null) {
            return _igVar.f1400_e;
        }
        return null;
    }

    /* JADX INFO: renamed from: _i */
    public final String m645_i() {
        _ig _igVar = this.f871_C;
        if (_igVar != null) {
            return _igVar.f1398_c;
        }
        return null;
    }

    /* JADX INFO: renamed from: _j */
    public final String m646_j() {
        _ig _igVar = this.f871_C;
        return _igVar != null ? _igVar.f1399_d : "";
    }

    /* JADX INFO: renamed from: _k */
    public final String m647_k() {
        _ig _igVar = this.f871_C;
        return _igVar != null ? _igVar.f1403_h : "";
    }

    /* JADX INFO: renamed from: _l */
    public final String m648_l() {
        _ig _igVar = this.f871_C;
        return _igVar != null ? _igVar.f1396_a : "";
    }

    /* JADX INFO: renamed from: _m */
    public final _kv m649_m() {
        _ig _igVar = this.f871_C;
        if (_igVar != null) {
            return _igVar.f1401_f;
        }
        return null;
    }

    /* JADX INFO: renamed from: _n */
    public final String m650_n() {
        _kv _kvVarM649_m = m649_m();
        return _kvVarM649_m != null ? _kvVarM649_m.f1717_b : "";
    }

    /* JADX INFO: renamed from: _o */
    public final int m651_o() {
        _ig _igVar = this.f871_C;
        if (_igVar.m783_a()) {
            _kv _kvVar = _igVar.f1401_f;
            if (_kvVar != null) {
                return _kvVar.f1718_c;
            }
            return 0;
        }
        List<_jw> listM644_h = m644_h();
        if (listM644_h == null || listM644_h.isEmpty()) {
            return 0;
        }
        return listM644_h.get(0).f1548_b;
    }

    /* JADX INFO: renamed from: _p */
    public final boolean m652_p() {
        C1587_i c1587_i = this.f910_s;
        if (c1587_i != null) {
            return c1587_i.f1355_o;
        }
        return false;
    }

    /* JADX INFO: renamed from: _q */
    public final boolean m653_q() {
        C1587_i c1587_i = this.f910_s;
        if (c1587_i != null) {
            return c1587_i.f1362_v;
        }
        return false;
    }

    /* JADX INFO: renamed from: _r */
    public final boolean m654_r() {
        C1587_i c1587_i = this.f910_s;
        if (c1587_i != null) {
            return c1587_i.f1356_p;
        }
        return false;
    }

    /* JADX INFO: renamed from: _s */
    public final boolean m655_s() {
        return this.f916_y <= 0 || this.f917_z <= 0 || System.currentTimeMillis() - this.f917_z < this.f916_y;
    }

    /* JADX INFO: renamed from: _t */
    public final boolean m656_t() {
        _ig _igVar = this.f871_C;
        if (_igVar != null) {
            return _igVar.m783_a();
        }
        return false;
    }
}
