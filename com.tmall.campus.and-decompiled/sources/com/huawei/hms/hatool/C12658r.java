package com.huawei.hms.hatool;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.aes.AesCbc;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.hatool.r */
/* JADX INFO: loaded from: classes5.dex */
public class C12658r implements InterfaceC12660s {

    /* JADX INFO: renamed from: a */
    public List<C12656q> f53408a;

    /* JADX INFO: renamed from: b */
    public AbstractC12652o f53409b;

    /* JADX INFO: renamed from: c */
    public AbstractC12654p f53410c;

    /* JADX INFO: renamed from: d */
    public InterfaceC12660s f53411d;

    /* JADX INFO: renamed from: e */
    public String f53412e = "";

    /* JADX INFO: renamed from: f */
    public String f53413f;

    public C12658r(String str) {
        this.f53413f = str;
    }

    @Override // com.huawei.hms.hatool.InterfaceC12660s
    /* JADX INFO: renamed from: a */
    public JSONObject mo56739a() {
        String str;
        List<C12656q> list = this.f53408a;
        if (list == null || list.size() == 0) {
            str = "Not have actionEvent to send";
        } else if (this.f53409b == null || this.f53410c == null || this.f53411d == null) {
            str = "model in wrong format";
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ProtocolConst.VAL_POSITION_HEADER, this.f53409b.mo56739a());
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObjectMo56739a = this.f53411d.mo56739a();
            jSONObjectMo56739a.put("properties", this.f53410c.mo56739a());
            try {
                jSONObjectMo56739a.put("events_global_properties", new JSONObject(this.f53412e));
            } catch (JSONException unused) {
                jSONObjectMo56739a.put("events_global_properties", this.f53412e);
            }
            jSONObject2.put("events_common", jSONObjectMo56739a);
            JSONArray jSONArray = new JSONArray();
            Iterator<C12656q> it = this.f53408a.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectMo56739a2 = it.next().mo56739a();
                if (jSONObjectMo56739a2 != null) {
                    jSONArray.put(jSONObjectMo56739a2);
                } else {
                    C12672y.m57059e("hmsSdk", "custom event is empty,delete this event");
                }
            }
            jSONObject2.put("events", jSONArray);
            try {
                String strByteArray2HexStr = HexUtil.byteArray2HexStr(AesCbc.encrypt(C12659r0.m56988a(jSONObject2.toString().getBytes("UTF-8")), HexUtil.hexStr2ByteArray(this.f53413f)));
                if (TextUtils.isEmpty(strByteArray2HexStr)) {
                    C12672y.m57059e("hmsSdk", "eventInfo encrypt failed,report over!");
                    return null;
                }
                jSONObject.put("event", strByteArray2HexStr);
                return jSONObject;
            } catch (UnsupportedEncodingException unused2) {
                str = "getBitZip(): Unsupported coding : utf-8";
            }
        }
        C12672y.m57059e("hmsSdk", str);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m56977a(C12619c1 c12619c1) {
        this.f53411d = c12619c1;
    }

    /* JADX INFO: renamed from: a */
    public void m56978a(AbstractC12652o abstractC12652o) {
        this.f53409b = abstractC12652o;
    }

    /* JADX INFO: renamed from: a */
    public void m56979a(AbstractC12654p abstractC12654p) {
        this.f53410c = abstractC12654p;
    }

    /* JADX INFO: renamed from: a */
    public void m56980a(String str) {
        if (str != null) {
            this.f53412e = str;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m56981a(List<C12656q> list) {
        this.f53408a = list;
    }
}
