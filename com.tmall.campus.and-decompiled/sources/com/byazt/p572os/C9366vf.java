package com.byazt.p572os;

import android.content.Context;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p361fa.C7745w;
import com.byazt.p361fa.InterfaceC7738a;
import com.byazt.p361fa.InterfaceC7743t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p763xd.C10674z;
import com.byazt.p767xh.C10726dt;
import com.byazt.p794yq.C10944h;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.os.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SPADE, 16})
public final class C9366vf {
    /* JADX INFO: renamed from: vf */
    public static void m44272vf(Context context, final String str, C10674z c10674z) {
        C7745w.m33854vf().m33868vf(context);
        C7745w.m33854vf().m33869vf(new InterfaceC7738a() { // from class: com.byazt.os.vf.1
            @Override // com.byazt.p361fa.InterfaceC7738a
            /* JADX INFO: renamed from: vf */
            public String mo33827vf(String str2, String str3, String str4) {
                return C10726dt.m52709vf(str, str2).getString(str3, str4);
            }

            @Override // com.byazt.p361fa.InterfaceC7738a
            /* JADX INFO: renamed from: a */
            public void mo33826a(String str2, String str3, String str4) {
                C10726dt.m52709vf(str, str2).put(str3, str4);
            }
        });
        C7745w.m33854vf().m33871vf(new InterfaceC7743t() { // from class: com.byazt.os.vf.2
            @Override // com.byazt.p361fa.InterfaceC7743t
            /* JADX INFO: renamed from: vf */
            public void mo33844vf(final String str2, final JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.os.vf.2.1
                    @Override // com.byazt.p331dq.InterfaceC7545vf
                    /* JADX INFO: renamed from: vf */
                    public InterfaceC10936vf mo27576vf() throws Exception {
                        return C10935a.m53374a().m53397vf(str2).m53378a(jSONObject.toString());
                    }
                }, str2);
            }
        });
        m44271vf(c10674z.m52314l(), c10674z.m52307ju());
    }

    /* JADX INFO: renamed from: vf */
    public static void m44271vf(int i, boolean z) {
        C7745w.m33854vf().m33867vf(i);
        C7745w.m33854vf().m33872vf(z);
    }
}
