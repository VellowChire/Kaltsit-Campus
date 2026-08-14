package com.meishu.sdk.core.loader.cache;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.domain.SdkMonitor;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;

/* JADX INFO: renamed from: com.meishu.sdk.core.loader.cache.b */
/* JADX INFO: compiled from: CacheUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15977b {
    /* JADX INFO: renamed from: a */
    public void m71714a(Context context, C15976a c15976a, String str, long j, SdkMonitor sdkMonitor) {
        try {
            if (c15976a.f59908e) {
                String[] responUrl = c15976a.f59911h.getResponUrl();
                if (responUrl != null && responUrl.length > 0) {
                    for (String str2 : responUrl) {
                        if (!TextUtils.isEmpty(str2)) {
                            C16063a0.m71815a(context, C16088i0.m71902a(C16088i0.m71905a(C16088i0.m71906a(str2, str, c15976a.f59911h.getReq_id()), System.currentTimeMillis() - j)), new C16087i());
                        }
                    }
                }
                m71715a(c15976a.f59911h.getMonitorUrl(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getClickUrl(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getDn_active(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getDn_inst_start(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getDn_inst_succ(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getDn_start(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getDn_succ(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getErrorUrl(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getVideo_complete(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getVideo_mute(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getVideo_one_half(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getVideo_one_quarter(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getVideo_pause(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getVideo_replay(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getVideo_resume(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getVideo_start(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getVideo_three_quarter(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getVideo_unmute(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getDp_fail(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getDp_start(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getDp_succ(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getWx_fail(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getWx_start(), str, c15976a.f59911h);
                m71715a(c15976a.f59911h.getWx_succ(), str, c15976a.f59911h);
                return;
            }
            if (sdkMonitor == null || TextUtils.isEmpty(sdkMonitor.getReq())) {
                C16063a0.m71815a(context, C16088i0.m71902a(C16088i0.m71906a(c15976a.f59905b.getCache_req(), str, c15976a.f59911h.getReq_id())), new C16087i());
            } else {
                C16063a0.m71815a(context, C16088i0.m71902a(C16088i0.m71906a(m71713a(c15976a.f59905b, sdkMonitor.getReq()), str, c15976a.f59911h.getReq_id())), new C16087i());
            }
            if (sdkMonitor == null || TextUtils.isEmpty(sdkMonitor.getRsp())) {
                C16063a0.m71815a(context, C16088i0.m71902a(C16088i0.m71906a(c15976a.f59905b.getCache_rsp(), str, c15976a.f59911h.getReq_id())), new C16087i());
                C16063a0.m71815a(context, C16088i0.m71902a(C16088i0.m71905a(C16088i0.m71906a(c15976a.f59905b.getFinalRsp(), str, c15976a.f59911h.getReq_id()), System.currentTimeMillis() - j)), new C16087i());
            } else {
                String strM71713a = m71713a(c15976a.f59905b, sdkMonitor.getRsp().replace("__PRICE__", "ssp" + Base64.encodeToString(String.valueOf(c15976a.f59905b.getOriginEcpm() * 10).getBytes(), 2)).replace("__S__", c15976a.f59905b.get_s()));
                String strM71906a = C16088i0.m71906a(strM71713a.replace("__PST__", c15976a.f59905b.get_pst()), str, c15976a.f59911h.getReq_id());
                String strM71906a2 = C16088i0.m71906a(strM71713a, str, c15976a.f59911h.getReq_id());
                C16063a0.m71815a(context, C16088i0.m71902a(strM71906a), new C16087i());
                C16063a0.m71815a(context, C16088i0.m71902a(C16088i0.m71905a(strM71906a2, System.currentTimeMillis() - j)), new C16087i());
            }
            if (sdkMonitor == null || TextUtils.isEmpty(sdkMonitor.getImp())) {
                c15976a.f59905b.setImp(C16088i0.m71906a(c15976a.f59905b.getCache_imp(), str, c15976a.f59911h.getReq_id()));
            } else {
                c15976a.f59905b.setImp(C16088i0.m71906a(m71713a(c15976a.f59905b, sdkMonitor.getImp()).replace("__PRICE__", "ssp" + Base64.encodeToString(String.valueOf(c15976a.f59905b.getOriginEcpm() * 10).getBytes(), 2)).replace("__PRE__", "ssp" + Base64.encodeToString(String.valueOf(c15976a.f59905b.getEcpm() * 10).getBytes(), 2)), str, c15976a.f59911h.getReq_id()));
            }
            if (sdkMonitor == null || TextUtils.isEmpty(sdkMonitor.getClk())) {
                c15976a.f59905b.setClk(C16088i0.m71906a(c15976a.f59905b.getCache_clk(), str, c15976a.f59911h.getReq_id()));
            } else {
                c15976a.f59905b.setClk(C16088i0.m71906a(m71713a(c15976a.f59905b, C16088i0.m71906a(sdkMonitor.getClk().replace("__S__", c15976a.f59905b.get_s()).replace("__PST__", c15976a.f59905b.get_pst()).replace("__PRICE__", "ssp" + Base64.encodeToString(String.valueOf(c15976a.f59905b.getOriginEcpm() * 10).getBytes(), 2)).replace("__PRE__", "ssp" + Base64.encodeToString(String.valueOf(c15976a.f59905b.getEcpm() * 10).getBytes(), 2)), str, c15976a.f59911h.getReq_id())), str, c15976a.f59911h.getReq_id()));
            }
            if (sdkMonitor != null && !TextUtils.isEmpty(sdkMonitor.getErr())) {
                String strReplace = sdkMonitor.getErr().replace("__PRICE__", c15976a.f59905b.getOriginEcpm() + "").replace("__S__", c15976a.f59905b.get_s());
                if (TextUtils.isEmpty(c15976a.f59905b.get_err_pst())) {
                    strReplace = strReplace.replace("__PST__", c15976a.f59905b.get_err_pst());
                }
                c15976a.f59905b.setErr(C16088i0.m71906a(m71713a(c15976a.f59905b, strReplace), str, c15976a.f59911h.getReq_id()));
                return;
            }
            c15976a.f59905b.setErr(C16088i0.m71906a(c15976a.f59905b.getCache_err(), str, c15976a.f59911h.getReq_id()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m71715a(String[] strArr, String str, MeishuAdInfo meishuAdInfo) {
        String req_id = meishuAdInfo.getReq_id();
        if (strArr != null) {
            for (int i = 0; i < strArr.length; i++) {
                String str2 = strArr[i];
                if (!TextUtils.isEmpty(str2)) {
                    strArr[i] = C16088i0.m71906a(str2, str, req_id);
                }
            }
            meishuAdInfo.setClickUrl(strArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m71713a(SdkAdInfo sdkAdInfo, String str) {
        String[] strArr = {"__ACCEPT_ID__", "__STRATEGY_DEALID__", "__ACCEPT_APPID__", "__ACCEPT_PID__", "__SDK__", "__GROUP_ID__", "__P__", "__TIMEOUT__"};
        String[] strArr2 = new String[8];
        strArr2[0] = sdkAdInfo.getAccept_id() == null ? "" : sdkAdInfo.getAccept_id();
        strArr2[1] = sdkAdInfo.getStrategy_dealid() == null ? "" : sdkAdInfo.getStrategy_dealid();
        strArr2[2] = sdkAdInfo.getApp_id() == null ? "" : sdkAdInfo.getApp_id();
        strArr2[3] = sdkAdInfo.getPid() == null ? "" : sdkAdInfo.getPid();
        strArr2[4] = sdkAdInfo.getSdk() == null ? "" : sdkAdInfo.getSdk();
        strArr2[5] = sdkAdInfo.getGroup_id() != null ? sdkAdInfo.getGroup_id() : "";
        strArr2[6] = String.valueOf(sdkAdInfo.getPrice());
        strArr2[7] = String.valueOf(0);
        return TextUtils.replace(str, strArr, strArr2).toString();
    }
}
