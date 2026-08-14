package com.byazt.p269ax;

import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p537nb.C9101qa;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p815zl.C11095w;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ax.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1520, 63})
public abstract class AbstractC7055a implements InterfaceC9095jq {

    /* JADX INFO: renamed from: a */
    public String f28766a;

    /* JADX INFO: renamed from: dt */
    public JSONObject f28767dt;

    /* JADX INFO: renamed from: vf */
    public InterfaceC9095jq f28770vf;

    /* JADX INFO: renamed from: t */
    public boolean f28769t = true;

    /* JADX INFO: renamed from: i */
    public boolean f28768i = false;

    /* JADX INFO: renamed from: t */
    public abstract void mo27535t(C9101qa c9101qa, InterfaceC9095jq.a aVar, InterfaceC9095jq.vf vfVar);

    public AbstractC7055a(InterfaceC9095jq interfaceC9095jq) {
        this.f28770vf = interfaceC9095jq;
    }

    /* JADX INFO: renamed from: vf */
    public void m27539vf(JSONObject jSONObject) {
        this.f28767dt = jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public void m27538vf(String str) {
        this.f28766a = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m27540vf(boolean z) {
        this.f28769t = z;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m27541vf() {
        String str;
        return this.f28769t && (str = this.f28766a) != null && "3".compareTo(str) <= 0 && this.f28767dt != null;
    }

    /* JADX INFO: renamed from: a */
    public void m27534a(boolean z) {
        this.f28768i = z;
    }

    @Override // com.byazt.p537nb.InterfaceC9095jq
    /* JADX INFO: renamed from: vf */
    public void mo27537vf(C9101qa c9101qa, InterfaceC9095jq.a aVar, InterfaceC9095jq.vf vfVar) {
        if (m27541vf()) {
            mo27535t(c9101qa, aVar, vfVar);
        } else {
            m27533a(c9101qa, aVar, vfVar);
        }
    }

    @Override // com.byazt.p537nb.InterfaceC9095jq
    /* JADX INFO: renamed from: vf */
    public void mo27536vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
        InterfaceC9095jq interfaceC9095jq = this.f28770vf;
        if (interfaceC9095jq == null) {
            return;
        }
        interfaceC9095jq.mo27536vf(abstractViewOnTouchListenerC8137t, str, vfVar);
    }

    /* JADX INFO: renamed from: a */
    public void m27533a(C9101qa c9101qa, InterfaceC9095jq.a aVar, InterfaceC9095jq.vf vfVar) {
        InterfaceC9095jq interfaceC9095jq = this.f28770vf;
        if (interfaceC9095jq == null) {
            return;
        }
        interfaceC9095jq.mo27537vf(c9101qa, aVar, vfVar);
    }
}
