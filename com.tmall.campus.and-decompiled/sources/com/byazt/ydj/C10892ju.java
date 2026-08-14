package com.byazt.ydj;

import android.os.Build;
import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xml.InterfaceC10765fo;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.byazt.ydj.ju */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1917, 3})
public class C10892ju {

    /* JADX INFO: renamed from: vf */
    public static volatile C10892ju f49488vf;

    /* JADX INFO: renamed from: a */
    public InterfaceC10765fo f49489a;

    /* JADX INFO: renamed from: vf */
    public static C10892ju m53141vf() {
        if (f49488vf == null) {
            synchronized (C10892ju.class) {
                try {
                    if (f49488vf == null) {
                        f49488vf = new C10892ju();
                    }
                } finally {
                }
            }
        }
        return f49488vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m53163vf(InterfaceC10765fo interfaceC10765fo) {
        this.f49489a = interfaceC10765fo;
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC10765fo m53140a() {
        if (this.f49489a == null) {
            ZeusLogger.errReport("zeussp", "getKvStore kvStore is null");
            this.f49489a = new InterfaceC10765fo() { // from class: com.byazt.ydj.ju.1
                @Override // com.byazt.xml.InterfaceC10765fo
                /* JADX INFO: renamed from: a */
                public void mo43077a(String str, int i) {
                }

                @Override // com.byazt.xml.InterfaceC10765fo
                /* JADX INFO: renamed from: a */
                public boolean mo43078a(String str, boolean z) {
                    return false;
                }

                @Override // com.byazt.xml.InterfaceC10765fo
                /* JADX INFO: renamed from: vf */
                public int mo43079vf(String str, int i) {
                    return 0;
                }

                @Override // com.byazt.xml.InterfaceC10765fo
                /* JADX INFO: renamed from: vf */
                public void mo43080vf(String str) {
                }

                @Override // com.byazt.xml.InterfaceC10765fo
                /* JADX INFO: renamed from: vf */
                public void mo43081vf(String str, String str2) {
                }

                @Override // com.byazt.xml.InterfaceC10765fo
                /* JADX INFO: renamed from: vf */
                public void mo43082vf(String str, boolean z) {
                }

                @Override // com.byazt.xml.InterfaceC10765fo
                /* JADX INFO: renamed from: a */
                public String mo43076a(String str, String str2) {
                    return "";
                }
            };
        }
        return this.f49489a;
    }

    /* JADX INFO: renamed from: vf */
    public void m53164vf(String str) {
        m53140a().mo43081vf("282a382c132a362d25".concat(String.valueOf(str)), Build.VERSION.INCREMENTAL);
    }

    /* JADX INFO: renamed from: a */
    public boolean m53146a(String str) {
        return !TextUtils.isEmpty(m53140a().mo43076a("322a2627002a273025".concat(String.valueOf(str)), ""));
    }

    /* JADX INFO: renamed from: t */
    public boolean m53162t(String str) {
        return !TextUtils.equals(m53140a().mo43076a("322a2627002a273025".concat(String.valueOf(str)), ""), Zeus.getHostAbi());
    }

    /* JADX INFO: renamed from: dt */
    public void m53147dt(String str) {
        m53140a().mo43076a("322a2627002a273025".concat(String.valueOf(str)), "");
        m53140a().mo43081vf("322a2627002a273025".concat(String.valueOf(str)), Zeus.getHostAbi());
    }

    /* JADX INFO: renamed from: i */
    public int m53153i(String str) {
        return m53140a().mo43079vf("2a29203416253a382a2c2a251a393630352b2a".concat(String.valueOf(str)), 0);
    }

    /* JADX INFO: renamed from: vf */
    public void m53165vf(String str, int i) {
        if (m53153i(str) != i) {
            m53140a().mo43077a("2a29203416253a382a2c2a251a393630352b2a".concat(String.valueOf(str)), i);
        }
    }

    /* JADX INFO: renamed from: w */
    public String m53171w(String str) {
        return m53140a().mo43076a("322a26270022213c34313c270634".concat(String.valueOf(str)), "");
    }

    /* JADX INFO: renamed from: vf */
    public void m53170vf(String str, String str2) {
        if (TextUtils.equals(m53171w(str), str2)) {
            return;
        }
        m53140a().mo43081vf("322a26270022213c34313c270634".concat(String.valueOf(str)), str2);
    }

    /* JADX INFO: renamed from: vf */
    public void m53167vf(String str, int i, int i2, int i3) {
        m53140a().mo43077a("3b353c2c12222b26" + str + "_" + i, i2);
        m53140a().mo43077a("3b353c2c122a3d26" + str + "_" + i, i3);
    }

    /* JADX INFO: renamed from: a */
    public int m53142a(String str, int i) {
        return m53140a().mo43079vf("3b353c2c12222b26" + str + "_" + i, 0);
    }

    /* JADX INFO: renamed from: t */
    public int m53159t(String str, int i) {
        int iMo43079vf = m53140a().mo43079vf("3b353c2c122a3d26" + str + "_" + i, Integer.MAX_VALUE);
        if (iMo43079vf == 0) {
            return Integer.MAX_VALUE;
        }
        return iMo43079vf;
    }

    /* JADX INFO: renamed from: mj */
    public void m53157mj(String str) {
        m53140a().mo43082vf("2f2b3c3d0c3f2435363a_".concat(String.valueOf(str)), true);
    }

    /* JADX INFO: renamed from: y */
    public void m53174y(String str) {
        m53140a().mo43080vf("2f2b3c3d0c3f2435363a_".concat(String.valueOf(str)));
    }

    /* JADX INFO: renamed from: g */
    public boolean m53151g(String str) {
        return m53140a().mo43078a("2f2b3c3d0c3f2435363a_".concat(String.valueOf(str)), false);
    }

    /* JADX INFO: renamed from: fo */
    public String m53150fo(String str) {
        return m53140a().mo43076a("3321303d0b22312025".concat(String.valueOf(str)), "");
    }

    /* JADX INFO: renamed from: a */
    public void m53145a(String str, String str2) {
        m53140a().mo43081vf("3321303d0b22312025".concat(String.valueOf(str)), str2);
    }

    /* JADX INFO: renamed from: vf */
    public void m53169vf(String str, int i, boolean z) {
        String str2 = "332b26271e27293c3e3a" + str + "-" + i;
        if (z) {
            m53140a().mo43082vf(str2, true);
        } else {
            m53140a().mo43080vf(str2);
        }
    }

    /* JADX INFO: renamed from: dt */
    public boolean m53149dt(String str, int i) {
        return m53140a().mo43078a(String.format(Locale.getDefault(), "332b26271e27293c3e3a%s-%d", str, Integer.valueOf(i)), false);
    }

    /* JADX INFO: renamed from: i */
    public boolean m53154i(String str, int i) {
        return m53140a().mo43079vf(String.format(Locale.getDefault(), "3523333f16252026332b21360d25243525%s", str), -1) == i;
    }

    /* JADX INFO: renamed from: a */
    public void m53144a(String str, int i, boolean z) {
        m53140a().mo43082vf("1e000d2c301b1126091114073a34" + str + "_" + i, z);
    }

    /* JADX INFO: renamed from: w */
    public boolean m53172w(String str, int i) {
        return m53140a().mo43078a("1e000d2c301b1126091114073a34" + str + "_" + i, false);
    }

    /* JADX INFO: renamed from: mj */
    public boolean m53158mj(String str, int i) {
        return m53140a().mo43078a("1e000d2c2d0e08160c002a002b0a111c25" + str + "_" + i, false);
    }

    /* JADX INFO: renamed from: t */
    public void m53160t(String str, int i, boolean z) {
        m53140a().mo43082vf("1e000d2c2d0e08160c002a002b0a111c25" + str + "_" + i, z);
    }

    /* JADX INFO: renamed from: vf */
    public void m53166vf(String str, int i, int i2) {
        m53140a().mo43077a("0800181c290e3a1c1411070a000d09181d3a" + str + "_" + i, i2);
    }

    /* JADX INFO: renamed from: y */
    public int m53173y(String str, int i) {
        return m53140a().mo43079vf("0800181c290e3a1c1411070a000d09181d3a" + str + "_" + i, 0);
    }

    /* JADX INFO: renamed from: vf */
    public void m53168vf(String str, int i, String str2) {
        m53140a().mo43077a(str2 + "2503141a330e0126190a001d2b3412111f0b2a01323400170e170c2c" + str + "_" + i, m53143a(str, i, str2) + 1);
    }

    /* JADX INFO: renamed from: a */
    public int m53143a(String str, int i, String str2) {
        return m53140a().mo43079vf(str2 + "2503141a330e0126190a001d2b3412111f0b2a01323400170e170c2c" + str + "_" + i, 0);
    }

    /* JADX INFO: renamed from: t */
    public void m53161t(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m53140a().mo43081vf("3b293c320c34".concat(String.valueOf(C10897w.m53195vf(str))), str2);
    }

    /* JADX INFO: renamed from: z */
    public String m53175z(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return m53140a().mo43076a("3b293c320c34".concat(String.valueOf(C10897w.m53195vf(str))), "");
    }

    /* JADX INFO: renamed from: l */
    public void m53156l(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m53140a().mo43080vf("3b293c320c34".concat(String.valueOf(C10897w.m53195vf(str))));
    }

    /* JADX INFO: renamed from: dt */
    public void m53148dt(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strM53195vf = C10897w.m53195vf(str);
        String strMo43076a = m53140a().mo43076a("3b293c320c34293829312a2716262026".concat(String.valueOf(strM53195vf)), "");
        if (TextUtils.isEmpty(strMo43076a)) {
            m53140a().mo43081vf("3b293c320c34293829312a2716262026".concat(String.valueOf(strM53195vf)), str2);
            return;
        }
        m53140a().mo43081vf("3b293c320c34293829312a2716262026".concat(String.valueOf(strM53195vf)), strMo43076a + "_" + str2);
    }

    /* JADX INFO: renamed from: ju */
    public List<String> m53155ju(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strMo43076a = m53140a().mo43076a("3b293c320c34293829312a2716262026".concat(String.valueOf(C10897w.m53195vf(str))), "");
        if (TextUtils.isEmpty(strMo43076a)) {
            return null;
        }
        return Arrays.asList(strMo43076a.split("_"));
    }

    /* JADX INFO: renamed from: h */
    public void m53152h(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m53140a().mo43080vf("3b293c320c34293829312a2716262026".concat(String.valueOf(C10897w.m53195vf(str))));
    }
}
