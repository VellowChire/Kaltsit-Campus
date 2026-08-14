package com.byazt.p422hu;

import android.content.Context;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p505ln.C8825pw;
import com.byazt.p537nb.C9093h;
import com.byazt.p537nb.C9100ot;
import com.byazt.p537nb.InterfaceC9088cp;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p802yz.AbstractC11027a;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hu.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 775, 71})
public class C8162dt extends AbstractC11027a implements InterfaceC9088cp {

    /* JADX INFO: renamed from: z */
    public C8825pw f35582z;

    @Override // com.byazt.p537nb.InterfaceC9088cp
    /* JADX INFO: renamed from: a */
    public void mo34475a() {
    }

    @Override // com.byazt.p537nb.InterfaceC9088cp
    /* JADX INFO: renamed from: t */
    public void mo34487t() {
    }

    @Override // com.byazt.p537nb.InterfaceC9088cp
    /* JADX INFO: renamed from: vf */
    public void mo34489vf() {
    }

    @Override // com.byazt.p537nb.InterfaceC9088cp
    /* JADX INFO: renamed from: vf */
    public void mo34493vf(C9100ot c9100ot) {
    }

    @Override // com.byazt.p537nb.InterfaceC9088cp
    /* JADX INFO: renamed from: vf */
    public void mo34494vf(JSONObject jSONObject) {
    }

    public C8162dt(Context context) {
        super(context);
        this.f35582z = new C8825pw(context, 1, C9420y.m44864qa().m44888dt());
    }

    /* JADX INFO: renamed from: z */
    private int m36959z() {
        JSONObject jSONObjectM42644vf;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t = this.f50509a;
        if (abstractViewOnTouchListenerC8137t == null) {
            return 0;
        }
        JSONObject jSONObjectM36676fo = abstractViewOnTouchListenerC8137t.m36676fo();
        if (jSONObjectM36676fo != null) {
            return jSONObjectM36676fo.optInt("meta_hashcode", 0);
        }
        C9093h c9093hM36674fj = this.f50509a.m36674fj();
        if (c9093hM36674fj == null || (jSONObjectM42644vf = c9093hM36674fj.m42644vf()) == null) {
            return 0;
        }
        return jSONObjectM42644vf.optInt("meta_hashcode", 0);
    }

    @Override // com.byazt.p802yz.AbstractC11027a
    /* JADX INFO: renamed from: vf */
    public boolean mo36952vf(Object... objArr) {
        Map<String, Object> mapM42642a;
        this.f50509a.m36718vf(this);
        if (this.f35582z == null) {
            this.f35582z = new C8825pw(this.f50511fo, 1, C9420y.m44864qa().m44888dt());
        }
        C9093h c9093hM36674fj = this.f50509a.m36674fj();
        if (c9093hM36674fj == null || (mapM42642a = c9093hM36674fj.m42642a()) == null) {
            return false;
        }
        Object obj = mapM42642a.get("shake_value");
        if (obj instanceof Integer) {
            this.f35582z.m41108vf(((Integer) obj).floatValue());
        }
        Object obj2 = mapM42642a.get("calculation_method");
        if (obj2 instanceof Integer) {
            this.f35582z.m41104i(((Integer) obj2).intValue());
        }
        Object obj3 = mapM42642a.get("shake_interact_conf");
        if (obj3 instanceof JSONObject) {
            this.f35582z.m41107t((JSONObject) obj3);
        }
        Object obj4 = mapM42642a.get("rotation_angle");
        if (obj4 instanceof Integer) {
            this.f35582z.m41100a(((Integer) obj4).floatValue());
        }
        Object obj5 = mapM42642a.get("twist_config");
        if (obj5 instanceof JSONObject) {
            this.f35582z.m41112vf((JSONObject) obj5);
        }
        Object obj6 = mapM42642a.get("twist_interact_conf");
        if (obj6 instanceof JSONObject) {
            this.f35582z.m41102a((JSONObject) obj6);
        }
        Object obj7 = mapM42642a.get("calculation_method_twist");
        if (!(obj7 instanceof Integer)) {
            return false;
        }
        this.f35582z.m41116w(((Integer) obj7).intValue());
        return false;
    }

    @Override // com.byazt.p537nb.InterfaceC9088cp
    /* JADX INFO: renamed from: dt */
    public void mo34478dt() {
        if (this.f35582z == null || !this.f50509a.m36677g().isShown()) {
            return;
        }
        this.f35582z.m41111vf(new C8825pw.vf() { // from class: com.byazt.hu.dt.1
            @Override // com.byazt.p505ln.C8825pw.vf
            /* JADX INFO: renamed from: vf */
            public void mo29568vf(int i) {
                if (C8162dt.this.f50516vf == null || i != 1) {
                    return;
                }
                C8162dt.this.f50516vf.mo54112vf(C8162dt.this.f50509a, C8162dt.this.f50517w, C8162dt.this.f50515t.m54126a(), C8162dt.this.f50515t);
            }
        });
        this.f35582z.m41115vf(m36959z());
    }

    @Override // com.byazt.p537nb.InterfaceC9088cp
    /* JADX INFO: renamed from: i */
    public void mo34482i() {
        C8825pw c8825pw = this.f35582z;
        if (c8825pw != null) {
            c8825pw.m41101a(m36959z());
        }
    }

    @Override // com.byazt.p537nb.InterfaceC9088cp
    /* JADX INFO: renamed from: vf */
    public void mo34495vf(boolean z) {
        C8825pw c8825pw = this.f35582z;
        if (c8825pw != null) {
            if (z) {
                c8825pw.m41115vf(m36959z());
            } else {
                c8825pw.m41101a(m36959z());
            }
        }
    }
}
