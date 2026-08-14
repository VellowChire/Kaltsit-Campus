package com.byazt.p370fm;

import android.text.TextUtils;
import com.byazt.p271az.C7088k;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p575oy.C9405mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11136po;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.fm.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C7826g {
    /* JADX INFO: renamed from: vf */
    public static void m34523vf(final String str, final String str2, final C7088k c7088k) {
        final long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        C10944h.m53426vf().m53478vf(new InterfaceC7545vf() { // from class: com.byazt.fm.g.1
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53395vf(C7826g.m34521vf(str)).m53393t(str2).m53399w(C11136po.m54533qa(c7088k)).m53397vf("dynamic_backup_render_new");
                c10935aM53397vf.m53396vf(jCurrentTimeMillis);
                return c10935aM53397vf;
            }
        }, "dynamic_backup_render_new");
    }

    /* JADX INFO: renamed from: vf */
    public static void m34522vf(final int i, final String str, final String str2, final C7088k c7088k) {
        C10944h.m53426vf().m53451i(new InterfaceC7545vf() { // from class: com.byazt.fm.g.2
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                return C10935a.m53374a().m53395vf(C7826g.m34521vf(str)).m53393t(str2).m53399w(C11136po.m54533qa(c7088k)).m53377a(i).m53390mj(C9405mj.m44681vf(i));
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static int m34521vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return 5;
        }
        str.hashCode();
        switch (str) {
        }
        return 5;
    }
}
