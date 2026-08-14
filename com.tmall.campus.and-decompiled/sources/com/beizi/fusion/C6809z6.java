package com.beizi.fusion;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.mobile.auth.gatewayauth.Constant;

/* JADX INFO: renamed from: com.beizi.fusion.z6 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6809z6 implements InterfaceC5999ac {

    /* JADX INFO: renamed from: B */
    private String f27936B;

    /* JADX INFO: renamed from: C */
    private String f27937C;

    /* JADX INFO: renamed from: D */
    private String f27938D;

    /* JADX INFO: renamed from: E */
    private boolean f27939E;

    /* JADX INFO: renamed from: F */
    private String f27940F;

    /* JADX INFO: renamed from: a */
    private final Context f27941a;

    /* JADX INFO: renamed from: b */
    private String f27942b;

    /* JADX INFO: renamed from: c */
    private int f27943c;

    /* JADX INFO: renamed from: d */
    private String f27944d;

    /* JADX INFO: renamed from: e */
    private String f27945e;

    /* JADX INFO: renamed from: f */
    private String f27946f;

    /* JADX INFO: renamed from: h */
    private String f27948h;

    /* JADX INFO: renamed from: i */
    private String f27949i;

    /* JADX INFO: renamed from: j */
    private int f27950j;

    /* JADX INFO: renamed from: k */
    private String f27951k;

    /* JADX INFO: renamed from: l */
    private int f27952l;

    /* JADX INFO: renamed from: m */
    private int f27953m;

    /* JADX INFO: renamed from: n */
    private int f27954n;

    /* JADX INFO: renamed from: o */
    private int f27955o;

    /* JADX INFO: renamed from: p */
    private int f27956p;

    /* JADX INFO: renamed from: q */
    private int f27957q;

    /* JADX INFO: renamed from: r */
    private String f27958r;

    /* JADX INFO: renamed from: s */
    private String f27959s;

    /* JADX INFO: renamed from: t */
    private String f27960t;

    /* JADX INFO: renamed from: u */
    private String f27961u;

    /* JADX INFO: renamed from: v */
    private String f27962v;

    /* JADX INFO: renamed from: w */
    private float f27963w;

    /* JADX INFO: renamed from: x */
    private String f27964x;

    /* JADX INFO: renamed from: y */
    private String f27965y;

    /* JADX INFO: renamed from: z */
    private String f27966z;

    /* JADX INFO: renamed from: A */
    private int f27935A = -1;

    /* JADX INFO: renamed from: g */
    private final int f27947g = AbstractC6079b7.m20120i();

    public C6809z6(Context context) {
        this.f27941a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: b */
    private String m26293b(String str) {
        str.getClass();
        switch (str) {
            case "1":
                return Constant.CMCC;
            case "2":
                return Constant.CUCC;
            case "3":
                return Constant.CTCC;
            default:
                return "UNKNOW";
        }
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: A */
    public String mo19480A() {
        if (TextUtils.isEmpty(this.f27958r)) {
            this.f27958r = AbstractC6079b7.m20108c();
        }
        return this.f27958r;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: B */
    public int mo19481B() {
        return this.f27947g;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: C */
    public int mo19482C() {
        if (this.f27953m == 0) {
            this.f27953m = AbstractC6318jn.m22447f(this.f27941a);
        }
        return this.f27953m;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: D */
    public String mo19483D() {
        if (TextUtils.isEmpty(this.f27951k)) {
            this.f27951k = AbstractC6079b7.m20115f();
        }
        return this.f27951k;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: E */
    public String mo19484E() {
        if (TextUtils.isEmpty(this.f27936B)) {
            C6232gk.m21551a().m21565c();
            this.f27936B = C6232gk.m21551a().m21563b();
        }
        return this.f27936B;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: F */
    public String mo19485F() {
        if (TextUtils.isEmpty(this.f27962v)) {
            this.f27962v = AbstractC6079b7.m20121j();
        }
        return this.f27962v;
    }

    /* JADX INFO: renamed from: G */
    public int m26294G() {
        return Settings.Global.getInt(this.f27941a.getContentResolver(), "development_settings_enabled", 0);
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: a */
    public int mo19486a() {
        if (this.f27950j == 0) {
            this.f27950j = AbstractC6821zi.m26327a(this.f27941a);
        }
        return this.f27950j;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: c */
    public int mo19490c() {
        if (this.f27956p == 0) {
            this.f27956p = AbstractC6318jn.m22444c(this.f27941a);
        }
        return this.f27956p;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: d */
    public String mo19491d() {
        if (TextUtils.isEmpty(this.f27942b)) {
            this.f27942b = C6615tp.m24674a().m24677b(this.f27941a);
        }
        return this.f27942b;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: e */
    public String mo19492e() {
        if (TextUtils.isEmpty(this.f27944d)) {
            this.f27944d = AbstractC6079b7.m20116g();
        }
        return this.f27944d;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: f */
    public int mo19493f() {
        return (m26294G() == 1 || AbstractC6821zi.m26328a()) ? 1 : 0;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: g */
    public String mo19494g() {
        if (TextUtils.isEmpty(this.f27946f)) {
            this.f27946f = AbstractC6079b7.m20118h();
        }
        return this.f27946f;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    public String getOAID() {
        if (TextUtils.isEmpty(this.f27961u)) {
            this.f27961u = C6822zj.m26330a().m26339c(this.f27941a);
        }
        return TextUtils.isEmpty(this.f27961u) ? TextUtils.isEmpty(this.f27938D) ? "" : this.f27938D : this.f27961u;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: h */
    public String mo19495h() {
        if (TextUtils.isEmpty(this.f27945e)) {
            this.f27945e = AbstractC6079b7.m20107b();
        }
        return this.f27945e;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: i */
    public float mo19496i() {
        if (this.f27963w == 0.0f) {
            this.f27963w = AbstractC6318jn.m22442a(this.f27941a);
        }
        return this.f27963w;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: j */
    public String mo19497j() {
        if (TextUtils.isEmpty(this.f27948h)) {
            this.f27948h = AbstractC6079b7.m20104a();
        }
        return this.f27948h;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: k */
    public int mo19498k() {
        if (this.f27957q == 0) {
            this.f27957q = AbstractC6318jn.m22443b(this.f27941a);
        }
        return this.f27957q;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: l */
    public String mo19499l() {
        if (TextUtils.isEmpty(this.f27960t)) {
            this.f27960t = AbstractC6079b7.m20113e();
        }
        return this.f27960t;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: m */
    public String mo19500m() {
        return "";
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: n */
    public String mo19501n() {
        if (TextUtils.isEmpty(this.f27959s)) {
            this.f27959s = AbstractC6079b7.m20117g(this.f27941a);
        }
        return this.f27959s;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: o */
    public int mo19502o() {
        return AbstractC6585sn.m24520c(this.f27941a);
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: p */
    public int mo19503p() {
        if (this.f27955o == 0) {
            this.f27955o = AbstractC6318jn.m22448g(this.f27941a);
        }
        return this.f27955o;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: q */
    public String mo19504q() {
        if (this.f27939E) {
            return m26293b(this.f27940F);
        }
        if (TextUtils.isEmpty(this.f27949i)) {
            this.f27949i = AbstractC6079b7.m20105a(this.f27941a);
        }
        return this.f27949i;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: r */
    public String mo19505r() {
        if (TextUtils.isEmpty(this.f27965y)) {
            this.f27965y = AbstractC6079b7.m20110d() + "";
        }
        return this.f27965y;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: s */
    public String mo19506s() {
        if (TextUtils.isEmpty(this.f27964x)) {
            this.f27964x = AbstractC6079b7.m20109c(this.f27941a);
        }
        return this.f27964x;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: t */
    public String mo19507t() {
        return C6232gk.m21551a().m21562a(this.f27941a);
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: u */
    public int mo19508u() {
        if (this.f27952l == 0) {
            this.f27952l = AbstractC6318jn.m22445d(this.f27941a);
        }
        return this.f27952l;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: v */
    public int mo19509v() {
        if (this.f27954n == 0) {
            this.f27954n = AbstractC6318jn.m22446e(this.f27941a);
        }
        return this.f27954n;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: w */
    public String mo19510w() {
        if (TextUtils.isEmpty(this.f27937C)) {
            this.f27937C = C6822zj.m26330a().m26338a(this.f27941a);
        }
        return this.f27937C;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: x */
    public int mo19511x() {
        if (this.f27935A == -1) {
            this.f27935A = AbstractC6079b7.m20106b(this.f27941a);
        }
        return this.f27935A;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: y */
    public int mo19512y() {
        if (this.f27943c == 0) {
            this.f27943c = AbstractC6079b7.m20112e(this.f27941a);
        }
        return this.f27943c;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: z */
    public String mo19513z() {
        return C6232gk.m21551a().m21564b(this.f27941a);
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: a */
    public void mo19487a(String str) {
        this.f27938D = str;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: a */
    public void mo19488a(boolean z, String str) {
        this.f27939E = z;
        this.f27940F = str;
    }

    @Override // com.beizi.fusion.InterfaceC5999ac
    /* JADX INFO: renamed from: b */
    public String mo19489b() {
        if (TextUtils.isEmpty(this.f27966z)) {
            this.f27966z = AbstractC6079b7.m20111d(this.f27941a);
        }
        return this.f27966z;
    }
}
