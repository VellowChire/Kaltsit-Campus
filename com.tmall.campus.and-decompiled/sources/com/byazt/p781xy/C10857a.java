package com.byazt.p781xy;

import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p769xj.C10734vf;
import com.byazt.p769xj.InterfaceC10732dt;
import com.byazt.p769xj.InterfaceC10733t;
import com.byazt.p815zl.C11095w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.xy.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE, 63})
public class C10857a extends AbstractC10861vf {

    /* JADX INFO: renamed from: g */
    public List<InterfaceC10732dt> f49408g;

    public C10857a(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
        super(abstractViewOnTouchListenerC8137t, str, vfVar);
        this.f49408g = new CopyOnWriteArrayList();
    }

    @Override // com.byazt.p781xy.AbstractC10861vf
    /* JADX INFO: renamed from: vf */
    public void mo50382vf() {
        Object obj;
        InterfaceC10733t interfaceC10733tM52723vf;
        Map<String, Object> map = this.f49417w;
        if (map == null || map.size() <= 0 || (obj = this.f49417w.get("name")) == null) {
            return;
        }
        String strValueOf = String.valueOf(obj);
        C10734vf c10734vfM36692mp = this.f49416t.m36692mp();
        if (c10734vfM36692mp == null || (interfaceC10733tM52723vf = c10734vfM36692mp.m52723vf(strValueOf)) == null) {
            return;
        }
        interfaceC10733tM52723vf.mo52721vf(strValueOf);
    }
}
