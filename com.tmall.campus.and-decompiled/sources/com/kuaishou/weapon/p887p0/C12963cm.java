package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.kuaishou.weapon.p887p0.jni.Engine;
import com.kwad.sdk.p1147e.C15333b;
import java.net.InetAddress;
import java.net.UnknownHostException;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.cm */
/* JADX INFO: loaded from: classes5.dex */
public class C12963cm {

    /* JADX INFO: renamed from: a */
    private Context f54406a;

    public C12963cm(Context context) {
        this.f54406a = context;
    }

    /* JADX INFO: renamed from: a */
    public String m58429a(String str) {
        JSONObject jSONObjectM58402a;
        JSONObject jSONObjectM58428a;
        try {
            C12961ck c12961ck = new C12961ck(str, C12959ci.f54372j);
            String strM58531a = C12987dj.m58531a(C12969cs.f54424a);
            String strM58430b = m58430b(strM58531a);
            if (TextUtils.isEmpty(strM58430b) || (jSONObjectM58402a = c12961ck.m58402a(this.f54406a)) == null) {
                return null;
            }
            String str2 = C12969cs.f54431h + "?" + C12970ct.m58450a(this.f54406a);
            if (C12969cs.m58448a() && C12969cs.f54424a.contains("api")) {
                str2 = "/api" + str2;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TbAuthConstants.f4322IP, strM58430b);
            jSONObject.put("host", strM58531a);
            jSONObject.put(FileProvider.ATTR_PATH, str2);
            String str3 = WeaponHI.cookieData;
            if (!TextUtils.isEmpty(str3) && str3.length() > 10) {
                jSONObject.put("cookie", str3);
            }
            jSONObject.put("head", jSONObjectM58402a);
            StringBuilder sb = new StringBuilder();
            sb.append("sdk=" + Build.VERSION.SDK_INT);
            jSONObject.put("parame", sb.toString());
            if (str.equals(C12959ci.f54371i) && (jSONObjectM58428a = m58428a()) != null) {
                jSONObject.put("sjd", jSONObjectM58428a);
            }
            return jSONObject.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m58428a() {
        try {
            System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            C12996h c12996hM58591a = C12996h.m58591a(this.f54406a, "re_po_rt");
            c12996hM58591a.m58613e("a1_p_s_p_s");
            c12996hM58591a.m58613e("a1_p_s_p_s_c_b");
            C12906aj c12906aj = new C12906aj(this.f54406a);
            jSONObject.put("0", c12906aj.m58081d());
            jSONObject.put("1", c12906aj.m58078a());
            jSONObject.put("2", c12906aj.m58080c());
            jSONObject.put("3", c12906aj.m58083f());
            jSONObject.put(AgooConstants.REPORT_NOT_ENCRYPT, c12906aj.m58082e());
            jSONObject.put("35", C12898ab.m58048b() ? 1 : 0);
            jSONObject.put("36", C12898ab.m58047a(this.f54406a) ? 1 : 0);
            Object objM58075a = C12905ai.m58075a(this.f54406a);
            if (objM58075a != null) {
                jSONObject.put("4", objM58075a);
            }
            c12996hM58591a.m58601b(C12981dd.f54541ac, 0);
            C12899ac c12899ac = new C12899ac();
            jSONObject.put("7", c12899ac.m58051a() ? 1 : 0);
            boolean zM58052a = c12899ac.m58052a(this.f54406a);
            jSONObject.put("8", zM58052a ? 1 : 0);
            if (zM58052a) {
                jSONObject.put("61", c12899ac.m58053b(this.f54406a));
            }
            jSONObject.put("10", c12899ac.m58056e(this.f54406a));
            jSONObject.put(AgooConstants.ACK_BODY_NULL, c12899ac.m58054c(this.f54406a));
            C12901ae c12901ae = new C12901ae();
            jSONObject.put("26", c12901ae.m58062a("cpuinfo") ? 1 : 0);
            jSONObject.put("27", c12901ae.m58062a("meminfo") ? 1 : 0);
            C12911ao c12911ao = new C12911ao();
            jSONObject.put("65", c12911ao.m58139d() ? 1 : 0);
            boolean zM58137b = c12911ao.m58137b();
            jSONObject.put("66", zM58137b ? 1 : 0);
            if (zM58137b) {
                jSONObject.put("67", c12911ao.m58136a() ? 1 : 0);
            }
            jSONObject.put("68", c12911ao.m58141f() ? 1 : 0);
            jSONObject.put("69", c12911ao.m58140e());
            jSONObject.put("101", c12911ao.m58138c() ? 1 : 0);
            jSONObject.put("102", c12911ao.m58142g() ? 1 : 0);
            jSONObject.put("99", new C12902af().m58066a());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("03007", C12943bt.m58351a(this.f54406a));
            jSONObject2.put("03014", C12929bf.m58231g(this.f54406a));
            jSONObject2.put("03020", C12943bt.m58352b(this.f54406a));
            jSONObject2.put("03030", C12928be.m58200d(this.f54406a));
            jSONObject.put("51", jSONObject2);
            jSONObject.put(BiddingConst.ADN_ID.VIVO, new C12910an().m58131d());
            jSONObject.put("60", C12898ab.m58049b(this.f54406a) ? 1 : 0);
            try {
                jSONObject.put("11028", WeaponHI.sKSSdkver);
                jSONObject.put("11301", C12929bf.m58223c(C15333b.m69903QY().mo69902QX()));
                jSONObject.put("11302", C12929bf.m58223c(C15333b.m69903QY().getSdkVersion()));
                jSONObject.put("11303", C12929bf.m58223c(C15333b.m69903QY().getAppId()));
                jSONObject.put("11002", Engine.soVersion);
            } catch (Throwable unused) {
            }
            return jSONObject;
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m58430b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String hostAddress = InetAddress.getByName(C12987dj.m58531a(str)).getHostAddress();
            try {
                if (!TextUtils.isEmpty(hostAddress)) {
                    if (hostAddress.contains(".")) {
                        return hostAddress;
                    }
                }
                return "";
            } catch (UnknownHostException unused) {
                return hostAddress;
            }
        } catch (UnknownHostException unused2) {
            return "";
        }
    }
}
