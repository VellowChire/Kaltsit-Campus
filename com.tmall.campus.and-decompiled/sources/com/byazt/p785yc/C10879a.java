package com.byazt.p785yc;

import com.amap.api.services.core.AMapException;
import com.byazt.dxk.C7579a;
import com.byazt.p276bd.C7161vf;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xjd.C10737t;
import com.bytedance.pangle.log.ZeusLogger;
import com.ubixnow.ooooo.o0O0o;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yc.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_SERVICE_ILLEGAL_REQUEST, 63})
public class C10879a {
    /* JADX INFO: renamed from: vf */
    public static boolean m53075vf(String str, boolean z, boolean z2, String str2, int i, int i2) {
        int i3;
        int i4;
        int i5;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            new C10880vf(new C7161vf().m29298vf(str)).m53080vf(z, z2);
            if (i2 == 0) {
                return true;
            }
            if (i2 == 1) {
                i5 = C7579a.vf.f32226vf;
            } else if (i2 == 2) {
                i5 = C7579a.vf.f32199a;
            } else {
                i4 = 0;
                String str3 = "rmSo:" + z2 + " rmDex:" + z;
                ZeusLogger.m55328d(ZeusLogger.TAG, "[shootsTag]".concat(String.valueOf(str3)));
                m53074vf(i4, str2, i, System.currentTimeMillis() - jCurrentTimeMillis, (Throwable) null, str3);
                return true;
            }
            i4 = i5;
            String str32 = "rmSo:" + z2 + " rmDex:" + z;
            ZeusLogger.m55328d(ZeusLogger.TAG, "[shootsTag]".concat(String.valueOf(str32)));
            m53074vf(i4, str2, i, System.currentTimeMillis() - jCurrentTimeMillis, (Throwable) null, str32);
            return true;
        } catch (Throwable th) {
            try {
                ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "rmEntries failed. zipFile:" + str + " rmDex:" + z + " rmSO:" + z2, th);
                if (i2 != 0) {
                    if (i2 == 1) {
                        i3 = C7579a.vf.f32223t;
                    } else {
                        i3 = i2 == 2 ? C7579a.vf.f32203dt : 0;
                    }
                    String str4 = "rmSo:" + z2 + " rmDex:" + z;
                    ZeusLogger.m55328d(ZeusLogger.TAG, "[shootsTag]".concat(String.valueOf(str4)));
                    m53074vf(i3, str2, i, System.currentTimeMillis() - jCurrentTimeMillis, th, str4);
                }
                return false;
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m53074vf(int i, String str, int i2, long j, Throwable th, String str2) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.putOpt(o0O0o.o000o000, C10737t.m52735vf(Integer.valueOf(i)));
            jSONObject.putOpt("plugin_package_name", C10737t.m52735vf(str));
            jSONObject.putOpt("version_code", C10737t.m52735vf(Integer.valueOf(i2)));
            jSONObject3.putOpt("duration", Integer.valueOf(C10737t.m52734a(Long.valueOf(j))));
            jSONObject2.putOpt("message", str2 + C10737t.m52736vf(th));
        } catch (JSONException e) {
            C7565w.m32366vf(e);
        }
        C7579a.m32427vf().m32429vf(C7579a.f32188fo, jSONObject, jSONObject3, jSONObject2);
    }
}
