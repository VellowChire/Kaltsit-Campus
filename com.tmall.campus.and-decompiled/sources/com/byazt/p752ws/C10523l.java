package com.byazt.p752ws;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p271az.C7088k;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.l */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C10523l extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: a */
    public List<JSONObject> f48006a;

    /* JADX INFO: renamed from: vf */
    public C7088k f48007vf;

    /* JADX INFO: renamed from: vf */
    public static void m51454vf(C8213cz c8213cz, C7088k c7088k, List<JSONObject> list) {
        c8213cz.m37276vf("getAdsData", (AbstractC8219i<?, ?>) new C10523l(c7088k, list));
    }

    public C10523l(C7088k c7088k, List<JSONObject> list) {
        this.f48007vf = c7088k;
        this.f48006a = list;
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    @Nullable
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(@NonNull JSONObject jSONObject, @NonNull C8232w c8232w) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        int iOptInt = jSONObject != null ? jSONObject.optInt("ads_num", 3) : -1;
        if (iOptInt < 0) {
            iOptInt = 3;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("creatives", new JSONArray().put(this.f48007vf.m28288ll()));
        jSONObject2.put("firstRes", jSONObject3);
        JSONArray jSONArray = new JSONArray();
        List<JSONObject> list = this.f48006a;
        if (list != null && list.size() > 0) {
            if (iOptInt > this.f48006a.size()) {
                iOptInt = this.f48006a.size();
            }
            int iMin = Math.min(iOptInt, 3);
            for (int i = 0; i < iMin; i++) {
                jSONArray.put(i, this.f48006a.get(i));
            }
        }
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("creatives", jSONArray);
        jSONObject2.put("secondRes", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("data", jSONObject2);
        return jSONObject5;
    }
}
