package com.smartdigimkt.p1447z3;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.bridge.C4489a;
import com.smartdigimkt.p1297b3.AbstractC17552s;
import com.smartdigimkt.p1304c3.C17613c;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.C18077f;
import com.smartdigimkt.p1407t.C18932l;
import com.smartdigimkt.p1407t.RunnableC18924d;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1446z2.AbstractC19302b;
import com.smartdigimkt.sdk.api.ISDMAdManager;
import com.smartdigimkt.sdk.core.bridge.entity.LoadInfoEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.z3.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C19305c implements ISDMAdManager {

    /* JADX INFO: renamed from: a */
    public static volatile C19305c f71129a;

    /* JADX INFO: renamed from: a */
    public static C19305c m78407a() {
        if (f71129a == null) {
            synchronized (C19305c.class) {
                try {
                    if (f71129a == null) {
                        f71129a = new C19305c();
                    }
                } finally {
                }
            }
        }
        return f71129a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007c A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:4:0x0007, B:6:0x000d, B:8:0x0018, B:13:0x0028, B:15:0x002e, B:17:0x004f, B:18:0x005c, B:22:0x0069, B:24:0x0073, B:25:0x0078, B:26:0x007c, B:28:0x0086, B:30:0x008d), top: B:43:0x0007 }] */
    @Override // com.smartdigimkt.sdk.api.ISDMAdManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void getBidTokenJSONObject(Map map, ISDMAdManager.BidTokenCallBack bidTokenCallBack) {
        if (map != null) {
            try {
                if (map.isEmpty()) {
                    if (C19229g.m78213f().m78231k()) {
                        Log.w("SDMAdManager", "getBidTokenJSONObject fail with empty extraMap");
                    }
                    if (bidTokenCallBack != null) {
                        bidTokenCallBack.onComplete(null);
                    }
                } else {
                    Object obj = map.get(C4489a.a.f10528c);
                    LoadInfoEntity loadInfoEntity = obj instanceof Bundle ? (LoadInfoEntity) AbstractC19302b.m78403a((Bundle) obj, LoadInfoEntity.class) : null;
                    if (loadInfoEntity != null && loadInfoEntity.getRequestInfoEntity() != null) {
                        C18016a c18016aConvertToBaseAdRequestInfo = loadInfoEntity.getRequestInfoEntity().convertToBaseAdRequestInfo();
                        C18932l c18932lM77862a = C18932l.m77862a();
                        C19304b c19304b = new C19304b(this, bidTokenCallBack, map, c18016aConvertToBaseAdRequestInfo);
                        c18932lM77862a.getClass();
                        C19202e.m78157a().getClass();
                        if (C19202e.m78158b()) {
                            C19202e.m78157a().m78165c(new RunnableC18924d(c18932lM77862a, c19304b));
                        } else {
                            c18932lM77862a.m77866a(c19304b);
                        }
                        return;
                    }
                    if (bidTokenCallBack != null) {
                        if (C19229g.m78213f().m78231k()) {
                            Log.w("SDMAdManager", "getBidTokenJSONObject fail with loadInfoEntity == null");
                        }
                        bidTokenCallBack.onComplete(null);
                    }
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        C19111d.m78055c().m78060e();
    }

    @Override // com.smartdigimkt.sdk.api.ISDMAdManager
    public final JSONObject getDirectlyBidTokenJSONObject(Context context, Map map, Map map2) {
        if (map2 == null) {
            return null;
        }
        try {
            if (map2.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map2.entrySet()) {
                arrayList.add((String) entry.getKey());
                C17613c.m76582a(context).m76580a((String) entry.getKey(), (String) entry.getValue());
            }
            JSONObject jSONObject = new JSONObject();
            ArrayList<C18077f> arrayListM76577a = C17613c.m76582a(context).m76577a(arrayList);
            if (arrayListM76577a.size() > 0) {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                for (C18077f c18077f : arrayListM76577a) {
                    int i = c18077f.f66992e;
                    if (i > 0) {
                        jSONObject2.put(c18077f.f66989b, i);
                    }
                    int i2 = c18077f.f66991d;
                    if (i2 > 0) {
                        jSONObject3.put(c18077f.f66989b, i2);
                    }
                }
                if (jSONObject2.length() > 0) {
                    jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.DIRECTLY_DA_OFFER_CLICK, jSONObject2);
                }
                if (jSONObject3.length() > 0) {
                    jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.DIRECTLY_DA_OFFER_IMPRESSION, jSONObject3);
                }
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m78408a(ArrayList arrayList) {
        JSONObject jSONObject = new JSONObject();
        try {
            HashMap map = new HashMap();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AbstractC17552s abstractC17552s = (AbstractC17552s) it.next();
                List arrayList2 = (List) map.get(abstractC17552s.f65147a);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    map.put(abstractC17552s.f65147a, arrayList2);
                }
                arrayList2.add(abstractC17552s.f65148b);
            }
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), new JSONArray((Collection<?>) entry.getValue()));
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static void m78409a(JSONObject jSONObject, Map map, int i) {
        try {
            if (i == 0 || i == 1) {
                jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_WIDTH, AbstractC19244h.m78280j(C19229g.m78213f().m78225d()));
                jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_HEIGHT, AbstractC19244h.m78278i(C19229g.m78213f().m78225d()));
            } else if (i == 2) {
                String string = map.get("size").toString();
                if (!TextUtils.isEmpty(string)) {
                    String[] strArrSplit = string.split("x");
                    int i2 = Integer.parseInt(strArrSplit[0]);
                    int i3 = Integer.parseInt(strArrSplit[1]);
                    jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_WIDTH, i2);
                    jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_HEIGHT, i3);
                }
            } else {
                if (i != 3 && i != 4) {
                    return;
                }
                jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_WIDTH, AbstractC19244h.m78280j(C19229g.m78213f().m78225d()));
                jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_HEIGHT, AbstractC19244h.m78278i(C19229g.m78213f().m78225d()));
            }
        } catch (Throwable unused) {
        }
    }
}
