package com.byazt.p373fp;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.byazt.p357ew.C7716a;
import com.byazt.p369fl.HandlerC7792g;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p537nb.C9101qa;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p675tg.InterfaceC10114vf;
import com.mobile.auth.gatewayauth.Constant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fp.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 736, 80})
public class C7869w implements HandlerC7792g.vf {

    /* JADX INFO: renamed from: a */
    public int f33698a;

    /* JADX INFO: renamed from: dt */
    public Context f33699dt;

    /* JADX INFO: renamed from: i */
    public C9101qa f33700i;

    /* JADX INFO: renamed from: mj */
    public Handler f33701mj = new HandlerC7792g(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: t */
    public InterfaceC9095jq f33702t;

    /* JADX INFO: renamed from: vf */
    public boolean f33703vf;

    /* JADX INFO: renamed from: w */
    public AbstractViewOnTouchListenerC8137t f33704w;

    public C7869w(Context context, C9101qa c9101qa, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        this.f33699dt = context;
        this.f33700i = c9101qa;
        this.f33704w = abstractViewOnTouchListenerC8137t;
    }

    /* JADX INFO: renamed from: vf */
    public void m34699vf(InterfaceC9095jq interfaceC9095jq) {
        this.f33702t = interfaceC9095jq;
    }

    /* JADX INFO: renamed from: vf */
    public void m34698vf() {
        C9101qa c9101qa = this.f33700i;
        if (c9101qa == null) {
            return;
        }
        JSONObject jSONObjectM42687t = c9101qa.m42687t();
        try {
            this.f33698a = Integer.parseInt(C7716a.m33684vf(jSONObjectM42687t.optString("interval", Constant.CODE_GET_TOKEN_SUCCESS), this.f33704w.m36676fo()));
            this.f33703vf = jSONObjectM42687t.optBoolean("repeat");
            this.f33701mj.sendEmptyMessageDelayed(1001, this.f33698a);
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
        InterfaceC9095jq interfaceC9095jq = this.f33702t;
        if (interfaceC9095jq != null) {
            C9101qa c9101qa = this.f33700i;
            AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t = this.f33704w;
            interfaceC9095jq.mo27537vf(c9101qa, abstractViewOnTouchListenerC8137t, abstractViewOnTouchListenerC8137t);
        }
        if (this.f33703vf) {
            this.f33701mj.sendEmptyMessageDelayed(1001, this.f33698a);
        } else {
            this.f33701mj.removeMessages(1001);
        }
    }
}
