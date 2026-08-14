package com.byazt.p567om;

import android.util.SparseArray;
import com.byazt.aka.C7006w;
import com.byazt.p364fe.C7763dt;
import com.byazt.p364fe.C7765vf;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p423hv.C8168a;
import com.byazt.p423hv.C8170vf;
import com.byazt.p540nf.InterfaceC9133dt;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9414td;
import com.byazt.p590po.C9508vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.C10161fo;
import com.byazt.vog.C10348a;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.om.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD, 73})
public class C9315i {
    /* JADX INFO: renamed from: vf */
    public static void m44013vf(C9289dt c9289dt) {
        C7765vf c7765vf = new C7765vf(C8157vf.m36867l().m36931xj().sparseArray());
        c9289dt.m43889vf(8475, C11189dt.m54924vf(m44010vf(c7765vf.m34181z())));
        c9289dt.m43889vf(8457, C11189dt.m54924vf(m44011vf(c7765vf.m34174lg())));
        c9289dt.m43889vf(1, Boolean.valueOf(C10348a.m50529vf().m50534mj()));
    }

    /* JADX INFO: renamed from: vf */
    public static void m44014vf(C9289dt c9289dt, C9289dt c9289dt2) {
        c9289dt.m43889vf(8424, C11189dt.m54924vf(c9289dt2.m43887a()));
    }

    /* JADX INFO: renamed from: vf */
    public static SparseArray<Object> m44011vf(C8170vf c8170vf) {
        if (c8170vf == null) {
            return null;
        }
        C9289dt c9289dtM43885vf = C9289dt.m43885vf();
        c9289dtM43885vf.m43889vf(8458, Boolean.valueOf(c8170vf.m37004i()));
        c9289dtM43885vf.m43889vf(8459, c8170vf.m37010z());
        c9289dtM43885vf.m43889vf(8460, c8170vf.m37007vf());
        c9289dtM43885vf.m43889vf(8461, Boolean.valueOf(c8170vf.m37000a()));
        c9289dtM43885vf.m43889vf(8310, new C9320y(c8170vf.m37006t()));
        c9289dtM43885vf.m43889vf(8462, c8170vf.m37001dt());
        c9289dtM43885vf.m43889vf(8463, c8170vf.m37008w());
        c9289dtM43885vf.m43889vf(8464, c8170vf.m37005mj());
        c9289dtM43885vf.m43889vf(8465, Boolean.valueOf(c8170vf.m37009y()));
        c9289dtM43885vf.m43889vf(8466, Boolean.valueOf(c8170vf.m37003g()));
        c9289dtM43885vf.m43889vf(8467, Boolean.valueOf(c8170vf.m37002fo()));
        return c9289dtM43885vf.m43887a();
    }

    /* JADX INFO: renamed from: vf */
    public static SparseArray<Object> m44010vf(C7763dt c7763dt) {
        C9289dt c9289dtM43885vf = C9289dt.m43885vf();
        if (c7763dt != null) {
            c9289dtM43885vf.m43889vf(8311, new vf(c7763dt.getMediationPrivacyConfig()));
            c9289dtM43885vf.m43889vf(8023, Boolean.valueOf(c7763dt.isCanUsePhoneState()));
            c9289dtM43885vf.m43889vf(8024, Boolean.valueOf(c7763dt.isCanUseLocation()));
            c9289dtM43885vf.m43889vf(8025, Boolean.valueOf(c7763dt.isCanUseWriteExternal()));
            c9289dtM43885vf.m43889vf(8026, Boolean.valueOf(c7763dt.alist()));
            c9289dtM43885vf.m43889vf(8480, Boolean.valueOf(c7763dt.isCanUseWifiState()));
            c9289dtM43885vf.m43889vf(8479, Boolean.valueOf(c7763dt.isCanUseAndroidId()));
            c9289dtM43885vf.m43889vf(8312, c7763dt.getTTLocation() != null ? new C9319w(c7763dt.getTTLocation()) : null);
            c9289dtM43885vf.m43889vf(8483, c7763dt.getTTLocation());
            c9289dtM43885vf.m43889vf(8484, c7763dt.getDevImei());
            c9289dtM43885vf.m43889vf(8485, c7763dt.getAndroidId());
            c9289dtM43885vf.m43889vf(8486, c7763dt.getDevOaid());
            c9289dtM43885vf.m43889vf(8487, c7763dt.getMacAddress());
            c9289dtM43885vf.m43889vf(8554, c7763dt.userPrivacyConfig());
            c9289dtM43885vf.m43889vf(8549, Boolean.valueOf(c7763dt.isCanUsePermissionRecordAudio()));
        } else {
            c9289dtM43885vf.m43889vf(8311, new vf(null));
            Boolean bool = Boolean.TRUE;
            c9289dtM43885vf.m43889vf(8023, bool);
            c9289dtM43885vf.m43889vf(8024, bool);
            c9289dtM43885vf.m43889vf(8025, bool);
            c9289dtM43885vf.m43889vf(8026, bool);
            c9289dtM43885vf.m43889vf(8480, bool);
            c9289dtM43885vf.m43889vf(8479, bool);
            c9289dtM43885vf.m43889vf(8312, new C9319w(null));
            c9289dtM43885vf.m43889vf(8483, null);
            c9289dtM43885vf.m43889vf(8484, "");
            c9289dtM43885vf.m43889vf(8485, "");
            c9289dtM43885vf.m43889vf(8486, "");
            c9289dtM43885vf.m43889vf(8487, "");
            c9289dtM43885vf.m43889vf(8549, bool);
        }
        return c9289dtM43885vf.m43887a();
    }

    /* JADX INFO: renamed from: com.byazt.om.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD, 304})
    public static class vf extends C9316mj {
        public vf(C8168a c8168a) {
            super(c8168a);
        }

        @Override // com.byazt.p567om.C9316mj
        public boolean isLimitPersonalAds() {
            int iM41541yf = C8155a.m36855a().m41541yf();
            if (iM41541yf > 0) {
                return true;
            }
            if (iM41541yf < 0) {
                return false;
            }
            return super.isLimitPersonalAds();
        }

        @Override // com.byazt.p567om.C9316mj
        public boolean isProgrammaticRecommend() {
            int iM41467d = C8155a.m36855a().m41467d();
            if (iM41467d > 0) {
                return false;
            }
            if (iM41467d < 0) {
                return true;
            }
            return super.isProgrammaticRecommend();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m44012vf() {
        C10161fo.m49540vf(new C7765vf(C8157vf.m36867l().m36931xj().sparseArray()).m34181z());
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m44009a() {
        try {
            JSONObject jSONObject = new JSONObject();
            Map<String, InterfaceC9133dt> mapM43998a = C9313a.m43996vf().m43998a();
            if (mapM43998a != null && mapM43998a.size() > 0) {
                for (Map.Entry<String, InterfaceC9133dt> entry : mapM43998a.entrySet()) {
                    String key = entry.getKey();
                    InterfaceC9133dt value = entry.getValue();
                    long jInitDuration = value.initDuration();
                    int iInitStatus = value.initStatus();
                    if (jInitDuration != 0) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("status", iInitStatus);
                        jSONObject2.put("duration", jInitDuration);
                        jSONObject.put(key, jSONObject2);
                        value.clearInitStatus();
                    }
                }
            }
            if (C7006w.f28477vf > 0) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("status", 1);
                jSONObject3.put("duration", C7006w.f28477vf);
                jSONObject3.put("plugin", C9414td.m44754a() ? 1 : 0);
                jSONObject3.put("layer_real_cost_time", C7006w.f28476t);
                jSONObject.put(MediationConstant.ADN_PANGLE, jSONObject3);
                C7006w.f28477vf = 0L;
            }
            if (C7006w.f28471a > 0) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("status", 1);
                jSONObject4.put("duration", C7006w.f28471a);
                jSONObject4.put("plugin", C9414td.m44754a() ? 1 : 0);
                jSONObject4.put("layer_real_cost_time", C7006w.f28472dt);
                jSONObject.put("fusion", jSONObject4);
                C7006w.f28471a = 0L;
            }
            if (C9318vf.m44021dt() != null && C9318vf.m44021dt().m49666vf() != null && C9318vf.m44021dt().m49666vf().size() > 0) {
                for (Map.Entry<String, C9508vf> entry2 : C9318vf.m44021dt().m49666vf().entrySet()) {
                    String key2 = entry2.getKey();
                    C9508vf value2 = entry2.getValue();
                    long jInitDuration2 = value2.initDuration();
                    int iInitStatus2 = value2.initStatus();
                    if (jInitDuration2 != 0) {
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("status", iInitStatus2);
                        jSONObject5.put("duration", jInitDuration2);
                        jSONObject.put(key2, jSONObject5);
                        value2.clearInitStatus();
                    }
                }
            }
            if (jSONObject.length() == 0) {
                return null;
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }
}
