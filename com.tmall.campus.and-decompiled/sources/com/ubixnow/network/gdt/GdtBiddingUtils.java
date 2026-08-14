package com.ubixnow.network.gdt;

import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o00O00O;
import com.ubixnow.ooooo.oO00o00O;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class GdtBiddingUtils {
    public static HashMap<String, Object> getFailInfo(o00O00 o00o00) {
        HashMap<String, Object> map = new HashMap<>();
        try {
            if (o00o00.OooO00o) {
                map.put("winPrice", Integer.valueOf((int) o00o00.OooO0O0));
                map.put("lossReason", 1);
                map.put("adnId", "2");
            } else {
                map.put("winPrice", Integer.valueOf((int) o00o00.OooO0Oo.OooO00o));
                map.put("lossReason", 1);
                int i = o00o00.OooO0Oo.OooO0O0;
                if (i == 5) {
                    map.put("adnId", "3");
                } else if (i != 2) {
                    map.put("adnId", "2");
                } else {
                    map.put("adnId", "1");
                }
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
        oO00o00O.OooO00o(o00O00O.OooO00o, "优量汇失败上报信息：" + map.toString());
        return map;
    }

    public static HashMap<String, Object> getSuccMap(o00O00 o00o00) {
        HashMap<String, Object> map = new HashMap<>();
        if (o00o00 != null) {
            try {
                long j = o00o00.OooO0o0.OooO00o;
                if (j > 0) {
                    map.put("highestLossPrice", Integer.valueOf((int) j));
                } else {
                    map.put("highestLossPrice", Integer.valueOf((int) o00o00.OooO0Oo.OooO00o));
                }
                map.put("expectCostPrice", Integer.valueOf((int) o00o00.OooO0Oo.OooO00o));
            } catch (Exception e) {
                oO00o00O.OooO00o(e);
            }
        }
        oO00o00O.OooO00o(o00O00O.OooO00o, "优量汇成功价格回传价格：" + map.toString());
        return map;
    }
}
