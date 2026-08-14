package com.byazt.p781xy;

import android.text.TextUtils;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p654sj.C9939vf;
import com.byazt.p654sj.InterfaceC9934a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p815zl.C11095w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.xy.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE, 71})
public class C10858dt extends AbstractC10861vf {
    @Override // com.byazt.p781xy.AbstractC10861vf
    /* JADX INFO: renamed from: a */
    public void mo50381a() {
    }

    public C10858dt(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
        super(abstractViewOnTouchListenerC8137t, str, vfVar);
    }

    @Override // com.byazt.p781xy.AbstractC10861vf
    /* JADX INFO: renamed from: vf */
    public void mo50382vf() {
        Object obj;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36658a;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36732w;
        C9939vf c9939vfM36675fo;
        Map<String, Object> map = this.f49417w;
        if (map == null || map.size() <= 0 || (obj = this.f49417w.get("name")) == null) {
            return;
        }
        String strValueOf = String.valueOf(obj);
        if (TextUtils.isEmpty(strValueOf) || (abstractViewOnTouchListenerC8137tM36658a = (abstractViewOnTouchListenerC8137t = this.f49416t).m36658a(abstractViewOnTouchListenerC8137t)) == null || (abstractViewOnTouchListenerC8137tM36732w = abstractViewOnTouchListenerC8137tM36658a.m36732w(strValueOf)) == null || (c9939vfM36675fo = abstractViewOnTouchListenerC8137tM36732w.m36675fo(strValueOf)) == null) {
            return;
        }
        c9939vfM36675fo.m47959a();
        c9939vfM36675fo.m47967vf(new InterfaceC9934a() { // from class: com.byazt.xy.dt.1
            @Override // com.byazt.p654sj.InterfaceC9934a
            /* JADX INFO: renamed from: vf */
            public void mo47922vf() {
            }

            @Override // com.byazt.p654sj.InterfaceC9934a
            /* JADX INFO: renamed from: a */
            public void mo47921a() {
                C10858dt.this.m53014t();
            }
        });
    }
}
