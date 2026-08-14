package com.alibaba.android.bindingx.core.internal;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.bindingx.core.LogProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes2.dex */
public class Expression {
    public static final Map<String, Object> sFunctionCache = new HashMap(32);
    public JSONObject root;

    @Nullable
    public static Expression createFrom(ExpressionPair expressionPair) {
        if (expressionPair == null) {
            return null;
        }
        if (!TextUtils.isEmpty(expressionPair.transformed)) {
            return new Expression(expressionPair.transformed);
        }
        JSONObject jSONObject = expressionPair.compiledTransformed;
        if (jSONObject != null) {
            return new Expression(jSONObject);
        }
        return null;
    }

    public Expression(String str) {
        try {
            this.root = (JSONObject) new JSONTokener(str).nextValue();
        } catch (Throwable th) {
            LogProxy.m1876e("[Expression] expression is illegal. \n ", th);
        }
    }

    public Expression(JSONObject jSONObject) {
        this.root = jSONObject;
    }

    public Object execute(Map<String, Object> map) throws JSONException, IllegalArgumentException {
        return execute(this.root, map);
    }

    public final double toNumber(Object obj) {
        if (obj instanceof String) {
            return Double.parseDouble((String) obj);
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? 1.0d : 0.0d;
        }
        return ((Double) obj).doubleValue();
    }

    public final boolean toBoolean(Object obj) {
        if (obj instanceof String) {
            return "".equals(obj);
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue() != 0.0d;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final boolean equal(Object obj, Object obj2) {
        if ((obj instanceof JSObjectInterface) && (obj2 instanceof JSObjectInterface)) {
            return obj == obj2;
        }
        if ((obj instanceof String) && (obj2 instanceof String)) {
            return obj.equals(obj2);
        }
        return ((obj instanceof Boolean) && (obj2 instanceof Boolean)) ? toBoolean(obj) == toBoolean(obj2) : toNumber(obj) == toNumber(obj2);
    }

    public final boolean strictlyEqual(Object obj, Object obj2) {
        if ((obj instanceof JSObjectInterface) && !(obj2 instanceof JSObjectInterface)) {
            return false;
        }
        if ((obj instanceof Boolean) && !(obj2 instanceof Boolean)) {
            return false;
        }
        if (!(obj instanceof Double) || (obj2 instanceof Double)) {
            return (!(obj instanceof String) || (obj2 instanceof String)) && obj == obj2;
        }
        return false;
    }

    public final Object execute(JSONObject jSONObject, Map<String, Object> map) throws JSONException, IllegalArgumentException {
        JSONArray jSONArrayOptJSONArray;
        int i;
        String string = jSONObject.getString("type");
        jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        string.hashCode();
        switch (string) {
            case "CallExpression":
                JSFunctionInterface jSFunctionInterface = (JSFunctionInterface) execute(jSONArrayOptJSONArray.getJSONObject(0), map);
                ArrayList<Object> arrayList = new ArrayList<>();
                JSONArray jSONArray = jSONArrayOptJSONArray.getJSONObject(1).getJSONArray("children");
                for (i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(execute(jSONArray.getJSONObject(i), map));
                }
                return jSFunctionInterface.execute(arrayList);
            case "!":
                return Boolean.valueOf(!toBoolean(execute(jSONArrayOptJSONArray.getJSONObject(0), map)));
            case "%":
                return Double.valueOf(toNumber(execute(jSONArrayOptJSONArray.getJSONObject(0), map)) % toNumber(execute(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "*":
                return Double.valueOf(toNumber(execute(jSONArrayOptJSONArray.getJSONObject(0), map)) * toNumber(execute(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "+":
                return Double.valueOf(toNumber(execute(jSONArrayOptJSONArray.getJSONObject(0), map)) + toNumber(execute(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "-":
                return Double.valueOf(toNumber(execute(jSONArrayOptJSONArray.getJSONObject(0), map)) - toNumber(execute(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "/":
                return Double.valueOf(toNumber(execute(jSONArrayOptJSONArray.getJSONObject(0), map)) / toNumber(execute(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "<":
                return Boolean.valueOf(toNumber(execute(jSONArrayOptJSONArray.getJSONObject(0), map)) < toNumber(execute(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case ">":
                return Boolean.valueOf(toNumber(execute(jSONArrayOptJSONArray.getJSONObject(0), map)) > toNumber(execute(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "?":
                if (((Boolean) execute(jSONArrayOptJSONArray.getJSONObject(0), map)).booleanValue()) {
                    return execute(jSONArrayOptJSONArray.getJSONObject(1), map);
                }
                return execute(jSONArrayOptJSONArray.getJSONObject(2), map);
            case "!=":
                return Boolean.valueOf(!equal(execute(jSONArrayOptJSONArray.getJSONObject(0), map), execute(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "&&":
                Object objExecute = execute(jSONArrayOptJSONArray.getJSONObject(0), map);
                return !toBoolean(objExecute) ? objExecute : execute(jSONArrayOptJSONArray.getJSONObject(1), map);
            case "**":
                return Double.valueOf(Math.pow(toNumber(execute(jSONArrayOptJSONArray.getJSONObject(0), map)), toNumber(execute(jSONArrayOptJSONArray.getJSONObject(1), map))));
            case "<=":
                return Boolean.valueOf(toNumber(execute(jSONArrayOptJSONArray.getJSONObject(0), map)) <= toNumber(execute(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "==":
                return Boolean.valueOf(equal(execute(jSONArrayOptJSONArray.getJSONObject(0), map), execute(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case ">=":
                return Boolean.valueOf(toNumber(execute(jSONArrayOptJSONArray.getJSONObject(0), map)) >= toNumber(execute(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "||":
                Object objExecute2 = execute(jSONArrayOptJSONArray.getJSONObject(0), map);
                return toBoolean(objExecute2) ? objExecute2 : execute(jSONArrayOptJSONArray.getJSONObject(1), map);
            case "!==":
                return Boolean.valueOf(!strictlyEqual(execute(jSONArrayOptJSONArray.getJSONObject(0), map), execute(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "===":
                return Boolean.valueOf(strictlyEqual(execute(jSONArrayOptJSONArray.getJSONObject(0), map), execute(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "NumericLiteral":
                return Double.valueOf(jSONObject.getDouble("value"));
            case "Identifier":
                String string2 = jSONObject.getString("value");
                Object obj = map.get(string2);
                return obj == null ? findIdentifier(string2) : obj;
            case "StringLiteral":
                return jSONObject.getString("value");
            case "BooleanLiteral":
                return Boolean.valueOf(jSONObject.getBoolean("value"));
            default:
                return null;
        }
    }

    @Nullable
    public final Object findIdentifier(@NonNull String str) {
        Object objFindIdentifier = findIdentifier(JSMath.class, str);
        if (objFindIdentifier == null) {
            objFindIdentifier = findIdentifier(TimingFunctions.class, str);
        }
        if (objFindIdentifier == null && LogProxy.sEnableLog) {
            LogProxy.m1875e("can not find inentifier: " + str);
        }
        return objFindIdentifier;
    }

    @Nullable
    public static Object findIdentifier(@NonNull Class<?> cls, @NonNull String str) {
        try {
            Map<String, Object> map = sFunctionCache;
            Object objInvoke = map.get(str);
            if (objInvoke == null) {
                objInvoke = cls.getMethod(str, new Class[0]).invoke(null, new Object[0]);
            }
            if (objInvoke != null) {
                map.put(str, objInvoke);
            }
            return objInvoke;
        } catch (Throwable unused) {
            return null;
        }
    }
}
