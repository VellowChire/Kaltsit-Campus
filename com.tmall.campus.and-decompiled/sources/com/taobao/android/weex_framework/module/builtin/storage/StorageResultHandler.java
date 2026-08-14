package com.taobao.android.weex_framework.module.builtin.storage;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexCallback;
import com.taobao.android.weex_framework.bridge.MUSCallback;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class StorageResultHandler {
    private static final String DATA = "data";
    private static final String RESULT = "result";
    private static final String RESULT_FAILED = "failed";
    private static final String RESULT_FAILED_INVALID_PARAM = "invalid_param";
    private static final String RESULT_FAILED_NO_HANDLER = "no_handler";
    private static final String RESULT_OK = "success";
    private static final String UNDEFINED = "undefined";

    private StorageResultHandler() {
    }

    public static Map<String, Object> getItemResult(String str) {
        JSONObject jSONObject = new JSONObject(4);
        jSONObject.put("result", str != null ? "success" : "failed");
        if (str == null) {
            str = "undefined";
        }
        jSONObject.put("data", str);
        return jSONObject;
    }

    public static Map<String, Object> setItemResult(boolean z) {
        JSONObject jSONObject = new JSONObject(4);
        jSONObject.put("result", z ? "success" : "failed");
        jSONObject.put("data", "undefined");
        return jSONObject;
    }

    public static Map<String, Object> removeItemResult(boolean z) {
        JSONObject jSONObject = new JSONObject(4);
        jSONObject.put("result", z ? "success" : "failed");
        jSONObject.put("data", "undefined");
        return jSONObject;
    }

    public static Map<String, Object> getLengthResult(long j) {
        JSONObject jSONObject = new JSONObject(4);
        jSONObject.put("result", "success");
        jSONObject.put("data", Long.valueOf(j));
        return jSONObject;
    }

    public static Map<String, Object> getAllkeysResult(List<String> list) {
        if (list == null) {
            list = new ArrayList<>(1);
        }
        JSONObject jSONObject = new JSONObject(4);
        jSONObject.put("result", "success");
        jSONObject.put("data", list);
        return jSONObject;
    }

    private static void handleResult(@Nullable MUSCallback mUSCallback, String str, Object obj) {
        if (mUSCallback == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject(4);
        jSONObject.put("result", str);
        jSONObject.put("data", obj);
        mUSCallback.invoke(jSONObject);
    }

    public static void handleNoHandlerError(@Nullable MUSCallback mUSCallback) {
        handleResult(mUSCallback, "failed", RESULT_FAILED_NO_HANDLER);
    }

    private static void handleResult(@Nullable WeexCallback weexCallback, String str, Object obj) {
        if (weexCallback == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject(4);
        jSONObject.put("result", str);
        jSONObject.put("data", obj);
        weexCallback.invoke(jSONObject);
    }

    public static void handleNoHandlerError(@Nullable WeexCallback weexCallback) {
        handleResult(weexCallback, "failed", RESULT_FAILED_NO_HANDLER);
    }

    public static void handleInvalidParam(@Nullable MUSCallback mUSCallback) {
        handleResult(mUSCallback, "failed", RESULT_FAILED_INVALID_PARAM);
    }

    public static void handleInvalidParam(@Nullable WeexCallback weexCallback) {
        handleResult(weexCallback, "failed", RESULT_FAILED_INVALID_PARAM);
    }
}
