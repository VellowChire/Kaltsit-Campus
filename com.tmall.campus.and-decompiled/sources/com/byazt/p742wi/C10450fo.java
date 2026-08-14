package com.byazt.p742wi;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p600qa.C9549fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wi.fo */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 107, 88})
public class C10450fo extends AbstractC10455vf {

    /* JADX INFO: renamed from: h */
    public String f47534h;

    /* JADX INFO: renamed from: ju */
    public long f47535ju;

    /* JADX INFO: renamed from: l */
    public long f47536l;

    /* JADX INFO: renamed from: lg */
    public int f47537lg = 0;

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public List<String> mo51032vf() {
        return null;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public int mo51031vf(@NonNull Cursor cursor) {
        C9549fo.m45783a((Throwable) null);
        return 0;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public void mo51033vf(@NonNull ContentValues contentValues) {
        C9549fo.m45783a((Throwable) null);
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public void mo51034vf(@NonNull JSONObject jSONObject) {
        C9549fo.m45783a((Throwable) null);
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: a */
    public JSONObject mo51028a() throws JSONException {
        C10456w c10456w;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("local_time_ms", this.f47563a);
        jSONObject.put("tea_event_index", this.f47569t);
        jSONObject.put("session_id", this.f47564dt);
        jSONObject.put("stop_timestamp", this.f47535ju / 1000);
        jSONObject.put("duration", this.f47536l / 1000);
        jSONObject.put(MUSConstants.DATETIME, this.f47573z);
        long j = this.f47567i;
        if (j > 0) {
            jSONObject.put("user_id", j);
        }
        jSONObject.put("user_unique_id", TextUtils.isEmpty(this.f47571w) ? JSONObject.NULL : this.f47571w);
        if (!TextUtils.isEmpty(this.f47568mj)) {
            jSONObject.put("ssid", this.f47568mj);
        }
        if (!TextUtils.isEmpty(this.f47572y)) {
            jSONObject.put("ab_sdk_version", this.f47572y);
        }
        if (!TextUtils.isEmpty(this.f47534h)) {
            jSONObject.put("uuid_changed", true);
            if (!TextUtils.equals(this.f47534h, this.f47564dt)) {
                jSONObject.put("original_session_id", this.f47534h);
            }
        }
        if (this.f47537lg == 0 && (c10456w = (C10456w) C10448a.f47522a.get("launch")) != null && !c10456w.f47574c) {
            this.f47537lg = 6;
        }
        jSONObject.put("launch_from", this.f47537lg);
        return jSONObject;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: a */
    public AbstractC10455vf mo51027a(@NonNull JSONObject jSONObject) {
        C9549fo.m45783a((Throwable) null);
        return this;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    @NonNull
    /* JADX INFO: renamed from: dt */
    public String mo51029dt() {
        return "terminate";
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: y */
    public String mo51035y() {
        return String.valueOf(this.f47536l);
    }
}
