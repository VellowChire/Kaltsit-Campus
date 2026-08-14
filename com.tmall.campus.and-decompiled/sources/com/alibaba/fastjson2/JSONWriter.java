package com.alibaba.fastjson2;

import com.alibaba.fastjson2.filter.AfterFilter;
import com.alibaba.fastjson2.filter.BeforeFilter;
import com.alibaba.fastjson2.filter.ContextNameFilter;
import com.alibaba.fastjson2.filter.ContextValueFilter;
import com.alibaba.fastjson2.filter.LabelFilter;
import com.alibaba.fastjson2.filter.NameFilter;
import com.alibaba.fastjson2.filter.PropertyFilter;
import com.alibaba.fastjson2.filter.PropertyPreFilter;
import com.alibaba.fastjson2.filter.ValueFilter;
import com.alibaba.fastjson2.time.DateTimeFormatter;
import com.alibaba.fastjson2.time.LocalDateTime;
import com.alibaba.fastjson2.time.ZoneId;
import com.alibaba.fastjson2.util.IOUtils;
import com.alibaba.fastjson2.writer.FieldWriter;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterProvider;
import com.anythink.china.p097a.C4422c;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.luck.picture.lib.config.FileSizeUnit;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Closeable;
import java.io.Reader;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.text.Typography;
import p007cj.mobile.utils.videocache.HttpProxyCacheServer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class JSONWriter implements Closeable {
    public static final char[] DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public final Charset charset;
    public final Context context;
    public int indent;
    public final boolean jsonb;
    public String lastReference;
    public int level;
    public final int maxArraySize;
    public int off;
    public Path path;
    public boolean pretty;
    public final char quote;
    public IdentityHashMap<Object, Path> refs;
    public Object rootObject;
    public boolean startObject;
    public final boolean useSingleQuote;
    public final boolean utf16;
    public final boolean utf8;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public abstract void endArray();

    public abstract void endObject();

    public abstract byte[] getBytes();

    public abstract void startArray();

    public abstract void startObject();

    public abstract void write(JSONObject jSONObject);

    public abstract void write(List list);

    public abstract void write0(char c);

    public abstract void writeBase64(byte[] bArr);

    public abstract void writeBigInt(BigInteger bigInteger, long j);

    public abstract void writeChar(char c);

    public abstract void writeColon();

    public abstract void writeComma();

    public abstract void writeDateTime14(int i, int i2, int i3, int i4, int i5, int i6);

    public abstract void writeDateTime19(int i, int i2, int i3, int i4, int i5, int i6);

    public abstract void writeDateTimeISO8601(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z);

    public abstract void writeDateYYYMMDD10(int i, int i2, int i3);

    public abstract void writeDateYYYMMDD8(int i, int i2, int i3);

    public abstract void writeDecimal(BigDecimal bigDecimal, long j, DecimalFormat decimalFormat);

    public abstract void writeDouble(double d);

    public abstract void writeDouble(double[] dArr);

    public abstract void writeFloat(float f);

    public abstract void writeFloat(float[] fArr);

    public abstract void writeHex(byte[] bArr);

    public abstract void writeInt16(short s);

    public abstract void writeInt32(int i);

    public abstract void writeInt32(int[] iArr);

    public abstract void writeInt64(long j);

    public abstract void writeInt64(long[] jArr);

    public abstract void writeInt8(byte b);

    public abstract void writeLocalDateTime(LocalDateTime localDateTime);

    public abstract void writeNameRaw(byte[] bArr);

    public abstract void writeNameRaw(char[] cArr);

    public abstract void writeRaw(char c);

    public abstract void writeRaw(String str);

    public abstract void writeRaw(byte[] bArr);

    public abstract void writeReference(String str);

    public abstract void writeString(String str);

    public abstract void writeString(char[] cArr, int i, int i2);

    public abstract void writeString(char[] cArr, int i, int i2, boolean z);

    public abstract void writeString(String[] strArr);

    public abstract void writeUUID(UUID uuid);

    public JSONWriter(Context context, SymbolTable symbolTable, boolean z, Charset charset) {
        this.context = context;
        this.charset = charset;
        this.jsonb = z;
        this.utf8 = !z && charset == StandardCharsets.UTF_8;
        this.utf16 = !z && charset == StandardCharsets.UTF_16;
        boolean z2 = (z || (context.features & Feature.UseSingleQuotes.mask) == 0) ? false : true;
        this.useSingleQuote = z2;
        this.quote = z2 ? DinamicTokenizer.TokenSQ : Typography.quote;
        long j = context.features;
        this.maxArraySize = (Feature.LargeObject.mask & j) != 0 ? 1073741824 : TTAdConstant.KEY_CLICK_AREA;
        this.pretty = (j & Feature.PrettyFormat.mask) != 0;
    }

    public final boolean isUTF8() {
        return this.utf8;
    }

    public final void config(Feature feature, boolean z) {
        this.context.config(feature, z);
    }

    public final void setRootObject(Object obj) {
        this.rootObject = obj;
        this.path = Path.ROOT;
    }

    public final String setPath(String str, Object obj) {
        Path path;
        if ((this.context.features & Feature.ReferenceDetection.mask) != 0 && obj != Collections.EMPTY_LIST && obj != Collections.EMPTY_SET) {
            this.path = new Path(this.path, str);
            if (obj == this.rootObject) {
                path = Path.ROOT;
            } else {
                IdentityHashMap<Object, Path> identityHashMap = this.refs;
                if (identityHashMap == null || (path = identityHashMap.get(obj)) == null) {
                    if (this.refs == null) {
                        this.refs = new IdentityHashMap<>(8);
                    }
                    this.refs.put(obj, this.path);
                }
            }
            return path.toString();
        }
        return null;
    }

    public final String setPath(FieldWriter fieldWriter, Object obj) {
        Path path;
        IdentityHashMap<Object, Path> identityHashMap;
        if ((this.context.features & Feature.ReferenceDetection.mask) != 0 && obj != Collections.EMPTY_LIST && obj != Collections.EMPTY_SET) {
            Path path2 = this.path;
            Path path3 = Path.ROOT;
            if (path2 == path3) {
                path = fieldWriter.getRootParentPath();
            } else {
                path = fieldWriter.getPath(path2);
            }
            this.path = path;
            if (obj != this.rootObject && ((identityHashMap = this.refs) == null || (path3 = identityHashMap.get(obj)) == null)) {
                if (this.refs == null) {
                    this.refs = new IdentityHashMap<>(8);
                }
                this.refs.put(obj, this.path);
            } else {
                return path3.toString();
            }
        }
        return null;
    }

    public final String setPath(int i, Object obj) {
        Path path;
        Path path2;
        if ((this.context.features & Feature.ReferenceDetection.mask) != 0 && obj != Collections.EMPTY_LIST && obj != Collections.EMPTY_SET) {
            if (i == 0) {
                Path path3 = this.path;
                path = path3.child0;
                if (path == null) {
                    path = new Path(this.path, i);
                    path3.child0 = path;
                }
            } else if (i == 1) {
                Path path4 = this.path;
                path = path4.child1;
                if (path == null) {
                    path = new Path(this.path, i);
                    path4.child1 = path;
                }
            } else {
                path = new Path(this.path, i);
            }
            this.path = path;
            if (obj == this.rootObject) {
                path2 = Path.ROOT;
            } else {
                IdentityHashMap<Object, Path> identityHashMap = this.refs;
                if (identityHashMap == null || (path2 = identityHashMap.get(obj)) == null) {
                    if (this.refs == null) {
                        this.refs = new IdentityHashMap<>(8);
                    }
                    this.refs.put(obj, this.path);
                }
            }
            return path2.toString();
        }
        return null;
    }

    public final void popPath(Object obj) {
        Path path = this.path;
        if (path == null || (this.context.features & Feature.ReferenceDetection.mask) == 0 || obj == Collections.EMPTY_LIST || obj == Collections.EMPTY_SET) {
            return;
        }
        this.path = path.parent;
    }

    public final boolean hasFilter(long j) {
        Context context = this.context;
        return context.hasFilter || (j & context.features) != 0;
    }

    public final boolean hasFilter(boolean z) {
        Context context = this.context;
        return context.hasFilter || (z && (context.features & Feature.IgnoreNonFieldGetter.mask) != 0);
    }

    public final boolean isWriteNulls() {
        return (this.context.features & Feature.WriteNulls.mask) != 0;
    }

    public final boolean isRefDetect() {
        return (this.context.features & Feature.ReferenceDetection.mask) != 0;
    }

    public final boolean isRefDetect(Object obj) {
        return ((this.context.features & Feature.ReferenceDetection.mask) == 0 || obj == null || ObjectWriterProvider.isNotReferenceDetect(obj.getClass())) ? false : true;
    }

    public final boolean isBeanToArray() {
        return (this.context.features & Feature.BeanToArray.mask) != 0;
    }

    public final boolean isEnabled(Feature feature) {
        return (this.context.features & feature.mask) != 0;
    }

    public final boolean isEnabled(long j) {
        return (j & this.context.features) != 0;
    }

    public final long getFeatures() {
        return this.context.features;
    }

    public final long getFeatures(long j) {
        return j | this.context.features;
    }

    public final boolean isIgnoreErrorGetter() {
        return (this.context.features & Feature.IgnoreErrorGetter.mask) != 0;
    }

    public final boolean isWriteTypeInfo(Object obj, Class cls) {
        Class<?> cls2;
        long j = this.context.features;
        if ((Feature.WriteClassName.mask & j) == 0 || obj == null || (cls2 = obj.getClass()) == cls) {
            return false;
        }
        if ((Feature.NotWriteHashMapArrayListClassName.mask & j) == 0 || !(cls2 == HashMap.class || cls2 == ArrayList.class)) {
            return (j & Feature.NotWriteRootClassName.mask) == 0 || obj != this.rootObject;
        }
        return false;
    }

    public final boolean isWriteTypeInfo(Object obj, Type type) {
        Class<?> cls;
        long j = this.context.features;
        if ((Feature.WriteClassName.mask & j) == 0 || obj == null) {
            return false;
        }
        Class<?> cls2 = obj.getClass();
        if (type instanceof Class) {
            cls = (Class) type;
        } else {
            if (type instanceof GenericArrayType) {
                if (isWriteTypeInfoGenericArray((GenericArrayType) type, cls2)) {
                    return false;
                }
            } else if (type instanceof ParameterizedType) {
                Type rawType = ((ParameterizedType) type).getRawType();
                if (rawType instanceof Class) {
                    cls = (Class) rawType;
                }
            }
            cls = null;
        }
        if (cls2 == cls) {
            return false;
        }
        if ((Feature.NotWriteHashMapArrayListClassName.mask & j) == 0 || !(cls2 == HashMap.class || cls2 == ArrayList.class)) {
            return (j & Feature.NotWriteRootClassName.mask) == 0 || obj != this.rootObject;
        }
        return false;
    }

    public static boolean isWriteTypeInfoGenericArray(GenericArrayType genericArrayType, Class cls) {
        Type genericComponentType = genericArrayType.getGenericComponentType();
        if (genericComponentType instanceof ParameterizedType) {
            genericComponentType = ((ParameterizedType) genericComponentType).getRawType();
        }
        if (cls.isArray()) {
            return cls.getComponentType().equals(genericComponentType);
        }
        return false;
    }

    public final boolean isWriteTypeInfo(Object obj) {
        Class<?> cls;
        long j = this.context.features;
        if ((Feature.WriteClassName.mask & j) == 0) {
            return false;
        }
        if ((Feature.NotWriteHashMapArrayListClassName.mask & j) == 0 || obj == null || !((cls = obj.getClass()) == HashMap.class || cls == ArrayList.class)) {
            return (j & Feature.NotWriteRootClassName.mask) == 0 || obj != this.rootObject;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isWriteTypeInfo(Object obj, Type type, long j) {
        Class<?> cls;
        long j2 = j | this.context.features;
        if ((Feature.WriteClassName.mask & j2) == 0 || obj == null) {
            return false;
        }
        Class<?> cls2 = obj.getClass();
        if (type instanceof Class) {
            cls = (Class) type;
        } else if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            cls = rawType instanceof Class ? (Class) rawType : null;
        }
        if (cls2 == cls) {
            return false;
        }
        if ((Feature.NotWriteHashMapArrayListClassName.mask & j2) != 0) {
            if (cls2 == HashMap.class) {
                if (cls == null || cls == Object.class || cls == Map.class || cls == AbstractMap.class) {
                    return false;
                }
            } else if (cls2 == ArrayList.class) {
                return false;
            }
        }
        return (j2 & Feature.NotWriteRootClassName.mask) == 0 || obj != this.rootObject;
    }

    public final boolean isWriteTypeInfo(Object obj, Class cls, long j) {
        Class<?> cls2;
        if (obj == null || (cls2 = obj.getClass()) == cls) {
            return false;
        }
        long j2 = j | this.context.features;
        if ((Feature.WriteClassName.mask & j2) == 0) {
            return false;
        }
        if ((Feature.NotWriteHashMapArrayListClassName.mask & j2) != 0) {
            if (cls2 == HashMap.class) {
                if (cls == null || cls == Object.class || cls == Map.class || cls == AbstractMap.class) {
                    return false;
                }
            } else if (cls2 == ArrayList.class) {
                return false;
            }
        }
        return (j2 & Feature.NotWriteRootClassName.mask) == 0 || obj != this.rootObject;
    }

    public final boolean isWriteMapTypeInfo(Object obj, Class cls, long j) {
        Class<?> cls2;
        if (obj == null || (cls2 = obj.getClass()) == cls) {
            return false;
        }
        long j2 = j | this.context.features;
        if ((Feature.WriteClassName.mask & j2) == 0) {
            return false;
        }
        if ((Feature.NotWriteHashMapArrayListClassName.mask & j2) == 0 || cls2 != HashMap.class) {
            return (j2 & Feature.NotWriteRootClassName.mask) == 0 || obj != this.rootObject;
        }
        return false;
    }

    public final boolean isWriteTypeInfo(Object obj, long j) {
        Class<?> cls;
        long j2 = j | this.context.features;
        if ((Feature.WriteClassName.mask & j2) == 0) {
            return false;
        }
        if ((Feature.NotWriteHashMapArrayListClassName.mask & j2) == 0 || obj == null || !((cls = obj.getClass()) == HashMap.class || cls == ArrayList.class)) {
            return (j2 & Feature.NotWriteRootClassName.mask) == 0 || obj != this.rootObject;
        }
        return false;
    }

    public final ObjectWriter getObjectWriter(Class cls) {
        Context context = this.context;
        return context.provider.getObjectWriter(cls, cls, (context.features & Feature.FieldBased.mask) != 0);
    }

    public final ObjectWriter getObjectWriter(Type type, Class cls) {
        Context context = this.context;
        return context.provider.getObjectWriter(type, cls, (context.features & Feature.FieldBased.mask) != 0);
    }

    /* JADX INFO: renamed from: of */
    public static JSONWriter m1914of() {
        Context context = new Context(JSONFactory.defaultObjectWriterProvider);
        if ((JSONFactory.defaultWriterFeatures & Feature.OptimizedForAscii.mask) != 0) {
            return new JSONWriterUTF8(context);
        }
        return new JSONWriterUTF16(context);
    }

    /* JADX INFO: renamed from: of */
    public static JSONWriter m1915of(Context context) {
        if (context == null) {
            context = JSONFactory.createWriteContext();
        }
        if ((context.features & Feature.OptimizedForAscii.mask) != 0) {
            return new JSONWriterUTF8(context);
        }
        return new JSONWriterUTF16(context);
    }

    /* JADX INFO: renamed from: of */
    public static JSONWriter m1916of(Feature... featureArr) {
        Context contextCreateWriteContext = JSONFactory.createWriteContext(featureArr);
        if ((contextCreateWriteContext.features & Feature.OptimizedForAscii.mask) != 0) {
            return new JSONWriterUTF8(contextCreateWriteContext);
        }
        return new JSONWriterUTF16(contextCreateWriteContext);
    }

    public static JSONWriter ofJSONB(Feature... featureArr) {
        return new JSONWriterJSONB(new Context(JSONFactory.defaultObjectWriterProvider, featureArr), null);
    }

    public void writeBinary(byte[] bArr) {
        if (bArr == null) {
            writeArrayNull();
            return;
        }
        if ((this.context.features & Feature.WriteByteArrayAsBase64.mask) != 0) {
            writeBase64(bArr);
            return;
        }
        startArray();
        for (int i = 0; i < bArr.length; i++) {
            if (i != 0) {
                writeComma();
            }
            writeInt32(bArr[i]);
        }
        endArray();
    }

    public void writeRaw(byte b) {
        throw new JSONException("UnsupportedOperation");
    }

    public void writeRaw(char[] cArr, int i, int i2) {
        throw new JSONException("UnsupportedOperation");
    }

    public void writeNameRaw(byte[] bArr, long j) {
        throw new JSONException("UnsupportedOperation");
    }

    public void writeName(String str) {
        if (this.startObject) {
            this.startObject = false;
        } else {
            writeComma();
        }
        boolean z = (this.context.features & Feature.UnquoteFieldName.mask) != 0;
        if ((!z || (str.indexOf(this.quote) < 0 && str.indexOf(92) < 0)) && z) {
            writeRaw(str);
        } else {
            writeString(str);
        }
    }

    public final void writeName(long j) {
        if (this.startObject) {
            this.startObject = false;
        } else {
            writeComma();
        }
        writeInt64(j);
    }

    public final void writeName(int i) {
        if (this.startObject) {
            this.startObject = false;
        } else {
            writeComma();
        }
        writeInt32(i);
    }

    public void writeNameAny(Object obj) {
        if (this.startObject) {
            this.startObject = false;
        } else {
            writeComma();
        }
        writeAny(obj);
    }

    public void startArray(int i) {
        throw new JSONException("UnsupportedOperation");
    }

    public final void writeInt32(int i, String str) {
        if (str == null || this.jsonb) {
            writeInt32(i);
        } else {
            writeString(String.format(str, Integer.valueOf(i)));
        }
    }

    public void writeMillis(long j) {
        writeInt64(j);
    }

    public final void writeFloat(float f, DecimalFormat decimalFormat) {
        if (decimalFormat == null || this.jsonb) {
            writeFloat(f);
        } else if (Float.isNaN(f) || Float.isInfinite(f)) {
            writeNull();
        } else {
            writeRaw(decimalFormat.format(f));
        }
    }

    public final void writeFloat(float[] fArr, DecimalFormat decimalFormat) {
        if (decimalFormat == null || this.jsonb) {
            writeFloat(fArr);
            return;
        }
        if (fArr == null) {
            writeNull();
            return;
        }
        startArray();
        for (int i = 0; i < fArr.length; i++) {
            if (i != 0) {
                writeComma();
            }
            writeRaw(decimalFormat.format(fArr[i]));
        }
        endArray();
    }

    public final void writeDouble(double d, DecimalFormat decimalFormat) {
        if (decimalFormat == null || this.jsonb) {
            writeDouble(d);
        } else if (Double.isNaN(d) || Double.isInfinite(d)) {
            writeNull();
        } else {
            writeRaw(decimalFormat.format(d));
        }
    }

    public final void writeDouble(double[] dArr, DecimalFormat decimalFormat) {
        if (decimalFormat == null || this.jsonb) {
            writeDouble(dArr);
            return;
        }
        if (dArr == null) {
            writeNull();
            return;
        }
        startArray();
        for (int i = 0; i < dArr.length; i++) {
            if (i != 0) {
                writeComma();
            }
            writeRaw(decimalFormat.format(dArr[i]));
        }
        endArray();
    }

    public void writeBool(boolean z) {
        if ((this.context.features & Feature.WriteBooleanAsNumber.mask) != 0) {
            write0(z ? '1' : '0');
        } else {
            writeRaw(z ? "true" : "false");
        }
    }

    public void writeBool(boolean[] zArr) {
        if (zArr == null) {
            writeArrayNull();
            return;
        }
        startArray();
        for (int i = 0; i < zArr.length; i++) {
            if (i != 0) {
                writeComma();
            }
            writeBool(zArr[i]);
        }
        endArray();
    }

    public void writeNull() {
        writeRaw("null");
    }

    public void writeStringNull() {
        String str;
        long j = this.context.features;
        if (((Feature.NullAsDefaultValue.mask | Feature.WriteNullStringAsEmpty.mask) & j) != 0) {
            str = (j & Feature.UseSingleQuotes.mask) != 0 ? "''" : "\"\"";
        } else {
            str = "null";
        }
        writeRaw(str);
    }

    public void writeArrayNull() {
        String str;
        if ((this.context.features & (Feature.NullAsDefaultValue.mask | Feature.WriteNullListAsEmpty.mask)) != 0) {
            str = "[]";
        } else {
            str = "null";
        }
        writeRaw(str);
    }

    public final void writeNumberNull() {
        if ((this.context.features & (Feature.NullAsDefaultValue.mask | Feature.WriteNullNumberAsZero.mask)) != 0) {
            writeInt32(0);
        } else {
            writeNull();
        }
    }

    public final void writeInt64Null() {
        if ((this.context.features & (Feature.NullAsDefaultValue.mask | Feature.WriteNullNumberAsZero.mask)) != 0) {
            writeInt64(0L);
        } else {
            writeNull();
        }
    }

    public final void writeBooleanNull() {
        if ((this.context.features & (Feature.NullAsDefaultValue.mask | Feature.WriteNullBooleanAsFalse.mask)) != 0) {
            writeBool(false);
        } else {
            writeNull();
        }
    }

    public void writeEnum(Enum r7) {
        if (r7 == null) {
            writeNull();
            return;
        }
        long j = this.context.features;
        if ((Feature.WriteEnumUsingToString.mask & j) != 0) {
            writeString(r7.toString());
        } else if ((j & Feature.WriteEnumsUsingName.mask) != 0) {
            writeString(r7.name());
        } else {
            writeInt32(r7.ordinal());
        }
    }

    public void writeTypeName(String str) {
        throw new JSONException("UnsupportedOperation");
    }

    public boolean writeTypeName(byte[] bArr, long j) {
        throw new JSONException("UnsupportedOperation");
    }

    public final void writeString(Reader reader) {
        writeRaw(this.quote);
        try {
            char[] cArr = new char[2048];
            while (true) {
                int i = reader.read(cArr, 0, 2048);
                if (i < 0) {
                    writeRaw(this.quote);
                    return;
                } else if (i > 0) {
                    writeString(cArr, 0, i, false);
                }
            }
        } catch (Exception e) {
            throw new JSONException("read string from reader error", e);
        }
    }

    public void writeString(List<String> list) {
        startArray();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i != 0) {
                writeComma();
            }
            writeString(list.get(i));
        }
        endArray();
    }

    public void writeSymbol(String str) {
        writeString(str);
    }

    public void writeInstant(long j, int i) {
        throw new JSONException("TODO");
    }

    public void write(Map map) {
        if (map == null) {
            writeNull();
            return;
        }
        long j = Feature.ReferenceDetection.mask | Feature.PrettyFormat.mask | Feature.NotWriteEmptyArray.mask | Feature.NotWriteDefaultValue.mask;
        Context context = this.context;
        if ((j & context.features) != 0) {
            context.getObjectWriter(map.getClass()).write(this, map, null, null, 0L);
            return;
        }
        write0(DinamicTokenizer.TokenLBR);
        boolean z = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z) {
                write0(DinamicTokenizer.TokenCMA);
            }
            writeAny(entry.getKey());
            write0(':');
            writeAny(entry.getValue());
            z = false;
        }
        write0(DinamicTokenizer.TokenRBR);
    }

    public void writeAny(Object obj) {
        if (obj == null) {
            writeNull();
        } else {
            Class<?> cls = obj.getClass();
            this.context.getObjectWriter(cls, cls).write(this, obj, null, null, 0L);
        }
    }

    public static final class Context {
        public String dateFormat;
        public boolean dateFormatISO8601;
        public boolean dateFormatMillis;
        public boolean dateFormatUnixTime;
        public DateTimeFormatter dateFormatter;
        public long features;
        public boolean formatHasDay;
        public boolean formatHasHour;
        public boolean formatyyyyMMddhhmmss19;
        public boolean hasFilter;
        public Locale locale;
        public NameFilter nameFilter;
        public PropertyFilter propertyFilter;
        public PropertyPreFilter propertyPreFilter;
        public final ObjectWriterProvider provider;
        public ValueFilter valueFilter;
        public ZoneId zoneId;

        public AfterFilter getAfterFilter() {
            return null;
        }

        public BeforeFilter getBeforeFilter() {
            return null;
        }

        public ContextNameFilter getContextNameFilter() {
            return null;
        }

        public ContextValueFilter getContextValueFilter() {
            return null;
        }

        public LabelFilter getLabelFilter() {
            return null;
        }

        public Context(ObjectWriterProvider objectWriterProvider) {
            if (objectWriterProvider == null) {
                throw new IllegalArgumentException("objectWriterProvider must not null");
            }
            this.features = JSONFactory.defaultWriterFeatures;
            this.provider = objectWriterProvider;
            this.zoneId = JSONFactory.defaultWriterZoneId;
            String str = JSONFactory.defaultWriterFormat;
            if (str != null) {
                setDateFormat(str);
            }
        }

        public Context(ObjectWriterProvider objectWriterProvider, Feature... featureArr) {
            if (objectWriterProvider == null) {
                throw new IllegalArgumentException("objectWriterProvider must not null");
            }
            this.features = JSONFactory.defaultWriterFeatures;
            this.provider = objectWriterProvider;
            this.zoneId = JSONFactory.defaultWriterZoneId;
            for (Feature feature : featureArr) {
                this.features |= feature.mask;
            }
            String str = JSONFactory.defaultWriterFormat;
            if (str != null) {
                setDateFormat(str);
            }
        }

        public long getFeatures() {
            return this.features;
        }

        public boolean isEnabled(Feature feature) {
            return (this.features & feature.mask) != 0;
        }

        public boolean isEnabled(long j) {
            return (j & this.features) != 0;
        }

        public void config(Feature feature, boolean z) {
            if (z) {
                this.features = feature.mask | this.features;
            } else {
                this.features = (~feature.mask) & this.features;
            }
        }

        public <T> ObjectWriter<T> getObjectWriter(Class<T> cls) {
            return this.provider.getObjectWriter(cls, cls, (this.features & Feature.FieldBased.mask) != 0);
        }

        public <T> ObjectWriter<T> getObjectWriter(Type type, Class<T> cls) {
            return this.provider.getObjectWriter(type, cls, (this.features & Feature.FieldBased.mask) != 0);
        }

        public ZoneId getZoneId() {
            if (this.zoneId == null) {
                this.zoneId = ZoneId.DEFAULT_ZONE_ID;
            }
            return this.zoneId;
        }

        public String getDateFormat() {
            return this.dateFormat;
        }

        public boolean isDateFormatMillis() {
            return this.dateFormatMillis;
        }

        public boolean isDateFormatUnixTime() {
            return this.dateFormatUnixTime;
        }

        public boolean isDateFormatISO8601() {
            return this.dateFormatISO8601;
        }

        public boolean isFormatyyyyMMddhhmmss19() {
            return this.formatyyyyMMddhhmmss19;
        }

        public DateTimeFormatter getDateFormatter() {
            String str;
            DateTimeFormatter dateTimeFormatterOfPattern;
            if (this.dateFormatter == null && (str = this.dateFormat) != null && !this.dateFormatMillis && !this.dateFormatISO8601 && !this.dateFormatUnixTime) {
                Locale locale = this.locale;
                if (locale == null) {
                    dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(str);
                } else {
                    dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(str, locale);
                }
                this.dateFormatter = dateTimeFormatterOfPattern;
            }
            return this.dateFormatter;
        }

        public void setDateFormat(String str) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean zContains;
            boolean zContains2;
            boolean z4;
            if (str == null || !str.equals(this.dateFormat)) {
                this.dateFormatter = null;
            }
            if (str != null && !str.isEmpty()) {
                z = false;
                z2 = true;
                switch (str) {
                    case "millis":
                        z3 = false;
                        zContains = false;
                        zContains2 = false;
                        z4 = false;
                        z = true;
                        z2 = z4;
                        break;
                    case "unixtime":
                        zContains = false;
                        zContains2 = false;
                        z4 = false;
                        z3 = true;
                        z2 = z4;
                        break;
                    case "yyyy-MM-dd HH:mm:ss":
                        z3 = false;
                        zContains = true;
                        zContains2 = true;
                        z4 = true;
                        z2 = false;
                        break;
                    case "yyyy-MM-ddTHH:mm:ss":
                        str = "yyyy-MM-dd'T'HH:mm:ss";
                        z3 = false;
                        z4 = false;
                        zContains = true;
                        zContains2 = true;
                        z2 = z4;
                        break;
                    case "iso8601":
                        z3 = false;
                        zContains = false;
                        zContains2 = false;
                        z4 = false;
                        break;
                    default:
                        zContains = str.contains("d");
                        z3 = false;
                        z4 = false;
                        zContains2 = str.contains("H");
                        z2 = z4;
                        break;
                }
                this.dateFormatMillis = z;
                this.dateFormatISO8601 = z2;
                this.dateFormatUnixTime = z3;
                this.formatHasDay = zContains;
                this.formatHasHour = zContains2;
                this.formatyyyyMMddhhmmss19 = z4;
            }
            this.dateFormat = str;
        }

        public PropertyPreFilter getPropertyPreFilter() {
            return this.propertyPreFilter;
        }

        public NameFilter getNameFilter() {
            return this.nameFilter;
        }

        public ValueFilter getValueFilter() {
            return this.valueFilter;
        }

        public PropertyFilter getPropertyFilter() {
            return this.propertyFilter;
        }
    }

    public enum Feature {
        FieldBased(1),
        IgnoreNoneSerializable(2),
        ErrorOnNoneSerializable(4),
        BeanToArray(8),
        WriteNulls(16),
        WriteMapNullValue(16),
        BrowserCompatible(32),
        NullAsDefaultValue(64),
        WriteBooleanAsNumber(128),
        WriteNonStringValueAsString(256),
        WriteClassName(512),
        NotWriteRootClassName(1024),
        NotWriteHashMapArrayListClassName(2048),
        NotWriteDefaultValue(4096),
        WriteEnumsUsingName(8192),
        WriteEnumUsingToString(16384),
        IgnoreErrorGetter(32768),
        PrettyFormat(65536),
        ReferenceDetection(131072),
        WriteNameAsSymbol(262144),
        WriteBigDecimalAsPlain(524288),
        UseSingleQuotes(1048576),
        MapSortField(2097152),
        WriteNullListAsEmpty(4194304),
        WriteNullStringAsEmpty(C4422c.f10208x),
        WriteNullNumberAsZero(C4422c.f10209y),
        WriteNullBooleanAsFalse(C4422c.f10210z),
        NotWriteEmptyArray(C4422c.f10182A),
        WriteNonStringKeyAsString(C4422c.f10183B),
        WritePairAsJavaBean(C4422c.f10184C),
        OptimizedForAscii(HttpProxyCacheServer.Builder.DEFAULT_MAX_SIZE),
        EscapeNoneAscii(FileSizeUnit.f59738GB),
        WriteByteArrayAsBase64(2147483648L),
        IgnoreNonFieldGetter(4294967296L),
        LargeObject(8589934592L),
        WriteLongAsString(17179869184L),
        BrowserSecure(34359738368L),
        WriteEnumUsingOrdinal(68719476736L),
        WriteThrowableClassName(137438953472L),
        UnquoteFieldName(274877906944L),
        NotWriteSetClassName(549755813888L),
        NotWriteNumberClassName(1099511627776L);

        public final long mask;

        Feature(long j) {
            this.mask = j;
        }
    }

    public static final class Path {
        public static final Path ROOT = new Path((Path) null, "$");
        public Path child0;
        public Path child1;
        public String fullPath;
        public final int index;
        public final String name;
        public final Path parent;

        public Path(Path path, String str) {
            this.parent = path;
            this.name = str;
            this.index = -1;
        }

        public Path(Path path, int i) {
            this.parent = path;
            this.name = null;
            this.index = i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Path.class != obj.getClass()) {
                return false;
            }
            Path path = (Path) obj;
            if (this.index == path.index && this.parent == path.parent) {
                return true;
            }
            Path path2 = this.parent;
            if (path2 != null && path2.equals(path.parent) && this.name == path.name) {
                return true;
            }
            String str = this.name;
            return str != null && str.equals(path.name);
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.parent, this.name, Integer.valueOf(this.index)});
        }

        /* JADX WARN: Removed duplicated region for block: B:80:0x0178 A[FALL_THROUGH] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String toString() {
            int i;
            int i2;
            String str = this.fullPath;
            if (str != null) {
                return str;
            }
            byte[] bArrCopyOf = new byte[16];
            Path[] pathArr = new Path[4];
            int i3 = 0;
            for (Path path = this; path != null; path = path.parent) {
                if (pathArr.length == i3) {
                    pathArr = (Path[]) Arrays.copyOf(pathArr, pathArr.length + 4);
                }
                pathArr[i3] = path;
                i3++;
            }
            int i4 = i3 - 1;
            boolean z = true;
            int i5 = 0;
            for (int i6 = i4; i6 >= 0; i6--) {
                Path path2 = pathArr[i6];
                String str2 = path2.name;
                if (str2 == null) {
                    int i7 = path2.index;
                    int iStringSize = IOUtils.stringSize(i7);
                    while (i5 + iStringSize + 2 >= bArrCopyOf.length) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                    }
                    bArrCopyOf[i5] = 91;
                    int iWriteInt32 = IOUtils.writeInt32(bArrCopyOf, i5 + 1, i7);
                    bArrCopyOf[iWriteInt32] = 93;
                    i5 = iWriteInt32 + 1;
                } else {
                    int i8 = i5 + 1;
                    if (i8 >= bArrCopyOf.length) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                    }
                    if (i6 != i4) {
                        bArrCopyOf[i5] = 46;
                        i5 = i8;
                    }
                    int i9 = 0;
                    while (i9 < str2.length()) {
                        char cCharAt = str2.charAt(i9);
                        if (cCharAt != '`' && cCharAt != '~') {
                            switch (cCharAt) {
                                default:
                                    switch (cCharAt) {
                                        default:
                                            switch (cCharAt) {
                                                default:
                                                    switch (cCharAt) {
                                                        default:
                                                            switch (cCharAt) {
                                                                case '[':
                                                                case '\\':
                                                                case ']':
                                                                case '^':
                                                                    break;
                                                                default:
                                                                    if (cCharAt < 1 || cCharAt > 127) {
                                                                        if (cCharAt >= 55296 && cCharAt < 57344) {
                                                                            if (cCharAt < 56320) {
                                                                                if (str2.length() - i6 < 2) {
                                                                                    i2 = -1;
                                                                                } else {
                                                                                    char cCharAt2 = str2.charAt(i6 + 1);
                                                                                    if (cCharAt2 < 56320 || cCharAt2 >= 57344) {
                                                                                        i = i5 + 1;
                                                                                        bArrCopyOf[i5] = InterfaceC5106c.f17082c;
                                                                                    } else {
                                                                                        i2 = ((cCharAt << '\n') + cCharAt2) - 56613888;
                                                                                    }
                                                                                }
                                                                                if (i2 < 0) {
                                                                                    if (i5 == bArrCopyOf.length) {
                                                                                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                                    }
                                                                                    i = i5 + 1;
                                                                                    bArrCopyOf[i5] = InterfaceC5106c.f17082c;
                                                                                } else {
                                                                                    if (i5 + 3 >= bArrCopyOf.length) {
                                                                                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                                    }
                                                                                    bArrCopyOf[i5] = (byte) ((i2 >> 18) | 240);
                                                                                    bArrCopyOf[i5 + 1] = (byte) (((i2 >> 12) & 63) | 128);
                                                                                    bArrCopyOf[i5 + 2] = (byte) ((63 & (i2 >> 6)) | 128);
                                                                                    bArrCopyOf[i5 + 3] = (byte) ((i2 & 63) | 128);
                                                                                    i9++;
                                                                                    i = i5 + 4;
                                                                                }
                                                                            } else {
                                                                                i = i5 + 1;
                                                                                bArrCopyOf[i5] = InterfaceC5106c.f17082c;
                                                                            }
                                                                            i5 = i;
                                                                        } else if (cCharAt > 2047) {
                                                                            if (i5 + 2 >= bArrCopyOf.length) {
                                                                                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                            }
                                                                            bArrCopyOf[i5] = (byte) (((cCharAt >> '\f') & 15) | 224);
                                                                            int i10 = i5 + 2;
                                                                            bArrCopyOf[i5 + 1] = (byte) ((63 & (cCharAt >> 6)) | 128);
                                                                            i5 += 3;
                                                                            bArrCopyOf[i10] = (byte) ((cCharAt & '?') | 128);
                                                                        } else {
                                                                            int i11 = i5 + 1;
                                                                            if (i11 >= bArrCopyOf.length) {
                                                                                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                            }
                                                                            bArrCopyOf[i5] = (byte) (((cCharAt >> 6) & 31) | 192);
                                                                            i5 += 2;
                                                                            bArrCopyOf[i11] = (byte) ((cCharAt & '?') | 128);
                                                                        }
                                                                        z = false;
                                                                    } else {
                                                                        if (i5 == bArrCopyOf.length) {
                                                                            bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                        }
                                                                        bArrCopyOf[i5] = (byte) cCharAt;
                                                                        i5++;
                                                                    }
                                                                    break;
                                                            }
                                                        case ':':
                                                        case ';':
                                                        case '<':
                                                        case '=':
                                                        case '>':
                                                        case '?':
                                                        case '@':
                                                            break;
                                                    }
                                                case '-':
                                                case '.':
                                                case '/':
                                                    break;
                                            }
                                        case '%':
                                        case '&':
                                        case '\'':
                                        case '(':
                                        case ')':
                                        case '*':
                                        case '+':
                                            break;
                                    }
                                case '!':
                                case '\"':
                                case '#':
                                    break;
                            }
                        } else {
                            int i12 = i5 + 1;
                            if (i12 >= bArrCopyOf.length) {
                                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                            }
                            bArrCopyOf[i5] = 92;
                            i5 += 2;
                            bArrCopyOf[i12] = (byte) cCharAt;
                        }
                        i9++;
                    }
                }
            }
            String str3 = new String(bArrCopyOf, 0, i5, z ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8);
            this.fullPath = str3;
            return str3;
        }
    }
}
