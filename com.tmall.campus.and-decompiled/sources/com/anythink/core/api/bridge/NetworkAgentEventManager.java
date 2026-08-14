package com.anythink.core.api.bridge;

import com.anythink.core.api.ATAdConst;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5191e;
import com.anythink.core.common.p202v.C5202p;
import java.util.Map;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes2.dex */
public class NetworkAgentEventManager {
    public static final int NETWORK_AGENT_EVENT_TYPE_ADMOB_INIT = 10001;
    public static final int NETWORK_AGENT_EVENT_TYPE_GM_INIT = 10002;
    public static final int NETWORK_AGENT_EVENT_TYPE_PG_INIT = 10003;

    public static void handNetworkAgentEvent(int i, int i2, Map<String, Object> map) {
        try {
            if (i != 2) {
                if (i == 15 || i == 46 || i == 92) {
                    if (i2 == 10002 || i2 == 10003) {
                        C5191e.m14450a().m14452a(i, map);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i2 != 10001 || map == null) {
                return;
            }
            long jM14661b = C5202p.m14661b(map, "init_st");
            long jM14661b2 = C5202p.m14661b(map, "init_et");
            long jM14661b3 = C5202p.m14661b(map, "token_st");
            long jM14661b4 = C5202p.m14661b(map, "token_et");
            C5160f.m14154a(C5202p.m14646a(map, ATAdConst.NETWORK_REQUEST_PARAMS_KEY.FORMAT, BiddingConst.ADN_ID.OTHER), C5202p.m14646a(map, "admob_init_adsource_id", ""), C5202p.m14646a(map, "admob_token_adsource_id", ""), C5202p.m14642a(map, "admob_init_mode", 0), jM14661b, jM14661b2, jM14661b3, jM14661b4, (jM14661b <= 0 || jM14661b2 <= 0 || jM14661b3 <= 0 || jM14661b4 <= 0 || jM14661b <= jM14661b3) ? -1L : jM14661b2 - jM14661b3);
        } catch (Throwable unused) {
        }
    }
}
