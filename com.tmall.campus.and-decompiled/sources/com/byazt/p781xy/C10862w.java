package com.byazt.p781xy;

import android.text.TextUtils;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p815zl.C11095w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.xy.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE, 80})
public class C10862w extends AbstractC10861vf {
    public C10862w(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
        super(abstractViewOnTouchListenerC8137t, str, vfVar);
    }

    @Override // com.byazt.p781xy.AbstractC10861vf
    /* JADX INFO: renamed from: vf */
    public void mo50382vf() {
        Map<String, Object> map = this.f49417w;
        if (map == null || map.size() <= 0) {
            return;
        }
        Object obj = this.f49417w.get("id");
        if (obj == null) {
            m53016vf(this.f49416t);
            return;
        }
        String strValueOf = String.valueOf(obj);
        if (TextUtils.isEmpty(strValueOf)) {
            m53016vf(this.f49416t);
            return;
        }
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t = this.f49416t;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36658a = abstractViewOnTouchListenerC8137t.m36658a(abstractViewOnTouchListenerC8137t);
        if (abstractViewOnTouchListenerC8137tM36658a == null) {
            return;
        }
        m53016vf(abstractViewOnTouchListenerC8137tM36658a.m36670dt(strValueOf));
    }

    /* JADX INFO: renamed from: vf */
    private void m53016vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        Object obj;
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        for (String str : this.f49417w.keySet()) {
            if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "id") && (obj = this.f49417w.get(str)) != null) {
                abstractViewOnTouchListenerC8137t.mo27549vf(str, String.valueOf(obj));
            }
        }
        abstractViewOnTouchListenerC8137t.m36730vf(this.f49417w.containsKey("width"), this.f49417w.containsKey("height"));
        abstractViewOnTouchListenerC8137t.mo27545a();
    }
}
