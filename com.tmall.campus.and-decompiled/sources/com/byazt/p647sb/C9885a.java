package com.byazt.p647sb;

import android.text.TextUtils;
import com.byazt.p291bw.C7303vf;
import com.byazt.p483kk.C8653i;
import com.byazt.p514ma.InterfaceC8889vf;
import com.byazt.p622rc.C9711fo;
import com.byazt.p622rc.C9718y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.dinamicx.DXError;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.sb.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1069, 63})
public class C9885a implements InterfaceC9886vf {

    /* JADX INFO: renamed from: a */
    public InterfaceC8889vf f44565a;

    /* JADX INFO: renamed from: dt */
    public String f44566dt;

    /* JADX INFO: renamed from: g */
    public int f44568g;

    /* JADX INFO: renamed from: i */
    public int f44569i;

    /* JADX INFO: renamed from: mj */
    public boolean f44570mj;

    /* JADX INFO: renamed from: t */
    public String f44571t;

    /* JADX INFO: renamed from: vf */
    public C9711fo f44572vf;

    /* JADX INFO: renamed from: w */
    public int f44573w;

    /* JADX INFO: renamed from: y */
    public long f44574y = -1;

    /* JADX INFO: renamed from: fo */
    public boolean f44567fo = false;

    private C9885a() {
    }

    /* JADX INFO: renamed from: vf */
    public static C9885a m47745vf(C9711fo c9711fo, InterfaceC8889vf interfaceC8889vf) {
        C9885a c9885a = new C9885a();
        c9885a.f44572vf = c9711fo;
        c9885a.f44565a = interfaceC8889vf;
        return c9885a;
    }

    /* JADX INFO: renamed from: t */
    public int m47776t() {
        return this.f44568g;
    }

    /* JADX INFO: renamed from: vf */
    public void m47780vf(int i) {
        this.f44568g = i;
    }

    /* JADX INFO: renamed from: dt */
    public long m47754dt() {
        return this.f44574y;
    }

    /* JADX INFO: renamed from: vf */
    public void m47781vf(long j) {
        this.f44574y = j;
    }

    /* JADX INFO: renamed from: i */
    public boolean m47761i() {
        return this.f44570mj;
    }

    /* JADX INFO: renamed from: vf */
    public void m47785vf(boolean z) {
        this.f44570mj = z;
    }

    /* JADX INFO: renamed from: w */
    public int m47787w() {
        return this.f44573w;
    }

    /* JADX INFO: renamed from: a */
    public void m47747a(int i) {
        this.f44573w = i;
    }

    /* JADX INFO: renamed from: mj */
    public int m47767mj() {
        return this.f44569i;
    }

    /* JADX INFO: renamed from: t */
    public void m47777t(int i) {
        this.f44569i = i;
    }

    /* JADX INFO: renamed from: y */
    public C9711fo m47790y() {
        return this.f44572vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m47784vf(final List<AbstractC10288t> list, final C9711fo c9711fo) {
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.sb.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (C9885a.this.f44565a != null) {
                    C9885a.this.f44565a.mo41304vf(list, c9711fo);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m47782vf(final C7303vf c7303vf, final C9711fo c9711fo) {
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.sb.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (C9885a.this.f44565a != null) {
                    C9885a.this.f44565a.mo41303vf(c7303vf, c9711fo);
                }
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public void m47758g() {
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.sb.a.3
            @Override // java.lang.Runnable
            public void run() {
                if (C9885a.this.f44565a != null) {
                    C9885a.this.f44565a.mo41302vf();
                }
            }
        });
    }

    /* JADX INFO: renamed from: fo */
    public boolean m47757fo() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            return c9711fo.m46685f();
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    public boolean m47792z() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            return TextUtils.equals(c9711fo.m46702lg(), MediationConstant.ADN_PANGLE);
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public String m47764l() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            return c9711fo.m46698jq();
        }
        return "";
    }

    /* JADX INFO: renamed from: ju */
    public String m47763ju() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            return c9711fo.m46702lg();
        }
        return "";
    }

    /* JADX INFO: renamed from: h */
    public int m47760h() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            return c9711fo.m46687fo();
        }
        return 0;
    }

    /* JADX INFO: renamed from: lg */
    public int m47765lg() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            return c9711fo.m46729w();
        }
        return 0;
    }

    /* JADX INFO: renamed from: qa */
    public String m47773qa() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            return c9711fo.m46737yz();
        }
        return "";
    }

    /* JADX INFO: renamed from: vf */
    public void m47783vf(String str) {
        this.f44571t = str;
    }

    /* JADX INFO: renamed from: cz */
    public String m47753cz() {
        return this.f44571t;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00df  */
    /* JADX INFO: renamed from: jq */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m47762jq() {
        String str;
        C9711fo c9711fo = this.f44572vf;
        String str2 = "";
        if (c9711fo == null) {
            return "";
        }
        String strM46702lg = c9711fo.m46702lg();
        strM46702lg.hashCode();
        switch (strM46702lg) {
            case "klevin":
                str = "com.bytedance.msdk.adapter.klevin.Klevin";
                break;
            case "pangle":
                str = "com.bytedance.msdk.adapter.pangle_csjm.Pangle";
                break;
            case "sigmob":
                str = "com.bytedance.msdk.adapter.sigmob.Sigmob";
                break;
            case "xiaomi":
                str = "com.bytedance.msdk.adapter.xiaomi.Xiaomi";
                break;
            case "ks":
                str = "com.bytedance.msdk.adapter.ks.Ks";
                break;
            case "gdt":
                str = "com.bytedance.msdk.adapter.gdt.Gdt";
                break;
            case "baidu":
                str = "com.bytedance.msdk.adapter.baidu.Baidu";
                break;
            case "unity":
                str = "com.bytedance.msdk.adapter.unity.Unity";
                break;
            case "mintegral":
                str = "com.bytedance.msdk.adapter.mintegral.Mintegral";
                break;
            default:
                str = "";
                break;
        }
        int iM46729w = this.f44572vf.m46729w();
        switch (this.f44572vf.m46699ju()) {
            case 1:
                str2 = "BannerLoader";
                break;
            case 2:
                str2 = "InterstitialLoader";
                break;
            case 3:
                str2 = "SplashLoader";
                break;
            case 5:
                str2 = "NativeLoader";
                if (iM46729w != 4) {
                    if (iM46729w == 5) {
                        str2 = "DrawLoader";
                        break;
                    } else if (iM46729w == 3) {
                    }
                }
                break;
            case 7:
                str2 = "RewardLoader";
                if (iM46729w != 6) {
                    if (iM46729w == 7) {
                        str2 = "FullVideoLoader";
                    } else if (iM46729w == 8) {
                        str2 = "InterstitialLoader";
                    }
                }
                break;
            case 8:
                str2 = "FullVideoLoader";
                break;
            case 10:
                if (iM46729w == 1) {
                    str2 = "InterstitialLoader";
                } else if (iM46729w == 2) {
                    str2 = "FullVideoLoader";
                }
                break;
        }
        return str + str2;
    }

    /* JADX INFO: renamed from: tn */
    public int m47779tn() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            return c9711fo.m46720tn();
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public int m47751c() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            return c9711fo.m46732ww();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ot */
    public int m47769ot() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            return c9711fo.m46719td();
        }
        return 0;
    }

    /* JADX INFO: renamed from: cp */
    public String m47752cp() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            return c9711fo.m46702lg();
        }
        return "";
    }

    @Override // com.byazt.p647sb.InterfaceC9886vf
    /* JADX INFO: renamed from: vf */
    public boolean mo47786vf() {
        C9711fo c9711fo = this.f44572vf;
        return c9711fo != null && c9711fo.m46720tn() == 1;
    }

    /* JADX INFO: renamed from: p */
    public boolean m47770p() {
        C9711fo c9711fo = this.f44572vf;
        return c9711fo != null && c9711fo.m46720tn() == 2;
    }

    /* JADX INFO: renamed from: e */
    public boolean m47755e() {
        C9711fo c9711fo = this.f44572vf;
        return c9711fo != null && c9711fo.m46720tn() == 3;
    }

    /* JADX INFO: renamed from: pw */
    public String m47772pw() {
        return (m47770p() && m47768n() != null) ? m47768n().m46794fo() : "";
    }

    /* JADX INFO: renamed from: a */
    public void m47748a(String str) {
        this.f44566dt = str;
    }

    @Override // com.byazt.p647sb.InterfaceC9886vf
    /* JADX INFO: renamed from: a */
    public String mo47746a() {
        return this.f44566dt;
    }

    /* JADX INFO: renamed from: ww */
    public int m47788ww() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            return c9711fo.m46699ju();
        }
        return 0;
    }

    /* JADX INFO: renamed from: td */
    public int m47778td() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            return c9711fo.m46721vf();
        }
        return 0;
    }

    /* JADX INFO: renamed from: yz */
    public double m47791yz() {
        C9711fo c9711fo;
        if (m47770p() || mo47786vf() || m47755e() || (c9711fo = this.f44572vf) == null) {
            return 0.0d;
        }
        return c9711fo.m46684e();
    }

    /* JADX INFO: renamed from: mg */
    public double m47766mg() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            return c9711fo.m46709ot();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: gn */
    public double m47759gn() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            return c9711fo.m46679cp();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: n */
    public C9718y m47768n() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            return c9711fo.m46693gn();
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public String m47774r() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            return c9711fo.m46694h();
        }
        return "";
    }

    /* JADX INFO: renamed from: s */
    public int m47775s() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            return c9711fo.m46690g();
        }
        return 0;
    }

    /* JADX INFO: renamed from: xj */
    public String m47789xj() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            return c9711fo.m46707mp();
        }
        return "";
    }

    /* JADX INFO: renamed from: fj */
    public Object m47756fj() {
        if (m47770p() && m47768n() != null) {
            return m47768n().m46789a();
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0024 A[RETURN] */
    /* JADX INFO: renamed from: po */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m47771po() {
        C9711fo c9711fo = this.f44572vf;
        if (c9711fo != null) {
            int iM46729w = c9711fo.m46729w();
            switch (this.f44572vf.m46699ju()) {
                case 1:
                    return 20001;
                case 2:
                    return 20004;
                case 3:
                    return DXError.DXERROR_ROUTER_FETCH_TEMPLATE_EXCEPTION;
                case 4:
                case 6:
                default:
                    return 0;
                case 5:
                    if (iM46729w == 4) {
                        return DXError.DXERROR_ROUTER_CREATE_VIEW_EXCEPTION;
                    }
                    if (iM46729w == 5) {
                        return 20002;
                    }
                    if (iM46729w == 3) {
                        return 20001;
                    }
                    return DXError.DXERROR_ROUTER_CREATE_VIEW_EXCEPTION;
                case 7:
                    if (iM46729w == 6) {
                        return DXError.DXERROR_ROUTER_RENDER_VIEW_EXCEPTION;
                    }
                    if (iM46729w == 7) {
                        return 20003;
                    }
                    if (iM46729w == 8) {
                        return 20004;
                    }
                    return DXError.DXERROR_ROUTER_RENDER_VIEW_EXCEPTION;
                case 8:
                    return 20003;
                case 9:
                    return 20002;
                case 10:
                    if (iM46729w == 1) {
                        return 20004;
                    }
                    if (iM46729w == 2) {
                        return 20003;
                    }
                    break;
            }
        } else {
            return 0;
        }
    }

    /* JADX INFO: renamed from: ab */
    public boolean m47750ab() {
        return this.f44567fo;
    }

    /* JADX INFO: renamed from: a */
    public void m47749a(boolean z) {
        this.f44567fo = z;
    }
}
