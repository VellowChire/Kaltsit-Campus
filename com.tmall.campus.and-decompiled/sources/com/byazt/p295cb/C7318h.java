package com.byazt.p295cb;

import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p526mq.C8962vf;
import com.byazt.p532mx.InterfaceC9011jq;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cb.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2, 417})
public class C7318h implements InterfaceC9011jq {
    @Override // com.byazt.p532mx.InterfaceC9011jq
    /* JADX INFO: renamed from: vf */
    public void mo30717vf(DownloadInfo downloadInfo, int i, int i2) {
        C8782a c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("reserve_wifi_source", Integer.valueOf(i2));
            jSONObject.putOpt("reserve_wifi_status", Integer.valueOf(i));
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        C8962vf.m41961vf().m41983vf("pause_reserve_wifi", jSONObject, c8782aM40720vf);
    }
}
