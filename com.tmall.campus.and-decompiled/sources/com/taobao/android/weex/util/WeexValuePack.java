package com.taobao.android.weex.util;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.WeexValueImpl;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.android.weex_framework.util.MUSLog;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexValuePack {
    private static final int DATA_TAG_ARRAY = 9;
    private static final int DATA_TAG_ARRAY_BUFFER = 11;
    private static final int DATA_TAG_BOOL_FALSE = 7;
    private static final int DATA_TAG_BOOL_TRUE = 6;
    private static final int DATA_TAG_DOUBLE = 5;
    private static final int DATA_TAG_FLOAT = 4;
    private static final int DATA_TAG_INT = 2;
    private static final int DATA_TAG_LONG = 3;
    private static final int DATA_TAG_NULL = 1;
    private static final int DATA_TAG_OBJECT = 10;
    private static final int DATA_TAG_STRING = 8;
    private static final int DATA_TAG_UNDEFINED = 0;
    private final Object mValue;
    private ByteArrayOutputStream mBOS = new ByteArrayOutputStream(128);
    private CDataOutputStream mDOS = new CDataOutputStream(this.mBOS);
    private final LinkedHashMap<Object, Integer> mValuePool = new LinkedHashMap<>();
    private boolean mFailed = true;

    public static void preloadClass() {
    }

    public WeexValuePack(Object obj) {
        this.mValue = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000d, code lost:
    
        r7.mFailed = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean pack() {
        int i = 0;
        while (true) {
            if (i >= 3) {
                break;
            }
            try {
                addValue(this.mValue);
                break;
            } catch (ConcurrentModificationException e) {
                try {
                    MUSLog.m78524e("Value concurrent modified, retry:" + MUSLog.exceptionToMsg(e));
                    this.mBOS = new ByteArrayOutputStream(128);
                    this.mDOS = new CDataOutputStream(this.mBOS);
                    this.mValuePool.clear();
                    i++;
                } catch (Throwable th) {
                    this.mFailed = true;
                    try {
                        MUSLog.m78526e("WeexValue", "Error when convert WeexValue to Cpp, value lost: " + JSON.toJSONString(this.mValue), th);
                    } catch (Throwable unused) {
                        MUSLog.m78526e("WeexValue", "Error when convert WeexValue to Cpp, value lost", th);
                    }
                }
            }
        }
        return !this.mFailed;
    }

    public byte[] extractByte() {
        if (this.mFailed) {
            return null;
        }
        return this.mBOS.toByteArray();
    }

    public Object[] extractValues() {
        if (this.mFailed) {
            return null;
        }
        return this.mValuePool.keySet().toArray();
    }

    public void addString(String str) throws Exception {
        this.mDOS.write(8);
        this.mDOS.writeInt(addObjectToPool(str));
    }

    private int addObjectToPool(Object obj) {
        Integer numValueOf = this.mValuePool.get(obj);
        if (numValueOf == null) {
            int size = this.mValuePool.size();
            this.mValuePool.put(obj, Integer.valueOf(size));
            numValueOf = Integer.valueOf(size);
        }
        return numValueOf.intValue();
    }

    public void addInt(int i) throws Exception {
        this.mDOS.write(2);
        this.mDOS.writeInt(i);
    }

    public void addLong(long j) throws Exception {
        this.mDOS.write(3);
        this.mDOS.writeLong(j);
    }

    public void addFloat(float f) throws Exception {
        this.mDOS.write(4);
        this.mDOS.writeFloat(f);
    }

    public void addDouble(double d) throws Exception {
        this.mDOS.write(5);
        this.mDOS.writeDouble(d);
    }

    public void addBool(boolean z) throws Exception {
        if (z) {
            this.mDOS.write(6);
        } else {
            this.mDOS.write(7);
        }
    }

    private void addValue(Object obj) throws Exception {
        String strValueOf;
        CDataOutputStream cDataOutputStream = this.mDOS;
        LinkedHashMap<Object, Integer> linkedHashMap = this.mValuePool;
        if (obj == null) {
            cDataOutputStream.writeByte(1);
            return;
        }
        int i = 0;
        if (obj instanceof WeexValue) {
            WeexValue weexValue = (WeexValue) obj;
            switch (C203481.$SwitchMap$com$taobao$android$weex$WeexValue$Type[weexValue.getType().ordinal()]) {
                case 1:
                    cDataOutputStream.writeByte(0);
                    return;
                case 2:
                    cDataOutputStream.writeByte(1);
                    return;
                case 3:
                    addLong(weexValue.getLong());
                    return;
                case 4:
                    addDouble(weexValue.getDouble());
                    return;
                case 5:
                    addBool(weexValue.getBool());
                    return;
                case 6:
                    addString(weexValue.getString());
                    return;
                case 7:
                    JSONArray array = weexValue.getArray();
                    cDataOutputStream.writeByte(9);
                    int size = array.size();
                    cDataOutputStream.writeInt(size);
                    Iterator<Object> it = array.iterator();
                    while (it.hasNext()) {
                        i++;
                        addValue(it.next());
                    }
                    if (i == size) {
                        return;
                    }
                    throw new IllegalStateException("ConcurrentModified WeexValue" + obj);
                case 8:
                    JSONObject object = weexValue.getObject();
                    cDataOutputStream.writeByte(10);
                    int size2 = object.size();
                    cDataOutputStream.writeInt(size2);
                    for (Map.Entry<String, Object> entry : object.entrySet()) {
                        i++;
                        cDataOutputStream.writeInt(addObjectToPool(entry.getKey()));
                        addValue(entry.getValue());
                    }
                    if (i == size2) {
                        return;
                    }
                    throw new ConcurrentModificationException("ConcurrentModified WeexValue" + obj);
                case 9:
                    cDataOutputStream.write(11);
                    cDataOutputStream.writeInt(addObjectToPool(weexValue.getArrayBuffer()));
                    return;
                case 10:
                    cDataOutputStream.writeByte(0);
                    return;
                default:
                    cDataOutputStream.writeByte(0);
                    return;
            }
        }
        Class<?> cls = obj.getClass();
        if (String.class == cls) {
            cDataOutputStream.writeByte(8);
            String str = (String) obj;
            Integer numValueOf = linkedHashMap.get(str);
            if (numValueOf == null) {
                int size3 = linkedHashMap.size();
                linkedHashMap.put(str, Integer.valueOf(size3));
                numValueOf = Integer.valueOf(size3);
            }
            cDataOutputStream.writeInt(numValueOf.intValue());
            return;
        }
        if (Integer.class == cls) {
            addInt(((Integer) obj).intValue());
            return;
        }
        if (Boolean.class == cls) {
            addBool(((Boolean) obj).booleanValue());
            return;
        }
        if (Map.class.isAssignableFrom(cls)) {
            Map map = (Map) obj;
            cDataOutputStream.writeByte(10);
            int size4 = map.size();
            cDataOutputStream.writeInt(size4);
            for (Map.Entry entry2 : map.entrySet()) {
                i++;
                Object key = entry2.getKey();
                if (key instanceof String) {
                    strValueOf = (String) key;
                } else {
                    strValueOf = String.valueOf(key);
                }
                cDataOutputStream.writeInt(addObjectToPool(strValueOf));
                addValue(entry2.getValue());
            }
            if (i == size4) {
                return;
            }
            throw new ConcurrentModificationException("ConcurrentModified WeexValue: " + obj);
        }
        if (List.class.isAssignableFrom(cls)) {
            List list = (List) obj;
            cDataOutputStream.writeByte(9);
            int size5 = list.size();
            cDataOutputStream.writeInt(size5);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                i++;
                addValue(it2.next());
            }
            if (i == size5) {
                return;
            }
            throw new ConcurrentModificationException("ConcurrentModified WeexValue" + obj);
        }
        if (Float.class == cls) {
            addFloat(((Float) obj).floatValue());
            return;
        }
        if (Double.class == cls) {
            addDouble(((Double) obj).doubleValue());
            return;
        }
        if (BigInteger.class == cls) {
            addLong(((BigInteger) obj).longValue());
            return;
        }
        if (Long.class == cls) {
            addLong(((Long) obj).longValue());
            return;
        }
        if (BigDecimal.class == cls) {
            addDouble(((BigDecimal) obj).doubleValue());
            return;
        }
        if (byte[].class == cls) {
            cDataOutputStream.write(11);
            cDataOutputStream.writeInt(addObjectToPool(obj));
            return;
        }
        try {
            Object json = JSON.toJSON(obj);
            if (!(json instanceof JSONObject) && !(json instanceof JSONArray)) {
                cDataOutputStream.writeByte(0);
            } else {
                addValue(json);
            }
        } catch (Exception unused) {
            cDataOutputStream.writeByte(0);
        }
    }

    /* JADX INFO: renamed from: com.taobao.android.weex.util.WeexValuePack$1 */
    public static /* synthetic */ class C203481 {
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

    public void close() {
        try {
            this.mDOS.close();
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    private static int intFromByteArray(byte[] bArr, int i) {
        return (bArr[i] & 255) | (bArr[i + 3] << 24) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 1] & 255) << 8);
    }

    private static long longFromByteArray(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | (((long) bArr[i + 7]) << 56) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 1]) & 255) << 8);
    }

    private static double doubleFromByteArray(byte[] bArr, int i) {
        return Double.longBitsToDouble(longFromByteArray(bArr, i));
    }

    private static float floatFromByteArray(byte[] bArr, int i) {
        return Float.intBitsToFloat(intFromByteArray(bArr, i));
    }

    public static class BufferPack {
        public byte[] bytes;
        public int ptr;

        private BufferPack() {
            this.ptr = 0;
        }

        public /* synthetic */ BufferPack(C203481 c203481) {
            this();
        }
    }

    private static Object unpackToObject(BufferPack bufferPack, @Nullable String[] strArr, @Nullable Object[] objArr) {
        String string;
        byte[] bArr = bufferPack.bytes;
        int i = bufferPack.ptr;
        int i2 = i + 1;
        bufferPack.ptr = i2;
        int i3 = 0;
        switch (bArr[i]) {
            case 2:
                int iIntFromByteArray = intFromByteArray(bArr, i2);
                bufferPack.ptr += 4;
                return Integer.valueOf(iIntFromByteArray);
            case 3:
                long jLongFromByteArray = longFromByteArray(bArr, i2);
                bufferPack.ptr += 8;
                return Long.valueOf(jLongFromByteArray);
            case 4:
                float fFloatFromByteArray = floatFromByteArray(bArr, i2);
                bufferPack.ptr += 4;
                return Float.valueOf(fFloatFromByteArray);
            case 5:
                double dDoubleFromByteArray = doubleFromByteArray(bArr, i2);
                bufferPack.ptr += 8;
                return Double.valueOf(dDoubleFromByteArray);
            case 6:
                return Boolean.TRUE;
            case 7:
                return Boolean.FALSE;
            case 8:
                int iIntFromByteArray2 = intFromByteArray(bArr, i2);
                bufferPack.ptr += 4;
                if ((iIntFromByteArray2 & Integer.MIN_VALUE) != 0) {
                    return AtomString.toString(iIntFromByteArray2 & Integer.MAX_VALUE);
                }
                if (strArr == null) {
                    return null;
                }
                return strArr[iIntFromByteArray2];
            case 9:
                int iIntFromByteArray3 = intFromByteArray(bArr, i2);
                bufferPack.ptr += 4;
                JSONArray jSONArray = new JSONArray(iIntFromByteArray3);
                while (i3 < iIntFromByteArray3) {
                    jSONArray.add(unpackToObject(bufferPack, strArr, objArr));
                    i3++;
                }
                return jSONArray;
            case 10:
                int iIntFromByteArray4 = intFromByteArray(bArr, i2);
                bufferPack.ptr += 4;
                JSONObject jSONObject = new JSONObject(iIntFromByteArray4);
                while (i3 < iIntFromByteArray4) {
                    int iIntFromByteArray5 = intFromByteArray(bufferPack.bytes, bufferPack.ptr);
                    bufferPack.ptr += 4;
                    if ((iIntFromByteArray5 & Integer.MIN_VALUE) != 0) {
                        string = AtomString.toString(iIntFromByteArray5 & Integer.MAX_VALUE);
                    } else if (strArr == null) {
                        string = "";
                    } else {
                        string = strArr[iIntFromByteArray5];
                    }
                    jSONObject.put(string, unpackToObject(bufferPack, strArr, objArr));
                    i3++;
                }
                return jSONObject;
            case 11:
                int iIntFromByteArray6 = intFromByteArray(bArr, i2);
                bufferPack.ptr += 4;
                if (objArr != null) {
                    Object obj = objArr[iIntFromByteArray6];
                    if (obj instanceof byte[]) {
                        return obj;
                    }
                }
                return null;
            default:
                return null;
        }
    }

    public static WeexValueImpl unpack(byte[] bArr, @Nullable String[] strArr, @Nullable Object[] objArr) {
        try {
            C203481 c203481 = null;
            switch (bArr[0]) {
                case 0:
                    return WeexValueImpl.ofUndefined();
                case 1:
                    return WeexValueImpl.ofNull();
                case 2:
                    return WeexValueImpl.ofInt(intFromByteArray(bArr, 1));
                case 3:
                    return WeexValueImpl.ofLong(longFromByteArray(bArr, 1));
                case 4:
                    return WeexValueImpl.ofDouble(floatFromByteArray(bArr, 1));
                case 5:
                    return WeexValueImpl.ofDouble(doubleFromByteArray(bArr, 1));
                case 6:
                    return WeexValueImpl.ofBool(true);
                case 7:
                    return WeexValueImpl.ofBool(false);
                case 8:
                    int iIntFromByteArray = intFromByteArray(bArr, 1);
                    if ((Integer.MIN_VALUE & iIntFromByteArray) != 0) {
                        return WeexValueImpl.ofString(AtomString.toString(iIntFromByteArray & Integer.MAX_VALUE));
                    }
                    if (strArr == null) {
                        return WeexValueImpl.ofUndefined();
                    }
                    return WeexValueImpl.ofString(strArr[iIntFromByteArray]);
                case 9:
                    BufferPack bufferPack = new BufferPack(c203481);
                    bufferPack.bytes = bArr;
                    return WeexValueImpl.ofJSONArray((JSONArray) unpackToObject(bufferPack, strArr, objArr));
                case 10:
                    BufferPack bufferPack2 = new BufferPack(c203481);
                    bufferPack2.bytes = bArr;
                    return WeexValueImpl.ofJSONObject((JSONObject) unpackToObject(bufferPack2, strArr, objArr));
                case 11:
                    int iIntFromByteArray2 = intFromByteArray(bArr, 1);
                    if (objArr != null) {
                        Object obj = objArr[iIntFromByteArray2];
                        if (obj instanceof byte[]) {
                            return WeexValueImpl.ofArrayBuffer((byte[]) obj);
                        }
                    }
                    return WeexValueImpl.ofUndefined();
                default:
                    return WeexValueImpl.ofUndefined();
            }
        } catch (Throwable th) {
            MUSLog.m78526e("WeexValuePack", "CppToJavaConvertError", th);
            return WeexValueImpl.ofUndefined();
        }
    }
}
