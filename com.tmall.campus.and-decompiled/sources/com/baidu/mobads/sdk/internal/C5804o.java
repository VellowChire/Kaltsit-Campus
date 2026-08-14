package com.baidu.mobads.sdk.internal;

import android.content.Context;
import com.anythink.core.common.p119f.C4576a;
import com.baidu.mobads.sdk.api.CpuChannelListManager;
import com.baidu.mobads.sdk.api.IAdInterListener;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.o */
/* JADX INFO: loaded from: classes2.dex */
public class C5804o extends C5698ae {

    /* JADX INFO: renamed from: t */
    private CpuChannelListManager.CpuChannelListListener f21674t;

    /* JADX INFO: renamed from: u */
    private String f21675u;

    /* JADX INFO: renamed from: v */
    private int f21676v;

    public C5804o(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public void m18598a(CpuChannelListManager.CpuChannelListListener cpuChannelListListener) {
        this.f21674t = cpuChannelListListener;
    }

    /* JADX INFO: renamed from: a */
    public void m18599a(String str, int i) {
        this.f21675u = str;
        this.f21676v = i;
    }

    @Override // com.baidu.mobads.sdk.internal.C5698ae, com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17923a() {
        if (this.f21278m == null) {
            this.f21279n = false;
            return;
        }
        this.f21279n = true;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(IAdInterListener.AdReqParam.PROD, "cpu");
            this.f21278m.createProdHandler(jSONObject2);
            C5805p c5805p = new C5805p(this);
            this.f21278m.addEventListener(C5823z.f21874ar, c5805p);
            this.f21278m.addEventListener(C5823z.f21875as, c5805p);
            jSONObject.put("appsid", this.f21675u);
            jSONObject.put("subChannelId", this.f21676v);
            jSONObject.put(C4576a.a.f11990b, "cpu_channelIds");
        } catch (Exception e) {
            e.printStackTrace();
        }
        m18191a(jSONObject);
    }
}
