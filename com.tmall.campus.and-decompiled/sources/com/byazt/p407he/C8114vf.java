package com.byazt.p407he;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.byazt.p298ce.C7335vf;
import com.byazt.p444iq.C8392a;
import com.byazt.p479kg.InterfaceC8605mj;
import com.byazt.p502lj.C8797vf;
import com.byazt.p504ll.AbstractC8803vf;
import com.byazt.p600qa.C9552ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p694uc.C10200vf;
import com.byazt.p735wa.C10399vf;
import com.byazt.p775xr.C10823vf;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.he.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1672, 16})
public class C8114vf extends AbstractC8803vf {

    /* JADX INFO: renamed from: i */
    public final Map<String, C10399vf> f35082i;

    /* JADX INFO: renamed from: w */
    public final List<String> f35083w;

    public C8114vf(Context context, C8392a c8392a, C10200vf c10200vf) {
        super(context, c8392a, c10200vf);
        this.f35082i = new HashMap();
        this.f35083w = new ArrayList();
    }

    @Override // com.byazt.p504ll.AbstractC8803vf
    /* JADX INFO: renamed from: vf */
    public List<String> mo36485vf() {
        this.f35083w.add("d_i0");
        this.f35083w.add("d_a0");
        return this.f35083w;
    }

    /* JADX INFO: renamed from: vf */
    public void m36487vf(final JSONObject jSONObject, final String str) {
        C10823vf.m52894vf("__kite", "doReport");
        C7335vf.m30975vf().postDelayed(new Runnable() { // from class: com.byazt.he.vf.1
            @Override // java.lang.Runnable
            public void run() {
                C10823vf.m52894vf("__kite", "run()");
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObjectM45810vf = C9552ju.m45810vf(jSONObject, str);
                    String strM49827vf = C8114vf.this.f39062t.m49827vf("d_data");
                    if (!TextUtils.isEmpty(strM49827vf)) {
                        jSONObject2.putOpt("message", AtomString.ATOM_ok);
                        jSONObject2.putOpt("data", strM49827vf);
                        C10823vf.m52894vf("__kite", "config from cache");
                    } else {
                        JSONObject jSONObject3 = new JSONObject();
                        String strM45794a = C9552ju.m45794a(jSONObjectM45810vf);
                        jSONObject3.putOpt(ProtocolConst.VAL_POSITION_HEADER, strM45794a);
                        if (C10823vf.m52889a()) {
                            C10823vf.m52894vf("__kite", "config 请求header进行sword加密：加密内容：".concat(String.valueOf(jSONObjectM45810vf)));
                            C10823vf.m52894vf("__kite", "config 请求header进行sword加密：加密结果：".concat(String.valueOf(strM45794a)));
                        }
                        jSONObject3.putOpt("fetch_config", Boolean.TRUE);
                        jSONObject3.putOpt("client_time", Long.valueOf(System.currentTimeMillis() / 1000));
                        jSONObject2 = C8797vf.m40931vf(C8114vf.this.f39060a, jSONObject3, C8114vf.this.m40972vf(jSONObjectM45810vf));
                        C10823vf.m52894vf("__kite", "config from server.");
                    }
                    if (C10823vf.m52889a()) {
                        C10823vf.m52894vf("__kite", "config: ".concat(String.valueOf(jSONObject2)));
                    }
                    C8114vf.this.f39061dt.m38437vf(jSONObject2);
                    C8114vf.this.m36486vf(5L);
                    C8114vf.this.m36484a();
                    C8114vf.this.m36480t();
                    C8114vf.this.m36475a(jSONObjectM45810vf);
                } catch (Exception e) {
                    C10823vf.m52890dt("__kite", "error " + e.getMessage());
                }
            }
        }, this.f39061dt.m38435t());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m36480t() {
        for (Map.Entry<String, C10399vf> entry : this.f35082i.entrySet()) {
            if (TextUtils.equals(entry.getKey(), "d_i0")) {
                JSONObject jSONObjectM50797a = entry.getValue().m50797a();
                InterfaceC8605mj interfaceC8605mjM45816w = C9552ju.m45816w();
                if (interfaceC8605mjM45816w != null && jSONObjectM50797a != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObjectM50797a.optJSONObject("data");
                    ArrayList arrayList = new ArrayList();
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        arrayList.add(itKeys.next());
                    }
                    String[] strArr = (String[]) arrayList.toArray(new String[0]);
                    int[] iArr = new int[strArr.length];
                    for (int i = 0; i < strArr.length; i++) {
                        iArr[i] = jSONObjectOptJSONObject.optInt(strArr[i]);
                    }
                    interfaceC8605mjM45816w.mo39824vf(strArr, iArr, false);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m36486vf(long j) {
        Map<String, JSONObject> mapM38436vf = this.f39061dt.m38436vf();
        if (mapM38436vf.isEmpty()) {
            C10823vf.m52894vf("__kite", "map is empty");
        } else {
            m40971vf(mapM38436vf, j);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m36484a() {
        if (this.f39063vf.size() <= 0) {
            C10823vf.m52894vf("__kite", "return");
            return;
        }
        for (int i = 0; i < this.f39063vf.size(); i++) {
            try {
                C10399vf c10399vf = this.f39063vf.get(i).get();
                this.f35082i.put(c10399vf.m50801vf(), c10399vf);
                if (C10823vf.m52889a()) {
                    C10823vf.m52894vf("__kite", "result: ".concat(String.valueOf(c10399vf)));
                }
            } catch (Exception e) {
                C10823vf.m52890dt("__kite", "error " + e.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m36475a(final JSONObject jSONObject) {
        if (this.f35082i.size() <= 0) {
            return;
        }
        final JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<String, C10399vf> entry : this.f35082i.entrySet()) {
            try {
                JSONObject jSONObjectM50797a = entry.getValue().m50797a();
                jSONObject2.putOpt(entry.getKey(), C9552ju.m45794a(jSONObjectM50797a));
                if (C10823vf.m52889a()) {
                    C10823vf.m52894vf("__kite", "report 请求data中的字段进行sword加密：加密内容：".concat(String.valueOf(jSONObjectM50797a)));
                }
            } catch (JSONException e) {
                C10823vf.m52890dt("__kite", "error " + e.getMessage());
            }
        }
        C7335vf.m30977vf(new Runnable() { // from class: com.byazt.he.vf.2
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject.putOpt("device_type", Build.MODEL);
                    jSONObject.putOpt("device_platform", "android");
                    jSONObject3.putOpt(ProtocolConst.VAL_POSITION_HEADER, C9552ju.m45794a(jSONObject));
                    if (C10823vf.m52889a()) {
                        C10823vf.m52894vf("__kite", "report 请求header进行sword加密：加密内容：" + jSONObject);
                    }
                    jSONObject3.putOpt("client_time", Long.valueOf(System.currentTimeMillis() / 1000));
                    jSONObject3.putOpt("data", jSONObject2);
                    jSONObject3.putOpt("version", Integer.valueOf(C8114vf.this.f39061dt.m38433a()));
                } catch (Exception e2) {
                    C10823vf.m52894vf("__kite", "error: " + e2.getMessage());
                }
                JSONObject jSONObjectM40931vf = C8797vf.m40931vf(C8114vf.this.f39060a, jSONObject3, C8114vf.this.m40972vf(jSONObject));
                if (C10823vf.m52889a()) {
                    C10823vf.m52891t("__kite", "response:".concat(String.valueOf(jSONObjectM40931vf)));
                }
                C8114vf.this.f39061dt.m38434a(jSONObjectM40931vf);
            }
        });
    }
}
