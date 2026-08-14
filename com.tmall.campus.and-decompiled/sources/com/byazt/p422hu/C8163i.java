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

/* JADX INFO: renamed from: com.byazt.hu.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 775, 73})
public class C8163i extends AbstractC11027a implements InterfaceC9088cp {

    /* JADX INFO: renamed from: z */
    public C8825pw f35584z;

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

    public C8163i(Context context) {
        super(context);
        this.f35584z = new C8825pw(context, 2, C9420y.m44864qa().m44888dt());
    }

    @Override // com.byazt.p802yz.AbstractC11027a
    /* JADX INFO: renamed from: vf */
    public boolean mo36952vf(Object... objArr) {
        this.f50509a.m36718vf(this);
        if (this.f35584z == null) {
            this.f35584z = new C8825pw(this.f50511fo, 2, C9420y.m44864qa().m44888dt());
        }
        C9093h c9093hM36674fj = this.f50509a.m36674fj();
        if (c9093hM36674fj == null) {
            return false;
        }
        Map<String, Object> mapM42642a = c9093hM36674fj.m42642a();
        if (mapM42642a != null) {
            Object obj = mapM42642a.get("rotation_angle");
            if (obj instanceof Integer) {
                this.f35584z.m41100a(((Integer) obj).floatValue());
            }
            Object obj2 = mapM42642a.get("calculation_method_twist");
            if (obj2 instanceof Integer) {
                this.f35584z.m41116w(((Integer) obj2).intValue());
            }
            Object obj3 = mapM42642a.get("twist_config");
            if (obj3 instanceof JSONObject) {
                this.f35584z.m41112vf((JSONObject) obj3);
            }
            Object obj4 = mapM42642a.get("twist_interact_conf");
            if (obj4 instanceof JSONObject) {
                this.f35584z.m41102a((JSONObject) obj4);
            }
        }
        this.f35584z.m41111vf(new C8825pw.vf() { // from class: com.byazt.hu.i.1
            @Override // com.byazt.p505ln.C8825pw.vf
            /* JADX INFO: renamed from: vf */
            public void mo29568vf(int i) {
                if (C8163i.this.f50516vf == null || i != 2) {
                    return;
                }
                C8163i.this.f50516vf.mo54112vf(C8163i.this.f50509a, C8163i.this.f50517w, C8163i.this.f50515t.m54126a(), C8163i.this.f50515t);
            }
        });
        return false;
    }

    /* JADX INFO: renamed from: z */
    private int m36966z() {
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

    @Override // com.byazt.p537nb.InterfaceC9088cp
    /* JADX INFO: renamed from: dt */
    public void mo34478dt() {
        if (this.f35584z == null || !this.f50509a.m36677g().isShown()) {
            return;
        }
        this.f35584z.m41115vf(m36966z());
    }

    @Override // com.byazt.p537nb.InterfaceC9088cp
    /* JADX INFO: renamed from: i */
    public void mo34482i() {
        C8825pw c8825pw = this.f35584z;
        if (c8825pw != null) {
            c8825pw.m41101a(m36966z());
        }
    }

    @Override // com.byazt.p537nb.InterfaceC9088cp
    /* JADX INFO: renamed from: vf */
    public void mo34495vf(boolean z) {
        C8825pw c8825pw = this.f35584z;
        if (c8825pw != null) {
            if (z) {
                c8825pw.m41115vf(m36966z());
            } else {
                c8825pw.m41101a(m36966z());
            }
        }
    }
}
