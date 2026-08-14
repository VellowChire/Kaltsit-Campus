package com.byazt.p303cj;

import com.byazt.p600qa.C9556vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cj.cz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 759, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public class C7364cz extends AbstractC7377t {
    public C7364cz() {
        super(true, false);
    }

    @Override // com.byazt.p303cj.AbstractC7377t
    /* JADX INFO: renamed from: vf */
    public boolean mo31043vf(JSONObject jSONObject) throws JSONException {
        jSONObject.put("rom", C9556vf.m45823dt());
        return true;
    }
}
