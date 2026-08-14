package com.ubix.ssp.p1504ad.p1508d;

import android.os.Build;
import com.ali.user.mobile.register.RegistConstants;
import com.taobao.accs.common.Constants;
import com.ubix.ssp.p1504ad.p1509e.C23169a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23319j;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1552y.C23342a;
import java.util.Locale;

/* JADX INFO: renamed from: com.ubix.ssp.ad.d.h */
/* JADX INFO: loaded from: classes7.dex */
public class C23164h {

    /* JADX INFO: renamed from: A */
    public int f71853A;

    /* JADX INFO: renamed from: B */
    public int f71854B;

    /* JADX INFO: renamed from: C */
    public String f71855C;

    /* JADX INFO: renamed from: D */
    public String f71856D;

    /* JADX INFO: renamed from: E */
    public String f71857E;

    /* JADX INFO: renamed from: F */
    public String f71858F;

    /* JADX INFO: renamed from: G */
    public String f71859G;

    /* JADX INFO: renamed from: H */
    public String f71860H;

    /* JADX INFO: renamed from: I */
    public double[] f71861I;

    /* JADX INFO: renamed from: a */
    public int f71862a;

    /* JADX INFO: renamed from: b */
    public boolean f71863b;

    /* JADX INFO: renamed from: c */
    public String f71864c;

    /* JADX INFO: renamed from: d */
    public String f71865d;

    /* JADX INFO: renamed from: e */
    public int f71866e;

    /* JADX INFO: renamed from: f */
    public int f71867f;

    /* JADX INFO: renamed from: g */
    public String f71868g;

    /* JADX INFO: renamed from: h */
    public String f71869h;

    /* JADX INFO: renamed from: i */
    public String f71870i;

    /* JADX INFO: renamed from: j */
    public String f71871j;

    /* JADX INFO: renamed from: k */
    public String f71872k;

    /* JADX INFO: renamed from: l */
    public String f71873l;

    /* JADX INFO: renamed from: m */
    public String f71874m;

    /* JADX INFO: renamed from: n */
    public String f71875n;

    /* JADX INFO: renamed from: o */
    public float f71876o;

    /* JADX INFO: renamed from: p */
    public float f71877p;

    /* JADX INFO: renamed from: q */
    public String f71878q;

    /* JADX INFO: renamed from: r */
    public int f71879r;

    /* JADX INFO: renamed from: s */
    public int f71880s;

    /* JADX INFO: renamed from: t */
    public String f71881t;

    /* JADX INFO: renamed from: u */
    public int f71882u;

    /* JADX INFO: renamed from: v */
    public String f71883v;

    /* JADX INFO: renamed from: w */
    public String f71884w;

    /* JADX INFO: renamed from: x */
    public int f71885x;

    /* JADX INFO: renamed from: y */
    public long f71886y;

    /* JADX INFO: renamed from: z */
    public long f71887z;

    public C23164h() {
        this.f71862a = (C23169a.m79142a("sim_status") && (C23158b.f71800s & 2) == 2) ? C23312c.m80029p() : 0;
        this.f71863b = (C23169a.m79142a("is_debug_mode") && (C23158b.f71800s & 1) == 1) ? C23312c.m80038y() : false;
        this.f71864c = C23169a.m79142a("custom_os_name") ? C23342a.m80294a().m80307m() : "";
        this.f71865d = C23169a.m79142a("custom_os_version") ? C23342a.m80294a().m80306l() : "";
        this.f71866e = 1;
        this.f71867f = 1;
        this.f71868g = Build.VERSION.RELEASE;
        this.f71869h = Build.MANUFACTURER;
        this.f71870i = C23169a.m79142a("device_model") ? Build.MODEL : "";
        this.f71871j = C23169a.m79142a("hw_model") ? Build.PRODUCT : "";
        this.f71872k = C23169a.m79142a("hw_machine") ? Build.CPU_ABI : "";
        this.f71873l = Build.HARDWARE;
        this.f71874m = C23169a.m79142a("language") ? Locale.getDefault().getLanguage() : "";
        this.f71875n = C23312c.m80028o();
        this.f71876o = C23326q.m80162b(C23312c.f72762a);
        this.f71877p = C23326q.m80161a().m80168a(C23312c.f72762a);
        this.f71878q = C23169a.m79142a("device_name") ? Build.DEVICE : "";
        this.f71879r = C23312c.m80023k();
        this.f71880s = C23169a.m79142a(Constants.KEY_CONN_TYPE) ? C23312c.m80018i() : 0;
        this.f71881t = C23169a.m79142a("carrier_type") ? C23312c.m80002c(C23158b.m78962a().isCanUsePhoneState()) : "";
        this.f71882u = C23169a.m79142a("carrier_code") ? C23312c.m79992b(C23158b.m78962a().isCanUsePhoneState()) : 0;
        this.f71883v = C23169a.m79142a("device_startup_time") ? C23312c.m80000c() : "";
        this.f71884w = C23169a.m79142a("device_mb_time") ? C23312c.m80033t() : "";
        this.f71885x = C23169a.m79142a("cpu_num") ? C23312c.m80021j() : 0;
        this.f71886y = C23169a.m79142a("device_disk_capacity") ? C23319j.m80101b() : 0L;
        this.f71887z = C23169a.m79142a("device_mem_capacity") ? C23319j.m80094a() : 0L;
        this.f71853A = 1;
        this.f71854B = 0;
        this.f71855C = C23169a.m79142a(RegistConstants.REGISTER_COUNTRY_CODE) ? C23312c.m80009f() : "";
        this.f71856D = "28800000";
        this.f71857E = m78986a();
        this.f71858F = C23169a.m79142a("vivo_store_ver") ? C23312c.m80010f(C23312c.f72762a) : "";
        this.f71859G = C23169a.m79142a("huawei_ver_code_of_ag") ? C23312c.m79996b(C23312c.f72762a) : "";
        this.f71860H = C23169a.m79142a("huawei_ver_code_of_hms") ? C23312c.m79979a(C23312c.f72762a) : "";
        this.f71861I = C23158b.m78962a().getLocation();
    }

    /* JADX INFO: renamed from: a */
    public String m78986a() {
        return this.f71867f == 1 ? "android" : "harmony";
    }
}
