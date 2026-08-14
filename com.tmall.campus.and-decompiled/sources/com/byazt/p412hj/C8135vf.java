package com.byazt.p412hj;

import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.mrm.C8985t;
import com.byazt.ogx.C9285a;
import com.byazt.p468js.C8573vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p721vl.InterfaceC10342vf;
import com.byazt.p817zn.C11149yz;
import com.byazt.xjb.C10735vf;
import com.byazt.zui.C11209mj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hj.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_QUERY, 16})
public class C8135vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public final C11209mj f35219vf;

    public C8135vf(C11209mj c11209mj) {
        this.f35219vf = c11209mj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: vf */
    private Object m36636vf(PluginValueSet pluginValueSet) {
        String strStringValue = pluginValueSet.stringValue(0);
        if (TextUtils.isEmpty(strStringValue)) {
            return null;
        }
        strStringValue.hashCode();
        switch (strStringValue) {
            case "sendGoldExchangeCoupon":
                m36635t(pluginValueSet);
                return null;
            case "getBiddingToken":
                return m36633i(pluginValueSet);
            case "onTaskFinish":
                m36632dt(pluginValueSet);
                return null;
            case "onLiveFakeInitFinish":
                m36631a(pluginValueSet);
                return null;
            case "getPanglePluginVersion":
                return 7611;
            case "onAuthCallback":
                m36634mj(pluginValueSet);
                return null;
            case "getPangleApiVersion":
                return String.valueOf(C9414td.f41929dt);
            case "reportPangleEvent":
                m36638w(pluginValueSet);
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m36631a(PluginValueSet pluginValueSet) {
        String message;
        int i = -3;
        try {
            String str = (String) ((Map) pluginValueSet.objectValue(1, Map.class)).get("success");
            message = null;
            if (str != null) {
                if (Boolean.parseBoolean(str)) {
                    i = 2;
                } else {
                    message = "fake init failed";
                }
            }
        } catch (Exception e) {
            C8826qa.m41123a("LiveServiceBridge", e);
            message = e.getMessage();
        }
        this.f35219vf.m55018vf(i, message, false, true);
    }

    /* JADX INFO: renamed from: t */
    private void m36635t(PluginValueSet pluginValueSet) {
        try {
            this.f35219vf.m55017t((Map<String, String>) pluginValueSet.objectValue(1, Map.class));
        } catch (Exception e) {
            C8826qa.m41123a("LiveServiceBridge", e);
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m36632dt(PluginValueSet pluginValueSet) {
        try {
            this.f35219vf.m55016a((Map<String, String>) pluginValueSet.objectValue(1, Map.class));
        } catch (Exception e) {
            C8826qa.m41123a("LiveServiceBridge", e);
        }
    }

    /* JADX INFO: renamed from: i */
    private Object m36633i(PluginValueSet pluginValueSet) {
        try {
            Integer numM36639y = m36639y(pluginValueSet);
            if (numM36639y == null) {
                return null;
            }
            return C9390c.m44358vf().mo44453vf(C11149yz.m54699vf(numM36639y.intValue(), C10735vf.m52725a()));
        } catch (Throwable th) {
            C8826qa.m41121a(C8985t.TAG, "invokeGetBiddingToken failed:" + th.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: w */
    private void m36638w(PluginValueSet pluginValueSet) {
        Map<String, String> map = (Map) pluginValueSet.objectValue(1, Map.class);
        if (map == null) {
            return;
        }
        this.f35219vf.m55019vf(map);
    }

    /* JADX INFO: renamed from: mj */
    private void m36634mj(PluginValueSet pluginValueSet) {
        try {
            boolean z = true;
            Map map = (Map) pluginValueSet.objectValue(1, Map.class);
            String str = (String) map.get("is_auth");
            C11209mj c11209mj = this.f35219vf;
            if (Integer.valueOf(str).intValue() == 0) {
                z = false;
            }
            c11209mj.m55020vf(z, (String) map.get("open_uid"));
        } catch (Exception e) {
            C8826qa.m41123a("LiveServiceBridge", e);
        }
    }

    /* JADX INFO: renamed from: y */
    private Integer m36639y(PluginValueSet pluginValueSet) {
        String strM43860mj = C9285a.m43852vf().m43860mj();
        if (strM43860mj == null) {
            return null;
        }
        if (strM43860mj.replaceAll(".", "").startsWith("2112")) {
            Object[] objArrArrayValue = pluginValueSet.arrayValue(1, Object[].class);
            if (objArrArrayValue == null || objArrArrayValue.length == 0) {
                return null;
            }
            return (Integer) objArrArrayValue[0];
        }
        Map map = (Map) pluginValueSet.objectValue(1, Map.class);
        if (map == null || map.size() == 0) {
            return null;
        }
        return Integer.valueOf((String) map.get("adType"));
    }

    public void logEvent(boolean z, String str, String str2, Map<String, String> map) {
        final JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if (!jSONObject.has(entry.getKey())) {
                            jSONObject.putOpt(entry.getKey(), entry.getValue());
                        }
                    }
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                return;
            }
        }
        new C8573vf.vf().m39625vf(str).m39620a(str2).m39624t(BaseConstants.CATEGORY_UMENG).m39622i(jSONObject.optString("value")).m39621dt(jSONObject.optString("log_extra")).m39627vf(new InterfaceC10342vf() { // from class: com.byazt.hj.vf.1
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject2) throws JSONException {
                if (!TextUtils.isEmpty(jSONObject.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA))) {
                    jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA));
                }
                if (!TextUtils.isEmpty(jSONObject.optString("is_other_channel"))) {
                    jSONObject2.put("is_other_channel", jSONObject.optString("is_other_channel"));
                }
                if (jSONObject2.has(BaseConstants.EVENT_LABEL_IS_AD_EVENT)) {
                    return;
                }
                jSONObject2.putOpt(BaseConstants.EVENT_LABEL_IS_AD_EVENT, "1");
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private boolean m36637vf(PluginValueSet pluginValueSet, int i) {
        try {
            Map map = (Map) pluginValueSet.objectValue(i, Map.class);
            if (map != null && map.containsKey("onlyUpdateState")) {
                if (Boolean.parseBoolean(String.valueOf(map.get("onlyUpdateState")))) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        int iIntValue = pluginValueSetM33673a.intValue(-99999987);
        if (iIntValue == 0) {
            return m36636vf(pluginValueSetM33673a);
        }
        if (iIntValue == 1) {
            logEvent(pluginValueSetM33673a.booleanValue(0), pluginValueSetM33673a.stringValue(1), pluginValueSetM33673a.stringValue(2), (Map) pluginValueSetM33673a.objectValue(3, Map.class));
        } else if (iIntValue == 2) {
            this.f35219vf.m55018vf(pluginValueSetM33673a.intValue(0), pluginValueSetM33673a.stringValue(1), m36637vf(pluginValueSetM33673a, 2), false);
        } else if (iIntValue == 3) {
            int iIntValue2 = pluginValueSetM33673a.intValue(0);
            boolean zM36637vf = m36637vf(pluginValueSetM33673a, 4);
            if (1000 == iIntValue2) {
                this.f35219vf.m55018vf(5, (String) null, zM36637vf, false);
                if (!zM36637vf) {
                    this.f35219vf.mo54973vf();
                }
            } else if (1001 == iIntValue2) {
                this.f35219vf.m55018vf(-2, pluginValueSetM33673a.stringValue(1), zM36637vf, false);
            }
        }
        return null;
    }
}
