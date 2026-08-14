package com.byazt.p537nb;

import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nb.qa */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 166, 50})
public class C9101qa {

    /* JADX INFO: renamed from: a */
    public int f40354a;

    /* JADX INFO: renamed from: dt */
    public C9101qa f40355dt;

    /* JADX INFO: renamed from: i */
    public C9101qa f40356i;

    /* JADX INFO: renamed from: t */
    public JSONObject f40357t;

    /* JADX INFO: renamed from: vf */
    public AbstractViewOnTouchListenerC8137t f40358vf;

    /* JADX INFO: renamed from: vf */
    public AbstractViewOnTouchListenerC8137t m42688vf() {
        return this.f40358vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m42690vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        this.f40358vf = abstractViewOnTouchListenerC8137t;
    }

    /* JADX INFO: renamed from: a */
    public int m42684a() {
        return this.f40354a;
    }

    /* JADX INFO: renamed from: vf */
    public void m42689vf(int i) {
        this.f40354a = i;
    }

    /* JADX INFO: renamed from: t */
    public JSONObject m42687t() {
        return this.f40357t;
    }

    /* JADX INFO: renamed from: vf */
    public void m42692vf(JSONObject jSONObject) {
        this.f40357t = jSONObject;
    }

    /* JADX INFO: renamed from: dt */
    public C9101qa m42686dt() {
        return this.f40355dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m42691vf(C9101qa c9101qa) {
        this.f40355dt = c9101qa;
    }

    /* JADX INFO: renamed from: a */
    public void m42685a(C9101qa c9101qa) {
        this.f40356i = c9101qa;
    }

    public String toString() {
        return "UGenEvent{mWidget=" + this.f40358vf + ", mEventType=" + this.f40354a + ", mEvent=" + this.f40357t + DinamicTokenizer.TokenRBR;
    }
}
