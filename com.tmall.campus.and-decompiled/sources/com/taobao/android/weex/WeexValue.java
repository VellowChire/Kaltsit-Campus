package com.taobao.android.weex;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public interface WeexValue extends Serializable {

    public enum Type {
        UNDEFINED,
        NULL,
        LONG,
        DOUBLE,
        BOOL,
        STRING,
        ARRAY,
        OBJECT,
        ARRAY_BUFFER,
        FUNCTION
    }

    @NonNull
    JSONArray getArray();

    @NonNull
    byte[] getArrayBuffer();

    boolean getBool();

    double getDouble();

    int getFunctionID();

    int getInt();

    long getLong();

    @NonNull
    JSONObject getObject();

    String getString();

    Type getType();

    @Nullable
    Object getValue();

    boolean isArray();

    boolean isArrayBuffer();

    boolean isBool();

    boolean isDouble();

    boolean isInt();

    boolean isLong();

    boolean isNull();

    boolean isObject();

    boolean isString();

    boolean isUndefined();

    boolean isUndefinedOrNull();

    @Nullable
    byte[] toArrayBufferOrNull();

    boolean toBoolValue() throws Exception;

    boolean toBoolValueSafe(boolean z);

    double toDoubleValue() throws Exception;

    double toDoubleValueSafe(double d);

    float toFloatValue() throws Exception;

    float toFloatValueSafe(float f);

    @Nullable
    WeexCallback toFunctionOrNull(@NonNull WeexInstance weexInstance) throws Exception;

    int toIntValue() throws Exception;

    int toIntValueSafe(int i);

    @Nullable
    JSONArray toJSONArrayOrNulSafe();

    @Nullable
    JSONArray toJSONArrayOrNull() throws Exception;

    @Nullable
    JSONObject toJSONObjectOrNull() throws Exception;

    @Nullable
    JSONObject toJSONObjectOrNullSafe();

    @NonNull
    String toJSONString();

    long toLongValue() throws Exception;

    long toLongValueSafe(long j);

    @NonNull
    String toStringValue();

    @Nullable
    String toStringValueOrNull();
}
