package com.byazt.p742wi;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.NonNull;
import com.anythink.core.common.p119f.C4576a;
import com.baidu.mobads.sdk.api.ArticleInfo;
import com.byazt.p600qa.C9548dt;
import com.byazt.p600qa.C9549fo;
import com.byazt.p656sl.C9948vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p742wi.C10448a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wi.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 107, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C10457y extends AbstractC10455vf {

    /* JADX INFO: renamed from: c */
    public JSONArray f47583c;

    /* JADX INFO: renamed from: cp */
    public JSONArray f47584cp;

    /* JADX INFO: renamed from: cz */
    public JSONArray f47585cz;

    /* JADX INFO: renamed from: e */
    public JSONObject f47586e;

    /* JADX INFO: renamed from: h */
    public int f47587h;

    /* JADX INFO: renamed from: jq */
    public long f47588jq;

    /* JADX INFO: renamed from: ju */
    public int f47589ju;

    /* JADX INFO: renamed from: l */
    public byte[] f47590l;

    /* JADX INFO: renamed from: lg */
    public JSONArray f47591lg;

    /* JADX INFO: renamed from: ot */
    public long f47592ot;

    /* JADX INFO: renamed from: p */
    public C10450fo f47593p;

    /* JADX INFO: renamed from: qa */
    public long f47594qa;

    /* JADX INFO: renamed from: tn */
    public C10456w f47595tn;

    /* JADX INFO: renamed from: vf */
    public void m51052vf(JSONObject jSONObject, C10456w c10456w, C10450fo c10450fo, JSONArray jSONArray, JSONArray[] jSONArrayArr, long[] jArr, int i) {
        m51049vf(0L);
        this.f47586e = jSONObject;
        this.f47595tn = c10456w;
        this.f47593p = c10450fo;
        this.f47584cp = jSONArray;
        this.f47591lg = jSONArrayArr[0];
        this.f47594qa = jArr[0];
        this.f47585cz = jSONArrayArr[1];
        this.f47588jq = jArr[1];
        this.f47583c = jSONArrayArr[2];
        this.f47592ot = jArr[2];
        this.f47565fo = i;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public List<String> mo51032vf() {
        return Arrays.asList("_id", "integer primary key autoincrement", "local_time_ms", "integer", "_data", "blob", "_fail", "integer", C4576a.a.f11990b, "integer");
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public int mo51031vf(@NonNull Cursor cursor) {
        this.f47570vf = cursor.getLong(0);
        this.f47563a = cursor.getLong(1);
        this.f47590l = cursor.getBlob(2);
        this.f47589ju = cursor.getInt(3);
        this.f47565fo = cursor.getInt(4);
        this.f47564dt = "";
        this.f47586e = null;
        this.f47595tn = null;
        this.f47593p = null;
        this.f47584cp = null;
        this.f47591lg = null;
        this.f47585cz = null;
        this.f47583c = null;
        return 5;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public void mo51033vf(@NonNull ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.f47563a));
        contentValues.put("_data", m51051fo());
        contentValues.put(C4576a.a.f11990b, Integer.valueOf(this.f47565fo));
    }

    /* JADX INFO: renamed from: fo */
    public byte[] m51051fo() {
        this.f47590l = null;
        try {
            byte[] bArrM45780vf = C9548dt.m45780vf(m51050w().toString());
            this.f47590l = bArrM45780vf;
            return bArrM45780vf;
        } catch (OutOfMemoryError e) {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (true) {
                C10448a.a[] aVarArr = C10448a.f47523t;
                if (i < aVarArr.length) {
                    C10448a.a aVar = aVarArr[i];
                    if (aVar != null) {
                        sb.append(aVar.toString());
                        sb.append(";");
                    }
                    i++;
                } else {
                    throw new RuntimeException(sb.toString(), e);
                }
            }
        }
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
        jSONObject.put("magic_tag", "ss_app_log");
        jSONObject.put(ProtocolConst.VAL_POSITION_HEADER, this.f47586e);
        jSONObject.put("time_sync", C9948vf.f44804vf);
        jSONObject.put("local_time", System.currentTimeMillis() / 1000);
        if (this.f47595tn != null) {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(this.f47595tn.m51050w());
            jSONObject.put("launch", jSONArray);
        }
        C10450fo c10450fo = this.f47593p;
        int i = 0;
        if (c10450fo != null) {
            JSONObject jSONObjectM51050w = c10450fo.m51050w();
            JSONArray jSONArray2 = this.f47584cp;
            int length = jSONArray2 != null ? jSONArray2.length() : 0;
            JSONArray jSONArray3 = new JSONArray();
            int i2 = 0;
            long j = 0;
            while (i2 < length) {
                JSONArray jSONArray4 = new JSONArray();
                JSONObject jSONObject2 = new JSONObject(this.f47584cp.optString(i2));
                JSONObject jSONObject3 = new JSONObject(jSONObject2.optString("params"));
                jSONArray4.put(i, jSONObject3.optString("page_key", ""));
                jSONArray4.put(1, (jSONObject3.optInt("duration", i) + 999) / 1000);
                jSONArray3.put(jSONArray4);
                int i3 = length;
                long jOptLong = jSONObject2.optLong("local_time_ms", 0L);
                if (jOptLong > j) {
                    jSONObjectM51050w.put("$page_title", jSONObject3.optString(ArticleInfo.PAGE_TITLE, ""));
                    jSONObjectM51050w.put("$page_key", jSONObject3.optString("page_key", ""));
                    j = jOptLong;
                }
                i2++;
                length = i3;
                i = 0;
            }
            if (length > 0) {
                jSONObjectM51050w.put("activites", jSONArray3);
            }
            JSONArray jSONArray5 = new JSONArray();
            jSONArray5.put(jSONObjectM51050w);
            jSONObject.put("terminate", jSONArray5);
        }
        JSONArray jSONArray6 = this.f47591lg;
        int length2 = jSONArray6 != null ? jSONArray6.length() : 0;
        if (length2 > 0) {
            jSONObject.put("event", this.f47591lg);
        }
        JSONArray jSONArray7 = this.f47584cp;
        int length3 = jSONArray7 != null ? jSONArray7.length() : 0;
        JSONArray jSONArray8 = this.f47585cz;
        int length4 = jSONArray8 != null ? jSONArray8.length() : 0;
        if (length4 > 0) {
            jSONObject.put("event_v3", this.f47585cz);
        }
        JSONArray jSONArray9 = this.f47583c;
        int length5 = jSONArray9 != null ? jSONArray9.length() : 0;
        if (length5 > 0) {
            jSONObject.put("log_data", this.f47583c);
        }
        StringBuilder sb = new StringBuilder("pack {");
        sb.append("ts:");
        sb.append(this.f47563a);
        sb.append(", la:");
        Object obj = this.f47595tn;
        if (obj == null) {
            obj = "0";
        }
        sb.append(obj);
        sb.append(", te:");
        C10450fo c10450fo2 = this.f47593p;
        sb.append(c10450fo2 != null ? c10450fo2 : "0");
        sb.append(", p:");
        sb.append(length3);
        sb.append(", v1:");
        sb.append(length2);
        sb.append(", v3:");
        sb.append(length4);
        sb.append(", m:");
        sb.append(length5);
        C9549fo.m45786vf(sb.toString());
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
        return "pack";
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: y */
    public String mo51035y() {
        return String.valueOf(this.f47570vf);
    }
}
