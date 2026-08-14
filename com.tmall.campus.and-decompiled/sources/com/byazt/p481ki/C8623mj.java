package com.byazt.p481ki;

import androidx.annotation.NonNull;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ki.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_IGNORE_BACKGROUND_RENDERSTALL, 120})
public class C8623mj {

    /* JADX INFO: renamed from: vf */
    public JSONObject f38246vf;

    public C8623mj(JSONObject jSONObject) {
        this.f38246vf = jSONObject;
    }

    @NonNull
    public String toString() {
        JSONObject jSONObject = this.f38246vf;
        if (jSONObject != null) {
            return jSONObject.toString();
        }
        return "pitaya error is null";
    }

    /* JADX INFO: renamed from: vf */
    public int m39966vf() {
        JSONObject jSONObject = this.f38246vf;
        if (jSONObject != null) {
            return jSONObject.optInt("code", -1);
        }
        return -1;
    }
}
