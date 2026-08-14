package com.taobao.android.weex;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.bridge.WeexPlatformCommonBridge;
import com.taobao.android.weex.module.WeexCallbackImpl;
import com.taobao.android.weex.util.WeexValuePack;
import com.taobao.android.weex_framework.MUSValue;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.android.weex_framework.util.CalledByNative;
import com.taobao.android.weex_framework.util.MUSLog;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@CalledByNative
@Keep
@RestrictTo({RestrictTo.Scope.LIBRARY})
public abstract class WeexValueImpl implements WeexValue, Serializable {
    private static final String LOG_TAG = "WeexValueImpl";
    private final WeexValue.Type mType;
    private static final WeexValueImpl UNDEFINED = new WeexValueUndefinedImpl();
    private static final WeexValueImpl NULL = new WeexValueNullImpl();

    public /* synthetic */ WeexValueImpl(WeexValue.Type type, C202971 c202971) {
        this(type);
    }

    public static void preloadClass() {
        WeexValueUndefinedImpl.preloadClass();
        WeexValueNullImpl.preloadClass();
        WeexValueObjectImpl.preloadClass();
        WeexValueStringImpl.preloadClass();
        WeexValueArrayImpl.preloadClass();
        WeexValueArrayBufferImpl.preloadClass();
        WeexValueLongImpl.preloadClass();
        WeexValueDoubleImpl.preloadClass();
        WeexValueBoolImpl.preloadClass();
        WeexValue.Type.values();
    }

    public static final class WeexValueUndefinedImpl extends WeexValueImpl {
        public static void preloadClass() {
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public Object getValue() {
            return null;
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public JSONArray toJSONArrayOrNull() throws Exception {
            return null;
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public JSONObject toJSONObjectOrNull() throws Exception {
            return null;
        }

        public WeexValueUndefinedImpl() {
            super(WeexValue.Type.UNDEFINED, null);
        }

        @Override // com.taobao.android.weex.WeexValue
        @NonNull
        public String toJSONString() {
            return "null";
        }

        @Override // com.taobao.android.weex.WeexValue
        @NonNull
        public String toStringValue() {
            return AtomString.ATOM_undefined;
        }

        @Override // com.taobao.android.weex.WeexValue
        public boolean toBoolValue() throws Exception {
            throw new IllegalArgumentException("can't convert undefined to bool");
        }

        @Override // com.taobao.android.weex.WeexValue
        public int toIntValue() throws Exception {
            throw new IllegalArgumentException("can't convert undefined to int");
        }

        @Override // com.taobao.android.weex.WeexValue
        public long toLongValue() throws Exception {
            throw new IllegalArgumentException("can't convert undefined to long");
        }

        @Override // com.taobao.android.weex.WeexValue
        public float toFloatValue() throws Exception {
            throw new IllegalArgumentException("can't convert undefined to float");
        }

        @Override // com.taobao.android.weex.WeexValue
        public double toDoubleValue() throws Exception {
            throw new IllegalArgumentException("can't convert undefined to double");
        }
    }

    public static final class WeexValueNullImpl extends WeexValueImpl {
        public static void preloadClass() {
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public Object getValue() {
            return null;
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public JSONArray toJSONArrayOrNull() throws Exception {
            return null;
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public JSONObject toJSONObjectOrNull() throws Exception {
            return null;
        }

        public WeexValueNullImpl() {
            super(WeexValue.Type.NULL, null);
        }

        @Override // com.taobao.android.weex.WeexValue
        @NonNull
        public String toJSONString() {
            return "null";
        }

        @Override // com.taobao.android.weex.WeexValue
        @NonNull
        public String toStringValue() {
            return "null";
        }

        @Override // com.taobao.android.weex.WeexValue
        public boolean toBoolValue() throws Exception {
            throw new IllegalArgumentException("can't convert null to bool");
        }

        @Override // com.taobao.android.weex.WeexValue
        public int toIntValue() throws Exception {
            throw new IllegalArgumentException("can't convert null to int");
        }

        @Override // com.taobao.android.weex.WeexValue
        public long toLongValue() throws Exception {
            throw new IllegalArgumentException("can't convert null to long");
        }

        @Override // com.taobao.android.weex.WeexValue
        public float toFloatValue() throws Exception {
            throw new IllegalArgumentException("can't convert null to float");
        }

        @Override // com.taobao.android.weex.WeexValue
        public double toDoubleValue() throws Exception {
            throw new IllegalArgumentException("can't convert null to double");
        }
    }

    public static final class WeexValueObjectImpl extends WeexValueImpl {

        @NonNull
        public final JSONObject mValue;

        public static void preloadClass() {
        }

        public WeexValueObjectImpl(@NonNull JSONObject jSONObject) {
            super(WeexValue.Type.OBJECT, null);
            this.mValue = jSONObject;
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public Object getValue() {
            return this.mValue;
        }

        @Override // com.taobao.android.weex.WeexValue
        @NonNull
        public String toStringValue() {
            return this.mValue.toJSONString();
        }

        @Override // com.taobao.android.weex.WeexValue
        @NonNull
        public String toJSONString() {
            return this.mValue.toJSONString();
        }

        @Override // com.taobao.android.weex.WeexValue
        public boolean toBoolValue() throws Exception {
            throw new IllegalArgumentException("can't convert JSONObject to bool");
        }

        @Override // com.taobao.android.weex.WeexValue
        public int toIntValue() throws Exception {
            throw new IllegalArgumentException("can't convert JSONObject to int");
        }

        @Override // com.taobao.android.weex.WeexValue
        public long toLongValue() throws Exception {
            throw new IllegalArgumentException("can't convert JSONObject to long");
        }

        @Override // com.taobao.android.weex.WeexValue
        public float toFloatValue() throws Exception {
            throw new IllegalArgumentException("can't convert JSONObject to float");
        }

        @Override // com.taobao.android.weex.WeexValue
        public double toDoubleValue() throws Exception {
            throw new IllegalArgumentException("can't convert JSONObject to double");
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public JSONObject toJSONObjectOrNull() throws Exception {
            return this.mValue;
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public JSONArray toJSONArrayOrNull() throws Exception {
            throw new IllegalArgumentException("can't convert JSONObject to JSONArray");
        }
    }

    public static final class WeexValueStringImpl extends WeexValueImpl {

        @NonNull
        public final String mValue;

        public static void preloadClass() {
        }

        public WeexValueStringImpl(@NonNull String str) {
            super(WeexValue.Type.STRING, null);
            this.mValue = str;
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public Object getValue() {
            return this.mValue;
        }

        @Override // com.taobao.android.weex.WeexValue
        @NonNull
        public String toStringValue() {
            return this.mValue;
        }

        @Override // com.taobao.android.weex.WeexValue
        @NonNull
        public String toJSONString() {
            return JSON.toJSONString(this.mValue);
        }

        @Override // com.taobao.android.weex.WeexValue
        public boolean toBoolValue() throws Exception {
            return Boolean.parseBoolean(this.mValue);
        }

        @Override // com.taobao.android.weex.WeexValue
        public int toIntValue() throws Exception {
            return Integer.parseInt(this.mValue);
        }

        @Override // com.taobao.android.weex.WeexValue
        public long toLongValue() throws Exception {
            return Long.parseLong(this.mValue);
        }

        @Override // com.taobao.android.weex.WeexValue
        public float toFloatValue() throws Exception {
            return Float.parseFloat(this.mValue);
        }

        @Override // com.taobao.android.weex.WeexValue
        public double toDoubleValue() throws Exception {
            return Double.parseDouble(this.mValue);
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public JSONObject toJSONObjectOrNull() throws Exception {
            return JSON.parseObject(this.mValue);
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public JSONArray toJSONArrayOrNull() throws Exception {
            return JSON.parseArray(this.mValue);
        }
    }

    public static final class WeexValueArrayImpl extends WeexValueImpl {

        @NonNull
        public final JSONArray mValue;

        public static void preloadClass() {
        }

        public WeexValueArrayImpl(@NonNull JSONArray jSONArray) {
            super(WeexValue.Type.ARRAY, null);
            this.mValue = jSONArray;
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public Object getValue() {
            return this.mValue;
        }

        @Override // com.taobao.android.weex.WeexValue
        @NonNull
        public String toStringValue() {
            return this.mValue.toJSONString();
        }

        @Override // com.taobao.android.weex.WeexValue
        @NonNull
        public String toJSONString() {
            return this.mValue.toJSONString();
        }

        @Override // com.taobao.android.weex.WeexValue
        public boolean toBoolValue() throws Exception {
            throw new IllegalArgumentException("can't convert JSONArray to bool");
        }

        @Override // com.taobao.android.weex.WeexValue
        public int toIntValue() throws Exception {
            throw new IllegalArgumentException("can't convert JSONArray to int");
        }

        @Override // com.taobao.android.weex.WeexValue
        public long toLongValue() throws Exception {
            throw new IllegalArgumentException("can't convert JSONArray to long");
        }

        @Override // com.taobao.android.weex.WeexValue
        public float toFloatValue() throws Exception {
            throw new IllegalArgumentException("can't convert JSONArray to float");
        }

        @Override // com.taobao.android.weex.WeexValue
        public double toDoubleValue() throws Exception {
            throw new IllegalArgumentException("can't convert JSONArray to double");
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public JSONObject toJSONObjectOrNull() throws Exception {
            throw new IllegalArgumentException("can't convert JSONArray to JSONObject");
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public JSONArray toJSONArrayOrNull() throws Exception {
            return this.mValue;
        }
    }

    public static final class WeexValueArrayBufferImpl extends WeexValueImpl {

        @NonNull
        public final byte[] mValue;

        public static void preloadClass() {
        }

        public WeexValueArrayBufferImpl(@NonNull byte[] bArr) {
            super(WeexValue.Type.ARRAY_BUFFER, null);
            this.mValue = bArr;
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public Object getValue() {
            return this.mValue;
        }

        @Override // com.taobao.android.weex.WeexValue
        @NonNull
        public String toStringValue() {
            return "[WeexValue ArrayBuffer]";
        }

        @Override // com.taobao.android.weex.WeexValue
        @NonNull
        public String toJSONString() {
            return "null";
        }

        @Override // com.taobao.android.weex.WeexValue
        public boolean toBoolValue() throws Exception {
            throw new IllegalArgumentException("can't convert ArrayBuffer to bool");
        }

        @Override // com.taobao.android.weex.WeexValue
        public int toIntValue() throws Exception {
            throw new IllegalArgumentException("can't convert ArrayBuffer to int");
        }

        @Override // com.taobao.android.weex.WeexValue
        public long toLongValue() throws Exception {
            throw new IllegalArgumentException("can't convert ArrayBuffer to long");
        }

        @Override // com.taobao.android.weex.WeexValue
        public float toFloatValue() throws Exception {
            throw new IllegalArgumentException("can't convert ArrayBuffer to float");
        }

        @Override // com.taobao.android.weex.WeexValue
        public double toDoubleValue() throws Exception {
            throw new IllegalArgumentException("can't convert ArrayBuffer to double");
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public JSONObject toJSONObjectOrNull() throws Exception {
            throw new IllegalArgumentException("can't convert ArrayBuffer to JSONObject");
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public JSONArray toJSONArrayOrNull() throws Exception {
            throw new IllegalArgumentException("can't convert ArrayBuffer to JSONArray");
        }
    }

    public static final class WeexValueLongImpl extends WeexValueImpl {
        public final long mValue;

        public static void preloadClass() {
        }

        public WeexValueLongImpl(WeexValue.Type type, long j) {
            super(type, null);
            this.mValue = j;
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public Object getValue() {
            return Long.valueOf(this.mValue);
        }

        @Override // com.taobao.android.weex.WeexValue
        @NonNull
        public String toStringValue() {
            return String.valueOf(this.mValue);
        }

        @Override // com.taobao.android.weex.WeexValue
        @NonNull
        public String toJSONString() {
            return JSON.toJSONString(Long.valueOf(this.mValue));
        }

        @Override // com.taobao.android.weex.WeexValue
        public boolean toBoolValue() throws Exception {
            return this.mValue != 0;
        }

        @Override // com.taobao.android.weex.WeexValue
        public int toIntValue() throws Exception {
            return (int) this.mValue;
        }

        @Override // com.taobao.android.weex.WeexValue
        public long toLongValue() throws Exception {
            return this.mValue;
        }

        @Override // com.taobao.android.weex.WeexValue
        public float toFloatValue() throws Exception {
            return this.mValue;
        }

        @Override // com.taobao.android.weex.WeexValue
        public double toDoubleValue() throws Exception {
            return this.mValue;
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public JSONObject toJSONObjectOrNull() throws Exception {
            throw new IllegalArgumentException("can't convert long to JSONObject");
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public JSONArray toJSONArrayOrNull() throws Exception {
            throw new IllegalArgumentException("can't convert long to JSONArray");
        }
    }

    public static final class WeexValueDoubleImpl extends WeexValueImpl {
        public double mValue;

        public static void preloadClass() {
        }

        public WeexValueDoubleImpl(double d) {
            super(WeexValue.Type.DOUBLE, null);
            this.mValue = d;
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public Object getValue() {
            return Double.valueOf(this.mValue);
        }

        @Override // com.taobao.android.weex.WeexValue
        @NonNull
        public String toStringValue() {
            return String.valueOf(this.mValue);
        }

        @Override // com.taobao.android.weex.WeexValue
        @NonNull
        public String toJSONString() {
            return JSON.toJSONString(Double.valueOf(this.mValue));
        }

        @Override // com.taobao.android.weex.WeexValue
        public boolean toBoolValue() throws Exception {
            return this.mValue != 0.0d;
        }

        @Override // com.taobao.android.weex.WeexValue
        public int toIntValue() throws Exception {
            return (int) this.mValue;
        }

        @Override // com.taobao.android.weex.WeexValue
        public long toLongValue() throws Exception {
            return (long) this.mValue;
        }

        @Override // com.taobao.android.weex.WeexValue
        public float toFloatValue() throws Exception {
            return (float) this.mValue;
        }

        @Override // com.taobao.android.weex.WeexValue
        public double toDoubleValue() throws Exception {
            return this.mValue;
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public JSONObject toJSONObjectOrNull() throws Exception {
            throw new IllegalArgumentException("can't convert double to JSONObject");
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public JSONArray toJSONArrayOrNull() throws Exception {
            throw new IllegalArgumentException("can't convert double to JSONArray");
        }
    }

    public static final class WeexValueBoolImpl extends WeexValueImpl {
        public boolean mValue;
        public static final WeexValueBoolImpl TRUE = new WeexValueBoolImpl(true);
        public static final WeexValueBoolImpl FALSE = new WeexValueBoolImpl(false);

        public static void preloadClass() {
        }

        public WeexValueBoolImpl(boolean z) {
            super(WeexValue.Type.BOOL, null);
            this.mValue = z;
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public Object getValue() {
            return Boolean.valueOf(this.mValue);
        }

        @Override // com.taobao.android.weex.WeexValue
        @NonNull
        public String toStringValue() {
            return String.valueOf(this.mValue);
        }

        @Override // com.taobao.android.weex.WeexValue
        @NonNull
        public String toJSONString() {
            return String.valueOf(this.mValue);
        }

        @Override // com.taobao.android.weex.WeexValue
        public boolean toBoolValue() throws Exception {
            return this.mValue;
        }

        @Override // com.taobao.android.weex.WeexValue
        public int toIntValue() throws Exception {
            throw new IllegalArgumentException("can't convert bool to int");
        }

        @Override // com.taobao.android.weex.WeexValue
        public long toLongValue() throws Exception {
            throw new IllegalArgumentException("can't convert bool to long");
        }

        @Override // com.taobao.android.weex.WeexValue
        public float toFloatValue() throws Exception {
            throw new IllegalArgumentException("can't convert bool to float");
        }

        @Override // com.taobao.android.weex.WeexValue
        public double toDoubleValue() throws Exception {
            throw new IllegalArgumentException("can't convert bool to double");
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public JSONObject toJSONObjectOrNull() throws Exception {
            throw new IllegalArgumentException("can't convert bool to JSONObject");
        }

        @Override // com.taobao.android.weex.WeexValue
        @Nullable
        public JSONArray toJSONArrayOrNull() throws Exception {
            throw new IllegalArgumentException("can't convert bool to JSONArray");
        }
    }

    private WeexValueImpl(WeexValue.Type type) {
        this.mType = type;
    }

    public static WeexValueImpl ofUndefined() {
        return UNDEFINED;
    }

    public static WeexValueImpl ofNull() {
        return NULL;
    }

    public static WeexValueImpl ofInt(int i) {
        return new WeexValueLongImpl(WeexValue.Type.LONG, i);
    }

    public static WeexValueImpl ofLong(long j) {
        return new WeexValueLongImpl(WeexValue.Type.LONG, j);
    }

    public static WeexValueImpl ofDouble(double d) {
        return new WeexValueDoubleImpl(d);
    }

    public static WeexValueImpl ofString(@Nullable String str) {
        if (str == null) {
            return ofNull();
        }
        return new WeexValueStringImpl(str);
    }

    public static WeexValueImpl ofBool(boolean z) {
        return z ? WeexValueBoolImpl.TRUE : WeexValueBoolImpl.FALSE;
    }

    public static WeexValueImpl ofJSON(JSONObject jSONObject) {
        if (jSONObject == null) {
            return ofNull();
        }
        return new WeexValueObjectImpl(jSONObject);
    }

    public static WeexValueImpl ofJSONObject(JSONObject jSONObject) {
        return ofJSON(jSONObject);
    }

    public static WeexValueImpl ofJSONArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return ofNull();
        }
        return new WeexValueArrayImpl(jSONArray);
    }

    public static WeexValueImpl ofArrayBuffer(byte[] bArr) {
        if (bArr == null) {
            return ofNull();
        }
        return new WeexValueArrayBufferImpl(bArr);
    }

    public static WeexValueImpl ofFunction(int i) {
        return new WeexValueLongImpl(WeexValue.Type.FUNCTION, i);
    }

    @Override // com.taobao.android.weex.WeexValue
    public final WeexValue.Type getType() {
        return this.mType;
    }

    public final boolean isFunction() {
        return this.mType == WeexValue.Type.FUNCTION;
    }

    @Override // com.taobao.android.weex.WeexValue
    public final int getFunctionID() {
        if (this.mType != WeexValue.Type.FUNCTION) {
            throw new IllegalStateException("Cant't getFunctionValue from " + toString());
        }
        return Long.valueOf(((WeexValueLongImpl) this).mValue).intValue();
    }

    @Override // com.taobao.android.weex.WeexValue
    public final boolean isUndefinedOrNull() {
        WeexValue.Type type = this.mType;
        return type == WeexValue.Type.UNDEFINED || type == WeexValue.Type.NULL;
    }

    @Override // com.taobao.android.weex.WeexValue
    public final boolean isUndefined() {
        return this.mType == WeexValue.Type.UNDEFINED;
    }

    @Override // com.taobao.android.weex.WeexValue
    public final int getInt() {
        if (this.mType != WeexValue.Type.LONG) {
            throw new IllegalStateException("Cant't getIntValue from " + toString());
        }
        return (int) ((WeexValueLongImpl) this).mValue;
    }

    @Override // com.taobao.android.weex.WeexValue
    public final boolean isLong() {
        return this.mType == WeexValue.Type.LONG;
    }

    @Override // com.taobao.android.weex.WeexValue
    public final long getLong() {
        if (this.mType != WeexValue.Type.LONG) {
            throw new IllegalStateException("Cant't getLongValue from " + toString());
        }
        return ((WeexValueLongImpl) this).mValue;
    }

    @Override // com.taobao.android.weex.WeexValue
    public final boolean isDouble() {
        return this.mType == WeexValue.Type.DOUBLE;
    }

    @Override // com.taobao.android.weex.WeexValue
    public final double getDouble() {
        if (this.mType != WeexValue.Type.DOUBLE) {
            throw new IllegalStateException("Cant't getDoubleValue from " + toString());
        }
        return ((WeexValueDoubleImpl) this).mValue;
    }

    @Override // com.taobao.android.weex.WeexValue
    public final boolean isBool() {
        return this.mType == WeexValue.Type.BOOL;
    }

    @Override // com.taobao.android.weex.WeexValue
    public final boolean getBool() {
        if (this.mType == WeexValue.Type.BOOL) {
            return this == WeexValueBoolImpl.TRUE;
        }
        throw new IllegalStateException("Cant't getBool from " + toString());
    }

    @Override // com.taobao.android.weex.WeexValue
    public final boolean isString() {
        return this.mType == WeexValue.Type.STRING;
    }

    @Override // com.taobao.android.weex.WeexValue
    public final String getString() {
        if (this.mType != WeexValue.Type.STRING) {
            throw new IllegalStateException("Cant't getStringValue from " + toString());
        }
        return ((WeexValueStringImpl) this).mValue;
    }

    @Override // com.taobao.android.weex.WeexValue
    public final boolean isArray() {
        return this.mType == WeexValue.Type.ARRAY;
    }

    @Override // com.taobao.android.weex.WeexValue
    @NonNull
    public final JSONArray getArray() {
        if (this.mType != WeexValue.Type.ARRAY) {
            throw new IllegalStateException("Cant't getJSONArrayValue from " + toString());
        }
        return ((WeexValueArrayImpl) this).mValue;
    }

    @Override // com.taobao.android.weex.WeexValue
    public final boolean isObject() {
        return this.mType == WeexValue.Type.OBJECT;
    }

    @Override // com.taobao.android.weex.WeexValue
    @NonNull
    public final JSONObject getObject() {
        if (this.mType != WeexValue.Type.OBJECT) {
            throw new IllegalStateException("Cant't getJSONArrayValue from " + toString());
        }
        return ((WeexValueObjectImpl) this).mValue;
    }

    @Override // com.taobao.android.weex.WeexValue
    public final boolean isArrayBuffer() {
        return this.mType != WeexValue.Type.ARRAY_BUFFER;
    }

    @Override // com.taobao.android.weex.WeexValue
    @NonNull
    public final byte[] getArrayBuffer() {
        if (this.mType != WeexValue.Type.ARRAY_BUFFER) {
            throw new IllegalStateException("Cant't getArrayBuffer from " + toString());
        }
        return ((WeexValueArrayBufferImpl) this).mValue;
    }

    @Override // com.taobao.android.weex.WeexValue
    public final boolean isNull() {
        return this.mType == WeexValue.Type.NULL;
    }

    @Override // com.taobao.android.weex.WeexValue
    public final boolean isInt() {
        return this.mType == WeexValue.Type.LONG;
    }

    @CalledByNative
    @Keep
    public static String ConvertAtomToString(int i) {
        try {
            String[] strArr = AtomString.ARRAY;
            if (i < strArr.length && i >= 0) {
                return strArr[i];
            }
            MUSLog.m78525e(LOG_TAG, "Construct MUSValue of error id: " + i);
            return null;
        } catch (Throwable th) {
            MUSLog.m78527e(LOG_TAG, th);
            return null;
        }
    }

    @CalledByNative
    @Keep
    public static void ConvertJavaToCpp(Object obj, long j) {
        try {
            createCppValue(obj, j);
        } catch (Throwable th) {
            MUSLog.m78527e("WeexValue convert exception, value lost", th);
        }
    }

    private static void createCppValue(Object obj, long j) {
        if (obj == null) {
            WeexPlatformCommonBridge.createCppNull(j);
            return;
        }
        if (obj instanceof WeexValue) {
            WeexValue weexValue = (WeexValue) obj;
            switch (C202971.$SwitchMap$com$taobao$android$weex$WeexValue$Type[weexValue.getType().ordinal()]) {
                case 1:
                    WeexPlatformCommonBridge.createCppUndefined(j);
                    break;
                case 2:
                    WeexPlatformCommonBridge.createCppNull(j);
                    break;
                case 3:
                    WeexPlatformCommonBridge.createCppLong(weexValue.getLong(), j);
                    break;
                case 4:
                    WeexPlatformCommonBridge.createCppDouble(weexValue.getDouble(), j);
                    break;
                case 5:
                    WeexPlatformCommonBridge.createCppBoolean(weexValue.getBool(), j);
                    break;
                case 6:
                    WeexPlatformCommonBridge.createCppString(weexValue.getString(), j);
                    break;
                case 7:
                    WeexValuePack weexValuePack = new WeexValuePack(weexValue.getArray());
                    if (weexValuePack.pack()) {
                        WeexPlatformCommonBridge.createCppValuePack(weexValuePack.extractByte(), weexValuePack.extractValues(), j);
                    } else {
                        WeexPlatformCommonBridge.createCppNull(j);
                    }
                    weexValuePack.close();
                    break;
                case 8:
                    WeexValuePack weexValuePack2 = new WeexValuePack(weexValue.getObject());
                    if (weexValuePack2.pack()) {
                        WeexPlatformCommonBridge.createCppValuePack(weexValuePack2.extractByte(), weexValuePack2.extractValues(), j);
                    } else {
                        WeexPlatformCommonBridge.createCppNull(j);
                    }
                    weexValuePack2.close();
                    break;
                case 9:
                    WeexPlatformCommonBridge.createCppArrayBuffer(weexValue.getArrayBuffer(), j);
                    break;
                case 10:
                    WeexPlatformCommonBridge.createCppUndefined(j);
                    break;
                default:
                    WeexPlatformCommonBridge.createCppUndefined(j);
                    break;
            }
            return;
        }
        Class<?> cls = obj.getClass();
        if (String.class == cls) {
            WeexPlatformCommonBridge.createCppString((String) obj, j);
            return;
        }
        if (Integer.class == cls) {
            WeexPlatformCommonBridge.createCppLong(((Integer) obj).intValue(), j);
            return;
        }
        if (BigInteger.class == cls) {
            WeexPlatformCommonBridge.createCppLong(((BigInteger) obj).longValue(), j);
            return;
        }
        if (Long.class == cls) {
            WeexPlatformCommonBridge.createCppLong(((Long) obj).longValue(), j);
            return;
        }
        if (BigDecimal.class == cls) {
            WeexPlatformCommonBridge.createCppDouble(((BigDecimal) obj).doubleValue(), j);
            return;
        }
        if (Float.class == cls) {
            WeexPlatformCommonBridge.createCppDouble(((Float) obj).floatValue(), j);
            return;
        }
        if (Double.class == cls) {
            WeexPlatformCommonBridge.createCppDouble(((Double) obj).doubleValue(), j);
            return;
        }
        if (Boolean.class == cls) {
            WeexPlatformCommonBridge.createCppBoolean(((Boolean) obj).booleanValue(), j);
            return;
        }
        if (Map.class.isAssignableFrom(cls)) {
            WeexValuePack weexValuePack3 = new WeexValuePack(obj);
            if (weexValuePack3.pack()) {
                WeexPlatformCommonBridge.createCppValuePack(weexValuePack3.extractByte(), weexValuePack3.extractValues(), j);
            } else {
                WeexPlatformCommonBridge.createCppNull(j);
            }
            weexValuePack3.close();
            return;
        }
        if (List.class.isAssignableFrom(cls)) {
            WeexValuePack weexValuePack4 = new WeexValuePack(obj);
            if (weexValuePack4.pack()) {
                WeexPlatformCommonBridge.createCppValuePack(weexValuePack4.extractByte(), weexValuePack4.extractValues(), j);
            } else {
                WeexPlatformCommonBridge.createCppNull(j);
            }
            weexValuePack4.close();
            return;
        }
        if (byte[].class == cls) {
            WeexPlatformCommonBridge.createCppArrayBuffer((byte[]) obj, j);
            return;
        }
        try {
            Object json = JSON.toJSON(obj);
            if (!(json instanceof JSONObject) && !(json instanceof JSONArray)) {
                WeexPlatformCommonBridge.createCppUndefined(j);
            } else {
                createCppValue(json, j);
            }
        } catch (Exception unused) {
            WeexPlatformCommonBridge.createCppUndefined(j);
        }
    }

    /* JADX INFO: renamed from: com.taobao.android.weex.WeexValueImpl$1 */
    public static /* synthetic */ class C202971 {
        static final /* synthetic */ int[] $SwitchMap$com$taobao$android$weex$WeexValue$Type;

        static {
            int[] iArr = new int[WeexValue.Type.values().length];
            $SwitchMap$com$taobao$android$weex$WeexValue$Type = iArr;
            try {
                iArr[WeexValue.Type.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$android$weex$WeexValue$Type[WeexValue.Type.NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$taobao$android$weex$WeexValue$Type[WeexValue.Type.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$taobao$android$weex$WeexValue$Type[WeexValue.Type.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$taobao$android$weex$WeexValue$Type[WeexValue.Type.BOOL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$taobao$android$weex$WeexValue$Type[WeexValue.Type.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$taobao$android$weex$WeexValue$Type[WeexValue.Type.ARRAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$taobao$android$weex$WeexValue$Type[WeexValue.Type.OBJECT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$taobao$android$weex$WeexValue$Type[WeexValue.Type.ARRAY_BUFFER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$taobao$android$weex$WeexValue$Type[WeexValue.Type.FUNCTION.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public static WeexValueImpl convert(Object obj) {
        if (obj == null) {
            return ofNull();
        }
        if (obj instanceof WeexValueImpl) {
            return (WeexValueImpl) obj;
        }
        Class<?> cls = obj.getClass();
        if (String.class == cls) {
            return ofString((String) obj);
        }
        if (Integer.class == cls) {
            return ofInt(((Integer) obj).intValue());
        }
        if (Long.class == cls) {
            return ofLong(((Long) obj).longValue());
        }
        if (Float.class == cls) {
            return ofDouble(((Float) obj).floatValue());
        }
        if (Double.class == cls) {
            return ofDouble(((Double) obj).doubleValue());
        }
        if (Boolean.class == cls) {
            return ofBool(((Boolean) obj).booleanValue());
        }
        if (Map.class.isAssignableFrom(cls)) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (key instanceof String) {
                    jSONObject.put((String) key, value);
                }
            }
            return ofJSONObject(jSONObject);
        }
        if (List.class.isAssignableFrom(cls)) {
            return ofJSONArray(new JSONArray((List<Object>) obj));
        }
        if (byte[].class == cls) {
            return ofArrayBuffer((byte[]) obj);
        }
        if (MUSValue.class == cls) {
            return (WeexValueImpl) ((MUSValue) obj).convertWeex();
        }
        return ofUndefined();
    }

    @Nullable
    public final MUSValue convertMUSValue() {
        switch (C202971.$SwitchMap$com$taobao$android$weex$WeexValue$Type[this.mType.ordinal()]) {
            case 3:
                return MUSValue.ofInt(getLong());
            case 4:
                return MUSValue.ofFloat(getDouble());
            case 5:
                return MUSValue.ofBool(getBool());
            case 6:
                return MUSValue.ofString(getString());
            case 7:
                return MUSValue.ofJSONArray(getArray());
            case 8:
                return MUSValue.ofJSONObject(getObject());
            case 9:
                return MUSValue.ofArrayBuffer(getArrayBuffer());
            case 10:
                return MUSValue.ofFunction(getFunctionID());
            default:
                return null;
        }
    }

    @Override // com.taobao.android.weex.WeexValue
    public final byte[] toArrayBufferOrNull() {
        if (isUndefinedOrNull()) {
            return null;
        }
        return getArrayBuffer();
    }

    @Override // com.taobao.android.weex.WeexValue
    @Nullable
    public final WeexCallback toFunctionOrNull(@NonNull WeexInstance weexInstance) throws Exception {
        if (isUndefinedOrNull()) {
            return null;
        }
        return new WeexCallbackImpl(weexInstance, getFunctionID());
    }

    @Override // com.taobao.android.weex.WeexValue
    @Nullable
    public final String toStringValueOrNull() {
        if (isNull() || isUndefined()) {
            return null;
        }
        return toStringValue();
    }

    @Override // com.taobao.android.weex.WeexValue
    public final boolean toBoolValueSafe(boolean z) {
        try {
            return toBoolValue();
        } catch (Exception unused) {
            return z;
        }
    }

    @Override // com.taobao.android.weex.WeexValue
    public final int toIntValueSafe(int i) {
        try {
            return toIntValue();
        } catch (Exception unused) {
            return i;
        }
    }

    @Override // com.taobao.android.weex.WeexValue
    public final long toLongValueSafe(long j) {
        try {
            return toLongValue();
        } catch (Exception unused) {
            return j;
        }
    }

    @Override // com.taobao.android.weex.WeexValue
    public final float toFloatValueSafe(float f) {
        try {
            return toFloatValue();
        } catch (Exception unused) {
            return f;
        }
    }

    @Override // com.taobao.android.weex.WeexValue
    public final double toDoubleValueSafe(double d) {
        try {
            return toDoubleValue();
        } catch (Exception unused) {
            return d;
        }
    }

    @Override // com.taobao.android.weex.WeexValue
    @Nullable
    public final JSONObject toJSONObjectOrNullSafe() {
        try {
            return toJSONObjectOrNull();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.taobao.android.weex.WeexValue
    @Nullable
    public final JSONArray toJSONArrayOrNulSafe() {
        try {
            return toJSONArrayOrNull();
        } catch (Exception unused) {
            return null;
        }
    }
}
