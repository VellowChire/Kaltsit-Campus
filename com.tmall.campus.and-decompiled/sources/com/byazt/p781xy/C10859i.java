package com.byazt.p781xy;

import android.view.View;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p413hl.C8138vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p815zl.C11087g;
import com.byazt.p815zl.C11095w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.xy.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE, 73})
public class C10859i extends AbstractC10861vf {
    @Override // com.byazt.p781xy.AbstractC10861vf
    /* JADX INFO: renamed from: a */
    public void mo50381a() {
    }

    public C10859i(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
        super(abstractViewOnTouchListenerC8137t, str, vfVar);
    }

    @Override // com.byazt.p781xy.AbstractC10861vf
    /* JADX INFO: renamed from: vf */
    public void mo50382vf() {
        String strValueOf;
        Object obj;
        Map<String, Object> map = this.f49417w;
        if (map != null && map.size() > 0 && (obj = this.f49417w.get("name")) != null) {
            strValueOf = String.valueOf(obj);
        } else {
            strValueOf = "";
        }
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t = this.f49416t;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36658a = abstractViewOnTouchListenerC8137t.m36658a(abstractViewOnTouchListenerC8137t);
        if (abstractViewOnTouchListenerC8137tM36658a == null) {
            return;
        }
        m53011vf(abstractViewOnTouchListenerC8137tM36658a, strValueOf);
    }

    /* JADX INFO: renamed from: vf */
    private void m53011vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str) {
        List<AbstractViewOnTouchListenerC8137t<View>> listM36740mj;
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        C11087g c11087gM36710u = abstractViewOnTouchListenerC8137t.m36710u();
        if (c11087gM36710u != null) {
            c11087gM36710u.m54116vf(str);
        }
        if (!(abstractViewOnTouchListenerC8137t instanceof C8138vf) || (listM36740mj = ((C8138vf) abstractViewOnTouchListenerC8137t).m36740mj()) == null || listM36740mj.isEmpty()) {
            return;
        }
        Iterator<AbstractViewOnTouchListenerC8137t<View>> it = listM36740mj.iterator();
        while (it.hasNext()) {
            m53011vf(it.next(), str);
        }
    }
}
