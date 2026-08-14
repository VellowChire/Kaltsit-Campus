package com.byazt.p551nt;

import android.text.TextUtils;
import android.util.Base64;
import com.anythink.core.common.p157m.C4902f;
import com.byazt.p291bw.C7302t;
import com.byazt.p420hs.C8157vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.weex_framework.MUSAppMonitor;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import java.util.Map;
import javax.crypto.Cipher;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nt.lg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, 68})
public class C9235lg {
    /* JADX INFO: renamed from: vf */
    public static boolean m43543vf() {
        Map<String, Object> mapM36902pw = C8157vf.m36867l().m36902pw();
        Map<String, Object> mapM36880e = C8157vf.m36867l().m36880e();
        if (mapM36902pw != null) {
            try {
                if (mapM36902pw.get("eefo") instanceof Boolean) {
                    return ((Boolean) mapM36902pw.get("eefo")).booleanValue();
                }
            } catch (Throwable unused) {
                return false;
            }
        }
        if (mapM36880e == null || !(mapM36880e.get("eefo") instanceof Boolean)) {
            return false;
        }
        return ((Boolean) mapM36880e.get("eefo")).booleanValue();
    }

    /* JADX INFO: renamed from: vf */
    public static String m43541vf(C7302t c7302t) {
        if (c7302t == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MediationConstant.EXTRA_ADN_NAME, c7302t.m30571g());
            jSONObject.put("custom_adn_name", c7302t.m30569fo());
            jSONObject.put("slot_id", c7302t.m30597z());
            jSONObject.put("level_tag", c7302t.m30582lg());
            jSONObject.put("ecpm", c7302t.m30578ju());
            jSONObject.put("bidding_type", c7302t.m30586qa());
            jSONObject.put(MUSAppMonitor.ERROR_MSG, c7302t.m30566cz());
            jSONObject.put("request_id", c7302t.m30577jq());
            jSONObject.put("ad_rit_type", c7302t.m30563a());
            jSONObject.put("ad_sub_rit_type", c7302t.m30587t());
            jSONObject.put("segment_id", c7302t.m30567dt());
            jSONObject.put(C4902f.f15107J, c7302t.m30584mj());
            jSONObject.put("channel", c7302t.m30575i());
            jSONObject.put("sub_channel", c7302t.m30593w());
            jSONObject.put("scenario_id", c7302t.m30595y());
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        String string = jSONObject.toString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            String strM43540vf = m43540vf(16);
            String strM43539a = m43539a(string, strM43540vf);
            String strM43542vf = m43542vf(strM43540vf, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA7aAsZzOAmVVuIl0EZtpY\nPkJGdr82VIOzPBDYNEOBK0tfk/oSWyY8yZDpeYuhNuSPySmhaN8Apn3HGfL1Eq6t\nSE3OdAovRJjnilU/5ugSM/nr5yMy6WRvJUskvQ9F3PF9MLez8ZJxVDb4tgUXjq2S\n1QKSP+NwAKdY+P/H8SD5evamqCpvzO1IwpqznNI2HGAo/Kdm5OQ+Yq47A31dDUSH\nVF/TTzTfae8j6lanqgz9DmFs+kqoy253aXlz8H0z8J3VpmOGvnOUiS00Hg5SILV0\nsoXtS9JKK/V3gXmbXWyFvZhuIvLqk3C8AdyZuDdy1GAI3GjI4wjtiMd11zSTECrV\ntQIDAQAB");
            return String.format("%04d", Integer.valueOf(strM43542vf.length())) + strM43542vf + strM43539a;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m43542vf(String str, String str2) {
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str2, 0)));
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
            cipher.init(1, publicKeyGeneratePublic);
            return Base64.encodeToString(cipher.doFinal(str.getBytes(StandardCharsets.UTF_8)), 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m43539a(String str, String str2) {
        try {
            return C9246vf.m43611vf(str.getBytes(StandardCharsets.UTF_8), str2);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m43540vf(int i) {
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        for (int i2 = 0; i2 < i; i2++) {
            int iNextInt = secureRandom.nextInt(3);
            if (iNextInt == 0) {
                sb.append(secureRandom.nextInt(10));
            } else if (iNextInt == 1) {
                sb.append((char) (secureRandom.nextInt(25) + 65));
            } else if (iNextInt == 2) {
                sb.append((char) (secureRandom.nextInt(25) + 97));
            }
        }
        return sb.toString();
    }
}
