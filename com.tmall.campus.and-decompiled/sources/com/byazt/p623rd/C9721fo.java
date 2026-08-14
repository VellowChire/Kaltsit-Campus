package com.byazt.p623rd;

import android.text.TextUtils;
import com.byazt.p595pw.C9530i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p720vi.C10338i;
import com.byazt.p809zf.C11065a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.rd.fo */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, 88})
public class C9721fo {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.byazt.vi.t] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.byazt.vi.dt] */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.byazt.vi.i] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX INFO: renamed from: vf */
    public static void m46832vf(int i, String str, Map<String, Object> map, InterfaceC9724i interfaceC9724i) {
        ?? M53994t;
        if (i == 0) {
            M53994t = C9530i.m45672vf().m45673a().m53994t();
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    M53994t.m50525vf(entry.getKey(), entry.getValue().toString());
                }
            }
        } else if (i != 1) {
            M53994t = 0;
        } else {
            M53994t = C9530i.m45672vf().m45673a().m53991a();
            HashMap map2 = new HashMap();
            for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                map2.put(entry2.getKey(), entry2.getValue().toString());
            }
            M53994t.m50522vf(map2);
        }
        if (M53994t != 0) {
            M53994t.m50510vf(str);
            m46833vf(M53994t.mo50499vf(), interfaceC9724i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m46834vf(String str, byte[] bArr, String str2, int i, InterfaceC9724i interfaceC9724i) {
        if (bArr == null) {
            if (interfaceC9724i != null) {
                interfaceC9724i.mo46846vf(new Exception("request data is null"));
            }
        } else {
            C10338i c10338iM53991a = C9530i.m45672vf().m45673a().m53991a();
            c10338iM53991a.m50510vf(str);
            c10338iM53991a.m50521vf(str2, bArr);
            m46833vf(c10338iM53991a.mo50499vf(), interfaceC9724i);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m46833vf(C11065a c11065a, InterfaceC9724i interfaceC9724i) {
        String strValueOf;
        if (c11065a != null && c11065a.m53977g()) {
            if (interfaceC9724i != null) {
                interfaceC9724i.mo46845vf(c11065a.m53978i());
                return;
            }
            return;
        }
        boolean z = !TextUtils.isEmpty((c11065a == null || c11065a.m53981t() == null) ? null : c11065a.m53981t());
        if (interfaceC9724i != null) {
            if (z) {
                strValueOf = c11065a.m53981t();
            } else {
                strValueOf = c11065a != null ? String.valueOf(c11065a.m53974a()) : "";
            }
            interfaceC9724i.mo46846vf(new Exception(strValueOf));
        }
    }
}
