package com.taobao.android.megautils.perform;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.util.Map;
import java.util.Stack;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FastJsonX.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\b\u001a\u00020\t*\u0004\u0018\u00010\t\u001a\f\u0010\b\u001a\u00020\n*\u0004\u0018\u00010\n\u001a\u0016\u0010\u000b\u001a\u00020\f*\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r\"\u001d\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0005¨\u0006\u000f"}, m86443d2 = {"mergeObjectStarkThreadLocal", "Ljava/lang/ThreadLocal;", "Ljava/util/Stack;", "", "getMergeObjectStarkThreadLocal", "()Ljava/lang/ThreadLocal;", "targetObjectStarkThreadLocal", "getTargetObjectStarkThreadLocal", "deepClone", "Lcom/alibaba/fastjson/JSONArray;", "Lcom/alibaba/fastjson/JSONObject;", "merge", "", "Lcom/alibaba/fastjson/JSON;", "mergeObject", "megaUtils_release"}, m86444k = 2, m86445mv = {1, 4, 1})
public final class FastJsonXKt {

    @NotNull
    private static final ThreadLocal<Stack<Object>> targetObjectStarkThreadLocal = new ThreadLocal<>();

    @NotNull
    private static final ThreadLocal<Stack<Object>> mergeObjectStarkThreadLocal = new ThreadLocal<>();

    @NotNull
    public static final ThreadLocal<Stack<Object>> getTargetObjectStarkThreadLocal() {
        return targetObjectStarkThreadLocal;
    }

    @NotNull
    public static final ThreadLocal<Stack<Object>> getMergeObjectStarkThreadLocal() {
        return mergeObjectStarkThreadLocal;
    }

    @NotNull
    public static final JSONObject deepClone(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        merge(jSONObject2, jSONObject);
        return jSONObject2;
    }

    @NotNull
    public static final JSONArray deepClone(@Nullable JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        merge(jSONArray2, jSONArray);
        return jSONArray2;
    }

    public static final void merge(@Nullable JSON json, @Nullable JSON json2) {
        if (json == null || json2 == null) {
            return;
        }
        ThreadLocal<Stack<Object>> threadLocal = targetObjectStarkThreadLocal;
        Stack<Object> stack = threadLocal.get();
        if (stack == null) {
            stack = new Stack<>();
            threadLocal.set(stack);
        }
        ThreadLocal<Stack<Object>> threadLocal2 = mergeObjectStarkThreadLocal;
        Stack<Object> stack2 = threadLocal2.get();
        if (stack2 == null) {
            stack2 = new Stack<>();
            threadLocal2.set(stack2);
        }
        stack.push(json);
        stack2.push(json2);
        while (!stack2.empty()) {
            Object objPop = stack.pop();
            Object objPop2 = stack2.pop();
            if (!(objPop instanceof JSONObject) || !(objPop2 instanceof JSONObject)) {
                if ((objPop instanceof JSONArray) && (objPop2 instanceof JSONArray)) {
                    for (Object obj : (Iterable) objPop2) {
                        if (obj instanceof JSONObject) {
                            JSONObject jSONObject = new JSONObject();
                            ((JSONArray) objPop).add(jSONObject);
                            stack.push(jSONObject);
                            stack2.push(obj);
                        } else if (obj instanceof JSONArray) {
                            JSONArray jSONArray = new JSONArray();
                            ((JSONArray) objPop).add(jSONArray);
                            stack.push(jSONArray);
                            stack2.push(obj);
                        } else {
                            ((JSONArray) objPop).add(obj);
                        }
                    }
                }
            } else {
                for (Map.Entry entry : ((Map) objPop2).entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof JSONObject) {
                        JSONObject jSONObject2 = (JSONObject) objPop;
                        if (jSONObject2.get(entry.getKey()) instanceof JSONObject) {
                            stack.push(jSONObject2.get(entry.getKey()));
                            stack2.push(entry.getValue());
                        } else {
                            JSONObject jSONObject3 = new JSONObject();
                            ((Map) objPop).put(entry.getKey(), jSONObject3);
                            stack.push(jSONObject3);
                            stack2.push(entry.getValue());
                        }
                    } else if (value instanceof JSONArray) {
                        JSONArray jSONArray2 = new JSONArray();
                        ((Map) objPop).put(entry.getKey(), jSONArray2);
                        stack.push(jSONArray2);
                        stack2.push(entry.getValue());
                    } else {
                        ((Map) objPop).put(entry.getKey(), entry.getValue());
                    }
                }
            }
        }
        stack.clear();
        stack2.clear();
    }
}
