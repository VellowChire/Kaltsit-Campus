package com.kwad.sdk.collector;

import android.text.TextUtils;
import com.kwad.sdk.core.p1107d.C14994c;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.collector.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C14456g {
    public static int PERMISSION_DENIED = 2;
    public static int PERMISSION_GRANTED = 1;
    public static int aJf;
    private String aJe;
    private int state;

    /* JADX INFO: renamed from: C */
    public static JSONArray m66701C(List<C14456g> list) {
        JSONArray jSONArray = new JSONArray();
        if (list == null) {
            return jSONArray;
        }
        Iterator<C14456g> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().toJson());
        }
        return jSONArray;
    }

    public C14456g(String str, int i) {
        this.aJe = str;
        this.state = i;
    }

    private JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", m66702Ib());
            jSONObject.put("state", this.state);
        } catch (JSONException e) {
            C14994c.printStackTrace(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: Ib */
    private String m66702Ib() {
        int iLastIndexOf;
        String str = this.aJe;
        return !TextUtils.isEmpty(str) ? ((str.startsWith("com.android.") || str.startsWith("android.permission")) && (iLastIndexOf = str.lastIndexOf(".")) < str.length() + (-1)) ? str.substring(iLastIndexOf + 1) : str : str;
    }
}
