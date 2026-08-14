package com.byazt.p742wi;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.baidu.mobads.sdk.api.ArticleInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wi.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 107, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C10451g extends AbstractC10455vf {

    /* JADX INFO: renamed from: c */
    public String f47538c;

    /* JADX INFO: renamed from: cz */
    public String f47539cz;

    /* JADX INFO: renamed from: h */
    public String f47540h;

    /* JADX INFO: renamed from: jq */
    public String f47541jq;

    /* JADX INFO: renamed from: ju */
    public String f47542ju;

    /* JADX INFO: renamed from: l */
    public long f47543l;

    /* JADX INFO: renamed from: lg */
    public String f47544lg;

    /* JADX INFO: renamed from: qa */
    public String f47545qa;

    /* JADX INFO: renamed from: tn */
    public int f47546tn;

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public List<String> mo51032vf() {
        List<String> listMo51032vf = super.mo51032vf();
        ArrayList arrayList = new ArrayList(listMo51032vf.size());
        arrayList.addAll(listMo51032vf);
        arrayList.addAll(Arrays.asList("page_key", "varchar", "refer_page_key", "varchar", "duration", "integer", "is_back", "integer", "last_session", "varchar", ArticleInfo.PAGE_TITLE, "varchar", "refer_page_title", "varchar", "page_path", "varchar", "referrer_page_path", "varchar"));
        return arrayList;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public int mo51031vf(@NonNull Cursor cursor) {
        int iMo51031vf = super.mo51031vf(cursor);
        this.f47540h = cursor.getString(iMo51031vf);
        this.f47542ju = cursor.getString(iMo51031vf + 1);
        this.f47543l = cursor.getLong(iMo51031vf + 2);
        this.f47546tn = cursor.getInt(iMo51031vf + 3);
        this.f47538c = cursor.getString(iMo51031vf + 4);
        this.f47544lg = cursor.getString(iMo51031vf + 5);
        this.f47545qa = cursor.getString(iMo51031vf + 6);
        int i = iMo51031vf + 8;
        this.f47539cz = cursor.getString(iMo51031vf + 7);
        int i2 = iMo51031vf + 9;
        this.f47541jq = cursor.getString(i);
        return i2;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public void mo51033vf(@NonNull ContentValues contentValues) {
        super.mo51033vf(contentValues);
        contentValues.put("page_key", this.f47540h);
        contentValues.put("refer_page_key", this.f47542ju);
        contentValues.put("duration", Long.valueOf(this.f47543l));
        contentValues.put("is_back", Integer.valueOf(this.f47546tn));
        contentValues.put("last_session", this.f47538c);
        contentValues.put(ArticleInfo.PAGE_TITLE, this.f47544lg);
        contentValues.put("refer_page_title", this.f47545qa);
        contentValues.put("page_path", this.f47539cz);
        contentValues.put("referrer_page_path", this.f47541jq);
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: vf */
    public void mo51034vf(@NonNull JSONObject jSONObject) throws JSONException {
        super.mo51034vf(jSONObject);
        jSONObject.put("page_key", this.f47540h);
        jSONObject.put("refer_page_key", this.f47542ju);
        jSONObject.put("duration", this.f47543l);
        jSONObject.put("is_back", this.f47546tn);
        jSONObject.put(ArticleInfo.PAGE_TITLE, this.f47544lg);
        jSONObject.put("refer_page_title", this.f47545qa);
        jSONObject.put("page_path", this.f47539cz);
        jSONObject.put("referrer_page_path", this.f47541jq);
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: a */
    public AbstractC10455vf mo51027a(@NonNull JSONObject jSONObject) {
        super.mo51027a(jSONObject);
        this.f47540h = jSONObject.optString("page_key", null);
        this.f47542ju = jSONObject.optString("refer_page_key", null);
        this.f47543l = jSONObject.optLong("duration", 0L);
        this.f47546tn = jSONObject.optInt("is_back", 0);
        this.f47544lg = jSONObject.optString(ArticleInfo.PAGE_TITLE, null);
        this.f47545qa = jSONObject.optString("refer_page_title", null);
        this.f47539cz = jSONObject.optString("page_path", null);
        this.f47541jq = jSONObject.optString("referrer_page_path", null);
        return this;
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
        jSONObject.put("event", "bav2b_page");
        jSONObject.put("is_bav", 1);
        jSONObject.put("params", m51036l());
        jSONObject.put(MUSConstants.DATETIME, this.f47573z);
        return jSONObject;
    }

    /* JADX INFO: renamed from: l */
    private JSONObject m51036l() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page_key", this.f47540h);
        jSONObject.put("refer_page_key", this.f47542ju);
        jSONObject.put("is_back", this.f47546tn);
        jSONObject.put("duration", this.f47543l);
        jSONObject.put(ArticleInfo.PAGE_TITLE, this.f47544lg);
        jSONObject.put("refer_page_title", this.f47545qa);
        jSONObject.put("page_path", this.f47539cz);
        jSONObject.put("referrer_page_path", this.f47541jq);
        return jSONObject;
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    @NonNull
    /* JADX INFO: renamed from: dt */
    public String mo51029dt() {
        return UTDataCollectorNodeColumn.PAGE;
    }

    /* JADX INFO: renamed from: fo */
    public boolean m51037fo() {
        return this.f47543l == -1;
    }

    /* JADX INFO: renamed from: z */
    public boolean m51038z() {
        return this.f47540h.contains(SymbolExpUtil.SYMBOL_COLON);
    }

    @Override // com.byazt.p742wi.AbstractC10455vf
    /* JADX INFO: renamed from: y */
    public String mo51035y() {
        return this.f47540h + ", " + this.f47543l;
    }
}
