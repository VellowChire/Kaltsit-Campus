package com.byazt.p817zn;

import android.util.SparseArray;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7112t;
import com.byazt.p364fe.C7762a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xjb.C10735vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zn.yz */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 434})
public class C11149yz {
    /* JADX INFO: renamed from: vf */
    public static C7762a m54701vf(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            C7762a.vf vfVar = new C7762a.vf(str2);
            vfVar.m34137vf(jSONObject.optString("mAdId", ""));
            vfVar.m34120a(jSONObject.optString("mCreativeId", ""));
            vfVar.m34132t(jSONObject.optString("mExt", ""));
            vfVar.m34123dt(jSONObject.optString("mCodeId", ""));
            vfVar.m34126g(jSONObject.optString("mUserData"));
            vfVar.m34139vf(jSONObject.optBoolean("mIsAutoPlay", true));
            int iOptInt = jSONObject.optInt("mImgAcceptedWidth", 640);
            vfVar.m34119a(jSONObject.optInt("mImgAcceptedHeight", 320));
            vfVar.m34135vf(iOptInt);
            double dOptDouble = jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
            double dOptDouble2 = jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
            vfVar.m34118a(Double.valueOf(dOptDouble).floatValue());
            vfVar.m34134vf(Double.valueOf(dOptDouble2).floatValue());
            vfVar.m34121a(jSONObject.optBoolean("mSupportDeepLink", true));
            vfVar.m34131t(jSONObject.optInt("mAdCount", 1));
            vfVar.m34128i(jSONObject.optString("mMediaExtra", ""));
            vfVar.m34143w(jSONObject.optString("mUserID", ""));
            vfVar.m34122dt(jSONObject.optInt("mOrientation", 2));
            vfVar.m34129mj(jSONObject.optInt("mAdType", 0));
            vfVar.m34127i(jSONObject.optInt("mNativeAdType"));
            vfVar.m34140vf(C11136po.m54503h(jSONObject.optString("mExternalABVid", "")));
            vfVar.m34142w(jSONObject.optInt("mAdLoadSeq", 0));
            vfVar.m34130mj(jSONObject.optString("mPrimeRit", ""));
            vfVar.m34145y(jSONObject.optString("mBidAdm"));
            vfVar.m34144y(jSONObject.optInt("mRewardAmount", 0));
            vfVar.m34125fo(jSONObject.optString("mRewardName", ""));
            return vfVar.m34141vf();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m54703vf(C7762a c7762a, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mAdId", c7762a.mo28827vf());
            jSONObject.put("mCreativeId", c7762a.mo28806a());
            jSONObject.put("mExt", c7762a.mo28825t());
            jSONObject.put("mCodeId", str);
            jSONObject.put("mUserData", c7762a.mo28808cp());
            jSONObject.put("mIsAutoPlay", c7762a.mo28815i());
            jSONObject.put("mImgAcceptedWidth", c7762a.mo28828w());
            jSONObject.put("mImgAcceptedHeight", c7762a.mo28820mj());
            jSONObject.put("mExpressViewAcceptedWidth", c7762a.mo28830y());
            jSONObject.put("mExpressViewAcceptedHeight", c7762a.mo28813g());
            jSONObject.put("mSupportDeepLink", c7762a.mo28812fo());
            jSONObject.put("mSupportRenderControl", c7762a.mo28831z());
            if (C9414td.f41929dt >= 5900) {
                jSONObject.put("mSupportIconStyle", c7762a.mo28829ww());
            }
            jSONObject.put("mAdCount", c7762a.mo28818l());
            jSONObject.put("mMediaExtra", c7762a.mo28817ju());
            jSONObject.put("mUserID", c7762a.mo28814h());
            jSONObject.put("mOrientation", c7762a.mo28819lg());
            jSONObject.put("mAdType", c7762a.mo28807c());
            jSONObject.put("mNativeAdType", c7762a.mo28824qa());
            jSONObject.put("mExternalABVid", C11136po.m54559vf(c7762a.mo28809cz()));
            jSONObject.put("mAdLoadSeq", c7762a.mo28816jq());
            jSONObject.put("mPrimeRit", c7762a.mo28826tn());
            jSONObject.put("mBidAdm", c7762a.mo28821ot());
            jSONObject.put("mRewardAmount", c7762a.mo28823pw());
            jSONObject.put("mRewardName", c7762a.mo28811e());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m54702vf(C7762a c7762a) {
        return m54703vf(c7762a, c7762a.mo28810dt());
    }

    /* JADX INFO: renamed from: vf */
    public static C7762a m54700vf(int i, String str, float f, float f2, C7088k c7088k) {
        return m54697vf(c7088k == null ? null : c7088k.m28184el()).m34123dt(str).m34129mj(i).m34118a(f2).m34134vf(f).m34141vf();
    }

    /* JADX INFO: renamed from: vf */
    public static C7762a m54699vf(int i, String str) {
        return m54697vf(str).m34129mj(i).m34141vf();
    }

    /* JADX INFO: renamed from: vf */
    public static C7762a m54698vf(int i, PluginValueSet pluginValueSet) {
        C7762a c7762a = new C7762a(pluginValueSet != null ? pluginValueSet.sparseArray() : new SparseArray<>(), C10735vf.m52725a());
        C7762a.vf vfVar = new C7762a.vf(c7762a);
        float fMo28830y = c7762a.mo28830y();
        float fMo28813g = c7762a.mo28813g();
        if (fMo28830y <= 0.0f) {
            fMo28830y = C11112ab.m54235dt(C9390c.getContext(), c7762a.mo28828w());
            fMo28813g = C11112ab.m54235dt(C9390c.getContext(), c7762a.mo28820mj());
        }
        if (fMo28830y > 0.0f || fMo28813g > 0.0f) {
            int iM54235dt = C11112ab.m54235dt(C9390c.getContext(), C11112ab.m54244i(C9390c.getContext()));
            int iM54235dt2 = C11112ab.m54235dt(C9390c.getContext(), C11112ab.m54234dt(C9390c.getContext()));
            int iMax = Math.max(iM54235dt, iM54235dt2);
            int iMin = Math.min(iM54235dt, iM54235dt2);
            if (fMo28830y > fMo28813g) {
                if (iM54235dt2 > 0 && fMo28830y > ((double) iMax) * 1.3d) {
                    fMo28830y = iMax;
                    fMo28813g = iMin;
                }
            } else if (iM54235dt > 0 && fMo28813g > ((double) iMax) * 1.3d) {
                fMo28830y = iMin;
                fMo28813g = iMax;
            }
        }
        vfVar.m34134vf(fMo28830y).m34118a(fMo28813g);
        return new C7112t(m54694a(vfVar.m34141vf()).m34129mj(i).m34141vf());
    }

    /* JADX INFO: renamed from: a */
    public static final C7762a.vf m54694a(C7762a c7762a) {
        return new C7762a.vf(c7762a);
    }

    /* JADX INFO: renamed from: vf */
    private static final C7762a.vf m54697vf(String str) {
        return new C7762a.vf(str).m34131t(1).m34119a(320).m34135vf(640).m34121a(true).m34143w("defaultUser").m34122dt(2).m34139vf(true);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54704vf(JSONObject jSONObject, String str, boolean z) {
        if (jSONObject.has(str)) {
            return jSONObject.optBoolean(str, z);
        }
        return ((Boolean) C9390c.m44357a().m52406vf(str, Boolean.valueOf(z))).booleanValue();
    }

    /* JADX INFO: renamed from: vf */
    public static long m54696vf(JSONObject jSONObject, String str, long j) {
        if (jSONObject.has(str)) {
            return jSONObject.optLong(str, j);
        }
        return ((Long) C9390c.m44357a().m52406vf(str, Long.valueOf(j))).longValue();
    }

    /* JADX INFO: renamed from: vf */
    public static int m54695vf(JSONObject jSONObject, String str, int i) {
        if (jSONObject.has(str)) {
            return jSONObject.optInt(str, i);
        }
        return ((Integer) C9390c.m44357a().m52406vf(str, Integer.valueOf(i))).intValue();
    }
}
