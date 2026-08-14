package com.byazt.p546nm;

import com.byazt.ajc.C6993w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.nm.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FORMATER_AUDIO_QUEUE_SIZE, 16})
public abstract class AbstractC9166vf {

    /* JADX INFO: renamed from: a */
    public C9164i f40663a;

    /* JADX INFO: renamed from: vf */
    public List<C6993w.a> f40664vf;

    /* JADX INFO: renamed from: a */
    public abstract boolean mo43087a();

    /* JADX INFO: renamed from: dt */
    public abstract InputStream mo43088dt();

    /* JADX INFO: renamed from: t */
    public abstract List<C6993w.a> mo43090t();

    /* JADX INFO: renamed from: vf */
    public abstract int mo43091vf();

    /* JADX INFO: renamed from: vf */
    public abstract String mo43093vf(String str, String str2);

    /* JADX INFO: renamed from: i */
    public C9164i m43089i() {
        return this.f40663a;
    }

    /* JADX INFO: renamed from: vf */
    public C6993w.a m43092vf(String str) {
        List<C6993w.a> list;
        if (str != null && (list = this.f40664vf) != null && list.size() > 0) {
            for (C6993w.a aVar : this.f40664vf) {
                if (str.equals(aVar.f28382vf)) {
                    return aVar;
                }
            }
        }
        return null;
    }
}
