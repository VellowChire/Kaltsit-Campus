package com.amap.api.col.p094s;

import android.content.Context;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.core.AMapException;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import java.util.Hashtable;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.g */
/* JADX INFO: compiled from: CloudSearchIdHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4246g extends AbstractC4245f<C4121ae, CloudItemDetail> {
    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        return null;
    }

    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo5698a(String str) throws AMapException {
        return m6592c(str);
    }

    public C4246g(Context context, C4121ae c4121ae) {
        super(context, c4121ae);
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6608e() + "/datasearch/id";
    }

    /* JADX INFO: renamed from: c */
    public static CloudItemDetail m6592c(String str) throws AMapException {
        if (str == null || str.equals("")) {
            return null;
        }
        try {
            return m6593d(new JSONObject(str));
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static CloudItemDetail m6593d(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayM6587a = AbstractC4245f.m6587a(jSONObject);
        if (jSONArrayM6587a == null || jSONArrayM6587a.length() <= 0) {
            return null;
        }
        JSONObject jSONObject2 = jSONArrayM6587a.getJSONObject(0);
        CloudItemDetail cloudItemDetailM6590c = AbstractC4245f.m6590c(jSONObject2);
        AbstractC4245f.m6588a(cloudItemDetailM6590c, jSONObject2);
        return cloudItemDetailM6590c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: e */
    public final Map<String, String> mo5789e() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("key", C4161br.m5925f(((AbstractC4116a) this).f8085e));
        hashtable.put("layerId", ((C4121ae) ((AbstractC4116a) this).f8082b).f8098a);
        hashtable.put("output", "json");
        hashtable.put("id", ((C4121ae) ((AbstractC4116a) this).f8082b).f8099b);
        String strM5991a = C4164bu.m5991a();
        String strM5993a = C4164bu.m5993a(((AbstractC4116a) this).f8085e, strM5991a, C4174cd.m6165b(hashtable));
        hashtable.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, strM5991a);
        hashtable.put("scode", strM5993a);
        return hashtable;
    }
}
