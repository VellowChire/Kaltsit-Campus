package com.byazt.p713va;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.text.TextUtils;
import com.byazt.bxq.C7304a;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p781xy.AbstractC10861vf;
import com.byazt.p815zl.C11095w;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.va.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1159, 63})
public class C10301a extends AbstractC10861vf {
    @Override // com.byazt.p781xy.AbstractC10861vf
    /* JADX INFO: renamed from: a */
    public void mo50381a() {
    }

    public C10301a(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
        super(abstractViewOnTouchListenerC8137t, str, vfVar);
    }

    @Override // com.byazt.p781xy.AbstractC10861vf
    /* JADX INFO: renamed from: vf */
    public void mo50382vf() {
        Object obj;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36658a;
        Map<String, Object> map = this.f49417w;
        if (map == null || map.isEmpty() || (obj = this.f49417w.get("id")) == null) {
            return;
        }
        String strValueOf = String.valueOf(obj);
        if (TextUtils.isEmpty(strValueOf) || (abstractViewOnTouchListenerC8137tM36658a = (abstractViewOnTouchListenerC8137t = this.f49416t).m36658a(abstractViewOnTouchListenerC8137t)) == null) {
            return;
        }
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36670dt = abstractViewOnTouchListenerC8137tM36658a.m36670dt(strValueOf);
        if (abstractViewOnTouchListenerC8137tM36670dt instanceof C7304a) {
            C7304a c7304a = (C7304a) abstractViewOnTouchListenerC8137tM36670dt;
            c7304a.m30614dd();
            c7304a.m30616vf(new AnimatorListenerAdapter() { // from class: com.byazt.va.a.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    C10301a.this.m53014t();
                }
            });
        }
    }
}
