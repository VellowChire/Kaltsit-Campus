package com.taobao.android.weex_framework;

import android.annotation.SuppressLint;
import android.os.AsyncTask;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.WeexValueImpl;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.android.weex_framework.util.CalledByNative;
import com.taobao.android.weex_framework.util.MUSLog;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
@CalledByNative
@Keep
@Deprecated
public final class MUSValue implements Serializable {
    public static final int ARRAY_BUFFER = 9;
    public static final int FALSE = 6;
    public static final int FLOAT = 3;
    public static final int FUNCTION = 7;

    /* JADX INFO: renamed from: ID */
    public static final int f71276ID = 1;
    public static final int INT = 2;
    public static final int JSON_VALUE = 8;
    private static final String LOG_TAG = "MUSValue";
    public static final int NILL = 0;
    public static final int STRING = 4;
    public static final int TRUE = 5;
    private static final int TYPE_MAX = 10;
    private volatile JSON mCachedJSON;
    private final double mFloatValue;
    private final long mIntValue;
    private final Object mObjValue;
    private final int mType;
    private static String[] TYPE_NAMES = {"NILL", "ID", "INT", "FLOAT", "STRING", "TRUE", "FALSE", "FUNCTION", "JSON", "ARRAY_BUFFER"};
    private static final String STRING_CACHE_MARK = new String();
    private static final Runnable OOM_DETECTOR = new Runnable() { // from class: com.taobao.android.weex_framework.MUSValue.1
        @Override // java.lang.Runnable
        public void run() {
            System.gc();
            Log.e(MUSLog.TAG, "Weex OOM WTF detector alloc: " + new Object());
            synchronized (MUSValue.OOM_DETECTOR) {
                MUSValue.OOM_DETECTOR.notify();
            }
            Log.e(MUSLog.TAG, "Weex OOM WTF detector finished");
        }
    };

    public static MUSValue ofNill() {
        return new MUSValue(0, 0L, 0.0d, null);
    }

    public static MUSValue ofID(@MUSIdType int i) {
        return new MUSValue(1, i, 0.0d, null);
    }

    public static MUSValue ofInt(int i) {
        return new MUSValue(2, i, 0.0d, null);
    }

    public static MUSValue ofInt(long j) {
        return new MUSValue(2, j, 0.0d, null);
    }

    public static MUSValue ofFloat(float f) {
        return new MUSValue(3, 0L, f, null);
    }

    public static MUSValue ofFloat(double d) {
        return new MUSValue(3, 0L, d, null);
    }

    public static MUSValue ofString(@Nullable String str) {
        if (str == null) {
            return ofNill();
        }
        return new MUSValue(4, 0L, 0.0d, str);
    }

    public static MUSValue ofFunction(int i) {
        return new MUSValue(7, i, 0.0d, "");
    }

    public static MUSValue ofBool(boolean z) {
        return new MUSValue(z ? 5 : 6, 0L, 0.0d, null);
    }

    public static MUSValue ofJSON(Object obj) {
        if (obj == null) {
            return ofNill();
        }
        return new MUSValue(8, 0L, 0.0d, JSON.toJSONString(obj));
    }

    public static MUSValue ofJSONObject(JSONObject jSONObject) {
        if (jSONObject == null) {
            return ofNill();
        }
        MUSValue mUSValue = new MUSValue(8, 0L, 0.0d, STRING_CACHE_MARK);
        mUSValue.mCachedJSON = jSONObject;
        return mUSValue;
    }

    public static MUSValue ofJSONArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return ofNill();
        }
        MUSValue mUSValue = new MUSValue(8, 0L, 0.0d, STRING_CACHE_MARK);
        mUSValue.mCachedJSON = jSONArray;
        return mUSValue;
    }

    public static MUSValue ofArrayBuffer(byte[] bArr) {
        if (bArr == null) {
            return ofNill();
        }
        return new MUSValue(9, 0L, 0.0d, bArr);
    }

    public static MUSValue ofJSONStr(String str) {
        if (str == null) {
            return ofNill();
        }
        return new MUSValue(8, 0L, 0.0d, str);
    }

    @CalledByNative
    @Keep
    @RestrictTo({RestrictTo.Scope.SUBCLASSES})
    public MUSValue(int i, long j, double d, @Nullable Object obj) {
        Object obj2;
        int i2 = i;
        if (i2 >= 10 || i2 < 0) {
            MUSLog.m78525e(LOG_TAG, "Construct MUSValue of error type: " + i2);
            this.mType = 0;
            this.mIntValue = 0L;
            this.mFloatValue = 0.0d;
            this.mObjValue = null;
            return;
        }
        if (i2 == 1) {
            String[] strArr = AtomString.ARRAY;
            if (j >= strArr.length || j < 0) {
                MUSLog.m78525e(LOG_TAG, "Construct MUSValue of error id: " + j);
                this.mType = 0;
                this.mIntValue = 0L;
                this.mFloatValue = 0.0d;
                this.mObjValue = null;
                return;
            }
            obj2 = strArr[(int) j];
            i2 = 4;
        } else {
            obj2 = obj;
        }
        this.mType = ((i2 == 4 || i2 == 8 || i2 == 9) && obj2 == null) ? 0 : i2;
        this.mIntValue = j;
        this.mFloatValue = d;
        this.mObjValue = obj2;
    }

    @CalledByNative
    @Keep
    public int getType() {
        return this.mType;
    }

    public boolean isID() {
        return this.mType == 1;
    }

    public boolean isFunction() {
        return this.mType == 7;
    }

    public boolean isInt() {
        return this.mType == 2;
    }

    public boolean isFloat() {
        return this.mType == 3;
    }

    public boolean isString() {
        return this.mType == 4;
    }

    public boolean isNull() {
        return this.mType == 0;
    }

    public boolean isArrayBuffer() {
        return this.mType == 9;
    }

    public static boolean isNill(@Nullable MUSValue mUSValue) {
        return mUSValue == null || mUSValue.getType() == 0;
    }

    public boolean getBoolValue() {
        int i = this.mType;
        if (i == 5 || i == 6) {
            return i == 5;
        }
        throw new IllegalStateException("Cant't getBool from " + toString());
    }

    @MUSIdType
    public int getID() {
        if (this.mType != 1) {
            throw new IllegalStateException("Cant't getID from " + toString());
        }
        return (int) this.mIntValue;
    }

    public int getFunctionId() {
        if (this.mType != 7) {
            throw new IllegalStateException("Cant't getFunctionId from " + toString());
        }
        return (int) this.mIntValue;
    }

    public String getStringValue() {
        if (this.mType != 4) {
            throw new IllegalStateException("Cant't getStringValue from " + toString());
        }
        return (String) this.mObjValue;
    }

    public String getJSONStringValue() {
        if (this.mType != 8) {
            throw new IllegalStateException("Cant't getJSONStringValue from " + toString());
        }
        Object obj = this.mObjValue;
        if (obj == STRING_CACHE_MARK) {
            return this.mCachedJSON.toJSONString();
        }
        return (String) obj;
    }

    public int getIntValue() {
        if (this.mType != 2) {
            throw new IllegalStateException("Cant't getIntValue from " + toString());
        }
        return (int) this.mIntValue;
    }

    public long getLongValue() {
        if (this.mType != 2) {
            throw new IllegalStateException("Cant't getIntValue from " + toString());
        }
        return this.mIntValue;
    }

    public float getFloatValue() {
        if (this.mType != 3) {
            throw new IllegalStateException("Cant't getFloatValue from " + toString());
        }
        return (float) this.mFloatValue;
    }

    public float getDoubleValue() {
        if (this.mType != 3) {
            throw new IllegalStateException("Cant't getFloatValue from " + toString());
        }
        return (float) this.mFloatValue;
    }

    public byte[] getArrayBuffer() {
        if (this.mType != 9) {
            throw new IllegalStateException("Cant't getArrayBuffer from " + toString());
        }
        return (byte[]) this.mObjValue;
    }

    @CalledByNative
    @Keep
    public String UNSAFE_getStringValue() {
        if (this.mObjValue == STRING_CACHE_MARK && this.mCachedJSON != null) {
            return this.mCachedJSON.toJSONString();
        }
        return (String) this.mObjValue;
    }

    @CalledByNative
    @Keep
    public byte[] UNSAFE_getArrayBufferValue() {
        return (byte[]) this.mObjValue;
    }

    @CalledByNative
    @Keep
    public long UNSAFE_getLongValue() {
        return this.mIntValue;
    }

    @CalledByNative
    @Keep
    public double UNSAFE_getDoubleValue() {
        return this.mFloatValue;
    }

    @Keep
    public Object getValue() {
        switch (this.mType) {
            case 0:
                return null;
            case 1:
            case 2:
            case 7:
                return Long.valueOf(this.mIntValue);
            case 3:
                return Double.valueOf(this.mFloatValue);
            case 4:
                return this.mObjValue;
            case 5:
                return Boolean.TRUE;
            case 6:
                return Boolean.FALSE;
            case 8:
                return getJSONValue();
            case 9:
                return getArrayBuffer();
            default:
                throw new IllegalStateException("Invalid MUSValue type " + this.mType);
        }
    }

    @Keep
    private JSON getJSONValue() {
        if (this.mType != 8) {
            throw new IllegalStateException("Cant't getJSONValue from " + toString());
        }
        if (this.mCachedJSON == null) {
            boolean z = false;
            try {
                if (((String) this.mObjValue).startsWith("[")) {
                    z = true;
                    this.mCachedJSON = JSON.parseArray((String) this.mObjValue);
                } else {
                    this.mCachedJSON = JSON.parseObject((String) this.mObjValue);
                }
            } catch (Exception e) {
                try {
                    if (z) {
                        this.mCachedJSON = JSON.parseObject((String) this.mObjValue);
                    } else {
                        this.mCachedJSON = JSON.parseArray((String) this.mObjValue);
                    }
                } catch (Exception unused) {
                    MUSLog.m78526e(LOG_TAG, "getJSONValue err", e);
                }
            }
        }
        return this.mCachedJSON;
    }

    @Keep
    @SuppressLint({"SwitchIntDef"})
    public float convertToFloat() {
        int i = this.mType;
        if (i == 2) {
            return this.mIntValue;
        }
        if (i == 3) {
            return (float) this.mFloatValue;
        }
        if (i == 4) {
            return Float.parseFloat((String) this.mObjValue);
        }
        throw new IllegalStateException("MUSValue can't convert to float, type: " + this.mType);
    }

    @Keep
    @SuppressLint({"SwitchIntDef"})
    public int convertToInt() {
        int i = this.mType;
        if (i == 2) {
            return (int) this.mIntValue;
        }
        if (i == 3) {
            return (int) this.mFloatValue;
        }
        if (i == 4) {
            return (int) Float.parseFloat((String) this.mObjValue);
        }
        throw new IllegalStateException("MUSValue can't convert to float, type: " + this.mType);
    }

    @Keep
    @SuppressLint({"DefaultLocale"})
    public String convertToString() {
        switch (this.mType) {
            case 0:
                return "null";
            case 1:
            case 7:
                return "";
            case 2:
                return String.valueOf(this.mIntValue);
            case 3:
                return String.valueOf(this.mFloatValue);
            case 4:
                return (String) this.mObjValue;
            case 5:
                return "true";
            case 6:
                return "false";
            case 8:
                Object obj = this.mObjValue;
                if (obj == STRING_CACHE_MARK) {
                    return this.mCachedJSON.toJSONString();
                }
                return (String) obj;
            case 9:
                return this.mObjValue.toString();
            default:
                throw new IllegalStateException("MUSValue err type: " + this.mType);
        }
    }

    @Keep
    @SuppressLint({"DefaultLocale"})
    public String printToString() {
        switch (this.mType) {
            case 0:
                return "null";
            case 1:
                return "ID(not support yet)";
            case 2:
                return String.valueOf(this.mIntValue);
            case 3:
                return String.valueOf(this.mFloatValue);
            case 4:
                return "\"" + ((String) this.mObjValue) + "\"";
            case 5:
                return "true";
            case 6:
                return "false";
            case 7:
                return String.format("function(%d)", Long.valueOf(this.mIntValue));
            case 8:
                Object obj = this.mObjValue;
                if (obj == STRING_CACHE_MARK) {
                    return this.mCachedJSON.toJSONString();
                }
                return (String) obj;
            case 9:
                return "array_buffer";
            default:
                throw new IllegalStateException("MUSValue err type: " + this.mType);
        }
    }

    @Keep
    @SuppressLint({"DefaultLocale"})
    public String toString() {
        int i = this.mType;
        switch (i) {
            case 0:
            case 5:
            case 6:
                return String.format("{%s}", TYPE_NAMES[i]);
            case 1:
            case 2:
            case 7:
                return String.format("{%s, %d}", TYPE_NAMES[i], Long.valueOf(this.mIntValue));
            case 3:
                return String.format("{%s : %f}", TYPE_NAMES[i], Double.valueOf(this.mFloatValue));
            case 4:
                return String.format("{%s : %s}", TYPE_NAMES[i], this.mObjValue);
            case 8:
                Object obj = this.mObjValue;
                if (obj == STRING_CACHE_MARK) {
                    return String.format("{%s : %s}", TYPE_NAMES[i], this.mCachedJSON.toJSONString());
                }
                return String.format("{%s : %s}", TYPE_NAMES[i], obj);
            case 9:
                return String.format("{%s : %s}", TYPE_NAMES[i], this.mObjValue.toString());
            default:
                throw new IllegalStateException("MUSValue err type: " + this.mType);
        }
    }

    @Keep
    @SuppressLint({"DefaultLocale"})
    public String toShortString() {
        switch (this.mType) {
            case 0:
                return "null";
            case 1:
                return "ID(not support yet)";
            case 2:
                return String.valueOf(this.mIntValue);
            case 3:
                return String.valueOf(this.mFloatValue);
            case 4:
                return "\"" + this.mObjValue + "\"";
            case 5:
                return "true";
            case 6:
                return "false";
            case 7:
                return String.format("func(%d)", Long.valueOf(this.mIntValue));
            case 8:
                Object obj = this.mObjValue;
                if (obj == STRING_CACHE_MARK) {
                    return String.format("json(%s)", this.mCachedJSON.toJSONString());
                }
                return String.format("json(%s)", obj);
            case 9:
                return String.format("array_buffer(%s)", Integer.valueOf(((byte[]) this.mObjValue).length));
            default:
                throw new IllegalStateException("MUSValue err type: " + this.mType);
        }
    }

    @CalledByNative
    @Keep
    public static MUSValue CreateMUSValue(int i, long j, double d, @Nullable Object obj) {
        try {
            try {
                return new MUSValue(i, j, d, obj);
            } catch (OutOfMemoryError unused) {
                Executor executor = AsyncTask.THREAD_POOL_EXECUTOR;
                Runnable runnable = OOM_DETECTOR;
                executor.execute(runnable);
                try {
                    Thread.sleep(2000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                synchronized (runnable) {
                    runnable.wait(10000L);
                    return null;
                }
            }
        } catch (Throwable th) {
            Log.e(MUSLog.TAG, "throwable", th);
            return null;
        }
    }

    public WeexValue convertWeex() {
        try {
            switch (this.mType) {
                case 0:
                    return WeexValueImpl.ofNull();
                case 1:
                case 2:
                    return WeexValueImpl.ofInt((int) this.mIntValue);
                case 3:
                    return WeexValueImpl.ofDouble(this.mFloatValue);
                case 4:
                    return WeexValueImpl.ofString((String) this.mObjValue);
                case 5:
                    return WeexValueImpl.ofBool(true);
                case 6:
                    return WeexValueImpl.ofBool(false);
                case 7:
                    return WeexValueImpl.ofFunction((int) this.mIntValue);
                case 8:
                    JSON jSONValue = getJSONValue();
                    if (jSONValue instanceof JSONArray) {
                        return WeexValueImpl.ofJSONArray((JSONArray) jSONValue);
                    }
                    return WeexValueImpl.ofJSONObject((JSONObject) jSONValue);
                case 9:
                    return WeexValueImpl.ofArrayBuffer(getArrayBuffer());
                default:
                    throw new IllegalStateException("convertWeex Invalid MUSValue type " + this.mType);
            }
        } catch (Throwable th) {
            MUSLog.m78526e(LOG_TAG, "convertWeex err", th);
            return WeexValueImpl.ofNull();
        }
    }
}
