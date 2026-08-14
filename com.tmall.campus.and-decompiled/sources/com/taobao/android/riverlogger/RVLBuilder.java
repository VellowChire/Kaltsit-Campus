package com.taobao.android.riverlogger;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes6.dex */
public class RVLBuilder {
    private JSONStringer _ext = null;
    private RVLInfo _info;

    public RVLBuilder(@NonNull RVLLevel rVLLevel, @NonNull String str) {
        rVLLevel = rVLLevel == null ? RVLLevel.Verbose : rVLLevel;
        int i = rVLLevel.value;
        RVLLevel rVLLevel2 = RVLLevel.Error;
        RVLInfo rVLInfo = new RVLInfo(i <= rVLLevel2.value ? rVLLevel2 : rVLLevel, str == null ? "" : str, 0L);
        this._info = rVLInfo;
        rVLInfo.isStructured = true;
    }

    public void finalize() throws Throwable {
        done();
        super.finalize();
    }

    public RVLBuilder timestamp(long j) {
        if (j > 0) {
            this._info.timestamp = j;
        }
        return this;
    }

    public RVLBuilder level(@NonNull RVLLevel rVLLevel) {
        if (rVLLevel != null) {
            this._info.level = rVLLevel;
        }
        return this;
    }

    public RVLBuilder event(@NonNull String str) {
        this._info.setEvent(str);
        return this;
    }

    public RVLBuilder event(@NonNull String str, @Nullable String str2) {
        if (this._info.setEvent(str)) {
            this._info.setTraceId(str2);
        }
        return this;
    }

    public RVLBuilder parentId(@Nullable String str) {
        this._info.setParentId(str);
        return this;
    }

    public RVLBuilder error(int i, @Nullable String str) {
        if (this._info.updateErrorCode(String.valueOf(i)) && str != null) {
            this._info.errorMsg = str;
        }
        return this;
    }

    public RVLBuilder error(@Nullable String str, @Nullable String str2) {
        if (this._info.updateErrorCode(str) && str2 != null) {
            this._info.errorMsg = str2;
        }
        return this;
    }

    public RVLBuilder error(int i, @Nullable String str, Object... objArr) {
        if (this._info.updateErrorCode(String.valueOf(i)) && str != null) {
            this._info.errorMsg = String.format(str, objArr);
        }
        return this;
    }

    public RVLBuilder error(@Nullable String str, @Nullable String str2, Object... objArr) {
        if (this._info.updateErrorCode(str) && str2 != null) {
            this._info.errorMsg = String.format(str2, objArr);
        }
        return this;
    }

    public RVLBuilder append(@NonNull String str, @Nullable Object obj) {
        if (str != null && str.length() != 0) {
            try {
                appendKey(str);
                appendValue(obj);
            } catch (JSONException unused) {
            }
        }
        return this;
    }

    public RVLBuilder appendExt(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return this;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                appendKey(next);
                appendValue(jSONObject.get(next));
            } catch (JSONException unused) {
            }
        }
        return this;
    }

    public RVLBuilder appendExt(@Nullable Map<String, ?> map) {
        if (map == null) {
            return this;
        }
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            try {
                appendKey(entry.getKey());
                appendValue(entry.getValue());
            } catch (JSONException unused) {
            }
        }
        return this;
    }

    private void appendKey(String str) {
        try {
            if (this._ext == null) {
                this._ext = new JSONStringer().object();
            }
            if (str == null) {
                this._ext.key("[null]");
            } else {
                this._ext.key(str);
            }
        } catch (JSONException unused) {
        }
    }

    private void appendValue(Object obj) throws JSONException {
        if (obj == null || (obj instanceof Boolean) || obj == JSONObject.NULL || (obj instanceof Number) || (obj instanceof String) || (obj instanceof JSONObject) || (obj instanceof JSONArray)) {
            this._ext.value(obj);
            return;
        }
        if (obj instanceof Character) {
            this._ext.value((Object) obj.toString());
            return;
        }
        if (obj instanceof Collection) {
            this._ext.array();
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                appendValue(it.next());
            }
            this._ext.endArray();
            return;
        }
        if (obj instanceof Map) {
            this._ext.object();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                appendKey((String) entry.getKey());
                appendValue(entry.getValue());
            }
            this._ext.endObject();
            return;
        }
        if (obj.getClass().isArray()) {
            this._ext.array();
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                appendValue(Array.get(obj, i));
            }
            this._ext.endArray();
            return;
        }
        if (obj.getClass().getPackage().getName().startsWith("java.")) {
            this._ext.value((Object) obj.toString());
        } else {
            this._ext.value((Object) String.format("%s@%h", obj.getClass().getName(), obj));
        }
    }

    public void done() {
        RVLInfo rVLInfo = this._info;
        if (rVLInfo != null && rVLInfo.level.value <= RVLLog.getLogLevel().value) {
            RVLInfo rVLInfo2 = this._info;
            if (rVLInfo2.timestamp <= 0) {
                rVLInfo2.timestamp = System.currentTimeMillis();
            }
            JSONStringer jSONStringer = this._ext;
            if (jSONStringer != null) {
                try {
                    jSONStringer.endObject();
                    this._info.ext = this._ext.toString();
                } catch (JSONException unused) {
                }
            }
            RVLLog.log(this._info);
            this._info = null;
        }
    }
}
