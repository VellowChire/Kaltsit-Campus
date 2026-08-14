package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.time.Instant;
import com.alibaba.fastjson2.time.LocalDate;
import com.alibaba.fastjson2.time.LocalDateTime;
import com.alibaba.fastjson2.time.LocalTime;
import com.alibaba.fastjson2.time.ZoneId;
import com.alibaba.fastjson2.time.ZonedDateTime;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.IOUtils;
import com.alibaba.fastjson2.util.JDKUtils;
import com.alibaba.fastjson2.util.JdbcSupport$TimeWriter;
import com.alibaba.fastjson2.util.JdbcSupport$TimestampWriter;
import com.alibaba.fastjson2.util.TypeUtils;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.zip.GZIPOutputStream;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FieldWriter<T> implements Comparable {
    public static final AtomicReferenceFieldUpdater<FieldWriter, ObjectWriter> initObjectWriterUpdater = AtomicReferenceFieldUpdater.newUpdater(FieldWriter.class, ObjectWriter.class, "initObjectWriter");
    public final DecimalFormat decimalFormat;
    public final long features;
    public final Field field;
    public final Class fieldClass;
    public final boolean fieldClassSerializable;
    public final String fieldName;
    public final long fieldOffset;
    public final Type fieldType;
    public final String format;
    public final long hashCode;
    public volatile ObjectWriter initObjectWriter;
    public final String label;
    public final Method method;
    public final byte[] nameJSONB;
    public final char[] nameWithColonUTF16;
    public final byte[] nameWithColonUTF8;
    public final int ordinal;
    public transient JSONWriter.Path path;
    public final boolean primitive;
    public final boolean raw;
    public final JSONWriter.Path rootParentPath;
    public final boolean symbol;
    public final boolean trim;

    public ObjectWriter getInitWriter() {
        return null;
    }

    public boolean isDateFormatISO8601() {
        return false;
    }

    public boolean isDateFormatMillis() {
        return false;
    }

    public abstract boolean write(JSONWriter jSONWriter, T t);

    public abstract void writeValue(JSONWriter jSONWriter, T t);

    public FieldWriter(String str, int i, long j, String str2, String str3, Type type, Class cls, Field field, Method method) {
        if ("string".equals(str2) && cls != String.class) {
            j |= JSONWriter.Feature.WriteNonStringValueAsString.mask;
        }
        this.fieldName = str;
        this.ordinal = i;
        this.format = str2;
        this.label = str3;
        this.hashCode = Fnv.hashCode64(str);
        this.features = j;
        this.fieldType = TypeUtils.intern(type);
        this.fieldClass = cls;
        this.fieldClassSerializable = cls != null && (Serializable.class.isAssignableFrom(cls) || !Modifier.isFinal(cls.getModifiers()));
        this.field = field;
        this.method = method;
        this.primitive = cls.isPrimitive();
        this.nameJSONB = JSONB.toBytes(str);
        this.decimalFormat = (str2 == null || !(cls == Float.TYPE || cls == float[].class || cls == Float.class || cls == Float[].class || cls == Double.TYPE || cls == double[].class || cls == Double.class || cls == Double[].class || cls == BigDecimal.class || cls == BigDecimal[].class)) ? null : new DecimalFormat(str2);
        this.fieldOffset = field != null ? JDKUtils.UNSAFE.objectFieldOffset(field) : -1L;
        this.symbol = AtomString.ATOM_symbol.equals(str2);
        this.trim = "trim".equals(str2);
        this.raw = (j & 1125899906842624L) != 0;
        this.rootParentPath = new JSONWriter.Path(JSONWriter.Path.ROOT, str);
        int length = str.length();
        int i2 = length + 3;
        int i3 = i2;
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt < 1 || cCharAt > 127) {
                i3 = cCharAt > 2047 ? i3 + 2 : i3 + 1;
            }
        }
        byte[] bArr = new byte[i3];
        bArr[0] = 34;
        int i5 = 1;
        for (int i6 = 0; i6 < length; i6++) {
            char cCharAt2 = str.charAt(i6);
            if (cCharAt2 >= 1 && cCharAt2 <= 127) {
                bArr[i5] = (byte) cCharAt2;
                i5++;
            } else if (cCharAt2 > 2047) {
                bArr[i5] = (byte) (((cCharAt2 >> '\f') & 15) | 224);
                int i7 = i5 + 2;
                bArr[i5 + 1] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                i5 += 3;
                bArr[i7] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                int i8 = i5 + 1;
                bArr[i5] = (byte) (((cCharAt2 >> 6) & 31) | 192);
                i5 += 2;
                bArr[i8] = (byte) ((cCharAt2 & '?') | 128);
            }
        }
        bArr[i5] = 34;
        bArr[i5 + 1] = 58;
        this.nameWithColonUTF8 = bArr;
        char[] cArr = new char[i2];
        cArr[0] = Typography.quote;
        str.getChars(0, str.length(), cArr, 1);
        cArr[length + 1] = Typography.quote;
        cArr[length + 2] = ':';
        this.nameWithColonUTF16 = cArr;
    }

    public final void writeFieldName(JSONWriter jSONWriter) {
        if (jSONWriter.jsonb) {
            jSONWriter.writeNameRaw(this.nameJSONB, this.hashCode);
            return;
        }
        if (!jSONWriter.useSingleQuote && (jSONWriter.context.getFeatures() & JSONWriter.Feature.UnquoteFieldName.mask) == 0) {
            if (jSONWriter.utf8) {
                jSONWriter.writeNameRaw(this.nameWithColonUTF8);
                return;
            } else if (jSONWriter.utf16) {
                jSONWriter.writeNameRaw(this.nameWithColonUTF16);
                return;
            }
        }
        jSONWriter.writeName(this.fieldName);
        jSONWriter.writeColon();
    }

    public final JSONWriter.Path getRootParentPath() {
        return this.rootParentPath;
    }

    public final JSONWriter.Path getPath(JSONWriter.Path path) {
        JSONWriter.Path path2 = this.path;
        if (path2 != null) {
            return path2.parent == path ? path2 : new JSONWriter.Path(path, this.fieldName);
        }
        JSONWriter.Path path3 = new JSONWriter.Path(path, this.fieldName);
        this.path = path3;
        return path3;
    }

    public String toString() {
        return this.fieldName;
    }

    public Object getFieldValue(T t) {
        if (t == null) {
            throw new JSONException("field.get error, " + this.fieldName);
        }
        Field field = this.field;
        if (field != null) {
            try {
                long j = this.fieldOffset;
                if (j != -1 && !this.primitive) {
                    return JDKUtils.UNSAFE.getObject(t, j);
                }
                return field.get(t);
            } catch (IllegalAccessException e) {
                e = e;
                throw new JSONException("field.get error, " + this.fieldName, e);
            } catch (IllegalArgumentException e2) {
                e = e2;
                throw new JSONException("field.get error, " + this.fieldName, e);
            }
        }
        throw new UnsupportedOperationException();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        Class<?> declaringClass;
        Class<?> declaringClass2;
        FieldWriter fieldWriter = (FieldWriter) obj;
        int i = this.ordinal;
        int i2 = fieldWriter.ordinal;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        int iCompareTo = this.fieldName.compareTo(fieldWriter.fieldName);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        Member member = this.field;
        if (member == null) {
            member = this.method;
        }
        Member member2 = fieldWriter.field;
        if (member2 == null) {
            member2 = fieldWriter.method;
        }
        if (member != null && member2 != null && (declaringClass2 = member.getDeclaringClass()) != (declaringClass = member2.getDeclaringClass())) {
            if (declaringClass2.isAssignableFrom(declaringClass)) {
                return 1;
            }
            if (declaringClass.isAssignableFrom(declaringClass2)) {
                return -1;
            }
        }
        if ((member instanceof Field) && (member2 instanceof Method)) {
            return -1;
        }
        boolean z = member instanceof Method;
        if (z && (member2 instanceof Field)) {
            return 1;
        }
        Class cls = fieldWriter.fieldClass;
        Class<?> cls2 = this.fieldClass;
        if (cls2 != cls && cls2 != null && cls != null) {
            if (cls2.isAssignableFrom(cls)) {
                return 1;
            }
            if (cls.isAssignableFrom(cls2)) {
                return -1;
            }
        }
        Class cls3 = Boolean.TYPE;
        if (cls2 == cls3 && cls != cls3) {
            return 1;
        }
        if (cls2 == Boolean.class && cls == Boolean.class && z && (member2 instanceof Method)) {
            String name = member.getName();
            String name2 = member2.getName();
            if (name.startsWith("is") && name2.startsWith("get")) {
                return 1;
            }
            if (name.startsWith("get") && name2.startsWith("is")) {
                return -1;
            }
        }
        if (z && (member2 instanceof Method)) {
            String name3 = member.getName();
            String name4 = member2.getName();
            if (!name3.equals(name4)) {
                String str = BeanUtils.getterName(name3, null);
                String str2 = BeanUtils.getterName(name4, null);
                if (this.fieldName.equals(str) && !fieldWriter.fieldName.equals(str2)) {
                    return 1;
                }
                if (this.fieldName.equals(str2) && !fieldWriter.fieldName.equals(str)) {
                    return -1;
                }
            }
        }
        return iCompareTo;
    }

    public void writeBinary(JSONWriter jSONWriter, byte[] bArr) {
        GZIPOutputStream gZIPOutputStream;
        if (bArr == null) {
            if (jSONWriter.isWriteNulls()) {
                writeFieldName(jSONWriter);
                jSONWriter.writeArrayNull();
                return;
            }
            return;
        }
        writeFieldName(jSONWriter);
        if ("base64".equals(this.format) || (this.format == null && (jSONWriter.getFeatures(this.features) & JSONWriter.Feature.WriteByteArrayAsBase64.mask) != 0)) {
            jSONWriter.writeBase64(bArr);
            return;
        }
        if ("hex".equals(this.format)) {
            jSONWriter.writeHex(bArr);
            return;
        }
        if ("gzip,base64".equals(this.format) || "gzip".equals(this.format)) {
            GZIPOutputStream gZIPOutputStream2 = null;
            try {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    if (bArr.length < 512) {
                        gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream, bArr.length);
                    } else {
                        gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    }
                    gZIPOutputStream2 = gZIPOutputStream;
                    gZIPOutputStream2.write(bArr);
                    gZIPOutputStream2.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    IOUtils.close(gZIPOutputStream2);
                    jSONWriter.writeBase64(byteArray);
                    return;
                } catch (IOException e) {
                    throw new JSONException("write gzipBytes error", e);
                }
            } catch (Throwable th) {
                IOUtils.close(gZIPOutputStream2);
                throw th;
            }
        }
        jSONWriter.writeBinary(bArr);
    }

    public void writeString(JSONWriter jSONWriter, String str) {
        writeFieldName(jSONWriter);
        if (str == null && (this.features & (JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) != 0) {
            jSONWriter.writeString("");
            return;
        }
        if (this.trim && str != null) {
            str = str.trim();
        }
        if (this.symbol && jSONWriter.jsonb) {
            jSONWriter.writeSymbol(str);
        } else if (this.raw) {
            jSONWriter.writeRaw(str);
        } else {
            jSONWriter.writeString(str);
        }
    }

    public void writeFloat(JSONWriter jSONWriter, float f) {
        writeFieldName(jSONWriter);
        DecimalFormat decimalFormat = this.decimalFormat;
        if (decimalFormat != null) {
            jSONWriter.writeFloat(f, decimalFormat);
        } else {
            jSONWriter.writeFloat(f);
        }
    }

    public void writeDouble(JSONWriter jSONWriter, double d) {
        writeFieldName(jSONWriter);
        DecimalFormat decimalFormat = this.decimalFormat;
        if (decimalFormat != null) {
            jSONWriter.writeDouble(d, decimalFormat);
        } else {
            jSONWriter.writeDouble(d);
        }
    }

    public void writeDate(JSONWriter jSONWriter, boolean z, long j) {
        long j2;
        if (jSONWriter.jsonb) {
            jSONWriter.writeMillis(j);
            return;
        }
        JSONWriter.Context context = jSONWriter.context;
        if (isDateFormatMillis() || context.isDateFormatMillis()) {
            if (z) {
                writeFieldName(jSONWriter);
            }
            jSONWriter.writeInt64(j);
            return;
        }
        ZoneId zoneId = context.getZoneId();
        if (context.getDateFormat() == null) {
            Instant instantOfEpochMilli = Instant.ofEpochMilli(j);
            long offsetTotalSeconds = instantOfEpochMilli.epochSecond + ((long) zoneId.getOffsetTotalSeconds(instantOfEpochMilli));
            long jFloorDiv = IOUtils.floorDiv(offsetTotalSeconds, 86400L);
            int iFloorMod = (int) IOUtils.floorMod(offsetTotalSeconds, 86400L);
            long j3 = 719468 + jFloorDiv;
            if (j3 < 0) {
                long j4 = ((jFloorDiv + 719469) / 146097) - 1;
                j2 = j4 * 400;
                j3 += (-j4) * 146097;
            } else {
                j2 = 0;
            }
            long j5 = ((j3 * 400) + 591) / 146097;
            long j6 = j3 - ((((j5 * 365) + (j5 / 4)) - (j5 / 100)) + (j5 / 400));
            if (j6 < 0) {
                j5--;
                j6 = j3 - ((((365 * j5) + (j5 / 4)) - (j5 / 100)) + (j5 / 400));
            }
            int i = (int) j6;
            int i2 = ((i * 5) + 2) / 153;
            int i3 = ((i2 + 2) % 12) + 1;
            int i4 = (i - (((i2 * 306) + 5) / 10)) + 1;
            int iCheckYear = LocalDateTime.checkYear(j5 + j2 + ((long) (i2 / 10)));
            long j7 = iFloorMod;
            LocalDateTime.checkSecondOfDay(j7);
            int i5 = (int) (j7 / 3600);
            long j8 = j7 - ((long) (i5 * 3600));
            int i6 = (int) (j8 / 60);
            int i7 = (int) (j8 - ((long) (i6 * 60)));
            if (z) {
                writeFieldName(jSONWriter);
            }
            jSONWriter.writeDateTime19(iCheckYear, i3, i4, i5, i6, i7);
            return;
        }
        ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(j), zoneId);
        if (isDateFormatISO8601() || context.isDateFormatISO8601()) {
            LocalDateTime localDateTime = zonedDateTimeOfInstant.dateTime;
            LocalDate localDate = localDateTime.date;
            int i8 = localDate.year;
            short s = localDate.monthValue;
            short s2 = localDate.dayOfMonth;
            LocalTime localTime = localDateTime.time;
            jSONWriter.writeDateTimeISO8601(i8, s, s2, localTime.hour, localTime.minute, localTime.second, localTime.nano / 1000000, zonedDateTimeOfInstant.offsetSeconds, true);
            return;
        }
        String str = context.getDateFormatter().format(zonedDateTimeOfInstant);
        if (z) {
            writeFieldName(jSONWriter);
        }
        jSONWriter.writeString(str);
    }

    public ObjectWriter getObjectWriter(JSONWriter jSONWriter, Class cls) {
        if (cls == Float[].class) {
            if (this.decimalFormat != null) {
                return new ObjectWriterArrayFinal(Float.class, this.decimalFormat);
            }
            return ObjectWriterArrayFinal.FLOAT_ARRAY;
        }
        if (cls == Double[].class) {
            if (this.decimalFormat != null) {
                return new ObjectWriterArrayFinal(Double.class, this.decimalFormat);
            }
            return ObjectWriterArrayFinal.DOUBLE_ARRAY;
        }
        if (cls == BigDecimal[].class) {
            if (this.decimalFormat != null) {
                return new ObjectWriterArrayFinal(BigDecimal.class, this.decimalFormat);
            }
            return ObjectWriterArrayFinal.DECIMAL_ARRAY;
        }
        return jSONWriter.getObjectWriter(cls);
    }

    public static ObjectWriter getObjectWriter(Type type, Class cls, String str, Locale locale, Class cls2) {
        if (Map.class.isAssignableFrom(cls2)) {
            if (cls.isAssignableFrom(cls2)) {
                return ObjectWriterImplMap.m1938of(type, cls2);
            }
            return ObjectWriterImplMap.m1937of(cls2);
        }
        if (Calendar.class.isAssignableFrom(cls2)) {
            if (str == null || str.isEmpty()) {
                return ObjectWriterImplCalendar.INSTANCE;
            }
            return new ObjectWriterImplCalendar(str, locale);
        }
        if (BigDecimal.class == cls2) {
            if (str == null || str.isEmpty()) {
                return ObjectWriterImplBigDecimal.INSTANCE;
            }
            return new ObjectWriterImplBigDecimal(new DecimalFormat(str), null);
        }
        if (BigDecimal[].class == cls2) {
            if (str == null || str.isEmpty()) {
                return new ObjectWriterArrayFinal(BigDecimal.class, null);
            }
            return new ObjectWriterArrayFinal(BigDecimal.class, new DecimalFormat(str));
        }
        switch (cls2.getName()) {
            case "java.sql.Date":
                return new ObjectWriterImplDate(str, locale);
            case "java.sql.Time":
                return JdbcSupport$TimeWriter.m1935of(str);
            case "java.sql.Timestamp":
                return new JdbcSupport$TimestampWriter(str);
            default:
                return null;
        }
    }
}
