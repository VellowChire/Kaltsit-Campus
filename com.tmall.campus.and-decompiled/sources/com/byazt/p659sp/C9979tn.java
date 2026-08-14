package com.byazt.p659sp;

import android.text.TextUtils;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p600qa.C9549fo;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sp.tn */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, 86})
public final class C9979tn {

    /* JADX INFO: renamed from: a */
    public final String f44891a;

    /* JADX INFO: renamed from: dt */
    public final Long f44892dt;

    /* JADX INFO: renamed from: i */
    public final Long f44893i;

    /* JADX INFO: renamed from: mj */
    public final Long f44894mj;

    /* JADX INFO: renamed from: t */
    public final Boolean f44895t;

    /* JADX INFO: renamed from: vf */
    public final String f44896vf;

    /* JADX INFO: renamed from: w */
    public final Integer f44897w;

    public C9979tn(String str, String str2, Boolean bool, Long l, Long l2, Integer num, Long l3) {
        this.f44896vf = str;
        this.f44891a = str2;
        this.f44895t = bool;
        this.f44892dt = l;
        this.f44893i = l2;
        this.f44897w = num;
        this.f44894mj = l3;
    }

    public String toString() {
        return m48157a().toString();
    }

    @NonNull
    /* JADX INFO: renamed from: vf */
    public Map<String, String> m48158vf() {
        HashMap map = new HashMap();
        C9977qa.m48148vf(map, "id", this.f44896vf);
        C9977qa.m48148vf(map, "req_id", this.f44891a);
        C9977qa.m48148vf(map, "is_track_limited", String.valueOf(this.f44895t));
        C9977qa.m48148vf(map, "take_ms", String.valueOf(this.f44892dt));
        C9977qa.m48148vf(map, "time", String.valueOf(this.f44893i));
        C9977qa.m48148vf(map, "query_times", String.valueOf(this.f44897w));
        C9977qa.m48148vf(map, "hw_id_version_code", String.valueOf(this.f44894mj));
        return map;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public JSONObject m48157a() {
        JSONObject jSONObject = new JSONObject();
        C9977qa.m48149vf(jSONObject, "id", this.f44896vf);
        C9977qa.m48149vf(jSONObject, "req_id", this.f44891a);
        C9977qa.m48149vf(jSONObject, "is_track_limited", this.f44895t);
        C9977qa.m48149vf(jSONObject, "take_ms", this.f44892dt);
        C9977qa.m48149vf(jSONObject, "time", this.f44893i);
        C9977qa.m48149vf(jSONObject, "query_times", this.f44897w);
        C9977qa.m48149vf(jSONObject, "hw_id_version_code", this.f44894mj);
        return jSONObject;
    }

    @Nullable
    @AnyThread
    /* JADX INFO: renamed from: vf */
    public static C9979tn m48156vf(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new C9979tn(jSONObject.optString("id", null), jSONObject.optString("req_id", null), jSONObject.has("is_track_limited") ? Boolean.valueOf(jSONObject.optBoolean("is_track_limited")) : null, jSONObject.has("take_ms") ? Long.valueOf(jSONObject.optLong("take_ms", -1L)) : null, jSONObject.has("time") ? Long.valueOf(jSONObject.optLong("time", -1L)) : null, jSONObject.has("query_times") ? Integer.valueOf(jSONObject.optInt("query_times", -1)) : null, jSONObject.has("hw_id_version_code") ? Long.valueOf(jSONObject.optLong("hw_id_version_code", -1L)) : null);
        } catch (JSONException e) {
            C9549fo.m45788vf(e);
            return null;
        }
    }
}
