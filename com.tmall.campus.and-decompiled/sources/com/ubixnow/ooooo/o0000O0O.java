package com.ubixnow.ooooo;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p071l.C3722b;
import com.ubixnow.core.api.UMNAdConfig;
import com.ubixnow.core.api.UMNConfigUserInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: UMNMessage.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0000O0O {
    public static String OooO00o = "";
    public static String OooO0O0 = "";
    public static UMNConfigUserInfo OooO0o0;
    public static List<String> OooO0OO = new ArrayList();
    public static List<String> OooO0Oo = new ArrayList();
    public static String OooO0o = "";
    public static String OooO0oO = "";

    public static void OooO00o(UMNAdConfig uMNAdConfig) {
        try {
            String str = uMNAdConfig.appId;
            if (str != null) {
                OooO00o = str;
            }
            if (TextUtils.isEmpty(OooO0O0)) {
                OooO0O0 = UUID.randomUUID().toString().replace("-", "");
            }
            UMNConfigUserInfo uMNConfigUserInfo = uMNAdConfig.configUserInfo;
            if (uMNConfigUserInfo != null) {
                OooO0o0 = uMNConfigUserInfo;
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0O0("---pub_init_parameter", "setAge:" + OooO0o0.getAge() + "\nsetUserId:" + OooO0o0.getUserId() + "\nsetChannel:" + OooO0o0.getChannel() + "\nsetSubChannel:" + OooO0o0.getSubChannel() + "\nisSubScriber:" + OooO0o0.getSubScriber() + "\nsetPubSegmentId:" + OooO0o0.getPubSegmentId() + "\nsetGender:" + OooO0o0.getGender() + "\nsetCustomUserInfo:" + OooO0o0.getCustomUserInfo());
                }
            }
            HashMap<String, String> map = uMNAdConfig.extraMap;
            if (map != null) {
                if (!TextUtils.isEmpty(map.get(C3722b.f5206b))) {
                    OooO0o = uMNAdConfig.extraMap.get(C3722b.f5206b);
                }
                if (!TextUtils.isEmpty(uMNAdConfig.extraMap.get("sensor_enabled"))) {
                    OooO0oO = uMNAdConfig.extraMap.get("sensor_enabled");
                }
            }
            if (oO00o00O.OooO00o) {
                oO00o00O.OooO0O0("---pub_init_parameter", "setDebug:" + uMNAdConfig.isDebug);
                oO00o00O.OooO0O0("---pub_init_parameter", "setExtraMap:" + uMNAdConfig.extraMap);
            }
            o000O0o.OooO00o();
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }
}
