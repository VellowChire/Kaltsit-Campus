package com.byazt.p713va;

import android.text.TextUtils;
import com.byazt.han.C8101vf;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p781xy.AbstractC10861vf;
import com.byazt.p815zl.C11095w;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.va.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1159, 16})
public class C10302vf extends AbstractC10861vf {
    public C10302vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
        super(abstractViewOnTouchListenerC8137t, str, vfVar);
    }

    @Override // com.byazt.p781xy.AbstractC10861vf
    /* JADX INFO: renamed from: vf */
    public void mo50382vf() {
        Object obj;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36658a;
        int i;
        Map<String, Object> map = this.f49417w;
        if (map == null || map.size() <= 0 || (obj = this.f49417w.get("id")) == null) {
            return;
        }
        String strValueOf = String.valueOf(obj);
        if (TextUtils.isEmpty(strValueOf) || (abstractViewOnTouchListenerC8137tM36658a = (abstractViewOnTouchListenerC8137t = this.f49416t).m36658a(abstractViewOnTouchListenerC8137t)) == null) {
            return;
        }
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36670dt = abstractViewOnTouchListenerC8137tM36658a.m36670dt(strValueOf);
        if (abstractViewOnTouchListenerC8137tM36670dt instanceof C8101vf) {
            C8101vf c8101vf = (C8101vf) abstractViewOnTouchListenerC8137tM36670dt;
            int i2 = 4;
            int i3 = 3;
            try {
                i2 = Integer.parseInt(String.valueOf(this.f49417w.get("col")));
                i3 = Integer.parseInt(String.valueOf(this.f49417w.get(AtomString.ATOM_EXT_row)));
                i = Integer.parseInt(String.valueOf(this.f49417w.get("duration")));
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                i = 600;
            }
            c8101vf.m36379vf(i2, i3, i);
        }
    }
}
