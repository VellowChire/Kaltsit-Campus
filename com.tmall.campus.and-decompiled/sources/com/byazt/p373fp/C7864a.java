package com.byazt.p373fp;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.byazt.p357ew.C7716a;
import com.byazt.p369fl.HandlerC7792g;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p537nb.C9096ju;
import com.byazt.p537nb.C9101qa;
import com.byazt.p537nb.C9104vf;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.abilitykit.ability.pop.render.util.GestureAnimation;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fp.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 736, 63})
public class C7864a implements HandlerC7792g.vf {

    /* JADX INFO: renamed from: a */
    public InterfaceC9095jq f33664a;

    /* JADX INFO: renamed from: dt */
    public C9101qa f33665dt;

    /* JADX INFO: renamed from: i */
    public AbstractViewOnTouchListenerC8137t f33666i;

    /* JADX INFO: renamed from: t */
    public Context f33667t;

    /* JADX INFO: renamed from: vf */
    public int f33668vf;

    /* JADX INFO: renamed from: w */
    public Handler f33669w = new HandlerC7792g(Looper.getMainLooper(), this);

    public C7864a(Context context, C9101qa c9101qa, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        this.f33667t = context;
        this.f33665dt = c9101qa;
        this.f33666i = abstractViewOnTouchListenerC8137t;
    }

    /* JADX INFO: renamed from: vf */
    public void m34672vf(InterfaceC9095jq interfaceC9095jq) {
        this.f33664a = interfaceC9095jq;
    }

    /* JADX INFO: renamed from: vf */
    public void m34671vf() {
        C9101qa c9101qa = this.f33665dt;
        if (c9101qa == null) {
            return;
        }
        try {
            int i = Integer.parseInt(C7716a.m33684vf(c9101qa.m42687t().optString("delay"), this.f33666i.m36676fo()));
            this.f33668vf = i;
            this.f33669w.sendEmptyMessageDelayed(1001, i);
        } catch (NumberFormatException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p369fl.HandlerC7792g.vf
    /* JADX INFO: renamed from: vf */
    public void mo34317vf(Message message) {
        if (message.what != 1001) {
            return;
        }
        JSONObject jSONObjectM42687t = this.f33665dt.m42687t();
        if (TextUtils.equals(jSONObjectM42687t.optString("type"), GestureAnimation.ON_ANIMATION)) {
            String strOptString = jSONObjectM42687t.optString("nodeId");
            AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t = this.f33666i;
            AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36670dt = abstractViewOnTouchListenerC8137t.m36658a(abstractViewOnTouchListenerC8137t).m36670dt(strOptString);
            new C9096ju(abstractViewOnTouchListenerC8137tM36670dt.m36677g(), C9104vf.m42696vf(jSONObjectM42687t.optJSONObject("animatorSet"), abstractViewOnTouchListenerC8137tM36670dt)).m42650vf();
        } else {
            InterfaceC9095jq interfaceC9095jq = this.f33664a;
            if (interfaceC9095jq != null) {
                C9101qa c9101qa = this.f33665dt;
                AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t2 = this.f33666i;
                interfaceC9095jq.mo27537vf(c9101qa, abstractViewOnTouchListenerC8137t2, abstractViewOnTouchListenerC8137t2);
            }
        }
        this.f33669w.removeMessages(1001);
    }
}
