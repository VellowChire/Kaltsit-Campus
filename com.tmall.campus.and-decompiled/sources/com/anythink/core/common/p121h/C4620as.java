package com.anythink.core.common.p121h;

import android.text.TextUtils;
import com.anythink.core.api.ATSDKUtils;
import com.anythink.core.api.BaseAd;
import com.anythink.core.common.p119f.C4594s;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.p212d.p214b.C5255e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.as */
/* JADX INFO: loaded from: classes2.dex */
public class C4620as {

    /* JADX INFO: renamed from: a */
    private final String f12600a = C4620as.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private String f12601b;

    /* JADX INFO: renamed from: c */
    private List<C4655c> f12602c;

    /* JADX INFO: renamed from: d */
    private boolean f12603d;

    /* JADX INFO: renamed from: e */
    private boolean f12604e;

    /* JADX INFO: renamed from: a */
    public final synchronized void m9084a(String str, List<C4655c> list) {
        boolean z;
        if (TextUtils.equals(this.f12601b, str) && this.f12604e) {
            return;
        }
        this.f12601b = str;
        if (list == null || list.size() <= 0) {
            z = false;
        } else {
            for (int i = 0; i < list.size(); i++) {
                C4652bx unitGroupInfo = list.get(i).m9859e().getUnitGroupInfo();
                if (unitGroupInfo.m9795n() == 8 && unitGroupInfo.m9716bd() && unitGroupInfo.m9719bg() == 1) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        this.f12603d = z;
        if (z) {
            this.f12602c = list;
            this.f12604e = false;
        } else {
            this.f12602c = null;
            this.f12604e = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m9083a(String str, String str2, String str3) {
        List<C4655c> list;
        Map<String, Object> networkInfoMap;
        Object obj;
        if (TextUtils.equals(this.f12601b, str2) && this.f12603d && !this.f12604e && (list = this.f12602c) != null && list.size() > 0) {
            this.f12604e = true;
            try {
                ArrayList arrayList = new ArrayList();
                Collections.sort(this.f12602c);
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                int i = 0;
                double dM9082a = 0.0d;
                String strM9534aQ = "";
                for (int i2 = 0; i2 < this.f12602c.size(); i2++) {
                    C4655c c4655c = this.f12602c.get(i2);
                    if (c4655c.m9859e() != null && c4655c.m9859e().getUnitGroupInfo() != null) {
                        C4652bx unitGroupInfo = c4655c.m9859e().getUnitGroupInfo();
                        if (TextUtils.equals(str3, unitGroupInfo.m9576G())) {
                            strM9534aQ = c4655c.m9863i().m9534aQ();
                            jSONObject.put("nw_firm_id", unitGroupInfo.m9795n());
                            jSONObject.put(C5255e.a.f18114h, m9082a(unitGroupInfo.m9584K()));
                            BaseAd baseAdM9860f = c4655c.m9860f();
                            if (baseAdM9860f != null) {
                                jSONObject.put("advertiser_name", baseAdM9860f.getAdvertiserName());
                                jSONObject.put("title", baseAdM9860f.getTitle());
                                jSONObject.put("image_url", baseAdM9860f.getMainImageUrl());
                                jSONObject.put("desc", baseAdM9860f.getDescriptionText());
                                jSONObject.put(C4594s.a.f12185b, baseAdM9860f.getVideoUrl());
                            }
                            i = i2;
                        }
                    }
                    if (i2 >= i && c4655c.m9859e() != null && c4655c.m9859e().getUnitGroupInfo() != null) {
                        C4652bx unitGroupInfo2 = c4655c.m9859e().getUnitGroupInfo();
                        if (c4655c.m9860f() != null) {
                            networkInfoMap = c4655c.m9860f().getNetworkInfoMap();
                        } else {
                            networkInfoMap = c4655c.m9859e().getNetworkInfoMap();
                        }
                        String networkPlacementId = c4655c.m9859e().getNetworkPlacementId();
                        if (unitGroupInfo2.m9795n() == 8) {
                            if (dM9082a == 0.0d) {
                                dM9082a = m9082a(unitGroupInfo2.m9584K());
                            }
                            if (!TextUtils.isEmpty(networkPlacementId)) {
                                String string = "";
                                if (networkInfoMap != null && (obj = networkInfoMap.get("request_id")) != null) {
                                    string = obj.toString();
                                }
                                jSONObject2.put(networkPlacementId, string + SymbolExpUtil.SYMBOL_COMMA + String.valueOf(c4655c.m9858d() - c4655c.m9863i().m10200ab()) + SymbolExpUtil.SYMBOL_COMMA + m9082a(unitGroupInfo2.m9584K()));
                            }
                        } else if (!arrayList.contains(Integer.valueOf(unitGroupInfo2.m9795n()))) {
                            arrayList.add(Integer.valueOf(unitGroupInfo2.m9795n()));
                            StringBuilder sb = new StringBuilder();
                            sb.append(unitGroupInfo2.m9795n());
                            jSONObject3.put(sb.toString(), m9082a(unitGroupInfo2.m9584K()));
                        }
                    }
                }
                C5160f.m14153a(str, str2, strM9534aQ, dM9082a, jSONObject2.toString(), jSONObject.toString(), jSONObject3.toString());
                this.f12602c = null;
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static double m9082a(double d) {
        return ATSDKUtils.getUsdChangeToRmbRate() > 0.0d ? d * ATSDKUtils.getUsdChangeToRmbRate() : d;
    }
}
