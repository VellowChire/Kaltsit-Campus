package com.anythink.core.common.p202v;

import com.anythink.core.api.ATAdConst;
import com.anythink.core.p215e.C5270i;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.v.ag */
/* JADX INFO: loaded from: classes2.dex */
public final class C5176ag {
    /* JADX INFO: renamed from: a */
    public static JSONObject m14329a(Map<String, Object> map) {
        Object obj = map.get(ATAdConst.KEY.M_S);
        if (obj instanceof JSONObject) {
            return ((JSONObject) obj).optJSONObject(C5270i.b.f18464a);
        }
        return null;
    }
}
