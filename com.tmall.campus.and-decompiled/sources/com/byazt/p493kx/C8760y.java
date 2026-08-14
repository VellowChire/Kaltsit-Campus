package com.byazt.p493kx;

import com.alibaba.fastjson.asm.Opcodes;
import com.byazt.p425hx.C8187vf;
import com.byazt.p498ld.C8782a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p526mq.C8962vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kx.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, Opcodes.IAND, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C8760y {

    /* JADX INFO: renamed from: vf */
    public static volatile C8760y f38881vf;

    private C8760y() {
    }

    /* JADX INFO: renamed from: vf */
    public static C8760y m40730vf() {
        if (f38881vf == null) {
            synchronized (C8753dt.class) {
                try {
                    if (f38881vf == null) {
                        f38881vf = new C8760y();
                    }
                } finally {
                }
            }
        }
        return f38881vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m40731vf(int i, int i2, C8782a c8782a) {
        if (c8782a == null) {
            return;
        }
        C8187vf c8187vfM37102vf = C8187vf.m37102vf(c8782a.mo40693tn());
        if (c8187vfM37102vf.m37116vf("report_api_hijack", 0) == 0) {
            return;
        }
        int i3 = i2 - i;
        if (i <= 0 || i3 <= c8187vfM37102vf.m37116vf("check_api_hijack_version_code_diff", 500)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version_code_diff", i3);
            jSONObject.put("installed_version_code", i2);
            jSONObject.put("hijack_type", 1);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        C8962vf.m41961vf().m41969a("api_hijack", jSONObject, c8782a);
    }
}
