package com.byazt.p802yz;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p654sj.C9939vf;
import com.byazt.p654sj.InterfaceC9934a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p815zl.InterfaceC11097z;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.yz.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 434, 16})
public class C11034vf extends AbstractC11027a implements InterfaceC9934a {

    /* JADX INFO: renamed from: z */
    public String f50538z;

    public C11034vf(Context context) {
        super(context);
    }

    @Override // com.byazt.p802yz.AbstractC11027a
    /* JADX INFO: renamed from: vf */
    public boolean mo36952vf(Object... objArr) {
        Object obj;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36732w;
        C9939vf c9939vfM36675fo;
        Map<String, Object> map = this.f50513i;
        if (map == null || map.size() <= 0 || (obj = this.f50513i.get("name")) == null) {
            return false;
        }
        String strValueOf = String.valueOf(obj);
        if (TextUtils.isEmpty(strValueOf)) {
            return false;
        }
        Object obj2 = this.f50513i.get("state");
        if (obj2 != null) {
            this.f50538z = String.valueOf(obj2);
        }
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t = this.f50509a;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36658a = abstractViewOnTouchListenerC8137t.m36658a(abstractViewOnTouchListenerC8137t);
        if (abstractViewOnTouchListenerC8137tM36658a != null && (abstractViewOnTouchListenerC8137tM36732w = abstractViewOnTouchListenerC8137tM36658a.m36732w(strValueOf)) != null && (c9939vfM36675fo = abstractViewOnTouchListenerC8137tM36732w.m36675fo(strValueOf)) != null) {
            c9939vfM36675fo.m47967vf(this);
        }
        return false;
    }

    @Override // com.byazt.p654sj.InterfaceC9934a
    /* JADX INFO: renamed from: vf */
    public void mo47922vf() {
        InterfaceC11097z interfaceC11097z;
        if ((TextUtils.equals(this.f50538z, "start") || TextUtils.isEmpty(this.f50538z)) && (interfaceC11097z = this.f50516vf) != null) {
            interfaceC11097z.mo54112vf(this.f50509a, this.f50517w, this.f50515t.m54126a(), this.f50515t);
        }
    }

    @Override // com.byazt.p654sj.InterfaceC9934a
    /* JADX INFO: renamed from: a */
    public void mo47921a() {
        InterfaceC11097z interfaceC11097z;
        if ((TextUtils.equals(this.f50538z, "complete") || TextUtils.isEmpty(this.f50538z)) && (interfaceC11097z = this.f50516vf) != null) {
            interfaceC11097z.mo54112vf(this.f50509a, this.f50517w, this.f50515t.m54126a(), this.f50515t);
        }
    }
}
