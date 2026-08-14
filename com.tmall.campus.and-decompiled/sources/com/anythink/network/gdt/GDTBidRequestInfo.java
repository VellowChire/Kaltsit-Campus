package com.anythink.network.gdt;

import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBidRequestInfo;
import com.p1274qq.p1275e.comm.managers.GDTAdSdk;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class GDTBidRequestInfo extends ATBidRequestInfo {

    /* JADX INFO: renamed from: a */
    String f19464a;

    /* JADX INFO: renamed from: b */
    JSONObject f19465b = new JSONObject();

    public GDTBidRequestInfo(Map<String, Object> map, Map<String, Object> map2) {
        try {
            String string = map.get("app_id").toString();
            String string2 = map.get("unit_id").toString();
            HashMap map3 = new HashMap();
            GDTATInitManager.getInstance().m16234b(map3, map);
            this.f19464a = GDTAdSdk.getGDTAdManger().getBuyerId(map3);
            this.f19465b.put("app_id", string);
            this.f19465b.put("unit_id", string2);
            this.f19465b.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.BUYERUID, this.f19464a);
            this.f19465b.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.SDK_INFO, GDTAdSdk.getGDTAdManger().getSDKInfo(string2));
        } catch (Throwable unused) {
        }
    }

    public boolean isValid() {
        return !TextUtils.isEmpty(this.f19464a);
    }

    @Override // com.anythink.core.api.ATBidRequestInfo
    public JSONObject toRequestJSONObject() {
        return this.f19465b;
    }
}
