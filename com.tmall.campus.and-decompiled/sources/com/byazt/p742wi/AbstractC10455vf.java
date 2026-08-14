package com.byazt.p742wi;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.anythink.core.common.p119f.C4576a;
import com.byazt.p600qa.C9549fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wi.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 107, 16})
public abstract class AbstractC10455vf implements Cloneable {

    /* JADX INFO: renamed from: l */
    public static final SimpleDateFormat f47562l = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    /* JADX INFO: renamed from: a */
    public long f47563a;

    /* JADX INFO: renamed from: dt */
    public String f47564dt;

    /* JADX INFO: renamed from: fo */
    public int f47565fo;

    /* JADX INFO: renamed from: g */
    public int f47566g;

    /* JADX INFO: renamed from: i */
    public long f47567i;

    /* JADX INFO: renamed from: mj */
    public String f47568mj;

    /* JADX INFO: renamed from: t */
    public long f47569t;

    /* JADX INFO: renamed from: vf */
    public long f47570vf;

    /* JADX INFO: renamed from: w */
    public String f47571w;

    /* JADX INFO: renamed from: y */
    public String f47572y;

    /* JADX INFO: renamed from: z */
    public String f47573z;

    /* JADX INFO: renamed from: a */
    public abstract JSONObject mo51028a() throws JSONException;

    @NonNull
    /* JADX INFO: renamed from: dt */
    public abstract String mo51029dt();

    /* JADX INFO: renamed from: g */
    public String mo51030g() {
        return null;
    }

    public AbstractC10455vf() {
        m51049vf(0L);
    }

    /* JADX INFO: renamed from: vf */
    public void m51049vf(long j) {
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        this.f47563a = j;
    }

    /* JADX INFO: renamed from: vf */
    public List<String> mo51032vf() {
        return Arrays.asList("_id", "integer primary key autoincrement", "local_time_ms", "integer", "tea_event_index", "integer", "nt", "integer", "user_id", "integer", "session_id", "varchar", "user_unique_id", "varchar", "ssid", "varchar", "ab_sdk_version", "varchar", C4576a.a.f11990b, "integer");
    }

    /* JADX INFO: renamed from: vf */
    public int mo51031vf(@NonNull Cursor cursor) {
        this.f47570vf = cursor.getLong(0);
        this.f47563a = cursor.getLong(1);
        this.f47569t = cursor.getLong(2);
        this.f47566g = cursor.getInt(3);
        this.f47567i = cursor.getLong(4);
        this.f47564dt = cursor.getString(5);
        this.f47571w = cursor.getString(6);
        this.f47568mj = cursor.getString(7);
        this.f47572y = cursor.getString(8);
        this.f47565fo = cursor.getInt(9);
        return 10;
    }

    /* JADX INFO: renamed from: vf */
    public void mo51033vf(@NonNull ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.f47563a));
        contentValues.put("tea_event_index", Long.valueOf(this.f47569t));
        contentValues.put("nt", Integer.valueOf(this.f47566g));
        contentValues.put("user_id", Long.valueOf(this.f47567i));
        contentValues.put("session_id", this.f47564dt);
        contentValues.put("user_unique_id", this.f47571w);
        contentValues.put("ssid", this.f47568mj);
        contentValues.put("ab_sdk_version", this.f47572y);
        contentValues.put(C4576a.a.f11990b, Integer.valueOf(this.f47565fo));
    }

    /* JADX INFO: renamed from: a */
    public static String m51043a(long j) {
        return f47562l.format(new Date(j));
    }

    /* JADX INFO: renamed from: vf */
    public void mo51034vf(@NonNull JSONObject jSONObject) throws JSONException {
        jSONObject.put("local_time_ms", this.f47563a);
    }

    /* JADX INFO: renamed from: a */
    public AbstractC10455vf mo51027a(@NonNull JSONObject jSONObject) {
        this.f47563a = jSONObject.optLong("local_time_ms", 0L);
        this.f47570vf = 0L;
        this.f47569t = 0L;
        this.f47566g = 0;
        this.f47567i = 0L;
        this.f47564dt = null;
        this.f47571w = null;
        this.f47568mj = null;
        this.f47572y = null;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final ContentValues m51045a(@Nullable ContentValues contentValues) {
        if (contentValues == null) {
            contentValues = new ContentValues();
        } else {
            contentValues.clear();
        }
        mo51033vf(contentValues);
        return contentValues;
    }

    /* JADX INFO: renamed from: t */
    public final String m51048t() {
        List<String> listMo51032vf = mo51032vf();
        if (listMo51032vf == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("create table if not exists ");
        sb.append(mo51029dt());
        sb.append("(");
        for (int i = 0; i < listMo51032vf.size(); i += 2) {
            sb.append(listMo51032vf.get(i));
            sb.append(TextNode.PADDING_TEXT);
            sb.append(listMo51032vf.get(i + 1));
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
        }
        sb.delete(sb.length() - 1, sb.length());
        sb.append(")");
        return sb.toString();
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public final JSONObject m51046i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("k_cls", mo51029dt());
            mo51034vf(jSONObject);
        } catch (JSONException e) {
            C9549fo.m45783a(e);
        }
        return jSONObject;
    }

    @NonNull
    /* JADX INFO: renamed from: w */
    public final JSONObject m51050w() {
        try {
            this.f47573z = m51043a(this.f47563a);
            return mo51028a();
        } catch (JSONException e) {
            C9549fo.m45783a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static AbstractC10455vf m51044vf(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return C10448a.f47522a.get(jSONObject.optString("k_cls", "")).clone().mo51027a(jSONObject);
        } catch (Throwable th) {
            C9549fo.m45783a(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: mj, reason: merged with bridge method [inline-methods] */
    public AbstractC10455vf clone() {
        try {
            return (AbstractC10455vf) super.clone();
        } catch (CloneNotSupportedException e) {
            C9549fo.m45783a(e);
            return null;
        }
    }

    @NonNull
    public String toString() {
        String strMo51029dt = mo51029dt();
        if (!getClass().getSimpleName().equalsIgnoreCase(strMo51029dt)) {
            strMo51029dt = strMo51029dt + ", " + getClass().getSimpleName();
        }
        String strSubstring = this.f47564dt;
        String str = "-";
        if (strSubstring != null) {
            int iIndexOf = strSubstring.indexOf("-");
            if (iIndexOf >= 0) {
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
            str = strSubstring;
        }
        return "{" + strMo51029dt + ", " + mo51035y() + ", " + str + ", " + this.f47563a + C3781i.f5608d;
    }

    /* JADX INFO: renamed from: y */
    public String mo51035y() {
        return "sid:" + this.f47564dt;
    }
}
