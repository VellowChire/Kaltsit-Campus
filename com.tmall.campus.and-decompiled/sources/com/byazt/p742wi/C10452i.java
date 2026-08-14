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

/* JADX INFO: renamed from: com.byazt.wi.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 107, 73})
public class C10452i extends AbstractC10455vf {

    /* JADX INFO: renamed from: h */
    public boolean f47547h;

    /* JADX INFO: renamed from: ju */
    public String f47548ju;

    /* JADX INFO: renamed from: l */
    public String f47549l;

    public C10452i(String str, boolean z, String str2) {
        this.f47548ju = str;
        this.f47547h = z;
        this.f47549l = str2;
        this.f47565fo = 0;
    }

    public C10452i(String str, boolean z, String str2, int i) {
        this.f47548ju = str;
        this.f47547h = z;
        this.f47549l = str2;
        this.f47565fo = i;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public List<String> mo51032vf() {
        List<String> listMo51032vf = super.mo51032vf();
        ArrayList arrayList = new ArrayList(listMo51032vf.size());
        arrayList.addAll(listMo51032vf);
        arrayList.addAll(Arrays.asList("event", "varchar", "params", "varchar", "is_bav", "integer"));
        return arrayList;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public int mo51031vf(@NonNull Cursor cursor) {
        int iMo51031vf = super.mo51031vf(cursor);
        this.f47548ju = cursor.getString(iMo51031vf);
        int i = iMo51031vf + 2;
        this.f47549l = cursor.getString(iMo51031vf + 1);
        int i2 = iMo51031vf + 3;
        this.f47547h = cursor.getInt(i) == 1;
        return i2;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public void mo51033vf(@NonNull ContentValues contentValues) {
        super.mo51033vf(contentValues);
        contentValues.put("event", this.f47548ju);
        contentValues.put("params", this.f47549l);
        contentValues.put("is_bav", Integer.valueOf(this.f47547h ? 1 : 0));
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public void mo51034vf(@NonNull JSONObject jSONObject) throws JSONException {
        super.mo51034vf(jSONObject);
        jSONObject.put("event", this.f47548ju);
        jSONObject.put("params", this.f47549l);
        jSONObject.put("is_bav", this.f47547h);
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
        jSONObject.put("event", this.f47548ju);
        if (this.f47547h) {
            jSONObject.put("is_bav", 1);
        }
        if (!TextUtils.isEmpty(this.f47549l)) {
            jSONObject.put("params", new JSONObject(this.f47549l));
        }
        jSONObject.put(MUSConstants.DATETIME, this.f47573z);
        if (!TextUtils.isEmpty(this.f47572y)) {
            jSONObject.put("ab_sdk_version", this.f47572y);
        }
        return jSONObject;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: a */
    public AbstractC10455vf mo51027a(@NonNull JSONObject jSONObject) {
        super.mo51027a(jSONObject);
        this.f47548ju = jSONObject.optString("event", null);
        this.f47549l = jSONObject.optString("params", null);
        this.f47547h = jSONObject.optBoolean("is_bav", false);
        return this;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    @NonNull
    /* JADX INFO: renamed from: dt */
    public String mo51029dt() {
        return "eventv3";
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: y */
    public String mo51035y() {
        return this.f47548ju;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: g */
    public String mo51030g() {
        return this.f47549l;
    }
}
