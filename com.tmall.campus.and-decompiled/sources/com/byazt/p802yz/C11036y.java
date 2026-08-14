package com.byazt.p802yz;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p413hl.C8138vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p815zl.C11087g;
import com.byazt.p815zl.InterfaceC11097z;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.yz.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 434, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C11036y extends AbstractC11027a implements InterfaceC11032mj {

    /* JADX INFO: renamed from: l */
    public String f50554l;

    /* JADX INFO: renamed from: z */
    public String f50555z;

    public C11036y(Context context) {
        super(context);
    }

    @Override // com.byazt.p802yz.AbstractC11027a
    /* JADX INFO: renamed from: vf */
    public boolean mo36952vf(Object... objArr) {
        Map<String, Object> map = this.f50513i;
        if (map != null && !map.isEmpty()) {
            Object obj = this.f50513i.get("name");
            if (obj != null) {
                this.f50555z = String.valueOf(obj);
            }
            Object obj2 = this.f50513i.get("state");
            if (obj2 != null) {
                this.f50554l = String.valueOf(obj2);
            }
        }
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t = this.f50509a;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36658a = abstractViewOnTouchListenerC8137t.m36658a(abstractViewOnTouchListenerC8137t);
        if (abstractViewOnTouchListenerC8137tM36658a == null) {
            return false;
        }
        m53851a(abstractViewOnTouchListenerC8137tM36658a);
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m53851a(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        List<AbstractViewOnTouchListenerC8137t<View>> listM36740mj;
        List<AbstractC11027a> listM54103a;
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        C11087g c11087gM36710u = abstractViewOnTouchListenerC8137t.m36710u();
        if (c11087gM36710u != null && (listM54103a = c11087gM36710u.m54103a("timer")) != null && !listM54103a.isEmpty()) {
            for (AbstractC11027a abstractC11027a : listM54103a) {
                if (abstractC11027a instanceof C11035w) {
                    C11035w c11035w = (C11035w) abstractC11027a;
                    if (TextUtils.isEmpty(this.f50555z) || TextUtils.equals(this.f50555z, c11035w.m53846a())) {
                        c11035w.m53849vf(this);
                    }
                }
            }
        }
        if (!(abstractViewOnTouchListenerC8137t instanceof C8138vf) || (listM36740mj = ((C8138vf) abstractViewOnTouchListenerC8137t).m36740mj()) == null || listM36740mj.isEmpty()) {
            return;
        }
        Iterator<AbstractViewOnTouchListenerC8137t<View>> it = listM36740mj.iterator();
        while (it.hasNext()) {
            m53851a(it.next());
        }
    }

    @Override // com.byazt.p802yz.InterfaceC11032mj
    /* JADX INFO: renamed from: vf */
    public void mo53838vf(String str) {
        InterfaceC11097z interfaceC11097z;
        if (TextUtils.equals(this.f50554l, "start") || TextUtils.isEmpty(this.f50554l)) {
            if ((TextUtils.isEmpty(this.f50555z) || TextUtils.equals(this.f50555z, str)) && (interfaceC11097z = this.f50516vf) != null) {
                interfaceC11097z.mo54112vf(this.f50509a, this.f50517w, this.f50515t.m54126a(), this.f50515t);
            }
        }
    }

    @Override // com.byazt.p802yz.InterfaceC11032mj
    /* JADX INFO: renamed from: a */
    public void mo53837a(String str) {
        InterfaceC11097z interfaceC11097z;
        if (TextUtils.equals(this.f50554l, "complete") || TextUtils.isEmpty(this.f50554l)) {
            if ((TextUtils.isEmpty(this.f50555z) || TextUtils.equals(this.f50555z, str)) && (interfaceC11097z = this.f50516vf) != null) {
                interfaceC11097z.mo54112vf(this.f50509a, this.f50517w, this.f50515t.m54126a(), this.f50515t);
            }
        }
    }
}
