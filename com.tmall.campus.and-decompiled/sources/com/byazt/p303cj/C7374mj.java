package com.byazt.p303cj;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p071l.C3722b;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p600qa.C9549fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.ubixnow.ooooo.oO00OOOo;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cj.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 759, 120})
public class C7374mj extends AbstractC7377t {

    /* JADX INFO: renamed from: i */
    public final Context f31075i;

    /* JADX INFO: renamed from: w */
    public final C7381y f31076w;

    public C7374mj(Context context, C7381y c7381y) {
        super(false, false);
        this.f31075i = context;
        this.f31076w = c7381y;
    }

    @Override // com.byazt.p303cj.AbstractC7377t
    /* JADX INFO: renamed from: vf */
    public boolean mo31043vf(JSONObject jSONObject) throws JSONException {
        jSONObject.put(PluginConstants.KEY_SDK_VERSION, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_START_TIME);
        jSONObject.put("sdk_version_name", "7.5.0.0.baseChina-alpha.3");
        jSONObject.put("channel", this.f31076w.m31122z());
        C7367g.m31050vf(jSONObject, oO00OOOo.OooO0OO, this.f31076w.m31086fo());
        C7367g.m31050vf(jSONObject, "release_build", this.f31076w.m31118ww());
        C7367g.m31050vf(jSONObject, "app_region", this.f31076w.m31092ju());
        C7367g.m31050vf(jSONObject, "app_language", this.f31076w.m31094l());
        C7367g.m31050vf(jSONObject, C3722b.f5206b, this.f31076w.m31112td());
        C7367g.m31050vf(jSONObject, "ab_sdk_version", this.f31076w.m31095lg());
        C7367g.m31050vf(jSONObject, "ab_version", this.f31076w.m31113tn());
        C7367g.m31050vf(jSONObject, "aliyun_uuid", this.f31076w.m31075a());
        String strM31105pw = this.f31076w.m31105pw();
        if (!TextUtils.isEmpty(strM31105pw)) {
            try {
                jSONObject.put("app_track", new JSONObject(strM31105pw));
            } catch (Throwable th) {
                C9549fo.m45783a(th);
            }
        }
        String strM31089h = this.f31076w.m31089h();
        if (strM31089h != null && strM31089h.length() > 0) {
            jSONObject.put("custom", new JSONObject(strM31089h));
        }
        C7367g.m31050vf(jSONObject, "user_unique_id", this.f31076w.m31106qa());
        return true;
    }
}
