package com.byazt.p742wi;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.baidu.mobads.sdk.api.ArticleInfo;
import com.byazt.p600qa.C9549fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wi.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 107, 80})
public class C10456w extends AbstractC10455vf {

    /* JADX INFO: renamed from: c */
    public boolean f47574c;

    /* JADX INFO: renamed from: cz */
    public String f47575cz;

    /* JADX INFO: renamed from: h */
    public boolean f47576h;

    /* JADX INFO: renamed from: jq */
    public String f47577jq;

    /* JADX INFO: renamed from: ju */
    public String f47578ju;

    /* JADX INFO: renamed from: l */
    public int f47579l;

    /* JADX INFO: renamed from: lg */
    public String f47580lg;

    /* JADX INFO: renamed from: qa */
    public int f47581qa;

    /* JADX INFO: renamed from: tn */
    public boolean f47582tn;

    public C10456w(boolean z) {
        this.f47574c = z;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public List<String> mo51032vf() {
        List<String> listMo51032vf = super.mo51032vf();
        ArrayList arrayList = new ArrayList(listMo51032vf.size());
        arrayList.addAll(listMo51032vf);
        arrayList.addAll(Arrays.asList("ver_name", "varchar", "ver_code", "integer", "last_session", "varchar", "is_first_time", "integer", ArticleInfo.PAGE_TITLE, "varchar", "page_key", "varchar", "resume_from_background", "integer"));
        return arrayList;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public int mo51031vf(@NonNull Cursor cursor) {
        int iMo51031vf = super.mo51031vf(cursor);
        this.f47578ju = cursor.getString(iMo51031vf);
        this.f47579l = cursor.getInt(iMo51031vf + 1);
        this.f47580lg = cursor.getString(iMo51031vf + 2);
        this.f47581qa = cursor.getInt(iMo51031vf + 3);
        this.f47575cz = cursor.getString(iMo51031vf + 4);
        int i = iMo51031vf + 6;
        this.f47577jq = cursor.getString(iMo51031vf + 5);
        int i2 = iMo51031vf + 7;
        this.f47582tn = cursor.getInt(i) == 0;
        return i2;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public void mo51033vf(@NonNull ContentValues contentValues) {
        super.mo51033vf(contentValues);
        contentValues.put("ver_name", this.f47578ju);
        contentValues.put("ver_code", Integer.valueOf(this.f47579l));
        contentValues.put("last_session", this.f47580lg);
        contentValues.put("is_first_time", Integer.valueOf(this.f47581qa));
        contentValues.put(ArticleInfo.PAGE_TITLE, this.f47575cz);
        contentValues.put("page_key", this.f47577jq);
        contentValues.put("resume_from_background", Integer.valueOf(this.f47582tn ? 1 : 0));
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public void mo51034vf(@NonNull JSONObject jSONObject) {
        C9549fo.m45783a((Throwable) null);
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
        boolean z = this.f47576h;
        if (z) {
            jSONObject.put("is_background", z);
        }
        jSONObject.put(MUSConstants.DATETIME, this.f47573z);
        if (!TextUtils.isEmpty(this.f47572y)) {
            jSONObject.put("ab_sdk_version", this.f47572y);
        }
        if (!TextUtils.isEmpty(this.f47580lg)) {
            jSONObject.put("uuid_changed", true);
            jSONObject.put("original_session_id", this.f47580lg);
        }
        if (this.f47581qa == 1) {
            jSONObject.put("$is_first_time", "true");
        }
        jSONObject.put("$resume_from_background", !this.f47574c);
        jSONObject.put("is_background", !this.f47574c);
        return jSONObject;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: a */
    public AbstractC10455vf mo51027a(@NonNull JSONObject jSONObject) {
        C9549fo.m45783a((Throwable) null);
        return null;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    @NonNull
    /* JADX INFO: renamed from: dt */
    public String mo51029dt() {
        return "launch";
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: y */
    public String mo51035y() {
        return this.f47576h ? "bg" : "fg";
    }
}
