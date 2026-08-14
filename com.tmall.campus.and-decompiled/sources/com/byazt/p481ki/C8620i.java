package com.byazt.p481ki;

import android.util.SparseArray;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ki.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_IGNORE_BACKGROUND_RENDERSTALL, 73})
public class C8620i extends C8619g {
    public C8620i(SparseArray<Object> sparseArray, int i) {
        super(sparseArray, i);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m39947vf() {
        if (m39945t() != null) {
            return m39945t().m43884vf();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public C8623mj m39946a() {
        JSONObject jSONObjectM39941vf;
        if (m39945t() != null) {
            PluginValueSet pluginValueSetM43882dt = m39945t().m43882dt();
            if (pluginValueSetM43882dt != null && (jSONObjectM39941vf = C8618fo.m39941vf(pluginValueSetM43882dt, 4)) != null) {
                return new C8623mj(jSONObjectM39941vf);
            }
            if (!m39945t().m43884vf()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", m39945t().m43881a());
                    String strM43883t = m39945t().m43883t();
                    if (strM43883t != null) {
                        jSONObject.put("message", strM43883t);
                    }
                    return new C8623mj(jSONObject);
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }
}
