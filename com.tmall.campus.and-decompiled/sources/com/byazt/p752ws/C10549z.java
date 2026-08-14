package com.byazt.p752ws;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p271az.C7088k;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.z */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C10549z extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: a */
    public C9397gn f48062a;

    /* JADX INFO: renamed from: vf */
    public C7088k f48063vf;

    /* JADX INFO: renamed from: vf */
    public static void m51499vf(C8213cz c8213cz, C7088k c7088k, C9397gn c9397gn) {
        c8213cz.m37276vf("adViewInfo", (AbstractC8219i<?, ?>) new C10549z(c7088k, c9397gn));
    }

    public C10549z(C7088k c7088k, C9397gn c9397gn) {
        this.f48063vf = c7088k;
        this.f48062a = c9397gn;
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    @Nullable
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(@NonNull JSONObject jSONObject, @NonNull C8232w c8232w) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("container", this.f48062a.m44600vf());
        jSONObject2.put("creative", this.f48062a.m44521a());
        return jSONObject2;
    }
}
