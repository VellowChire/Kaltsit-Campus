package com.byazt.ckv;

import android.view.View;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7115tn;
import com.byazt.p271az.C7116u;
import com.byazt.p339dz.C7587a;
import com.byazt.p339dz.C7589i;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.tpb.AbstractC10135fo;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ckv.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 690, 15})
public abstract class AbstractC7403t implements InterfaceC7400a {

    /* JADX INFO: renamed from: a */
    public C7088k f31159a;

    /* JADX INFO: renamed from: dt */
    public C7587a f31160dt;

    /* JADX INFO: renamed from: i */
    public C7589i f31161i;

    /* JADX INFO: renamed from: mj */
    public int f31162mj = 0;

    /* JADX INFO: renamed from: t */
    public C7088k f31163t;

    /* JADX INFO: renamed from: vf */
    public boolean f31164vf;

    /* JADX INFO: renamed from: w */
    public TTBaseVideoActivity f31165w;

    public AbstractC7403t(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k, C7587a c7587a, C7589i c7589i, boolean z) {
        this.f31165w = tTBaseVideoActivity;
        this.f31159a = c7088k;
        this.f31160dt = c7587a;
        this.f31161i = c7589i;
        this.f31164vf = z;
    }

    @Override // com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: t */
    public void mo31177t(View view) {
        m31182vf(1);
    }

    @Override // com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: vf */
    public void mo31178vf(View view) {
        m31182vf(2);
    }

    @Override // com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: a */
    public void mo31173a(View view) {
        m31182vf(3);
    }

    @Override // com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: dt */
    public void mo31174dt(View view) {
        m31182vf(4);
    }

    @Override // com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: i */
    public void mo31175i(View view) {
        m31182vf(5);
        this.f31165w.mo35956y(3);
    }

    @Override // com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: w */
    public void mo31179w(View view) {
        m31182vf(6);
    }

    @Override // com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: mj */
    public void mo31176mj(View view) {
        m31182vf(7);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m31184vf() {
        if (C7115tn.m28855ju(this.f31159a) || C7116u.m28868a() <= 0) {
            return false;
        }
        int i = this.f31162mj;
        this.f31162mj = i + 1;
        if (i < C7116u.m28868a()) {
            return false;
        }
        C10944h.m53426vf().m53475vf(this.f31159a, "stats_reward_full_close_force", this.f31165w.m35898jr().m32567vf(new JSONObject()));
        this.f31165w.finish();
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void m31182vf(int i) {
        this.f31165w.m35877dd();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("topImpl", getClass().getName());
            jSONObject.put("topType", i);
        } catch (Throwable unused) {
        }
        C10944h.m53426vf().m53475vf(this.f31159a, "stats_reward_full_top_handle", jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public void m31183vf(C7088k c7088k) {
        this.f31163t = c7088k;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m31185vf(AbstractC10135fo abstractC10135fo) {
        C7088k c7088k = this.f31163t;
        if (c7088k != null) {
            return this.f31165w.m35948vf(c7088k, abstractC10135fo);
        }
        return this.f31165w.m35948vf(this.f31159a, abstractC10135fo);
    }
}
