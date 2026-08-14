package android.taobao.windvane.jsbridge;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVResult {
    public static final WVResult RET_SUCCESS = new WVResult("HY_SUCCESS");
    public static final WVResult RET_FAIL = new WVResult("HY_FAILED");
    public static final WVResult RET_PARAM_ERR = new WVResult("HY_PARAM_ERR");
    public static final WVResult RET_NO_METHOD = new WVResult("HY_NO_HANDLER");
    public static final WVResult RET_NO_PERMISSION = new WVResult("HY_NO_PERMISSION");
    public static final WVResult RET_CLOSED = new WVResult("HY_CLOSED");
    public int success = 0;
    public JSONObject result = new JSONObject();
    public boolean mKeepAlive = false;

    public WVResult() {
    }

    public WVResult(String str) {
        setResult(str);
    }

    public void setData(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.result = jSONObject;
        }
    }

    public boolean getKeepAlive() {
        return this.mKeepAlive;
    }

    public void setKeepAlive(boolean z) {
        this.mKeepAlive = z;
    }

    public void addData(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            this.result.put(str, str2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void addData(String str, JSONObject jSONObject) {
        if (str == null || jSONObject == null) {
            return;
        }
        try {
            this.result.put(str, jSONObject);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void addData(String str, JSONArray jSONArray) {
        if (str == null || jSONArray == null) {
            return;
        }
        try {
            this.result.put(str, jSONArray);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void addData(String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        try {
            this.result.put(str, obj);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void setSuccess() {
        this.success = 1;
    }

    public void setResult(String str) {
        try {
            this.result.put("ret", str);
            this.success = "HY_SUCCESS".equals(str) ? 1 : -1;
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public String toJsonString() {
        try {
            int i = this.success;
            if (i == 1) {
                this.result.put("ret", "HY_SUCCESS");
            } else if (i == 0) {
                this.result.put("ret", "HY_FAILED");
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return this.result.toString();
    }

    public String get(String str, String str2) {
        try {
            JSONObject jSONObject = this.result;
            return jSONObject == null ? "HY_FAILED_NO_RESULT" : jSONObject.optString(str, str2);
        } catch (Throwable unused) {
            return "HY_FAILED_EXCEPTION";
        }
    }
}
