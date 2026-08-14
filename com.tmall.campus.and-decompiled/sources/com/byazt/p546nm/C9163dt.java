package com.byazt.p546nm;

import android.text.TextUtils;
import com.byazt.aju.C6995a;
import com.byazt.eyk.C7723a;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.C7898l;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.nm.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FORMATER_AUDIO_QUEUE_SIZE, 71})
public class C9163dt implements InterfaceC9162a {

    /* JADX INFO: renamed from: vf */
    public C7898l f40656vf;

    public C9163dt() {
        this.f40656vf = null;
        this.f40656vf = C6995a.m26878t();
    }

    @Override // com.byazt.p546nm.InterfaceC9162a
    /* JADX INFO: renamed from: vf */
    public AbstractC9166vf mo43083vf(C9164i c9164i) throws IOException {
        AbstractC7894h.vf vfVar = new AbstractC7894h.vf();
        try {
            Map<String, String> map = c9164i.f40659i;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (!TextUtils.isEmpty(key)) {
                        String value = entry.getValue();
                        if (value == null) {
                            value = "";
                        }
                        vfVar.m34919a(key, value);
                    }
                }
            }
            AbstractC7901qa abstractC7901qaMo34890a = this.f40656vf.mo34934vf(vfVar.m34927vf(c9164i.f40657a).m34921vf().m34920a()).mo34890a();
            C7723a.m33733vf("NetworkSoureVolleyImpl", "response code = ", Integer.valueOf(abstractC7901qaMo34890a.mo34993t()));
            return new C9167w(abstractC7901qaMo34890a, c9164i);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return null;
        }
    }
}
