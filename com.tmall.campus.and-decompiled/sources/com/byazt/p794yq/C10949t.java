package com.byazt.p794yq;

import android.util.SparseArray;
import com.byazt.p468js.C8567dt;
import com.byazt.p575oy.C9417w;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p634rp.InterfaceC9813lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p721vl.C10341a;
import com.byazt.p721vl.InterfaceC10342vf;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yq.t */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 737, 15})
public class C10949t implements InterfaceC9813lg, Function {

    /* JADX INFO: renamed from: a */
    public long f50038a;

    /* JADX INFO: renamed from: vf */
    public final long f50039vf = 60000;

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                onExceptionEvent((String) sparseArray.get(1), (JSONObject) sparseArray.get(2), (Throwable) sparseArray.get(3));
                break;
            case 2:
                onStatsEvent((String) sparseArray.get(1), (JSONObject) sparseArray.get(2));
                break;
            case 3:
                onStatsEvent((String) sparseArray.get(1), (JSONObject) sparseArray.get(2), (JSONObject) sparseArray.get(3));
                break;
            case 4:
                onAppLogMiscEvent((String) sparseArray.get(1), (JSONObject) sparseArray.get(2));
                break;
            case 5:
                onAdEventReport((String) sparseArray.get(1), (String) sparseArray.get(2), (String) sparseArray.get(3), (String) sparseArray.get(4));
                break;
            case 6:
                Object obj2 = sparseArray.get(1);
                Object obj3 = sparseArray.get(2);
                Object obj4 = sparseArray.get(3);
                Object obj5 = sparseArray.get(4);
                Object obj6 = sparseArray.get(5);
                Object obj7 = sparseArray.get(6);
                Object c10341a = sparseArray.get(7);
                if (c10341a != null) {
                    c10341a = new C10341a((Function) c10341a);
                }
                onAdEventReport((String) obj2, (String) obj3, (String) obj4, (String) obj5, (String) obj6, (JSONObject) obj7, (InterfaceC10342vf) c10341a);
                break;
        }
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9813lg
    public void onExceptionEvent(String str, JSONObject jSONObject, Throwable th) {
        if (str == null || (!"okhttp_connectFailed".equals(str) && !"okhttp_callFailed".equals(str))) {
            C10944h.m53426vf().m53489vf(str, jSONObject, th);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f50038a > 60000) {
            C10944h.m53426vf().m53489vf(str, jSONObject, th);
            this.f50038a = jCurrentTimeMillis;
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9813lg
    public void onStatsEvent(String str, JSONObject jSONObject) {
        C10944h.m53426vf().m53488vf(str, jSONObject);
    }

    @Override // com.byazt.p634rp.InterfaceC9813lg
    public void onStatsEvent(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        C10944h.m53426vf().m53490vf(str, jSONObject, jSONObject2);
    }

    @Override // com.byazt.p634rp.InterfaceC9813lg
    public void onAppLogMiscEvent(String str, JSONObject jSONObject) {
        C9417w.m44837vf().m44848vf(str, jSONObject);
    }

    @Override // com.byazt.p634rp.InterfaceC9813lg
    public void onAdEventReport(String str, String str2, String str3, String str4) {
        C8567dt.m39510vf(str, str2, str3, str4, (InterfaceC10342vf) null);
    }

    @Override // com.byazt.p634rp.InterfaceC9813lg
    public void onAdEventReport(String str, String str2, String str3, String str4, String str5, JSONObject jSONObject, InterfaceC10342vf interfaceC10342vf) {
        C8567dt.m39511vf(str, str2, str3, str4, str5, jSONObject, interfaceC10342vf);
    }
}
