package com.byazt.p478ke;

import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p545nl.C9151a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ke.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PROBE_COUNT, 63})
public class C8600a {

    /* JADX INFO: renamed from: vf */
    public static volatile C8600a f38149vf;

    private C8600a() {
    }

    /* JADX INFO: renamed from: vf */
    public static C8600a m39797vf() {
        if (f38149vf == null) {
            synchronized (C8600a.class) {
                try {
                    if (f38149vf == null) {
                        f38149vf = new C8600a();
                    }
                } finally {
                }
            }
        }
        return f38149vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m39798vf(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        C9151a.m42942a(C8155a.getContext(), "tt_sdk_test_tool_data_" + C8157vf.m36867l().m36892ju(), 0).edit().putString("rit_conf", jSONArray.toString()).apply();
    }

    /* JADX INFO: renamed from: vf */
    public void m39799vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        C9151a.m42942a(C8155a.getContext(), "tt_sdk_test_tool_data_" + C8157vf.m36867l().m36892ju(), 0).edit().putString("adn_init_conf", jSONObject.toString()).apply();
    }
}
