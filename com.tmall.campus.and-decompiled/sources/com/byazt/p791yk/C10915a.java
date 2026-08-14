package com.byazt.p791yk;

import com.byazt.p483kk.C8651a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yk.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1012, 63})
public class C10915a {

    /* JADX INFO: renamed from: vf */
    public static volatile C10915a f49520vf;

    /* JADX INFO: renamed from: a */
    public List<vf> f49521a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: com.byazt.yk.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1012, 108})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public JSONObject f49522a;

        /* JADX INFO: renamed from: vf */
        public C10916dt f49523vf;

        public vf(C10916dt c10916dt, JSONObject jSONObject) {
            this.f49523vf = c10916dt;
            this.f49522a = jSONObject;
        }

        /* JADX INFO: renamed from: vf */
        public C10916dt m53235vf() {
            return this.f49523vf;
        }

        /* JADX INFO: renamed from: a */
        public JSONObject m53234a() {
            return C10922vf.m53283vf(this.f49523vf, this.f49522a);
        }
    }

    private C10915a() {
    }

    /* JADX INFO: renamed from: vf */
    public static C10915a m53230vf() {
        if (f49520vf == null) {
            synchronized (C10915a.class) {
                try {
                    if (f49520vf == null) {
                        f49520vf = new C10915a();
                    }
                } finally {
                }
            }
        }
        return f49520vf;
    }

    /* JADX INFO: renamed from: a */
    public List<vf> m53231a() {
        return this.f49521a;
    }

    /* JADX INFO: renamed from: vf */
    public void m53233vf(C10916dt c10916dt, JSONObject jSONObject) {
        C8651a.m40009vf(MediationConstant.TAG, "--==-- event 保存到埋点辅助模块");
        this.f49521a.add(new vf(c10916dt, jSONObject));
    }

    /* JADX INFO: renamed from: t */
    public void m53232t() {
        C8651a.m40009vf(MediationConstant.TAG, "--==-- event 清空埋点辅助模块");
        List<vf> list = this.f49521a;
        if (list != null) {
            list.clear();
        }
    }
}
