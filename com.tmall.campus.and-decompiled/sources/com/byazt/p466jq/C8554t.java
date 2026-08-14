package com.byazt.p466jq;

import android.text.TextUtils;
import com.byazt.hel.C8118t;
import com.byazt.p505ln.C8831vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p720vi.AbstractC10337dt;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.HashMap;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.jq.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 181, 15})
public final class C8554t extends AbstractC8555vf {

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8553a f37708vf;

    @Override // com.byazt.p466jq.AbstractC8555vf
    /* JADX INFO: renamed from: vf */
    public String mo39441vf() {
        return "net";
    }

    /* JADX INFO: renamed from: vf */
    public static String m39439vf(AbstractC10337dt abstractC10337dt, String str) {
        Map map;
        InterfaceC8553a interfaceC8553aM36501vf = C8118t.m36501vf("net");
        if (interfaceC8553aM36501vf == null || (map = (Map) interfaceC8553aM36501vf.call(1, str)) == null) {
            return str;
        }
        String str2 = (String) map.get("url");
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        Map map2 = (Map) map.get(ProtocolConst.VAL_POSITION_HEADER);
        if (map2 != null) {
            for (String str3 : map2.keySet()) {
                abstractC10337dt.m50504a(str3, (String) map2.get(str3));
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: vf */
    public static void m39440vf(JSONObject jSONObject, int i) {
        try {
            InterfaceC8553a interfaceC8553aM36501vf = C8118t.m36501vf("net");
            if (interfaceC8553aM36501vf == null) {
                return;
            }
            String string = C8831vf.m41166vf(jSONObject.toString()).toString();
            HashMap map = new HashMap();
            map.put(AgooConstants.MESSAGE_BODY, string);
            map.put("type", Integer.valueOf(i));
            interfaceC8553aM36501vf.call(2, map);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m39438a(JSONObject jSONObject, int i) {
        try {
            InterfaceC8553a interfaceC8553aM36501vf = C8118t.m36501vf("net");
            if (interfaceC8553aM36501vf != null && jSONObject != null) {
                String string = C8831vf.m41166vf(jSONObject.toString()).toString();
                HashMap map = new HashMap();
                map.put(AgooConstants.MESSAGE_BODY, string);
                map.put("type", Integer.valueOf(i));
                interfaceC8553aM36501vf.call(3, map);
            }
        } catch (Throwable unused) {
        }
    }
}
