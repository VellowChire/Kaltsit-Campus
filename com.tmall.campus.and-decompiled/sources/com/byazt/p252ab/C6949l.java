package com.byazt.p252ab;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ab.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1722, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C6949l implements InterfaceC6957z {
    @Override // com.byazt.p252ab.InterfaceC6957z
    /* JADX INFO: renamed from: vf */
    public Object mo26491vf(JSONObject jSONObject, Object[] objArr) {
        if (objArr == null || objArr.length < 2) {
            return null;
        }
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        if (!(obj instanceof JSONArray) || !(obj2 instanceof Integer)) {
            return null;
        }
        JSONArray jSONArray = (JSONArray) obj;
        if (jSONArray.length() > 0) {
            return jSONArray.opt(((Integer) obj2).intValue() % jSONArray.length());
        }
        return null;
    }
}
