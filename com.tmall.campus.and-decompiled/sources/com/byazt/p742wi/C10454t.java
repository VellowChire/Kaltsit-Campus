package com.byazt.p742wi;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wi.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 107, 15})
public class C10454t extends AbstractC10455vf {

    /* JADX INFO: renamed from: cz */
    public long f47556cz;

    /* JADX INFO: renamed from: h */
    public String f47557h;

    /* JADX INFO: renamed from: ju */
    public String f47558ju;

    /* JADX INFO: renamed from: l */
    public String f47559l;

    /* JADX INFO: renamed from: lg */
    public String f47560lg;

    /* JADX INFO: renamed from: qa */
    public long f47561qa;

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public List<String> mo51032vf() {
        List<String> listMo51032vf = super.mo51032vf();
        ArrayList arrayList = new ArrayList(listMo51032vf.size());
        arrayList.addAll(listMo51032vf);
        arrayList.addAll(Arrays.asList("category", "varchar", "tag", "varchar", "value", "integer", "ext_value", "integer", "params", "varchar", "label", "varchar"));
        return arrayList;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public int mo51031vf(@NonNull Cursor cursor) {
        int iMo51031vf = super.mo51031vf(cursor);
        this.f47559l = cursor.getString(iMo51031vf);
        this.f47558ju = cursor.getString(iMo51031vf + 1);
        this.f47561qa = cursor.getLong(iMo51031vf + 2);
        this.f47556cz = cursor.getLong(iMo51031vf + 3);
        int i = iMo51031vf + 5;
        this.f47560lg = cursor.getString(iMo51031vf + 4);
        int i2 = iMo51031vf + 6;
        this.f47557h = cursor.getString(i);
        return i2;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public void mo51033vf(@NonNull ContentValues contentValues) {
        super.mo51033vf(contentValues);
        contentValues.put("category", this.f47559l);
        contentValues.put("tag", this.f47558ju);
        contentValues.put("value", Long.valueOf(this.f47561qa));
        contentValues.put("ext_value", Long.valueOf(this.f47556cz));
        contentValues.put("params", this.f47560lg);
        contentValues.put("label", this.f47557h);
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public void mo51034vf(@NonNull JSONObject jSONObject) throws JSONException {
        super.mo51034vf(jSONObject);
        jSONObject.put("tea_event_index", this.f47569t);
        jSONObject.put("category", this.f47559l);
        jSONObject.put("tag", this.f47558ju);
        jSONObject.put("value", this.f47561qa);
        jSONObject.put("ext_value", this.f47556cz);
        jSONObject.put("params", this.f47560lg);
        jSONObject.put("label", this.f47557h);
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: a */
    public AbstractC10455vf mo51027a(@NonNull JSONObject jSONObject) {
        super.mo51027a(jSONObject);
        this.f47569t = jSONObject.optLong("tea_event_index", 0L);
        this.f47559l = jSONObject.optString("category", null);
        this.f47558ju = jSONObject.optString("tag", null);
        this.f47561qa = jSONObject.optLong("value", 0L);
        this.f47556cz = jSONObject.optLong("ext_value", 0L);
        this.f47560lg = jSONObject.optString("params", null);
        this.f47557h = jSONObject.optString("label", null);
        return this;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: a */
    public JSONObject mo51028a() throws JSONException {
        JSONObject jSONObject = !TextUtils.isEmpty(this.f47560lg) ? new JSONObject(this.f47560lg) : null;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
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
        jSONObject.put("category", this.f47559l);
        jSONObject.put("tag", this.f47558ju);
        jSONObject.put("value", this.f47561qa);
        jSONObject.put("ext_value", this.f47556cz);
        jSONObject.put("label", this.f47557h);
        jSONObject.put(MUSConstants.DATETIME, this.f47573z);
        if (!TextUtils.isEmpty(this.f47572y)) {
            jSONObject.put("ab_sdk_version", this.f47572y);
        }
        return jSONObject;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    @NonNull
    /* JADX INFO: renamed from: dt */
    public String mo51029dt() {
        return "event";
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: y */
    public String mo51035y() {
        return this.f47558ju + ", " + this.f47557h;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: g */
    public String mo51030g() {
        return this.f47560lg;
    }
}
