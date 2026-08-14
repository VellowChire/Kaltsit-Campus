package com.byazt.p265ar;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.core.view.GravityCompat;
import com.byazt.p395gq.C8046dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p777xt.C10839z;
import com.byazt.p823zt.C11201y;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ar.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1994, 120})
public class C7043mj {

    /* JADX INFO: renamed from: a */
    public String f28595a;

    /* JADX INFO: renamed from: dt */
    public JSONObject f28596dt;

    /* JADX INFO: renamed from: i */
    public C7046w f28597i;

    /* JADX INFO: renamed from: mj */
    public String f28598mj;

    /* JADX INFO: renamed from: t */
    public String f28599t;

    /* JADX INFO: renamed from: vf */
    public int f28600vf;

    /* JADX INFO: renamed from: w */
    public C7042i f28601w;

    public C7043mj(C7042i c7042i) {
        this.f28601w = c7042i;
        this.f28600vf = c7042i.m27116vf();
        this.f28595a = c7042i.m27107a();
        this.f28599t = c7042i.m27114t();
        this.f28596dt = c7042i.m27112i().m27441yf();
        this.f28598mj = c7042i.m27110dt();
        if (C8046dt.m36049a() == 1) {
            this.f28597i = c7042i.m27113mj();
        } else {
            this.f28597i = c7042i.m27112i();
        }
        if (C8046dt.m36050vf()) {
            this.f28597i = c7042i.m27112i();
        }
    }

    /* JADX INFO: renamed from: vf */
    public int m27182vf() {
        return (int) this.f28597i.m27308h();
    }

    /* JADX INFO: renamed from: a */
    public int m27124a() {
        return (int) this.f28597i.m27267cz();
    }

    /* JADX INFO: renamed from: t */
    public int m27176t() {
        return (int) this.f28597i.m27340lg();
    }

    /* JADX INFO: renamed from: dt */
    public int m27136dt() {
        return (int) this.f28597i.m27374qa();
    }

    /* JADX INFO: renamed from: i */
    public float m27148i() {
        return this.f28597i.m27323jq();
    }

    /* JADX INFO: renamed from: w */
    public String m27185w() {
        if (this.f28600vf == 0) {
            if (!TextUtils.isEmpty(this.f28595a)) {
                return this.f28595a;
            }
            return this.f28596dt.optString(C11201y.m54952dt(C8046dt.getContext()));
        }
        return "";
    }

    /* JADX INFO: renamed from: mj */
    public int m27160mj() {
        return m27123vf(this.f28597i.m27264cp());
    }

    /* JADX INFO: renamed from: y */
    public int m27190y() {
        String strM27363ot = this.f28597i.m27363ot();
        if ("left".equals(strM27363ot)) {
            return 17;
        }
        if ("center".equals(strM27363ot)) {
            return 4;
        }
        return "right".equals(strM27363ot) ? 3 : 2;
    }

    /* JADX INFO: renamed from: g */
    public int m27142g() {
        int iM27190y = m27190y();
        if (iM27190y == 4) {
            return 17;
        }
        return iM27190y == 3 ? GravityCompat.END : GravityCompat.START;
    }

    /* JADX INFO: renamed from: fo */
    public String m27141fo() {
        int i = this.f28600vf;
        if (i == 2 || i == 13) {
            return this.f28595a;
        }
        return "";
    }

    /* JADX INFO: renamed from: z */
    public String m27194z() {
        int i = this.f28600vf;
        if (i == 1 || i == 29) {
            return this.f28595a;
        }
        return "";
    }

    /* JADX INFO: renamed from: l */
    public String m27155l() {
        return this.f28598mj;
    }

    /* JADX INFO: renamed from: ju */
    public double m27152ju() {
        if (this.f28600vf == 11) {
            try {
                return !C8046dt.m36050vf() ? (int) r0 : Double.parseDouble(this.f28595a);
            } catch (NumberFormatException unused) {
            }
        }
        return -1.0d;
    }

    /* JADX INFO: renamed from: h */
    public double m27146h() {
        return this.f28597i.m27398tn();
    }

    /* JADX INFO: renamed from: lg */
    public float m27156lg() {
        return this.f28597i.m27445z();
    }

    /* JADX INFO: renamed from: qa */
    public int m27172qa() {
        return m27123vf(this.f28597i.m27427ww());
    }

    /* JADX INFO: renamed from: cz */
    public float m27131cz() {
        return this.f28597i.m27336l();
    }

    /* JADX INFO: renamed from: jq */
    public int m27150jq() {
        return this.f28597i.m27286ef();
    }

    /* JADX INFO: renamed from: tn */
    public int m27179tn() {
        return this.f28597i.m27402to();
    }

    /* JADX INFO: renamed from: c */
    public boolean m27129c() {
        return this.f28597i.m27263cm();
    }

    /* JADX INFO: renamed from: ot */
    public String m27168ot() {
        return this.f28597i.m27283e();
    }

    /* JADX INFO: renamed from: vf */
    public void m27183vf(float f) {
        this.f28597i.m27410vf(f);
    }

    /* JADX INFO: renamed from: cp */
    public boolean m27130cp() {
        return this.f28597i.m27333k();
    }

    /* JADX INFO: renamed from: p */
    public int m27169p() {
        return this.f28597i.m27257bp();
    }

    /* JADX INFO: renamed from: e */
    public String m27137e() {
        return this.f28597i.m27252ab();
    }

    /* JADX INFO: renamed from: pw */
    public String m27171pw() {
        return this.f28597i.m27256bm();
    }

    /* JADX INFO: renamed from: ww */
    public long m27186ww() {
        return this.f28597i.m27321il();
    }

    /* JADX INFO: renamed from: td */
    public int m27178td() {
        String strM27252ab = this.f28597i.m27252ab();
        if ("skip-with-time-skip-btn".equals(this.f28601w.getType()) || "skip".equals(this.f28601w.getType()) || TextUtils.equals("skip-with-countdowns-skip-btn", this.f28601w.getType())) {
            return 6;
        }
        if (!"skip-with-time-countdown".equals(this.f28601w.getType()) && !"skip-with-time".equals(this.f28601w.getType())) {
            if (this.f28600vf == 10 && TextUtils.equals(this.f28597i.m27354mp(), "click")) {
                return 5;
            }
            if (m27121da() && m27122ox()) {
                return 0;
            }
            if (m27121da()) {
                return 7;
            }
            if ("feedback-dislike".equals(this.f28601w.getType())) {
                return 3;
            }
            if (!TextUtils.isEmpty(strM27252ab) && !strM27252ab.equals("none")) {
                if (strM27252ab.equals("video") || (this.f28601w.m27116vf() == 7 && TextUtils.equals(strM27252ab, "normal"))) {
                    return (C8046dt.m36050vf() && this.f28601w.m27112i() != null && this.f28601w.m27112i().m27322jl()) ? 11 : 4;
                }
                if (strM27252ab.equals("normal")) {
                    return 1;
                }
                return (strM27252ab.equals("creative") || "slide".equals(this.f28597i.m27354mp())) ? 2 : 0;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: da */
    private boolean m27121da() {
        return (C8046dt.m36050vf() && (this.f28601w.getType().contains("logo-union") || this.f28601w.getType().contains("logounion") || this.f28601w.getType().contains("logoad"))) || "logo-union".equals(this.f28601w.getType()) || "logounion".equals(this.f28601w.getType()) || "logoad".equals(this.f28601w.getType());
    }

    /* JADX INFO: renamed from: yz */
    public int m27193yz() {
        return m27123vf(this.f28597i.m27367p());
    }

    /* JADX INFO: renamed from: mg */
    public double m27159mg() {
        return this.f28597i.m27435y();
    }

    /* JADX INFO: renamed from: gn */
    public int m27143gn() {
        return this.f28597i.m27386t();
    }

    /* JADX INFO: renamed from: n */
    public int m27164n() {
        return this.f28597i.m27244a();
    }

    /* JADX INFO: renamed from: r */
    public int m27173r() {
        return this.f28597i.m27313i();
    }

    /* JADX INFO: renamed from: s */
    public int m27174s() {
        return this.f28597i.m27276dt();
    }

    /* JADX INFO: renamed from: xj */
    public int m27188xj() {
        return this.f28597i.m27298g();
    }

    /* JADX INFO: renamed from: fj */
    public String m27140fj() {
        return this.f28597i.m27293fo();
    }

    /* JADX INFO: renamed from: po */
    public String m27170po() {
        return this.f28597i.m27354mp();
    }

    /* JADX INFO: renamed from: ox */
    private boolean m27122ox() {
        if (C8046dt.m36050vf()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.f28595a) && this.f28595a.contains("adx:")) || C10839z.m52967a();
    }

    /* JADX INFO: renamed from: vf */
    public static int m27123vf(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str)) {
            return -16777216;
        }
        if (str.equals(AtomString.ATOM_EXT_transparent)) {
            return 0;
        }
        if (str.charAt(0) == '#' && str.length() == 7) {
            return Color.parseColor(str);
        }
        if (str.charAt(0) == '#' && str.length() == 9) {
            return Color.parseColor(str);
        }
        if (str.startsWith("rgba") && (strArrSplit = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(SymbolExpUtil.SYMBOL_COMMA)) != null) {
            try {
                if (strArrSplit.length == 4) {
                    return (((int) ((Float.parseFloat(strArrSplit[3]) * 255.0f) + 0.5f)) << 24) | (((int) Float.parseFloat(strArrSplit[0])) << 16) | (((int) Float.parseFloat(strArrSplit[1])) << 8) | ((int) Float.parseFloat(strArrSplit[2]));
                }
            } catch (NumberFormatException unused) {
                return 0;
            }
        }
        return -16777216;
    }

    /* JADX INFO: renamed from: a */
    public static float[] m27120a(String str) {
        String[] strArrSplit = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(SymbolExpUtil.SYMBOL_COMMA);
        if (strArrSplit != null && strArrSplit.length == 4) {
            return new float[]{Float.parseFloat(strArrSplit[0]), Float.parseFloat(strArrSplit[1]), Float.parseFloat(strArrSplit[2]), Float.parseFloat(strArrSplit[3])};
        }
        return new float[]{0.0f, 0.0f, 0.0f, 0.0f};
    }

    /* JADX INFO: renamed from: vf */
    public boolean m27184vf(int i) {
        C7042i c7042i = this.f28601w;
        if (c7042i == null) {
            return false;
        }
        if (i == 1) {
            this.f28597i = c7042i.m27113mj();
        } else {
            this.f28597i = c7042i.m27112i();
        }
        return this.f28597i != null;
    }

    /* JADX INFO: renamed from: ab */
    public boolean m27125ab() {
        return this.f28597i.m27362or();
    }

    /* JADX INFO: renamed from: mp */
    public int m27161mp() {
        return this.f28597i.m27335kn();
    }

    /* JADX INFO: renamed from: f */
    public int m27139f() {
        return this.f28597i.m27275dh();
    }

    /* JADX INFO: renamed from: m */
    public String m27158m() {
        return this.f28597i.m27370po();
    }

    /* JADX INFO: renamed from: k */
    public boolean m27153k() {
        return this.f28597i.m27405uh();
    }

    /* JADX INFO: renamed from: bp */
    public int m27128bp() {
        return this.f28597i.m27349mj();
    }

    /* JADX INFO: renamed from: oi */
    public int m27166oi() {
        return this.f28597i.m27297fy();
    }

    /* JADX INFO: renamed from: sh */
    public int m27175sh() {
        return this.f28597i.m27334kd();
    }

    /* JADX INFO: renamed from: yq */
    public int m27192yq() {
        return this.f28597i.m27440yb();
    }

    /* JADX INFO: renamed from: em */
    public int m27138em() {
        return this.f28597i.m27366ox();
    }

    /* JADX INFO: renamed from: if */
    public boolean m27149if() {
        return this.f28597i.m27345lz();
    }

    /* JADX INFO: renamed from: jr */
    public String m27151jr() {
        return this.f28597i.m27347mg();
    }

    /* JADX INFO: renamed from: b */
    public String m27127b() {
        return this.f28597i.m27292fk();
    }

    /* JADX INFO: renamed from: o */
    public String m27165o() {
        return this.f28597i.m27406uj();
    }

    /* JADX INFO: renamed from: u */
    public boolean m27180u() {
        return this.f28597i.m27331ju();
    }

    /* JADX INFO: renamed from: au */
    public boolean m27126au() {
        return this.f28597i.m27359n();
    }

    /* JADX INFO: renamed from: dd */
    public String m27133dd() {
        return this.f28597i.m27304gn();
    }

    /* JADX INFO: renamed from: xp */
    public int m27189xp() {
        return this.f28597i.m27378r();
    }

    /* JADX INFO: renamed from: tc */
    public int m27177tc() {
        return this.f28597i.m27381s();
    }

    /* JADX INFO: renamed from: dg */
    public double m27134dg() {
        return this.f28597i.m27431xj();
    }

    /* JADX INFO: renamed from: ls */
    public double m27157ls() {
        return this.f28597i.m27290fj();
    }

    /* JADX INFO: renamed from: x */
    public int m27187x() {
        return this.f28597i.m27384st();
    }

    /* JADX INFO: renamed from: yf */
    public String m27191yf() {
        return this.f28597i.m27258bt();
    }

    /* JADX INFO: renamed from: d */
    public String m27132d() {
        return this.f28597i.m27425wh();
    }

    /* JADX INFO: renamed from: or */
    public boolean m27167or() {
        return this.f28597i.m27289fc();
    }

    /* JADX INFO: renamed from: dh */
    public int m27135dh() {
        return this.f28597i.m27385sx();
    }

    /* JADX INFO: renamed from: kn */
    public int m27154kn() {
        return this.f28597i.m27262ce();
    }

    /* JADX INFO: renamed from: hz */
    public int m27147hz() {
        return this.f28597i.m27434xz();
    }

    /* JADX INFO: renamed from: gt */
    public boolean m27145gt() {
        return this.f28597i.m27345lz();
    }

    /* JADX INFO: renamed from: gq */
    public String m27144gq() {
        return this.f28597i.m27371pw();
    }

    /* JADX INFO: renamed from: my */
    public String m27163my() {
        if (this.f28600vf == 29) {
            return this.f28599t;
        }
        return "";
    }

    /* JADX INFO: renamed from: mq */
    public List<String> m27162mq() {
        return this.f28597i.m27332jw();
    }

    /* JADX INFO: renamed from: vc */
    public boolean m27181vc() {
        return this.f28597i.m27424we();
    }
}
