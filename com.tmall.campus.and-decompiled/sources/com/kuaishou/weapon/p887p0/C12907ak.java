package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.ak */
/* JADX INFO: loaded from: classes5.dex */
public class C12907ak {

    /* JADX INFO: renamed from: A */
    private static final String f54180A = "b3JnLnNhbmRyb3Byb3h5LmRyb255";

    /* JADX INFO: renamed from: B */
    private static final String f54181B = "aW8ueHVkd29mdGVuY2VudG1t";

    /* JADX INFO: renamed from: C */
    private static final String f54182C = "Y29tLmp0anNiLnZpcnR1YWxkd3Nx";

    /* JADX INFO: renamed from: D */
    private static final String f54183D = "Y29tLnR4eS5hbnl3aGVyZQ==";

    /* JADX INFO: renamed from: E */
    private static final String f54184E = "Y29tLmRpbmd3ZWkueHVuaWpp";

    /* JADX INFO: renamed from: F */
    private static final String f54185F = "bWUud2Vpc2h1LmV4cA==";

    /* JADX INFO: renamed from: G */
    private static final String f54186G = "Y29tLnZhcmlhYmxlLmFwa2hvb2s=";

    /* JADX INFO: renamed from: H */
    private static final String f54187H = "ZXUuZmFpcmNvZGUueGx1YQ==";

    /* JADX INFO: renamed from: I */
    private static final String f54188I = "Y29tLnRvcGpvaG53dS5tYWdpc2s=";

    /* JADX INFO: renamed from: J */
    private static final String f54189J = "Y29tLndpbmQuY290dGVy";

    /* JADX INFO: renamed from: K */
    private static final String f54190K = "bW9iaS5hY3BtLmluc3BlY2thZ2U=";

    /* JADX INFO: renamed from: a */
    private static final String f54191a = "Y29tLmdpdGh1Yi51aWF1dG9tYXRvcg==";

    /* JADX INFO: renamed from: b */
    private static final String f54192b = "Y29tLmJ1c2NvZGUud2hhdHNpbnB1dA==";

    /* JADX INFO: renamed from: c */
    private static final String f54193c = "b3JnLmF1dG9qcy5hdXRvanM=";

    /* JADX INFO: renamed from: d */
    private static final String f54194d = "ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5pbnN0YWxsZXI=";

    /* JADX INFO: renamed from: e */
    private static final String f54195e = "Y29tLnNhbmZlbmdhbmRyb2lkLmRhdGFmaWx0ZXI=";

    /* JADX INFO: renamed from: f */
    private static final String f54196f = "aXQuZXZpbHNvY2tldC5kc3Bsb2l0";

    /* JADX INFO: renamed from: g */
    private static final String f54197g = "dWsuZGlnaXRhbHNxdWlkLm5ldHNwb29mZXI=";

    /* JADX INFO: renamed from: h */
    private static final String f54198h = "Y29tLm13ci5keg==";

    /* JADX INFO: renamed from: i */
    private static final String f54199i = "Y29tLm1ldGFzcGxvaXQuc3RhZ2U=";

    /* JADX INFO: renamed from: j */
    private static final String f54200j = "Y29tLng4enMuc2FuZGJveA==";

    /* JADX INFO: renamed from: k */
    private static final String f54201k = "Y29tLmYxcGxheWVy";

    /* JADX INFO: renamed from: l */
    private static final String f54202l = "Y29tLmNvZmZhY2UuaXZhZGVy";

    /* JADX INFO: renamed from: m */
    private static final String f54203m = "Y29tLmRldmljZS5lbXVsYXRvci5wcnA=";

    /* JADX INFO: renamed from: n */
    private static final String f54204n = "Y29tLnVuaXF1ZS5tb2JpbGVmYWtlcg==";

    /* JADX INFO: renamed from: o */
    private static final String f54205o = "bmV0LmdkaS5tb2R1bGUuYXBweA==";

    /* JADX INFO: renamed from: p */
    private static final String f54206p = "b3JnLm1va2VlLm1rc2V0dGluZ3M=";

    /* JADX INFO: renamed from: q */
    private static final String f54207q = "Y29tLm1pbmkubGl2ZS5saXZl";

    /* JADX INFO: renamed from: r */
    private static final String f54208r = "dG9wLm5pdW5haWp1bi5ibGFja2JveGEzMg==";

    /* JADX INFO: renamed from: s */
    private static final String f54209s = "dG9wLm5pdW5haWp1bi5ibGFja2JveGE2NA==";

    /* JADX INFO: renamed from: t */
    private static final String f54210t = "dG9wLm5pdW5haWp1bi5ibGFja2RleGEzMg==";

    /* JADX INFO: renamed from: u */
    private static final String f54211u = "dG9wLm5pdW5haWp1bi5ibGFja2RleGE2NA==";

    /* JADX INFO: renamed from: v */
    private static final String f54212v = "aW8udmlydHVhbGFwcC5zYW5kdnhwb3NlZDMy";

    /* JADX INFO: renamed from: w */
    private static final String f54213w = "aW8udmlydHVhbGFwcC5zYW5kdnhwb3NlZDY0";

    /* JADX INFO: renamed from: x */
    private static final String f54214x = "enBwLndqeS56cG9zZWQuaW5zdGFsbGVy";

    /* JADX INFO: renamed from: y */
    private static final String f54215y = "Y29tLnNrLnNwcm9tb3Rlcg==";

    /* JADX INFO: renamed from: z */
    private static final String f54216z = "Y29tLnNlc2FtZS5wcm94eQ==";

    /* JADX INFO: renamed from: a */
    public JSONObject m58097a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("0", m58091a(context, f54191a) ? 1 : 0);
            jSONObject.put("1", m58091a(context, f54192b) ? 1 : 0);
            jSONObject.put("2", m58091a(context, f54193c) ? 1 : 0);
            jSONObject.put("3", m58091a(context, f54194d) ? 1 : 0);
            jSONObject.put("4", m58091a(context, f54195e) ? 1 : 0);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public int m58098b(Context context) {
        return m58091a(context, f54199i) ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m58091a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (!str.contains(".")) {
                str = new String(C12950c.m58372a(str.getBytes(), 2));
            }
            context.getPackageManager().getApplicationInfo(str, 0);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: n */
    private JSONObject m58092n(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (m58091a(context, f54196f)) {
                jSONObject.put("0", 1);
            }
            if (m58091a(context, f54197g)) {
                jSONObject.put("1", 1);
            }
            if (m58091a(context, f54198h)) {
                jSONObject.put("2", 1);
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    private JSONObject m58093o(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (m58091a(context, f54191a)) {
                jSONObject.put("0", 1);
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public JSONObject m58099c(Context context) {
        try {
            JSONObject jSONObjectM58093o = m58093o(context);
            if (jSONObjectM58093o == null) {
                return null;
            }
            if (jSONObjectM58093o.length() > 0) {
                return jSONObjectM58093o;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public JSONObject m58100d(Context context) {
        try {
            JSONObject jSONObjectM58092n = m58092n(context);
            if (jSONObjectM58092n == null) {
                return null;
            }
            if (jSONObjectM58092n.length() > 0) {
                return jSONObjectM58092n;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    private JSONObject m58094p(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (m58091a(context, f54200j)) {
                jSONObject.put("0", 1);
            }
            if (m58091a(context, f54201k)) {
                jSONObject.put("1", 1);
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public JSONObject m58101e(Context context) {
        try {
            JSONObject jSONObjectM58094p = m58094p(context);
            if (jSONObjectM58094p == null) {
                return null;
            }
            if (jSONObjectM58094p.length() > 0) {
                return jSONObjectM58094p;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    private JSONObject m58095q(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (m58091a(context, f54202l)) {
                jSONObject.put("0", 1);
            }
            if (m58091a(context, f54203m)) {
                jSONObject.put("1", 1);
            }
            if (m58091a(context, f54204n)) {
                jSONObject.put("2", 1);
            }
            if (m58091a(context, f54205o)) {
                jSONObject.put("3", 1);
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public JSONObject m58102f(Context context) {
        try {
            JSONObject jSONObjectM58095q = m58095q(context);
            if (jSONObjectM58095q == null) {
                return null;
            }
            if (jSONObjectM58095q.length() > 0) {
                return jSONObjectM58095q;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    private JSONObject m58096r(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (m58091a(context, f54206p)) {
                jSONObject.put("0", 1);
            }
            if (m58091a(context, f54207q)) {
                jSONObject.put("1", 1);
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public JSONObject m58103g(Context context) {
        try {
            JSONObject jSONObjectM58096r = m58096r(context);
            if (jSONObjectM58096r == null) {
                return null;
            }
            if (jSONObjectM58096r.length() > 0) {
                return jSONObjectM58096r;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m58090a(Context context, List<String> list) {
        if (list == null) {
            return null;
        }
        try {
            if (list.size() <= 0) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            for (int i = 0; i < list.size(); i++) {
                if (m58091a(context, list.get(i))) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(i);
                    jSONObject.put(sb.toString(), 1);
                }
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public JSONObject m58104h(Context context) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(f54208r);
            arrayList.add(f54209s);
            JSONObject jSONObjectM58090a = m58090a(context, arrayList);
            if (jSONObjectM58090a == null) {
                return null;
            }
            if (jSONObjectM58090a.length() > 0) {
                return jSONObjectM58090a;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public JSONObject m58105i(Context context) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(f54212v);
            arrayList.add(f54213w);
            arrayList.add(f54189J);
            arrayList.add(f54190K);
            JSONObject jSONObjectM58090a = m58090a(context, arrayList);
            if (jSONObjectM58090a == null) {
                return null;
            }
            if (jSONObjectM58090a.length() > 0) {
                return jSONObjectM58090a;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public JSONObject m58106j(Context context) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(f54214x);
            arrayList.add(f54215y);
            arrayList.add(f54186G);
            arrayList.add(f54187H);
            arrayList.add(f54188I);
            JSONObject jSONObjectM58090a = m58090a(context, arrayList);
            if (jSONObjectM58090a == null) {
                return null;
            }
            if (jSONObjectM58090a.length() > 0) {
                return jSONObjectM58090a;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public JSONObject m58107k(Context context) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(f54216z);
            arrayList.add(f54180A);
            JSONObject jSONObjectM58090a = m58090a(context, arrayList);
            if (jSONObjectM58090a == null) {
                return null;
            }
            if (jSONObjectM58090a.length() > 0) {
                return jSONObjectM58090a;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public JSONObject m58108l(Context context) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(f54181B);
            arrayList.add(f54182C);
            arrayList.add(f54183D);
            arrayList.add(f54184E);
            arrayList.add(f54185F);
            JSONObject jSONObjectM58090a = m58090a(context, arrayList);
            if (jSONObjectM58090a == null) {
                return null;
            }
            if (jSONObjectM58090a.length() > 0) {
                return jSONObjectM58090a;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m58089a() {
        try {
            StringBuilder sb = new StringBuilder();
            String[] strArr = {"/data/dalvik-cache/xposed_XResourcesSuperClass.dex", "data/dalvik-cache/xposed_XTypedArraySuperClass.dex", "/system/bin/androVM-prop", "/system/bin/nemuVM-prop", "/system/bin/ldmountsf", "/system/bin/noxspeedup", "/system/bin/nox-vbox-sf", "/system/bin/nox-prop", "/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd", "/system/bin/ttVM-prop", "/system/bin/3btrans", "/system/bin/droid4x-prop", "/ueventd.nox.rc", "/init.nox.rc"};
            for (int i = 0; i < 20; i++) {
                if (new File(strArr[i]).exists()) {
                    sb.append("1");
                } else {
                    sb.append("0");
                }
            }
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: m */
    public JSONObject m58109m(Context context) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(f54210t);
            arrayList.add(f54211u);
            JSONObject jSONObjectM58090a = m58090a(context, arrayList);
            if (jSONObjectM58090a == null) {
                return null;
            }
            if (jSONObjectM58090a.length() > 0) {
                return jSONObjectM58090a;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
