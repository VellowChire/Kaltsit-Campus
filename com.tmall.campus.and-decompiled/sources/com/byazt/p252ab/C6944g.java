package com.byazt.p252ab;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ab.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1722, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C6944g implements InterfaceC6957z {
    @Override // com.byazt.p252ab.InterfaceC6957z
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean mo26491vf(JSONObject jSONObject, Object[] objArr) {
        if (objArr == null || objArr.length <= 0) {
            return Boolean.FALSE;
        }
        try {
            Double.parseDouble(String.valueOf(objArr[0]));
            return Boolean.TRUE;
        } catch (NumberFormatException unused) {
            return Boolean.FALSE;
        }
    }
}
