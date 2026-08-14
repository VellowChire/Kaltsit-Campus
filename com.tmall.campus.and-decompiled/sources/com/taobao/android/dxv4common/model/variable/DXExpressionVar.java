package com.taobao.android.dxv4common.model.variable;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVarObject;
import com.taobao.android.dxcommon.expression.IReusable;
import com.taobao.android.dxv4common.v4protocol.IDXV4Function;
import com.taobao.android.weex_framework.util.AtomString;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class DXExpressionVar implements IReusable {
    public static final byte TYPE_ARRAY = 6;
    public static final byte TYPE_BOOL = 4;
    public static final byte TYPE_BUILTIN_OBJECT = 8;
    public static final byte TYPE_DOUBLE = 3;
    public static final byte TYPE_FUNCTION = 9;
    public static final byte TYPE_INT = 2;
    public static final byte TYPE_INVALID = -1;
    public static final byte TYPE_JAVA_OBJECT = 10;
    public static final byte TYPE_MAP = 7;
    public static final byte TYPE_NULL = 1;
    public static final byte TYPE_STRING = 5;
    public static final byte TYPE_UNDEFINED = 0;
    public static final byte TYPE_VOID = 11;
    double fload;
    long load;
    Object oload;
    byte type;
    static final DXExpressionVar NULL_VAR = new DXExpressionVar((byte) 1, 0, 0.0d, null);
    static final DXExpressionVar UNDEFINED_VAR = new DXExpressionVar((byte) 0, 0, 0.0d, null);
    static final DXExpressionVar TRUE_VAR = new DXExpressionVar((byte) 4, 1, 0.0d, null);
    static final DXExpressionVar FALSE_VAR = new DXExpressionVar((byte) 4, 0, 0.0d, null);
    static final DXExpressionVar VOID_VAR = new DXExpressionVar((byte) 11, 0, 0.0d, null);

    public DXExpressionVar() {
        reset();
    }

    private DXExpressionVar(byte b, long j, double d, Object obj) {
        this.type = b;
        this.load = j;
        this.fload = d;
        this.oload = obj;
    }

    private DXExpressionVar(byte b, long j, double d, Object obj, byte b2) {
        this.type = b;
        this.load = j;
        this.fload = d;
        this.oload = obj;
    }

    public String getTypeName() {
        switch (this.type) {
            case -1:
                return "INVALID";
            case 0:
                return "UNDEFINED";
            case 1:
                return "NULL";
            case 2:
                return "INT";
            case 3:
                return "DOUBLE";
            case 4:
                return "BOOL";
            case 5:
                return "STRING";
            case 6:
                return "ARRAY";
            case 7:
                return "OBJECT";
            case 8:
                return "BUILTIN_OBJECT";
            case 9:
                return "FUNCTION";
            default:
                throw new IllegalArgumentException("Invalid type" + ((int) this.type));
        }
    }

    public boolean isNumber() {
        byte b = this.type;
        return b == 2 || b == 3 || b == 1 || b == 0;
    }

    public double asNumber() {
        byte b = this.type;
        if (b == 0) {
            return Double.NaN;
        }
        if (b == 1) {
            return 0.0d;
        }
        if (b == 2) {
            return this.load;
        }
        if (b == 3) {
            return this.fload;
        }
        throw new IllegalArgumentException("cannot cast to number, type: " + ((int) this.type));
    }

    public String typeof() {
        switch (this.type) {
            case -1:
                throw new IllegalArgumentException("Invalid type");
            case 0:
                return AtomString.ATOM_EXT_Undefined;
            case 1:
                return AtomString.ATOM_EXT_Null;
            case 2:
                return "Int";
            case 3:
                return "Double";
            case 4:
                return AtomString.ATOM_Boolean;
            case 5:
                return AtomString.ATOM_String;
            case 6:
                return "List";
            case 7:
                return "Map";
            case 8:
            default:
                throw new IllegalArgumentException("Invalid type" + ((int) this.type));
            case 9:
                return AtomString.ATOM_function;
            case 10:
                return "java_object";
        }
    }

    public boolean typeEqual(String str) {
        str.hashCode();
        if (str.equals("Map") || str.equals("MutableMap")) {
            return 7 == getType();
        }
        return str.equals(typeof());
    }

    public int getType() {
        return this.type;
    }

    public static boolean valid(DXExpressionVar dXExpressionVar) {
        return (dXExpressionVar == null || dXExpressionVar.type == -1) ? false : true;
    }

    public static void checkValid(DXExpressionVar dXExpressionVar, String str, Object obj) {
        if (valid(dXExpressionVar)) {
            return;
        }
        throw new IllegalStateException(str + obj);
    }

    public static DXExpressionVar ofNull() {
        return NULL_VAR;
    }

    public boolean isNull() {
        return this.type == 1;
    }

    public static DXExpressionVar ofVoid() {
        return VOID_VAR;
    }

    public boolean isVoid() {
        return this.type == 11;
    }

    public static DXExpressionVar ofUndefined() {
        return UNDEFINED_VAR;
    }

    public boolean isUndefined() {
        return this.type == 0;
    }

    public boolean isNullOrUndefined() {
        byte b = this.type;
        return b == 0 || b == 1;
    }

    public static DXExpressionVar ofString(String str) {
        if (str == null) {
            return ofNull();
        }
        return new DXExpressionVar((byte) 5, 0L, 0.0d, str);
    }

    public String getString() {
        if (this.type == 5) {
            return (String) this.oload;
        }
        throw new IllegalStateException("getText illegal type: " + ((int) this.type));
    }

    public static DXExpressionVar ofJavaObject(Object obj) {
        return convertObjectToVar(obj);
    }

    public Object getJavaObject() {
        if (this.type == 10) {
            return this.oload;
        }
        throw new IllegalStateException("getText illegal type: " + ((int) this.type));
    }

    public boolean isString() {
        return this.type == 5;
    }

    public boolean isJavaObject() {
        return this.type == 10;
    }

    public String convertToString() {
        return toString();
    }

    public static DXExpressionVar ofArray(List<Object> list) {
        if (list == null) {
            return ofNull();
        }
        return new DXExpressionVar((byte) 6, 0L, 0.0d, list);
    }

    public boolean isArray() {
        return this.type == 6 && (this.oload instanceof JSONArray);
    }

    public JSONArray getArray() {
        if (!isArray()) {
            throw new IllegalStateException("getArray from a type:" + ((int) this.type));
        }
        return (JSONArray) this.oload;
    }

    public static DXExpressionVar ofMap(Map<String, Object> map) {
        return new DXExpressionVar((byte) 7, 0L, 0.0d, map);
    }

    public static DXExpressionVar ofBuiltinObject(DXExprVarObject dXExprVarObject) {
        return new DXExpressionVar((byte) 8, 0L, 0.0d, dXExprVarObject);
    }

    public boolean isMap() {
        return this.type == 7 && (this.oload instanceof JSONObject);
    }

    public boolean isBuiltinObject() {
        return this.type == 8;
    }

    public JSONObject getMap() {
        if (!isMap()) {
            throw new IllegalStateException("getObject from a type:" + ((int) this.type));
        }
        return (JSONObject) this.oload;
    }

    public DXExpressionVarObject getBuiltInMap() {
        if (!isBuiltinObject()) {
            throw new IllegalStateException("getBuiltInObject from a type:" + ((int) this.type));
        }
        return (DXExpressionVarObject) this.oload;
    }

    public static DXExpressionVar ofFunction(IDXV4Function iDXV4Function) {
        return new DXExpressionVar((byte) 9, 0L, 0.0d, iDXV4Function);
    }

    public boolean isFunction() {
        return this.type == 9;
    }

    public IDXV4Function getFunction() {
        if (!isFunction()) {
            throw new IllegalStateException("getFunction from a type:" + ((int) this.type));
        }
        return (IDXV4Function) this.oload;
    }

    public static DXExpressionVar ofInt(long j) {
        return new DXExpressionVar((byte) 2, j, 0.0d, null);
    }

    public boolean isInt() {
        return this.type == 2;
    }

    public int getInt() {
        if (this.type == 2) {
            return (int) this.load;
        }
        throw new IllegalStateException("getInt from: " + this);
    }

    public long getLong() {
        if (this.type == 2) {
            return this.load;
        }
        throw new IllegalStateException("getInt from: " + this);
    }

    public long convertToInt() {
        byte b = this.type;
        if (b == 0 || b == 1) {
            return 0L;
        }
        if (b != 2) {
            if (b == 3) {
                return (long) this.fload;
            }
            if (b != 4) {
                if (b == 5) {
                    return Long.parseLong((String) this.oload);
                }
                if (!DinamicXEngine.isDebug()) {
                    return 0L;
                }
                throw new IllegalStateException("can't conver to int:" + this);
            }
        }
        return this.load;
    }

    public static DXExpressionVar ofDouble(double d) {
        return new DXExpressionVar((byte) 3, 0L, d, null);
    }

    public boolean isDouble() {
        return this.type == 3;
    }

    public double getDouble() {
        if (this.type == 3) {
            return this.fload;
        }
        throw new IllegalStateException("getDouble from: " + this);
    }

    public double convertToDouble() {
        byte b = this.type;
        if (b == 0 || b == 1) {
            return 0.0d;
        }
        if (b == 2) {
            return this.load;
        }
        if (b == 3) {
            return this.fload;
        }
        if (b == 5) {
            return Double.parseDouble((String) this.oload);
        }
        if (!DinamicXEngine.isDebug()) {
            return 0.0d;
        }
        throw new IllegalStateException("can't conver to double:" + this);
    }

    public static DXExpressionVar ofFloat(float f) {
        return new DXExpressionVar((byte) 3, 0L, f, null);
    }

    public float convertToFloat() {
        byte b = this.type;
        if (b == 0) {
            return Float.NaN;
        }
        if (b == 5) {
            return Float.parseFloat((String) this.oload);
        }
        if (b == 2) {
            return this.load;
        }
        if (b == 3) {
            return (float) this.fload;
        }
        throw new IllegalStateException("can't conver to float:" + this);
    }

    public static DXExpressionVar ofBool(boolean z) {
        return z ? TRUE_VAR : FALSE_VAR;
    }

    public boolean isBool() {
        return this.type == 4;
    }

    public boolean getBool() {
        if (this.type == 4) {
            return this.load != 0;
        }
        throw new IllegalStateException("can't getBool :" + this);
    }

    public boolean convertToBool() {
        byte b = this.type;
        if (b == 0 || b == 1) {
            return false;
        }
        if (b != 2) {
            if (b == 3) {
                return this.fload != 0.0d;
            }
            if (b != 4) {
                if (b == 5) {
                    return Boolean.parseBoolean((String) this.oload);
                }
                throw new IllegalStateException("can't conver to boolean:" + this);
            }
        }
        return this.load != 0;
    }

    public Map convertToMap() {
        Object obj = this.oload;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public List convertToList() {
        Object obj = this.oload;
        if (obj instanceof List) {
            return (List) obj;
        }
        return null;
    }

    public boolean conditionBool() {
        switch (this.type) {
            case 0:
            case 1:
                return false;
            case 2:
            case 4:
                return this.load != 0;
            case 3:
                return this.fload != 0.0d;
            case 5:
                return (((String) this.oload).length() == 0 || ((String) this.oload).equalsIgnoreCase("false")) ? false : true;
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                throw new IllegalStateException("invalid type");
        }
    }

    public Object getValue() {
        int type = getType();
        if (type == -1) {
            throw new IllegalArgumentException("Invalid type");
        }
        switch (type) {
            case 2:
                return Integer.valueOf(getInt());
            case 3:
                return Double.valueOf(getDouble());
            case 4:
                return Boolean.valueOf(getBool());
            case 5:
                return getString();
            case 6:
                return getArray();
            case 7:
                return getMap();
            case 8:
                return getBuiltInMap();
            case 9:
                return getFunction();
            case 10:
                return getJavaObject();
            default:
                return null;
        }
    }

    public Object toObject() {
        if (isString() || isArray() || isMap() || isJavaObject() || isFunction()) {
            return this.oload;
        }
        if (isInt()) {
            return Long.valueOf(this.load);
        }
        if (isBool()) {
            return Boolean.valueOf(this.load == 1);
        }
        if (isDouble()) {
            return Double.valueOf(this.fload);
        }
        if (!isNullOrUndefined() && DinamicXEngine.isDebug()) {
            throw new IllegalArgumentException("Invalid type");
        }
        return null;
    }

    public static Object toJava(DXExpressionVar dXExpressionVar) {
        int type = dXExpressionVar.getType();
        if (type == -1) {
            throw new IllegalArgumentException("Invalid type");
        }
        switch (type) {
            case 2:
                return Integer.valueOf(dXExpressionVar.getInt());
            case 3:
                return Double.valueOf(dXExpressionVar.getDouble());
            case 4:
                return Boolean.valueOf(dXExpressionVar.getBool());
            case 5:
                return dXExpressionVar.getString();
            case 6:
                return dXExpressionVar.getArray();
            case 7:
                return dXExpressionVar.getMap();
            case 8:
                return dXExpressionVar.getBuiltInMap();
            case 9:
                return dXExpressionVar.getFunction();
            case 10:
                return dXExpressionVar.getJavaObject();
            default:
                return null;
        }
    }

    public static DXExpressionVar convertObjectToVar(Object obj) {
        if (obj == null) {
            return ofNull();
        }
        if (obj instanceof JSONObject) {
            return ofMap((JSONObject) obj);
        }
        if (obj instanceof JSONArray) {
            return ofArray((JSONArray) obj);
        }
        if (obj instanceof String) {
            return ofString((String) obj);
        }
        if (obj instanceof Boolean) {
            return ofBool(((Boolean) obj).booleanValue());
        }
        if (obj instanceof Integer) {
            return ofInt(((Integer) obj).intValue());
        }
        if (obj instanceof Float) {
            return ofDouble(((Float) obj).floatValue());
        }
        if (obj instanceof Long) {
            return ofInt(((Long) obj).longValue());
        }
        if (obj instanceof Double) {
            return ofDouble(((Double) obj).doubleValue());
        }
        if (obj instanceof BigDecimal) {
            return ofDouble(((BigDecimal) obj).doubleValue());
        }
        return new DXExpressionVar((byte) 10, 0L, 0.0d, obj);
    }

    public String toString() {
        switch (this.type) {
            case -1:
            case 0:
            case 1:
                if (!DinamicXEngine.isDebug()) {
                    return "";
                }
                throw new IllegalArgumentException("cann't convert type " + ((int) this.type) + " toString");
            case 2:
                return String.valueOf(this.load);
            case 3:
                return String.valueOf(this.fload);
            case 4:
                return String.valueOf(this.load != 0);
            case 5:
                Object obj = this.oload;
                return obj instanceof String ? obj.toString() : "";
            case 6:
                return arrayToString(this.oload);
            case 7:
            case 8:
                return this.oload.toString();
            case 9:
                return "function " + ((IDXV4Function) this.oload).getDxFunctionName() + "() { [native code] }";
            case 10:
                StringBuilder sb = new StringBuilder();
                sb.append("[java Object]");
                Object obj2 = this.oload;
                sb.append(obj2 != null ? obj2.getClass().getSimpleName() : "null");
                return sb.toString();
            case 11:
                return "VOID";
            default:
                throw new IllegalArgumentException("Invalid type" + ((int) this.type));
        }
    }

    private String arrayToString(Object obj) {
        if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            int size = jSONArray.size();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < size; i++) {
                sb.append(arrayToString(jSONArray.get(i)));
                if (i < size - 1) {
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                }
            }
            return sb.toString();
        }
        if (obj instanceof JSONObject) {
            return "[object Object]";
        }
        if (obj != null) {
            return obj.toString();
        }
        return "";
    }

    public boolean isSameObject(DXExpressionVar dXExpressionVar) {
        return this.oload == dXExpressionVar.oload;
    }

    @Override // com.taobao.android.dxcommon.expression.IReusable
    public void reset() {
        this.type = (byte) -1;
        this.load = 0L;
        this.fload = 0.0d;
        this.oload = null;
    }

    public void copyWithString(String str) {
        this.type = (byte) 5;
        this.oload = str;
    }

    public void copyWithDouble(double d) {
        this.type = (byte) 3;
        this.fload = d;
    }

    public void copyWithInt(long j) {
        this.type = (byte) 2;
        this.load = j;
    }
}
