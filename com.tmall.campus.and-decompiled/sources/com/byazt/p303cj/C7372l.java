package com.byazt.p303cj;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p600qa.C9556vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cj.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 759, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C7372l extends AbstractC7377t {

    /* JADX INFO: renamed from: i */
    public final Context f31071i;

    /* JADX INFO: renamed from: w */
    public final C7381y f31072w;

    public C7372l(Context context, C7381y c7381y) {
        super(true, false);
        this.f31071i = context;
        this.f31072w = c7381y;
    }

    @Override // com.byazt.p303cj.AbstractC7377t
    /* JADX INFO: renamed from: vf */
    public boolean mo31043vf(JSONObject jSONObject) throws JSONException {
        String strM45822a = C9556vf.m45822a();
        if (TextUtils.isEmpty(strM45822a)) {
            return true;
        }
        jSONObject.put("mc", strM45822a);
        return true;
    }
}
