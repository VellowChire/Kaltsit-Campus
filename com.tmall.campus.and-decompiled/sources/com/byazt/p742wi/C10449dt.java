package com.byazt.p742wi;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p600qa.C9549fo;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wi.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 107, 71})
public class C10449dt extends AbstractC10455vf {

    /* JADX INFO: renamed from: ju */
    @NonNull
    public String f47532ju;

    /* JADX INFO: renamed from: l */
    @NonNull
    public String f47533l;

    public C10449dt(@NonNull String str, @NonNull JSONObject jSONObject) {
        this.f47532ju = str;
        this.f47533l = jSONObject.toString();
        this.f47565fo = 0;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public List<String> mo51032vf() {
        List<String> listMo51032vf = super.mo51032vf();
        ArrayList arrayList = new ArrayList(listMo51032vf.size());
        arrayList.addAll(listMo51032vf);
        arrayList.addAll(Arrays.asList("params", "varchar", "log_type", "varchar"));
        return arrayList;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public int mo51031vf(@NonNull Cursor cursor) {
        int iMo51031vf = super.mo51031vf(cursor);
        int i = iMo51031vf + 1;
        this.f47533l = cursor.getString(iMo51031vf);
        int i2 = iMo51031vf + 2;
        this.f47532ju = cursor.getString(i);
        return i2;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public void mo51033vf(@NonNull ContentValues contentValues) {
        super.mo51033vf(contentValues);
        contentValues.put("params", this.f47533l);
        contentValues.put("log_type", this.f47532ju);
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public void mo51034vf(@NonNull JSONObject jSONObject) throws JSONException {
        super.mo51034vf(jSONObject);
        jSONObject.put("params", this.f47533l);
        jSONObject.put("log_type", this.f47532ju);
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: a */
    public JSONObject mo51028a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("local_time_ms", this.f47563a);
        jSONObject.put("tea_event_index", this.f47569t);
        jSONObject.put("session_id", this.f47564dt);
        long j = this.f47567i;
        if (j > 0) {
            jSONObject.put("user_id", j);
        }
        jSONObject.put("user_unique_id", TextUtils.isEmpty(this.f47571w) ? JSONObject.NULL : this.f47571w);
        if (!TextUtils.isEmpty(this.f47568mj)) {
            jSONObject.put("ssid", this.f47568mj);
        }
        jSONObject.put("log_type", this.f47532ju);
        try {
            JSONObject jSONObject2 = new JSONObject(this.f47533l);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject2.get(next);
                if (jSONObject.opt(next) != null) {
                    C9549fo.m45782a("misc事件存在重复的key", null);
                }
                jSONObject.put(next, obj);
            }
        } catch (Exception e) {
            C9549fo.m45785t("解析 event misc 失败", e);
        }
        return jSONObject;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: a */
    public AbstractC10455vf mo51027a(@NonNull JSONObject jSONObject) {
        super.mo51027a(jSONObject);
        this.f47533l = jSONObject.optString("params", null);
        this.f47532ju = jSONObject.optString("log_type", null);
        return this;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    @NonNull
    /* JADX INFO: renamed from: dt */
    public String mo51029dt() {
        return "event_misc";
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: y */
    public String mo51035y() {
        return "param:" + this.f47533l + " logType:" + this.f47532ju;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: g */
    public String mo51030g() {
        return this.f47533l;
    }
}
