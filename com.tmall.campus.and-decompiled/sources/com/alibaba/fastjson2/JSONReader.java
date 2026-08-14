package com.alibaba.fastjson2;

import androidx.exifinterface.media.ExifInterface;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.filter.Filter;
import com.alibaba.fastjson2.function.BiFunction;
import com.alibaba.fastjson2.function.Supplier;
import com.alibaba.fastjson2.reader.FieldReader;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderBean;
import com.alibaba.fastjson2.reader.ObjectReaderImplObject;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.time.DateTimeException;
import com.alibaba.fastjson2.time.DateTimeFormatter;
import com.alibaba.fastjson2.time.Instant;
import com.alibaba.fastjson2.time.LocalDate;
import com.alibaba.fastjson2.time.LocalDateTime;
import com.alibaba.fastjson2.time.LocalTime;
import com.alibaba.fastjson2.time.ZoneId;
import com.alibaba.fastjson2.time.ZonedDateTime;
import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.IOUtils;
import com.alibaba.fastjson2.util.ReferenceKey;
import com.alibaba.fastjson2.util.TypeUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.anythink.china.p097a.C4422c;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.io.Closeable;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public abstract class JSONReader implements Closeable {
    public boolean boolValue;

    /* JADX INFO: renamed from: ch */
    public char f4403ch;
    public boolean comma;
    public Object complex;
    public final Context context;
    public char[] doubleChars;
    public short exponent;
    public final boolean jsonb;
    public int level;
    public int mag0;
    public int mag1;
    public int mag2;
    public int mag3;
    public boolean nameEscape;
    public boolean negative;
    public int offset;
    public List<ResolveTask> resolveTasks;
    public short scale;
    public String stringValue;
    public boolean typeRedirect;
    public boolean valueEscape;
    public byte valueType;
    public boolean wasNull;

    public interface AutoTypeBeforeHandler extends Filter {
        default Class<?> apply(long j, Class<?> cls, long j2) {
            return null;
        }

        Class<?> apply(String str, Class<?> cls, long j);
    }

    public static boolean isFirstIdentifier(int i) {
        return (i >= 65 && i <= 90) || (i >= 97 && i <= 122) || i == 95 || i == 36 || ((i >= 48 && i <= 57) || i > 127);
    }

    public ObjectReader checkAutoType(Class cls, long j, long j2) {
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public abstract String getFieldName();

    public abstract long getNameHashCodeLCase();

    public abstract String getString();

    public abstract int getStringLength();

    public byte getType() {
        return (byte) -128;
    }

    public abstract boolean isArray();

    public boolean isBinary() {
        return false;
    }

    public abstract boolean isReference();

    public abstract void next();

    public abstract boolean nextIfArrayEnd();

    public abstract boolean nextIfArrayStart();

    public abstract boolean nextIfComma();

    public abstract boolean nextIfInfinity();

    public abstract boolean nextIfMatch(char c);

    public abstract boolean nextIfMatchIdent(char c, char c2, char c3, char c4, char c5);

    public abstract boolean nextIfNull();

    public abstract boolean nextIfNullOrEmptyString();

    public abstract boolean nextIfObjectEnd();

    public abstract boolean nextIfObjectStart();

    public abstract boolean nextIfSet();

    public abstract BigDecimal readBigDecimal();

    public abstract boolean readBoolValue();

    public abstract double readDoubleValue();

    public abstract String readFieldName();

    public abstract long readFieldNameHashCode();

    public abstract long readFieldNameHashCodeUnquote();

    public abstract float readFloatValue();

    public abstract byte[] readHex();

    public abstract boolean readIfNull();

    public abstract Integer readInt32();

    public abstract int readInt32Value();

    public abstract Long readInt64();

    public abstract long readInt64Value();

    public abstract LocalDate readLocalDate10();

    public abstract LocalDate readLocalDate11();

    public abstract LocalDate readLocalDate8();

    public abstract LocalDate readLocalDate9();

    public abstract LocalDateTime readLocalDateTime12();

    public abstract LocalDateTime readLocalDateTime14();

    public abstract LocalDateTime readLocalDateTime16();

    public abstract LocalDateTime readLocalDateTime17();

    public abstract LocalDateTime readLocalDateTime18();

    public abstract LocalDateTime readLocalDateTime19();

    public abstract LocalDateTime readLocalDateTime20();

    public abstract LocalDateTime readLocalDateTimeX(int i);

    public abstract long readMillis19();

    public abstract void readNull();

    public abstract Date readNullOrNewDate();

    public abstract void readNumber0();

    public abstract String readReference();

    public abstract String readString();

    public abstract UUID readUUID();

    public abstract long readValueHashCode();

    public abstract ZonedDateTime readZonedDateTimeX(int i);

    public abstract void skipComment();

    public abstract void skipValue();

    public final char current() {
        return this.f4403ch;
    }

    public boolean isEnd() {
        return this.f4403ch == 26;
    }

    public boolean isInt() {
        char c = this.f4403ch;
        return c == '-' || c == '+' || (c >= '0' && c <= '9');
    }

    public JSONReader(Context context, boolean z) {
        this.context = context;
        this.jsonb = z;
    }

    public final Context getContext() {
        return this.context;
    }

    public final void errorOnNoneSerializable(Class cls) {
        if ((this.context.features & Feature.ErrorOnNoneSerializable.mask) == 0 || Serializable.class.isAssignableFrom(cls)) {
            return;
        }
        throw new JSONException("not support none-Serializable, class " + cls.getName());
    }

    public final boolean isEnabled(Feature feature) {
        return (this.context.features & feature.mask) != 0;
    }

    public final Locale getLocale() {
        return this.context.getLocale();
    }

    public final ZoneId getZoneId() {
        return this.context.getZoneId();
    }

    public final long features(long j) {
        return j | this.context.features;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleResolveTasks(Object obj) {
        if (this.resolveTasks == null) {
            return;
        }
        Object objEval = null;
        for (int i = 0; i < this.resolveTasks.size(); i++) {
            ResolveTask resolveTask = this.resolveTasks.get(i);
            JSONPath jSONPath = resolveTask.reference;
            FieldReader fieldReader = resolveTask.fieldReader;
            if (!jSONPath.previous) {
                Context context = this.context;
                jSONPath.readerContext = context;
                if ((context.features & Feature.FieldBased.mask) != 0) {
                    JSONWriter.Context contextCreateWriteContext = JSONFactory.createWriteContext();
                    contextCreateWriteContext.features |= JSONWriter.Feature.FieldBased.mask;
                    jSONPath.writerContext = contextCreateWriteContext;
                }
                objEval = jSONPath.eval(obj);
            }
            Object obj2 = resolveTask.name;
            Object obj3 = resolveTask.object;
            if (obj2 != null) {
                if (obj3 instanceof Map) {
                    Map map = (Map) obj3;
                    if (obj2 instanceof ReferenceKey) {
                        if (map instanceof LinkedHashMap) {
                            int size = map.size();
                            if (size != 0) {
                                Object[] objArr = new Object[size];
                                Object[] objArr2 = new Object[size];
                                int i2 = 0;
                                for (Map.Entry entry : map.entrySet()) {
                                    Object key = entry.getKey();
                                    if (obj2 == key) {
                                        objArr[i2] = objEval;
                                    } else {
                                        objArr[i2] = key;
                                    }
                                    objArr2[i2] = entry.getValue();
                                    i2++;
                                }
                                map.clear();
                                for (int i3 = 0; i3 < size; i3++) {
                                    map.put(objArr[i3], objArr2[i3]);
                                }
                            }
                        } else {
                            map.put(objEval, map.remove(obj2));
                        }
                    } else {
                        map.put(obj2, objEval);
                    }
                } else if (obj2 instanceof Integer) {
                    if (obj3 instanceof List) {
                        int iIntValue = ((Integer) obj2).intValue();
                        List list = (List) obj3;
                        if (iIntValue == list.size()) {
                            list.add(objEval);
                        } else if (iIntValue < list.size() && list.get(iIntValue) == null) {
                            list.set(iIntValue, objEval);
                        } else {
                            list.add(iIntValue, objEval);
                        }
                    } else if (obj3 instanceof Object[]) {
                        ((Object[]) obj3)[((Integer) obj2).intValue()] = objEval;
                    } else if (obj3 instanceof Collection) {
                        ((Collection) obj3).add(objEval);
                    }
                }
            } else {
                fieldReader.accept(obj3, objEval);
            }
        }
    }

    public final ObjectReader getObjectReader(Type type) {
        Context context = this.context;
        return context.provider.getObjectReader(type, (context.features & Feature.FieldBased.mask) != 0);
    }

    public final boolean isSupportSmartMatch() {
        return (this.context.features & Feature.SupportSmartMatch.mask) != 0;
    }

    public final boolean isInitStringFieldAsEmpty() {
        return (this.context.features & Feature.InitStringFieldAsEmpty.mask) != 0;
    }

    public final boolean isSupportSmartMatch(long j) {
        return ((j | this.context.features) & Feature.SupportSmartMatch.mask) != 0;
    }

    public final boolean isSupportBeanArray() {
        return (this.context.features & Feature.SupportArrayToBean.mask) != 0;
    }

    public final boolean isSupportBeanArray(long j) {
        return ((j | this.context.features) & Feature.SupportArrayToBean.mask) != 0;
    }

    public final boolean isSupportAutoType(long j) {
        return ((j | this.context.features) & Feature.SupportAutoType.mask) != 0;
    }

    public final char char1(int i) {
        if (i != 34 && i != 35 && i != 64) {
            if (i == 70) {
                return '\f';
            }
            if (i != 95) {
                if (i == 98) {
                    return '\b';
                }
                if (i == 102) {
                    return '\f';
                }
                if (i == 110) {
                    return '\n';
                }
                if (i == 114) {
                    return '\r';
                }
                if (i == 116) {
                    return '\t';
                }
                if (i == 118) {
                    return (char) 11;
                }
                switch (i) {
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                        break;
                    default:
                        switch (i) {
                            case 46:
                            case 47:
                                break;
                            case 48:
                                return (char) 0;
                            case 49:
                                return (char) 1;
                            case 50:
                                return (char) 2;
                            case 51:
                                return (char) 3;
                            case 52:
                                return (char) 4;
                            case 53:
                                return (char) 5;
                            case 54:
                                return (char) 6;
                            case 55:
                                return (char) 7;
                            default:
                                switch (i) {
                                    case 91:
                                    case 92:
                                    case 93:
                                        break;
                                    default:
                                        throw new JSONException(info("unclosed.str '\\" + ((char) i)));
                                }
                                break;
                        }
                        break;
                }
            }
        }
        return (char) i;
    }

    public static char char2(int i, int i2) {
        int[] iArr = JSONFactory.DIGITS2;
        return (char) ((iArr[i] << 4) + iArr[i2]);
    }

    public static char char4(int i, int i2, int i3, int i4) {
        int[] iArr = JSONFactory.DIGITS2;
        return (char) ((iArr[i] << 12) + (iArr[i2] << 8) + (iArr[i3] << 4) + iArr[i4]);
    }

    public int startArray() {
        if (nextIfArrayStart()) {
            return Integer.MAX_VALUE;
        }
        throw new JSONException(info("illegal input, expect '[', but " + this.f4403ch));
    }

    public final void addResolveTask(FieldReader fieldReader, Object obj, JSONPath jSONPath) {
        if (this.resolveTasks == null) {
            this.resolveTasks = new ArrayList();
        }
        this.resolveTasks.add(new ResolveTask(fieldReader, obj, fieldReader.fieldName, jSONPath));
    }

    public final void addResolveTask(Map map, Object obj, JSONPath jSONPath) {
        if (this.resolveTasks == null) {
            this.resolveTasks = new ArrayList();
        }
        if (map instanceof LinkedHashMap) {
            map.put(obj, null);
        }
        this.resolveTasks.add(new ResolveTask(null, map, obj, jSONPath));
    }

    public final void addResolveTask(Collection collection, int i, JSONPath jSONPath) {
        if (this.resolveTasks == null) {
            this.resolveTasks = new ArrayList();
        }
        this.resolveTasks.add(new ResolveTask(null, collection, Integer.valueOf(i), jSONPath));
    }

    public final void addResolveTask(Object[] objArr, int i, JSONPath jSONPath) {
        if (this.resolveTasks == null) {
            this.resolveTasks = new ArrayList();
        }
        this.resolveTasks.add(new ResolveTask(null, objArr, Integer.valueOf(i), jSONPath));
    }

    public boolean isObject() {
        return this.f4403ch == '{';
    }

    public boolean isNumber() {
        char c = this.f4403ch;
        if (c == '+' || c == '-') {
            return true;
        }
        switch (c) {
            case '0':
            case '1':
            case '2':
            case '3':
            case '4':
            case '5':
            case '6':
            case '7':
            case '8':
            case '9':
                return true;
            default:
                return false;
        }
    }

    public boolean isString() {
        char c = this.f4403ch;
        return c == '\"' || c == '\'';
    }

    public final int getOffset() {
        return this.offset;
    }

    public long readTypeHashCode() {
        return readValueHashCode();
    }

    public final void setTypeRedirect(boolean z) {
        this.typeRedirect = z;
    }

    public final boolean isTypeRedirect() {
        return this.typeRedirect;
    }

    public final String readFieldNameUnquote() {
        readFieldNameHashCodeUnquote();
        return getFieldName();
    }

    public byte[] readBinary() {
        if (this.f4403ch == 'x') {
            return readHex();
        }
        if (isString()) {
            String string = readString();
            if (string.isEmpty()) {
                return null;
            }
            if ((this.context.features & Feature.Base64StringAsByteArray.mask) != 0) {
                return IOUtils.decodeBase64(string);
            }
            throw new JSONException(info("not support input " + string));
        }
        if (nextIfArrayStart()) {
            byte[] bArrCopyOf = new byte[64];
            int i = 0;
            while (this.f4403ch != ']') {
                if (i == bArrCopyOf.length) {
                    int length = bArrCopyOf.length;
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, length + (length >> 1));
                }
                bArrCopyOf[i] = (byte) readInt32Value();
                i++;
            }
            next();
            nextIfComma();
            return Arrays.copyOf(bArrCopyOf, i);
        }
        throw new JSONException(info("not support read binary"));
    }

    public boolean nextIfMatch(byte b) {
        throw new JSONException("UnsupportedOperation");
    }

    public boolean nextIfMatchTypedAny() {
        throw new JSONException("UnsupportedOperation");
    }

    public final int getInt32Value() {
        int i;
        switch (this.valueType) {
            case 1:
            case 9:
            case 10:
                if (this.mag1 == 0 && this.mag2 == 0 && (i = this.mag3) != Integer.MIN_VALUE) {
                    return this.negative ? -i : i;
                }
                Number number = getNumber();
                if (number instanceof Long) {
                    long jLongValue = number.longValue();
                    if (jLongValue >= -2147483648L && jLongValue <= 2147483647L) {
                        return (int) jLongValue;
                    }
                    throw new JSONException(info("integer overflow " + jLongValue));
                }
                if (number instanceof BigInteger) {
                    try {
                        return ((BigInteger) number).intValueExact();
                    } catch (ArithmeticException unused) {
                        throw numberError();
                    }
                }
                return number.intValue();
            case 2:
                return getNumber().intValue();
            case 3:
                return toInt32(this.stringValue);
            case 4:
                return this.boolValue ? 1 : 0;
            case 5:
                if ((this.context.features & Feature.ErrorOnNullForPrimitives.mask) == 0) {
                    return 0;
                }
                throw new JSONException(info("int value not support input null"));
            case 6:
                Number number2 = toNumber((Map) this.complex);
                if (number2 != null) {
                    return number2.intValue();
                }
                return 0;
            case 7:
                return toInt((List) this.complex);
            case 8:
                try {
                    return getBigDecimal().intValueExact();
                } catch (ArithmeticException unused2) {
                    throw numberError();
                }
            case 11:
            case 12:
            case 13:
                return getNumber().intValue();
            default:
                throw new JSONException("TODO : " + ((int) this.valueType));
        }
    }

    public final long getInt64Value() {
        int i;
        switch (this.valueType) {
            case 1:
            case 9:
            case 10:
                if (this.mag1 == 0 && this.mag2 == 0 && (i = this.mag3) != Integer.MIN_VALUE) {
                    if (this.negative) {
                        i = -i;
                    }
                    return i;
                }
                Number number = getNumber();
                if (number instanceof BigInteger) {
                    try {
                        return ((BigInteger) number).longValueExact();
                    } catch (ArithmeticException unused) {
                        throw numberError();
                    }
                }
                return number.longValue();
            case 2:
                return getNumber().longValue();
            case 3:
                return toInt64(this.stringValue);
            case 4:
                return this.boolValue ? 1L : 0L;
            case 5:
                if ((this.context.features & Feature.ErrorOnNullForPrimitives.mask) == 0) {
                    return 0L;
                }
                throw new JSONException(info("long value not support input null"));
            case 6:
                return toLong((Map) this.complex);
            case 7:
                return toInt((List) this.complex);
            case 8:
                try {
                    return getBigDecimal().longValueExact();
                } catch (ArithmeticException unused2) {
                    throw numberError();
                }
            case 11:
            case 12:
            case 13:
                return getNumber().longValue();
            default:
                throw new JSONException("TODO : " + ((int) this.valueType));
        }
    }

    public long[] readInt64ValueArray() {
        if (nextIfNull()) {
            return null;
        }
        if (nextIfArrayStart()) {
            long[] jArrCopyOf = new long[8];
            int i = 0;
            while (!nextIfArrayEnd()) {
                if (isEnd()) {
                    throw new JSONException(info("input end"));
                }
                if (i == jArrCopyOf.length) {
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, jArrCopyOf.length << 1);
                }
                jArrCopyOf[i] = readInt64Value();
                i++;
            }
            nextIfComma();
            return i == jArrCopyOf.length ? jArrCopyOf : Arrays.copyOf(jArrCopyOf, i);
        }
        if (isString()) {
            String string = readString();
            if (string.isEmpty()) {
                return null;
            }
            throw new JSONException(info("not support input " + string));
        }
        throw new JSONException(info("TODO"));
    }

    public final Float readFloat() {
        if (nextIfNull()) {
            return null;
        }
        this.wasNull = false;
        float floatValue = readFloatValue();
        if (this.wasNull) {
            return null;
        }
        return Float.valueOf(floatValue);
    }

    public final Double readDouble() {
        if (nextIfNull()) {
            return null;
        }
        this.wasNull = false;
        double doubleValue = readDoubleValue();
        if (this.wasNull) {
            return null;
        }
        return Double.valueOf(doubleValue);
    }

    public Number readNumber() {
        readNumber0();
        return getNumber();
    }

    public BigInteger readBigInteger() {
        readNumber0();
        return getBigInteger();
    }

    public LocalDateTime readLocalDateTime() {
        if (isInt()) {
            return ZonedDateTime.ofInstant(Instant.ofEpochMilli(readInt64Value()), this.context.getZoneId()).dateTime;
        }
        Context context = this.context;
        if (context.dateFormat == null || context.formatyyyyMMddhhmmss19 || context.formatyyyyMMddhhmmssT19 || context.formatyyyyMMdd8 || context.formatISO8601) {
            int stringLength = getStringLength();
            switch (stringLength) {
                case 8:
                    LocalDate localDate8 = readLocalDate8();
                    if (localDate8 == null) {
                        return null;
                    }
                    return LocalDateTime.m1928of(localDate8, LocalTime.MIN);
                case 9:
                    LocalDate localDate9 = readLocalDate9();
                    if (localDate9 == null) {
                        return null;
                    }
                    return LocalDateTime.m1928of(localDate9, LocalTime.MIN);
                case 10:
                    LocalDate localDate10 = readLocalDate10();
                    if (localDate10 == null) {
                        return null;
                    }
                    return LocalDateTime.m1928of(localDate10, LocalTime.MIN);
                case 11:
                    LocalDate localDate11 = readLocalDate11();
                    if (localDate11 == null) {
                        return null;
                    }
                    return LocalDateTime.m1928of(localDate11, LocalTime.MIN);
                case 16:
                    return readLocalDateTime16();
                case 17:
                    LocalDateTime localDateTime17 = readLocalDateTime17();
                    if (localDateTime17 != null) {
                        return localDateTime17;
                    }
                    break;
                case 18:
                    LocalDateTime localDateTime18 = readLocalDateTime18();
                    if (localDateTime18 != null) {
                        return localDateTime18;
                    }
                    break;
                case 19:
                    LocalDateTime localDateTime19 = readLocalDateTime19();
                    if (localDateTime19 != null) {
                        return localDateTime19;
                    }
                    break;
                case 20:
                    LocalDateTime localDateTime20 = readLocalDateTime20();
                    if (localDateTime20 != null) {
                        return localDateTime20;
                    }
                    ZonedDateTime zonedDateTimeX = readZonedDateTimeX(stringLength);
                    if (zonedDateTimeX != null) {
                        return zonedDateTimeX.dateTime;
                    }
                    break;
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                    LocalDateTime localDateTimeX = readLocalDateTimeX(stringLength);
                    if (localDateTimeX != null) {
                        return localDateTimeX;
                    }
                    ZonedDateTime zonedDateTimeX2 = readZonedDateTimeX(stringLength);
                    if (zonedDateTimeX2 != null) {
                        ZoneId zoneId = this.context.getZoneId();
                        if (!zonedDateTimeX2.zone.equals(zoneId)) {
                            return ZonedDateTime.ofInstant(zonedDateTimeX2.toInstant(), zoneId).dateTime;
                        }
                        return zonedDateTimeX2.dateTime;
                    }
                    break;
            }
        }
        String string = readString();
        if (string.isEmpty() || "null".equals(string)) {
            this.wasNull = true;
            return null;
        }
        DateTimeFormatter dateFormatter = this.context.getDateFormatter();
        if (dateFormatter != null) {
            if (!this.context.formatHasHour) {
                return LocalDateTime.m1928of(dateFormatter.parseLocalDate(string), LocalTime.MIN);
            }
            return dateFormatter.parseLocalDateTime(string);
        }
        if (IOUtils.isNumber(string)) {
            long j = Long.parseLong(string);
            if (this.context.formatUnixTime) {
                j *= 1000;
            }
            return LocalDateTime.ofInstant(Instant.ofEpochMilli(j), this.context.getZoneId());
        }
        if (string.startsWith("/Date(", 0) && string.endsWith(")/")) {
            String strSubstring = string.substring(6, string.length() - 2);
            int iIndexOf = strSubstring.indexOf(43);
            if (iIndexOf == -1) {
                iIndexOf = strSubstring.indexOf(45);
            }
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
            return LocalDateTime.ofInstant(Instant.ofEpochMilli(Long.parseLong(strSubstring)), this.context.getZoneId());
        }
        if (string.equals("0000-00-00 00:00:00")) {
            this.wasNull = true;
            return null;
        }
        throw new JSONException(info("read LocalDateTime error " + string));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ZonedDateTime readZonedDateTime() {
        LocalDateTime localDateTimeM1928of;
        if (isInt()) {
            long int64Value = readInt64Value();
            if (this.context.formatUnixTime) {
                int64Value *= 1000;
            }
            return ZonedDateTime.ofInstant(Instant.ofEpochMilli(int64Value), this.context.getZoneId());
        }
        if (isString()) {
            Context context = this.context;
            if (context.dateFormat == null || context.formatyyyyMMddhhmmss19 || context.formatyyyyMMddhhmmssT19 || context.formatyyyyMMdd8 || context.formatISO8601) {
                int stringLength = getStringLength();
                switch (stringLength) {
                    case 8:
                        LocalDate localDate8 = readLocalDate8();
                        localDateTimeM1928of = localDate8 == null ? null : LocalDateTime.m1928of(localDate8, LocalTime.MIN);
                        if (localDateTimeM1928of != null) {
                            return ZonedDateTime.ofLocal(localDateTimeM1928of, this.context.getZoneId());
                        }
                        break;
                    case 9:
                        LocalDate localDate9 = readLocalDate9();
                        if (localDate9 != null) {
                            localDateTimeM1928of = LocalDateTime.m1928of(localDate9, LocalTime.MIN);
                        }
                        if (localDateTimeM1928of != null) {
                        }
                        break;
                    case 10:
                        LocalDate localDate10 = readLocalDate10();
                        if (localDate10 != null) {
                            localDateTimeM1928of = LocalDateTime.m1928of(localDate10, LocalTime.MIN);
                        }
                        if (localDateTimeM1928of != null) {
                        }
                        break;
                    case 11:
                        localDateTimeM1928of = LocalDateTime.m1928of(readLocalDate11(), LocalTime.MIN);
                        if (localDateTimeM1928of != null) {
                        }
                        break;
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    default:
                        ZonedDateTime zonedDateTimeX = readZonedDateTimeX(stringLength);
                        if (zonedDateTimeX != null) {
                            return zonedDateTimeX;
                        }
                        if (localDateTimeM1928of != null) {
                        }
                        break;
                    case 16:
                        localDateTimeM1928of = readLocalDateTime16();
                        if (localDateTimeM1928of != null) {
                        }
                        break;
                    case 17:
                        localDateTimeM1928of = readLocalDateTime17();
                        if (localDateTimeM1928of != null) {
                        }
                        break;
                    case 18:
                        localDateTimeM1928of = readLocalDateTime18();
                        if (localDateTimeM1928of != null) {
                        }
                        break;
                    case 19:
                        localDateTimeM1928of = readLocalDateTime19();
                        if (localDateTimeM1928of != null) {
                        }
                        break;
                    case 20:
                        localDateTimeM1928of = readLocalDateTime20();
                        if (localDateTimeM1928of != null) {
                        }
                        break;
                }
            }
            String string = readString();
            if (string.isEmpty() || "null".equals(string)) {
                return null;
            }
            DateTimeFormatter dateFormatter = this.context.getDateFormatter();
            if (dateFormatter != null) {
                if (!this.context.formatHasHour) {
                    return ZonedDateTime.m1933of(dateFormatter.parseLocalDate(string), LocalTime.MIN, this.context.getZoneId());
                }
                return ZonedDateTime.m1934of(dateFormatter.parseLocalDateTime(string), this.context.getZoneId());
            }
            if (IOUtils.isNumber(string)) {
                long j = Long.parseLong(string);
                if (this.context.formatUnixTime) {
                    j *= 1000;
                }
                return ZonedDateTime.ofInstant(Instant.ofEpochMilli(j), this.context.getZoneId());
            }
            return DateUtils.parseZonedDateTime(string);
        }
        throw new JSONException("TODO : " + this.f4403ch);
    }

    public final long readMillisFromString() {
        LocalDateTime localDateTimeM1928of;
        ZonedDateTime zonedDateTime;
        long j;
        int i;
        this.wasNull = false;
        Context context = this.context;
        String str = context.dateFormat;
        if (str == null || context.formatyyyyMMddhhmmss19 || context.formatyyyyMMddhhmmssT19 || context.formatyyyyMMdd8 || context.formatISO8601) {
            int stringLength = getStringLength();
            switch (stringLength) {
                case 8:
                    LocalDate localDate8 = readLocalDate8();
                    if (localDate8 == null) {
                        throw new JSONException("TODO : " + readString());
                    }
                    localDateTimeM1928of = LocalDateTime.m1928of(localDate8, LocalTime.MIN);
                    break;
                    break;
                case 9:
                    LocalDate localDate9 = readLocalDate9();
                    localDateTimeM1928of = localDate9 == null ? null : LocalDateTime.m1928of(localDate9, LocalTime.MIN);
                    break;
                case 10:
                    LocalDate localDate10 = readLocalDate10();
                    if (localDate10 == null) {
                        String string = readString();
                        if ("0000-00-00".equals(string)) {
                            this.wasNull = true;
                            return 0L;
                        }
                        if (!IOUtils.isNumber(string)) {
                            throw new JSONException("TODO : " + string);
                        }
                        return Long.parseLong(string);
                    }
                    localDateTimeM1928of = LocalDateTime.m1928of(localDate10, LocalTime.MIN);
                    break;
                    break;
                case 11:
                    LocalDate localDate11 = readLocalDate11();
                    localDateTimeM1928of = localDate11 == null ? null : LocalDateTime.m1928of(localDate11, LocalTime.MIN);
                    break;
                case 12:
                    localDateTimeM1928of = readLocalDateTime12();
                    break;
                case 13:
                case 15:
                default:
                    localDateTimeM1928of = null;
                    break;
                case 14:
                    localDateTimeM1928of = readLocalDateTime14();
                    break;
                case 16:
                    localDateTimeM1928of = readLocalDateTime16();
                    break;
                case 17:
                    localDateTimeM1928of = readLocalDateTime17();
                    break;
                case 18:
                    localDateTimeM1928of = readLocalDateTime18();
                    break;
                case 19:
                    long millis19 = readMillis19();
                    if (millis19 != 0 || !this.wasNull) {
                        return millis19;
                    }
                    localDateTimeM1928of = readLocalDateTime19();
                    break;
                    break;
                case 20:
                    localDateTimeM1928of = readLocalDateTime20();
                    break;
            }
            if (localDateTimeM1928of != null) {
                zonedDateTime = ZonedDateTime.ofLocal(localDateTimeM1928of, this.context.getZoneId());
            } else if (stringLength >= 20) {
                ZonedDateTime zonedDateTimeX = readZonedDateTimeX(stringLength);
                zonedDateTime = (zonedDateTimeX != null || stringLength < 32 || stringLength > 35) ? zonedDateTimeX : DateUtils.parseZonedDateTime(readString(), null);
            } else {
                zonedDateTime = null;
            }
            if (zonedDateTime != null) {
                long epochSecond = zonedDateTime.toEpochSecond();
                int i2 = zonedDateTime.dateTime.time.nano;
                if (epochSecond < 0 && i2 > 0) {
                    j = (epochSecond + 1) * 1000;
                    i = (i2 / 1000000) - 1000;
                } else {
                    j = epochSecond * 1000;
                    i = i2 / 1000000;
                }
                return j + ((long) i);
            }
        }
        String string2 = readString();
        if (string2.isEmpty() || "null".equals(string2)) {
            this.wasNull = true;
            return 0L;
        }
        Context context2 = this.context;
        if (context2.formatMillis || context2.formatUnixTime) {
            long j2 = Long.parseLong(string2);
            return this.context.formatUnixTime ? j2 * 1000 : j2;
        }
        if (str != null && !str.isEmpty()) {
            if ("yyyy-MM-dd HH:mm:ss".equals(str)) {
                if ((string2.length() < 4 || string2.charAt(4) != '-') && IOUtils.isNumber(string2)) {
                    return Long.parseLong(string2);
                }
                return DateUtils.parseMillis19(string2, null);
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
            try {
                return simpleDateFormat.parse(string2).getTime();
            } catch (ParseException unused) {
                throw new JSONException("parse date error, " + string2 + ", expect format " + simpleDateFormat.toPattern());
            }
        }
        if ("0000-00-00T00:00:00".equals(string2) || "0001-01-01T00:00:00+08:00".equals(string2)) {
            return 0L;
        }
        if (string2.startsWith("/Date(", 0) && string2.endsWith(")/")) {
            String strSubstring = string2.substring(6, string2.length() - 2);
            int iIndexOf = strSubstring.indexOf(43);
            if (iIndexOf == -1) {
                iIndexOf = strSubstring.indexOf(45);
            }
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
            return Long.parseLong(strSubstring);
        }
        if (IOUtils.isNumber(string2)) {
            return Long.parseLong(string2);
        }
        throw new JSONException(info("format " + str + " not support, input " + string2));
    }

    public Date readDate() {
        Context context = this.context;
        if ((context.formatMillis || context.formatUnixTime || context.dateFormat == null) && isInt()) {
            long int64Value = readInt64Value();
            if (this.context.formatUnixTime) {
                int64Value *= 1000;
            }
            return new Date(int64Value);
        }
        String string = readString();
        Context context2 = this.context;
        return DateUtils.parseDate(string, context2.dateFormat, context2.getZoneId());
    }

    public Calendar readCalendar() {
        Date date = readDate();
        if (date == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance(this.context.getTimeZone());
        calendar.setTime(date);
        return calendar;
    }

    public String[] readStringArray() {
        String[] strArr = null;
        if (this.f4403ch == 'n' && nextIfNull()) {
            return null;
        }
        if (nextIfArrayStart()) {
            int i = 0;
            while (!nextIfArrayEnd()) {
                if (isEnd()) {
                    throw new JSONException(info("input end"));
                }
                if (strArr == null) {
                    strArr = new String[16];
                } else if (i == strArr.length) {
                    strArr = (String[]) Arrays.copyOf(strArr, strArr.length << 1);
                }
                strArr[i] = readString();
                i++;
            }
            if (strArr == null) {
                strArr = new String[0];
            }
            nextIfComma();
            return strArr.length == i ? strArr : (String[]) Arrays.copyOf(strArr, i);
        }
        char c = this.f4403ch;
        if (c == '\"' || c == '\'') {
            String string = readString();
            if (string.isEmpty()) {
                return null;
            }
            throw new JSONException(info("not support input " + string));
        }
        throw new JSONException(info("not support input"));
    }

    public char readCharValue() {
        String string = readString();
        if (string == null || string.isEmpty()) {
            this.wasNull = true;
            return (char) 0;
        }
        return string.charAt(0);
    }

    public boolean wasNull() {
        return this.wasNull;
    }

    public <T> T read(Type type) {
        Context context = this.context;
        return (T) context.provider.getObjectReader(type, (context.features & Feature.FieldBased.mask) != 0).readObject(this, null, null, 0L);
    }

    public final void read(List list) {
        if (!nextIfArrayStart()) {
            throw new JSONException("illegal input, offset " + this.offset + ", char " + this.f4403ch);
        }
        int i = this.level + 1;
        this.level = i;
        if (i >= this.context.maxLevel) {
            throw new JSONException("level too large : " + this.level);
        }
        while (!nextIfArrayEnd()) {
            list.add(ObjectReaderImplObject.INSTANCE.readObject(this, null, null, 0L));
            nextIfComma();
        }
        this.level--;
        nextIfComma();
    }

    public final void read(Collection collection) {
        if (!nextIfArrayStart()) {
            throw new JSONException("illegal input, offset " + this.offset + ", char " + this.f4403ch);
        }
        int i = this.level + 1;
        this.level = i;
        if (i >= this.context.maxLevel) {
            throw new JSONException("level too large : " + this.level);
        }
        while (!nextIfArrayEnd()) {
            collection.add(readAny());
            nextIfComma();
        }
        this.level--;
        nextIfComma();
    }

    public final void readObject(Object obj, Feature... featureArr) {
        long j = 0;
        for (Feature feature : featureArr) {
            j |= feature.mask;
        }
        readObject(obj, j);
    }

    public final void readObject(Object obj, long j) {
        if (obj == null) {
            throw new JSONException("object is null");
        }
        Class<?> cls = obj.getClass();
        Context context = this.context;
        ObjectReader objectReader = context.provider.getObjectReader(cls, ((context.features | j) & Feature.FieldBased.mask) != 0);
        if (objectReader instanceof ObjectReaderBean) {
            ((ObjectReaderBean) objectReader).readObject(this, obj, j);
        } else {
            if (obj instanceof Map) {
                read((Map) obj, j);
                return;
            }
            throw new JSONException("read object not support");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void read(Map map, long j) {
        boolean z;
        boolean z2;
        Object fieldName;
        Object obj;
        Object string;
        Object objPut;
        boolean zNextIfObjectStart = nextIfObjectStart();
        boolean z3 = false;
        if (zNextIfObjectStart) {
            z = false;
        } else {
            boolean zIsTypeRedirect = isTypeRedirect();
            if (zIsTypeRedirect) {
                setTypeRedirect(false);
                z = zIsTypeRedirect;
            } else {
                if (isString() && readString().isEmpty()) {
                    return;
                }
                throw new JSONException("illegal input， offset " + this.offset + ", char " + this.f4403ch);
            }
        }
        long j2 = j | this.context.features;
        int i = 0;
        while (true) {
            if (this.f4403ch == '/') {
                skipComment();
            }
            if (!nextIfObjectEnd()) {
                if (i != 0 && !this.comma) {
                    throw new JSONException(info());
                }
                if (zNextIfObjectStart || z) {
                    char c = this.f4403ch;
                    z2 = zNextIfObjectStart;
                    fieldName = (c < '1' || c > '9') ? readFieldName() : null;
                } else {
                    fieldName = getFieldName();
                    z2 = true;
                }
                if (fieldName == null) {
                    if (isNumber()) {
                        fieldName = readNumber();
                        if ((Feature.NonStringKeyAsString.mask & j2) != 0) {
                            fieldName = fieldName.toString();
                        }
                        if (this.comma) {
                            throw new JSONException(info("syntax error, illegal key-value"));
                        }
                    } else if ((Feature.AllowUnQuotedFieldNames.mask & j2) != 0) {
                        fieldName = readFieldNameUnquote();
                    } else {
                        throw new JSONException(info("not allow unquoted fieldName"));
                    }
                    if (this.f4403ch == ':') {
                        next();
                    }
                }
                Object obj2 = fieldName;
                this.comma = z3;
                char c2 = this.f4403ch;
                switch (c2) {
                    case '\"':
                    case '\'':
                        obj = obj2;
                        string = readString();
                        if ((string == null || (Feature.IgnoreNullPropertyValue.mask & j2) == 0) && (objPut = map.put(obj, string)) != null && (Feature.DuplicateKeyValueAsArray.mask & j2) != 0) {
                            if (objPut instanceof Collection) {
                                ((Collection) objPut).add(string);
                                map.put(obj, objPut);
                            } else {
                                map.put(obj, JSONArray.m1891of(objPut, string));
                            }
                        }
                        i++;
                        zNextIfObjectStart = z2;
                        z3 = false;
                        break;
                    case '+':
                        obj = obj2;
                        string = readNumber();
                        if (string == null) {
                            if (objPut instanceof Collection) {
                            }
                        } else if (objPut instanceof Collection) {
                        }
                        i++;
                        zNextIfObjectStart = z2;
                        z3 = false;
                        break;
                    case 'I':
                        obj = obj2;
                        if (!nextIfInfinity()) {
                            throw new JSONException("FASTJSON2.0.47error, offset " + this.offset + ", char " + this.f4403ch);
                        }
                        string = Double.valueOf(Double.POSITIVE_INFINITY);
                        if (string == null) {
                        }
                        i++;
                        zNextIfObjectStart = z2;
                        z3 = false;
                        break;
                        break;
                    case 'S':
                        obj = obj2;
                        if (!nextIfSet()) {
                            throw new JSONException("FASTJSON2.0.47error, offset " + this.offset + ", char " + this.f4403ch);
                        }
                        string = read((Class<Object>) HashSet.class);
                        if (string == null) {
                        }
                        i++;
                        zNextIfObjectStart = z2;
                        z3 = false;
                        break;
                        break;
                    case '[':
                        obj = obj2;
                        string = readArray();
                        if (string == null) {
                        }
                        i++;
                        zNextIfObjectStart = z2;
                        z3 = false;
                        break;
                    case 'f':
                    case SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT /* 116 */:
                        obj = obj2;
                        string = Boolean.valueOf(readBoolValue());
                        if (string == null) {
                        }
                        i++;
                        zNextIfObjectStart = z2;
                        z3 = false;
                        break;
                    case 'n':
                        obj = obj2;
                        string = readNullOrNewDate();
                        if (string == null) {
                        }
                        i++;
                        zNextIfObjectStart = z2;
                        z3 = false;
                        break;
                    case 'x':
                        obj = obj2;
                        string = readBinary();
                        if (string == null) {
                        }
                        i++;
                        zNextIfObjectStart = z2;
                        z3 = false;
                        break;
                    case SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE /* 123 */:
                        if (z) {
                            obj = obj2;
                            string = ObjectReaderImplObject.INSTANCE.readObject(this, null, obj2, j);
                        } else {
                            obj = obj2;
                            string = readObject();
                        }
                        if (string == null) {
                        }
                        i++;
                        zNextIfObjectStart = z2;
                        z3 = false;
                        break;
                    default:
                        switch (c2) {
                            case '-':
                            case '.':
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                break;
                            case '/':
                                skipComment();
                                continue;
                                i++;
                                zNextIfObjectStart = z2;
                                z3 = false;
                                break;
                            default:
                                throw new JSONException("FASTJSON2.0.47error, offset " + this.offset + ", char " + this.f4403ch);
                        }
                        if (string == null) {
                        }
                        i++;
                        zNextIfObjectStart = z2;
                        z3 = false;
                        break;
                }
            } else {
                nextIfComma();
                return;
            }
        }
    }

    public <T> T read(Class<T> cls) {
        Context context = this.context;
        return (T) context.provider.getObjectReader(cls, (context.features & Feature.FieldBased.mask) != 0).readObject(this, null, null, 0L);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map<String, Object> readObject() {
        Map jSONObject;
        Object string;
        nextIfObjectStart();
        int i = this.level + 1;
        this.level = i;
        Context context = this.context;
        if (i >= context.maxLevel) {
            throw new JSONException("level too large : " + this.level);
        }
        Supplier<Map> supplier = context.objectSupplier;
        if (supplier != null) {
            jSONObject = supplier.get();
        } else if ((context.features & Feature.UseNativeObject.mask) != 0) {
            jSONObject = new HashMap();
        } else {
            jSONObject = new JSONObject();
        }
        int i2 = 0;
        while (this.f4403ch != '}') {
            Object fieldName = readFieldName();
            if (fieldName == null) {
                char c = this.f4403ch;
                if (c == 26) {
                    throw new JSONException("input end");
                }
                if (c == '-' || (c >= '0' && c <= '9')) {
                    readNumber0();
                    fieldName = getNumber();
                } else {
                    fieldName = readFieldNameUnquote();
                }
                nextIfMatch(':');
            }
            if (i2 == 0 && (this.context.features & Feature.ErrorOnNotSupportAutoType.mask) != 0 && "@type".equals(fieldName)) {
                throw new JSONException("autoType not support : " + readString());
            }
            char c2 = this.f4403ch;
            switch (c2) {
                case '\"':
                case '\'':
                    string = readString();
                    if (string != null || (this.context.features & Feature.IgnoreNullPropertyValue.mask) == 0) {
                        jSONObject.put(fieldName, string);
                    }
                    i2++;
                    break;
                case '+':
                case '-':
                    readNumber0();
                    string = getNumber();
                    if (string != null) {
                        jSONObject.put(fieldName, string);
                    }
                    i2++;
                    break;
                case 'I':
                    if (nextIfInfinity()) {
                        string = Double.valueOf(Double.POSITIVE_INFINITY);
                        if (string != null) {
                        }
                        i2++;
                    } else {
                        throw new JSONException(info("illegal input " + this.f4403ch));
                    }
                    break;
                case 'S':
                    if (nextIfSet()) {
                        string = read((Class<Object>) Set.class);
                        if (string != null) {
                        }
                        i2++;
                    } else {
                        throw new JSONException(info("illegal input " + this.f4403ch));
                    }
                    break;
                case '[':
                    string = readArray();
                    if (string != null) {
                    }
                    i2++;
                    break;
                case 'f':
                case SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT /* 116 */:
                    string = Boolean.valueOf(readBoolValue());
                    if (string != null) {
                    }
                    i2++;
                    break;
                case 'n':
                    readNull();
                    string = null;
                    if (string != null) {
                    }
                    i2++;
                    break;
                case SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE /* 123 */:
                    string = readObject();
                    if (string != null) {
                    }
                    i2++;
                    break;
                default:
                    switch (c2) {
                        case '/':
                            skipComment();
                            continue;
                            i2++;
                            break;
                        case '0':
                        case '1':
                        case '2':
                        case '3':
                        case '4':
                        case '5':
                        case '6':
                        case '7':
                        case '8':
                        case '9':
                            break;
                        default:
                            throw new JSONException(info("illegal input " + this.f4403ch));
                    }
                    if (string != null) {
                    }
                    i2++;
                    break;
            }
        }
        next();
        boolean z = this.f4403ch == ',';
        this.comma = z;
        if (z) {
            next();
        }
        this.level--;
        return jSONObject;
    }

    public Boolean readBool() {
        if (nextIfNull()) {
            return null;
        }
        boolean boolValue = readBoolValue();
        if (boolValue || !this.wasNull) {
            return Boolean.valueOf(boolValue);
        }
        return null;
    }

    public Object readAny() {
        return read(Object.class);
    }

    public List readArray(Type type) {
        char c;
        if (nextIfNull()) {
            return null;
        }
        if (!nextIfArrayStart()) {
            throw new JSONException(info("syntax error : " + this.f4403ch));
        }
        Context context = this.context;
        ObjectReader objectReader = context.provider.getObjectReader(type, (context.features & Feature.FieldBased.mask) != 0);
        ArrayList arrayList = new ArrayList();
        while (!nextIfArrayEnd()) {
            int i = this.offset;
            Object object = objectReader.readObject(this, null, null, 0L);
            if (i != this.offset && (c = this.f4403ch) != '}' && c != 26) {
                arrayList.add(object);
            } else {
                throw new JSONException("illegal input : " + this.f4403ch + ", offset " + getOffset());
            }
        }
        boolean z = this.f4403ch == ',';
        this.comma = z;
        if (z) {
            next();
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List readArray() {
        Object string;
        List<Object> jSONArray;
        JSONArray jSONArray2;
        ArrayList arrayList;
        List<Object> list;
        next();
        int i = this.level + 1;
        this.level = i;
        if (i >= this.context.maxLevel) {
            throw new JSONException("level too large : " + this.level);
        }
        List<Object> list2 = null;
        Object obj = null;
        Object obj2 = null;
        int i2 = 0;
        while (true) {
            char c = this.f4403ch;
            if (c == '\"' || c == '\'') {
                string = readString();
            } else if (c == '+' || c == '-') {
                readNumber0();
                string = getNumber();
            } else if (c == '[') {
                string = readArray();
            } else {
                if (c == ']') {
                    next();
                    List<Object> list3 = list2;
                    if (list2 == null) {
                        Context context = this.context;
                        Supplier<List> supplier = context.arraySupplier;
                        if (supplier != null) {
                            list = supplier.get();
                        } else if (!context.isEnabled(Feature.UseNativeObject)) {
                            Supplier<List> supplier2 = this.context.arraySupplier;
                            if (supplier2 != null) {
                                list = supplier2.get();
                            } else if (i2 == 2) {
                                list = jSONArray2;
                                jSONArray2 = new JSONArray(2);
                            } else {
                                list = jSONArray2;
                                jSONArray2 = new JSONArray(1);
                            }
                        } else if (i2 == 2) {
                            list = arrayList;
                            arrayList = new ArrayList(2);
                        } else {
                            list = arrayList;
                            arrayList = new ArrayList(1);
                        }
                        List<Object> list4 = list;
                        list3 = list4;
                        if (i2 == 1) {
                            add(list4, 0, obj);
                            list3 = list4;
                        } else if (i2 == 2) {
                            add(list4, 0, obj);
                            add(list4, 1, obj2);
                            list3 = list4;
                        }
                    }
                    boolean z = this.f4403ch == ',';
                    this.comma = z;
                    if (z) {
                        next();
                    }
                    this.level--;
                    return list3;
                }
                if (c == 'f') {
                    string = Boolean.valueOf(readBoolValue());
                } else if (c == 'n') {
                    readNull();
                    string = null;
                } else if (c != 't') {
                    if (c == '{') {
                        Context context2 = this.context;
                        if (context2.autoTypeBeforeHandler != null || (context2.features & Feature.SupportAutoType.mask) != 0) {
                            string = ObjectReaderImplObject.INSTANCE.readObject(this, null, null, 0L);
                        } else if (isReference()) {
                            string = JSONPath.m1906of(readReference());
                        } else {
                            string = readObject();
                        }
                    } else {
                        switch (c) {
                            case '/':
                                skipComment();
                                break;
                        }
                    }
                }
            }
            if (i2 == 0) {
                obj = string;
            } else if (i2 == 1) {
                obj2 = string;
            } else if (i2 == 2) {
                Supplier<List> supplier3 = this.context.arraySupplier;
                if (supplier3 != null) {
                    jSONArray = supplier3.get();
                } else {
                    jSONArray = new JSONArray();
                }
                list2 = jSONArray;
                add(list2, 0, obj);
                add(list2, 1, obj2);
                add(list2, i2, string);
            } else {
                add(list2, i2, string);
            }
            i2++;
            list2 = list2;
        }
        throw new JSONException("TODO : " + this.f4403ch);
    }

    public final void add(List<Object> list, int i, Object obj) {
        if (obj instanceof JSONPath) {
            addResolveTask(list, i, (JSONPath) obj);
            list.add(null);
        } else {
            list.add(obj);
        }
    }

    public final BigInteger getBigInteger() {
        Number number = getNumber();
        if (number == null) {
            return null;
        }
        if (number instanceof BigInteger) {
            return (BigInteger) number;
        }
        return BigInteger.valueOf(number.longValue());
    }

    public final BigDecimal getBigDecimal() {
        int[] iArr;
        int i;
        int[] iArr2;
        int i2;
        BigDecimal bigDecimal = null;
        if (this.wasNull) {
            return null;
        }
        byte b = this.valueType;
        if (b == 1) {
            int i3 = this.mag1;
            if (i3 == 0 && this.mag2 == 0 && (i = this.mag3) >= 0) {
                return BigDecimal.valueOf(this.negative ? -i : i);
            }
            int i4 = this.mag0;
            if (i4 != 0) {
                iArr = new int[]{i4, i3, this.mag2, this.mag3};
            } else if (i3 == 0) {
                int i5 = this.mag3;
                long j = ((long) i5) & 4294967295L;
                int i6 = this.mag2;
                long j2 = 4294967295L & ((long) i6);
                if (j2 <= 2147483647L) {
                    long j3 = (j2 << 32) + j;
                    if (this.negative) {
                        j3 = -j3;
                    }
                    return BigDecimal.valueOf(j3);
                }
                iArr = new int[]{i6, i5};
            } else {
                iArr = new int[]{i3, this.mag2, this.mag3};
            }
            return new BigDecimal(BigIntegerCreator.BIG_INTEGER_CREATOR.apply(Integer.valueOf(this.negative ? -1 : 1), iArr));
        }
        if (b != 2) {
            if (b == 3) {
                try {
                    return TypeUtils.toBigDecimal(this.stringValue);
                } catch (NumberFormatException e) {
                    throw new JSONException(info("read decimal error, value " + this.stringValue), e);
                }
            }
            if (b == 4) {
                return this.boolValue ? BigDecimal.ONE : BigDecimal.ZERO;
            }
            if (b != 6) {
                if (b == 8) {
                    return TypeUtils.toBigDecimal(this.stringValue);
                }
                throw new JSONException("TODO : " + ((int) this.valueType));
            }
            JSONObject jSONObject = (JSONObject) this.complex;
            BigDecimal bigDecimal2 = jSONObject.getBigDecimal("value");
            if (bigDecimal2 == null) {
                bigDecimal2 = jSONObject.getBigDecimal("$numberDecimal");
            }
            if (bigDecimal2 != null) {
                return bigDecimal2;
            }
            throw new JSONException("TODO : " + ((int) this.valueType));
        }
        if (this.exponent == 0 && this.mag0 == 0 && this.mag1 == 0) {
            int i7 = this.mag2;
            if (i7 == 0 && (i2 = this.mag3) >= 0) {
                if (this.negative) {
                    i2 = -i2;
                }
                bigDecimal = BigDecimal.valueOf(i2, this.scale);
            } else {
                long j4 = ((long) this.mag3) & 4294967295L;
                long j5 = 4294967295L & ((long) i7);
                if (j5 <= 2147483647L) {
                    long j6 = (j5 << 32) + j4;
                    if (this.negative) {
                        j6 = -j6;
                    }
                    bigDecimal = BigDecimal.valueOf(j6, this.scale);
                }
            }
        }
        if (bigDecimal == null) {
            int i8 = this.mag0;
            if (i8 == 0) {
                int i9 = this.mag1;
                if (i9 == 0) {
                    int i10 = this.mag2;
                    if (i10 == 0) {
                        iArr2 = new int[]{this.mag3};
                    } else {
                        iArr2 = new int[]{i10, this.mag3};
                    }
                } else {
                    iArr2 = new int[]{i9, this.mag2, this.mag3};
                }
            } else {
                iArr2 = new int[]{i8, this.mag1, this.mag2, this.mag3};
            }
            bigDecimal = new BigDecimal(BigIntegerCreator.BIG_INTEGER_CREATOR.apply(Integer.valueOf(this.negative ? -1 : 1), iArr2), this.scale);
        }
        if (this.exponent == 0) {
            return bigDecimal;
        }
        return TypeUtils.toBigDecimal(Double.parseDouble(bigDecimal.toPlainString() + ExifInterface.LONGITUDE_EAST + ((int) this.exponent)));
    }

    public final Number getNumber() {
        int[] iArr;
        int i;
        int[] iArr2;
        long j;
        boolean z;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int[] iArr3;
        BigDecimal bigDecimalValueOf = null;
        if (this.wasNull) {
            return null;
        }
        byte b = this.valueType;
        switch (b) {
            case 1:
            case 11:
                int i5 = this.mag0;
                if (i5 == 0 && this.mag1 == 0 && this.mag2 == 0 && (i = this.mag3) != Integer.MIN_VALUE) {
                    if (this.negative) {
                        if (i < 0) {
                            return Long.valueOf(-(((long) i) & 4294967295L));
                        }
                        i = -i;
                    } else if (i < 0) {
                        return Long.valueOf(((long) i) & 4294967295L);
                    }
                    if (b == 11) {
                        return Long.valueOf(i);
                    }
                    return Integer.valueOf(i);
                }
                if (i5 == 0) {
                    int i6 = this.mag1;
                    if (i6 == 0) {
                        int i7 = this.mag3;
                        long j2 = ((long) i7) & 4294967295L;
                        int i8 = this.mag2;
                        long j3 = ((long) i8) & 4294967295L;
                        if (j3 <= 2147483647L) {
                            long j4 = (j3 << 32) + j2;
                            if (this.negative) {
                                j4 = -j4;
                            }
                            return Long.valueOf(j4);
                        }
                        iArr = new int[]{i8, i7};
                    } else {
                        iArr = new int[]{i6, this.mag2, this.mag3};
                    }
                } else {
                    iArr = new int[]{i5, this.mag1, this.mag2, this.mag3};
                }
                return BigIntegerCreator.BIG_INTEGER_CREATOR.apply(Integer.valueOf(this.negative ? -1 : 1), iArr);
            case 2:
                if (this.mag0 == 0 && this.mag1 == 0) {
                    int i9 = this.mag2;
                    if (i9 == 0 && (i2 = this.mag3) >= 0) {
                        if (this.negative) {
                            i2 = -i2;
                        }
                        if (this.exponent == 0) {
                            long j5 = this.context.features;
                            if ((Feature.UseBigDecimalForFloats.mask & j5) != 0) {
                                short s = this.scale;
                                switch (s) {
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                        return Float.valueOf((float) (((double) i2) / JSONFactory.DOUBLE_10_POW[s]));
                                }
                            }
                            if ((j5 & Feature.UseBigDecimalForDoubles.mask) != 0) {
                                if (i2 == 0) {
                                    return JSONFactory.DOUBLE_ZERO;
                                }
                                short s2 = this.scale;
                                switch (s2) {
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 13:
                                    case 14:
                                    case 15:
                                        return Double.valueOf(((double) i2) / JSONFactory.DOUBLE_10_POW[s2]);
                                }
                            }
                        }
                        bigDecimalValueOf = BigDecimal.valueOf(i2, this.scale);
                    } else {
                        long j6 = ((long) this.mag3) & 4294967295L;
                        long j7 = ((long) i9) & 4294967295L;
                        if (j7 <= 2147483647L) {
                            long j8 = (j7 << 32) + j6;
                            if (this.negative) {
                                j8 = -j8;
                            }
                            if (this.exponent == 0) {
                                long j9 = this.context.features;
                                if ((Feature.UseBigDecimalForFloats.mask & j9) != 0) {
                                    if (j8 < 0) {
                                        j8 = -j8;
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (this.doubleChars == null) {
                                        this.doubleChars = new char[20];
                                    }
                                    int iWriteInt64 = IOUtils.writeInt64(this.doubleChars, 0, j8);
                                    return Float.valueOf(TypeUtils.floatValue(z2, iWriteInt64 - this.scale, this.doubleChars, iWriteInt64));
                                }
                                if ((j9 & Feature.UseBigDecimalForDoubles.mask) != 0) {
                                    if (j8 < 0) {
                                        j = -j8;
                                        z = true;
                                    } else {
                                        j = j8;
                                        z = false;
                                    }
                                    if (j < 4503599627370496L) {
                                        short s3 = this.scale;
                                        if (s3 > 0) {
                                            double[] dArr = JSONFactory.DOUBLE_10_POW;
                                            if (s3 < dArr.length) {
                                                return Double.valueOf(j8 / dArr[s3]);
                                            }
                                        }
                                        if (s3 < 0) {
                                            double[] dArr2 = JSONFactory.DOUBLE_10_POW;
                                            if (s3 > (-dArr2.length)) {
                                                return Double.valueOf(j8 * dArr2[-s3]);
                                            }
                                        }
                                    }
                                    if (this.doubleChars == null) {
                                        this.doubleChars = new char[20];
                                    }
                                    int iWriteInt642 = IOUtils.writeInt64(this.doubleChars, 0, j);
                                    return Double.valueOf(TypeUtils.doubleValue(z, iWriteInt642 - this.scale, this.doubleChars, iWriteInt642));
                                }
                            }
                            bigDecimalValueOf = BigDecimal.valueOf(j8, this.scale);
                        }
                    }
                }
                if (bigDecimalValueOf == null) {
                    int i10 = this.mag0;
                    if (i10 == 0) {
                        int i11 = this.mag1;
                        if (i11 == 0) {
                            iArr2 = new int[]{this.mag2, this.mag3};
                        } else {
                            iArr2 = new int[]{i11, this.mag2, this.mag3};
                        }
                    } else {
                        iArr2 = new int[]{i10, this.mag1, this.mag2, this.mag3};
                    }
                    BigDecimal bigDecimal = new BigDecimal(BigIntegerCreator.BIG_INTEGER_CREATOR.apply(Integer.valueOf(this.negative ? -1 : 1), iArr2), this.scale - this.exponent);
                    if (this.exponent != 0) {
                        return Double.valueOf(bigDecimal.doubleValue());
                    }
                    bigDecimalValueOf = bigDecimal;
                }
                if (this.exponent != 0) {
                    return Double.valueOf(Double.parseDouble(bigDecimalValueOf.toPlainString() + ExifInterface.LONGITUDE_EAST + ((int) this.exponent)));
                }
                long j10 = this.context.features;
                if ((Feature.UseBigDecimalForFloats.mask & j10) != 0) {
                    return Float.valueOf(bigDecimalValueOf.floatValue());
                }
                return (j10 & Feature.UseBigDecimalForDoubles.mask) != 0 ? Double.valueOf(bigDecimalValueOf.doubleValue()) : bigDecimalValueOf;
            case 3:
                return Long.valueOf(toInt64(this.stringValue));
            case 4:
                return Integer.valueOf(this.boolValue ? 1 : 0);
            case 5:
                return null;
            case 6:
                return toNumber((Map) this.complex);
            case 7:
                return toNumber((List) this.complex);
            case 8:
                if (this.scale > 0) {
                    return TypeUtils.toBigDecimal(this.stringValue);
                }
                return new BigInteger(this.stringValue);
            case 9:
                if (this.mag0 == 0 && this.mag1 == 0 && this.mag2 == 0 && (i3 = this.mag3) >= 0) {
                    if (this.negative) {
                        i3 = -i3;
                    }
                    return Byte.valueOf((byte) i3);
                }
                throw new JSONException(info("shortValue overflow"));
            case 10:
                if (this.mag0 == 0 && this.mag1 == 0 && this.mag2 == 0 && (i4 = this.mag3) >= 0) {
                    if (this.negative) {
                        i4 = -i4;
                    }
                    return Short.valueOf((short) i4);
                }
                throw new JSONException(info("shortValue overflow"));
            case 12:
            case 13:
                int i12 = this.mag0;
                if (i12 == 0) {
                    int i13 = this.mag1;
                    if (i13 == 0) {
                        int i14 = this.mag2;
                        if (i14 == 0) {
                            iArr3 = new int[]{this.mag3};
                        } else {
                            iArr3 = new int[]{i14, this.mag3};
                        }
                    } else {
                        iArr3 = new int[]{i13, this.mag2, this.mag3};
                    }
                } else {
                    iArr3 = new int[]{i12, this.mag1, this.mag2, this.mag3};
                }
                BigDecimal bigDecimal2 = new BigDecimal(BigIntegerCreator.BIG_INTEGER_CREATOR.apply(Integer.valueOf(this.negative ? -1 : 1), iArr3), this.scale);
                if (this.valueType == 12) {
                    if (this.exponent != 0) {
                        return Float.valueOf(Float.parseFloat(bigDecimal2 + ExifInterface.LONGITUDE_EAST + ((int) this.exponent)));
                    }
                    return Float.valueOf(bigDecimal2.floatValue());
                }
                if (this.exponent != 0) {
                    return Double.valueOf(Double.parseDouble(bigDecimal2 + ExifInterface.LONGITUDE_EAST + ((int) this.exponent)));
                }
                return Double.valueOf(bigDecimal2.doubleValue());
            default:
                throw new JSONException("TODO : " + ((int) this.valueType));
        }
    }

    public final int toInt32(String str) {
        if (IOUtils.isNumber(str)) {
            return Integer.parseInt(str);
        }
        throw new JSONException("parseInt error, value : " + str);
    }

    public final long toInt64(String str) {
        if (IOUtils.isNumber(str)) {
            return Long.parseLong(str);
        }
        if (str.length() > 10 && str.length() < 40) {
            try {
                return DateUtils.parseMillis(str, this.context.zoneId);
            } catch (JSONException | DateTimeException unused) {
            }
        }
        throw new JSONException("parseLong error, value : " + str);
    }

    public final long toLong(Map map) {
        if (map.get("val") instanceof Number) {
            return ((Number) r0).intValue();
        }
        throw new JSONException("parseLong error, value : " + map);
    }

    public final int toInt(List list) {
        if (list.size() == 1) {
            Object obj = list.get(0);
            if (obj instanceof Number) {
                return ((Number) obj).intValue();
            }
            if (obj instanceof String) {
                return Integer.parseInt((String) obj);
            }
        }
        throw new JSONException("parseLong error, field : value " + list);
    }

    public final Number toNumber(Map map) {
        Object obj = map.get("val");
        if (obj instanceof Number) {
            return (Number) obj;
        }
        return null;
    }

    public final BigDecimal decimal(JSONObject jSONObject) {
        BigDecimal bigDecimal = jSONObject.getBigDecimal("value");
        if (bigDecimal == null) {
            bigDecimal = jSONObject.getBigDecimal("$numberDecimal");
        }
        if (bigDecimal != null) {
            return bigDecimal;
        }
        throw new JSONException("can not cast to decimal " + jSONObject);
    }

    public final Number toNumber(List list) {
        if (list.size() != 1) {
            return null;
        }
        Object obj = list.get(0);
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return TypeUtils.toBigDecimal((String) obj);
        }
        return null;
    }

    public final String toString(List list) {
        JSONWriter jSONWriterM1914of = JSONWriter.m1914of();
        jSONWriterM1914of.setRootObject(list);
        jSONWriterM1914of.write(list);
        return jSONWriterM1914of.toString();
    }

    public final String toString(Map map) {
        JSONWriter jSONWriterM1914of = JSONWriter.m1914of();
        jSONWriterM1914of.setRootObject(map);
        jSONWriterM1914of.write(map);
        return jSONWriterM1914of.toString();
    }

    public static JSONReader ofJSONB(byte[] bArr) {
        return new JSONReaderJSONB(JSONFactory.createReadContext(), bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: of */
    public static JSONReader m1910of(char[] cArr, int i, int i2) {
        return new JSONReaderUTF16(JSONFactory.createReadContext(), null, cArr, i, i2);
    }

    /* JADX INFO: renamed from: of */
    public static JSONReader m1908of(String str) {
        str.getClass();
        return new JSONReaderUTF16(new Context(JSONFactory.defaultObjectReaderProvider), str, 0, str.length());
    }

    /* JADX INFO: renamed from: of */
    public static JSONReader m1909of(String str, Context context) {
        if (str == null || context == null) {
            throw null;
        }
        return new JSONReaderUTF16(context, str, 0, str.length());
    }

    public final void bigInt(char[] cArr, int i, int i2) {
        int i3;
        long j;
        long j2;
        int i4 = i2 - i;
        if (this.scale > 0) {
            i4--;
        }
        if (i4 > 38) {
            throw new JSONException("number too large : " + new String(cArr, i, i4));
        }
        int i5 = i4 % 9;
        int i6 = i + (i5 != 0 ? i5 : 9);
        int i7 = i + 1;
        char c = cArr[i];
        char c2 = '.';
        int i8 = 2;
        if (c == '.') {
            c = cArr[i7];
            i7 = i + 2;
            i3 = i6 + 1;
        } else {
            i3 = i6;
        }
        int i9 = c - '0';
        while (i7 < i6) {
            char c3 = cArr[i7];
            if (c3 == '.') {
                i7++;
                c3 = cArr[i7];
                i3++;
                if (i6 < i2) {
                    i6++;
                }
            }
            i9 = (i9 * 10) + (c3 - '0');
            i7++;
        }
        this.mag3 = i9;
        while (i3 < i2) {
            int i10 = i3 + 9;
            int i11 = i3 + 1;
            char c4 = cArr[i3];
            if (c4 == c2) {
                int i12 = i3 + 2;
                c4 = cArr[i11];
                i3 += 10;
                i11 = i12;
                i10 = i3;
            } else {
                i3 = i10;
            }
            int i13 = c4 - '0';
            while (i11 < i10) {
                char c5 = cArr[i11];
                if (c5 == c2) {
                    i11++;
                    c5 = cArr[i11];
                    i3++;
                    i10++;
                }
                i13 = (i13 * 10) + (c5 - '0');
                i11++;
            }
            long j3 = 0;
            int i14 = 3;
            while (i14 >= 0) {
                if (i14 == 0) {
                    j2 = (C11367C.NANOS_PER_SECOND * (((long) this.mag0) & 4294967295L)) + j3;
                    this.mag0 = (int) j2;
                } else if (i14 == 1) {
                    j2 = (C11367C.NANOS_PER_SECOND * (((long) this.mag1) & 4294967295L)) + j3;
                    this.mag1 = (int) j2;
                } else if (i14 == i8) {
                    j2 = (C11367C.NANOS_PER_SECOND * (((long) this.mag2) & 4294967295L)) + j3;
                    this.mag2 = (int) j2;
                } else if (i14 == 3) {
                    j2 = (C11367C.NANOS_PER_SECOND * (((long) this.mag3) & 4294967295L)) + j3;
                    this.mag3 = (int) j2;
                } else {
                    throw new ArithmeticException("BigInteger would overflow supported range");
                }
                j3 = j2 >>> 32;
                i14--;
                i8 = 2;
            }
            long j4 = (((long) this.mag3) & 4294967295L) + (((long) i13) & 4294967295L);
            this.mag3 = (int) j4;
            long j5 = j4 >>> 32;
            for (int i15 = 2; i15 >= 0; i15--) {
                if (i15 == 0) {
                    j = (((long) this.mag0) & 4294967295L) + j5;
                    this.mag0 = (int) j;
                } else if (i15 == 1) {
                    j = (((long) this.mag1) & 4294967295L) + j5;
                    this.mag1 = (int) j;
                } else if (i15 == 2) {
                    j = (((long) this.mag2) & 4294967295L) + j5;
                    this.mag2 = (int) j;
                } else if (i15 == 3) {
                    j = (((long) this.mag3) & 4294967295L) + j5;
                    this.mag3 = (int) j;
                } else {
                    throw new ArithmeticException("BigInteger would overflow supported range");
                }
                j5 = j >>> 32;
            }
            c2 = '.';
            i8 = 2;
        }
    }

    public final void bigInt(byte[] bArr, int i, int i2) {
        int i3;
        long j;
        long j2;
        int i4 = i2 - i;
        if (this.scale > 0) {
            i4--;
        }
        if (i4 > 38) {
            throw new JSONException("number too large : " + new String(bArr, i, i4));
        }
        int i5 = i4 % 9;
        int i6 = i + (i5 != 0 ? i5 : 9);
        int i7 = i + 1;
        char c = (char) bArr[i];
        char c2 = '.';
        if (c == '.') {
            c = (char) bArr[i7];
            i7 = i + 2;
            i3 = i6 + 1;
        } else {
            i3 = i6;
        }
        int i8 = c - '0';
        while (i7 < i6) {
            char c3 = (char) bArr[i7];
            if (c3 == '.') {
                i7++;
                c3 = (char) bArr[i7];
                i3++;
                if (i6 < i2) {
                    i6++;
                }
            }
            i8 = (i8 * 10) + (c3 - '0');
            i7++;
        }
        this.mag3 = i8;
        while (i3 < i2) {
            int i9 = i3 + 9;
            int i10 = i3 + 1;
            char c4 = (char) bArr[i3];
            if (c4 == c2) {
                int i11 = i3 + 2;
                c4 = (char) bArr[i10];
                i3 += 10;
                i10 = i11;
                i9 = i3;
            } else {
                i3 = i9;
            }
            int i12 = c4 - '0';
            while (i10 < i9) {
                char c5 = (char) bArr[i10];
                if (c5 == c2) {
                    i10++;
                    c5 = (char) bArr[i10];
                    i3++;
                    i9++;
                }
                i12 = (i12 * 10) + (c5 - '0');
                i10++;
            }
            long j3 = ((long) i12) & 4294967295L;
            int i13 = 3;
            long j4 = 0;
            int i14 = 3;
            while (i14 >= 0) {
                if (i14 == 0) {
                    j2 = (C11367C.NANOS_PER_SECOND * (((long) this.mag0) & 4294967295L)) + j4;
                    this.mag0 = (int) j2;
                } else if (i14 == 1) {
                    j2 = (C11367C.NANOS_PER_SECOND * (((long) this.mag1) & 4294967295L)) + j4;
                    this.mag1 = (int) j2;
                } else if (i14 == 2) {
                    j2 = (C11367C.NANOS_PER_SECOND * (((long) this.mag2) & 4294967295L)) + j4;
                    this.mag2 = (int) j2;
                } else if (i14 == i13) {
                    j2 = (C11367C.NANOS_PER_SECOND * (((long) this.mag3) & 4294967295L)) + j4;
                    this.mag3 = (int) j2;
                } else {
                    throw new ArithmeticException("BigInteger would overflow supported range");
                }
                j4 = j2 >>> 32;
                i14--;
                i13 = 3;
            }
            long j5 = (((long) this.mag3) & 4294967295L) + j3;
            this.mag3 = (int) j5;
            long j6 = j5 >>> 32;
            for (int i15 = 2; i15 >= 0; i15--) {
                if (i15 == 0) {
                    j = (((long) this.mag0) & 4294967295L) + j6;
                    this.mag0 = (int) j;
                } else if (i15 == 1) {
                    j = (((long) this.mag1) & 4294967295L) + j6;
                    this.mag1 = (int) j;
                } else if (i15 == 2) {
                    j = (((long) this.mag2) & 4294967295L) + j6;
                    this.mag2 = (int) j;
                } else if (i15 == 3) {
                    j = (((long) this.mag3) & 4294967295L) + j6;
                    this.mag3 = (int) j;
                } else {
                    throw new ArithmeticException("BigInteger would overflow supported range");
                }
                j6 = j >>> 32;
            }
            c2 = '.';
        }
    }

    public static final class Context {
        public Supplier<List> arraySupplier;
        public AutoTypeBeforeHandler autoTypeBeforeHandler;
        public int bufferSize;
        public String dateFormat;
        public DateTimeFormatter dateFormatter;
        public long features;
        public boolean formatHasDay;
        public boolean formatHasHour;
        public boolean formatISO8601;
        public boolean formatMillis;
        public boolean formatUnixTime;
        public boolean formatyyyyMMdd8;
        public boolean formatyyyyMMddhhmmss19;
        public boolean formatyyyyMMddhhmmssT19;
        public Locale locale;
        public int maxLevel;
        public Supplier<Map> objectSupplier;
        public final ObjectReaderProvider provider;
        public TimeZone timeZone;
        public boolean useSimpleFormatter;
        public boolean yyyyMMddhhmm16;
        public ZoneId zoneId;

        public Context(ObjectReaderProvider objectReaderProvider) {
            this.maxLevel = 2048;
            this.bufferSize = 524288;
            this.features = JSONFactory.defaultReaderFeatures;
            this.provider = objectReaderProvider;
            this.objectSupplier = JSONFactory.defaultObjectSupplier;
            this.arraySupplier = JSONFactory.defaultArraySupplier;
            this.zoneId = JSONFactory.defaultReaderZoneId;
            String str = JSONFactory.defaultReaderFormat;
            if (str != null) {
                setDateFormat(str);
            }
        }

        public Context(ObjectReaderProvider objectReaderProvider, long j) {
            this.maxLevel = 2048;
            this.bufferSize = 524288;
            this.features = j;
            this.provider = objectReaderProvider;
            this.objectSupplier = JSONFactory.defaultObjectSupplier;
            this.arraySupplier = JSONFactory.defaultArraySupplier;
            this.zoneId = JSONFactory.defaultReaderZoneId;
            String str = JSONFactory.defaultReaderFormat;
            if (str != null) {
                setDateFormat(str);
            }
        }

        public Context(ObjectReaderProvider objectReaderProvider, Feature... featureArr) {
            this.maxLevel = 2048;
            this.bufferSize = 524288;
            this.features = JSONFactory.defaultReaderFeatures;
            this.provider = objectReaderProvider;
            this.objectSupplier = JSONFactory.defaultObjectSupplier;
            this.arraySupplier = JSONFactory.defaultArraySupplier;
            this.zoneId = JSONFactory.defaultReaderZoneId;
            String str = JSONFactory.defaultReaderFormat;
            if (str != null) {
                setDateFormat(str);
            }
            for (Feature feature : featureArr) {
                this.features |= feature.mask;
            }
        }

        public int getBufferSize() {
            return this.bufferSize;
        }

        public ObjectReader getObjectReader(Type type) {
            return this.provider.getObjectReader(type, (this.features & Feature.FieldBased.mask) != 0);
        }

        public ObjectReader getObjectReaderAutoType(long j) {
            return this.provider.getObjectReader(j);
        }

        public ObjectReader getObjectReaderAutoType(String str, Class cls) {
            Class<?> clsApply;
            AutoTypeBeforeHandler autoTypeBeforeHandler = this.autoTypeBeforeHandler;
            if (autoTypeBeforeHandler != null && (clsApply = autoTypeBeforeHandler.apply(str, (Class<?>) cls, this.features)) != null) {
                return this.provider.getObjectReader(clsApply, (this.features & Feature.FieldBased.mask) != 0);
            }
            return this.provider.getObjectReader(str, cls, this.features);
        }

        public AutoTypeBeforeHandler getContextAutoTypeBeforeHandler() {
            return this.autoTypeBeforeHandler;
        }

        public ObjectReader getObjectReaderAutoType(String str, Class cls, long j) {
            Class<?> clsApply;
            AutoTypeBeforeHandler autoTypeBeforeHandler = this.autoTypeBeforeHandler;
            if (autoTypeBeforeHandler != null && (clsApply = autoTypeBeforeHandler.apply(str, (Class<?>) cls, j)) != null) {
                return this.provider.getObjectReader(clsApply, (Feature.FieldBased.mask & j) != 0);
            }
            return this.provider.getObjectReader(str, cls, j | this.features);
        }

        public Supplier<Map> getObjectSupplier() {
            return this.objectSupplier;
        }

        public void setObjectSupplier(Supplier<Map> supplier) {
            this.objectSupplier = supplier;
        }

        public void setArraySupplier(Supplier<List> supplier) {
            this.arraySupplier = supplier;
        }

        public DateTimeFormatter getDateFormatter() {
            String str;
            DateTimeFormatter dateTimeFormatterOfPattern;
            if (this.dateFormatter == null && (str = this.dateFormat) != null && !this.formatMillis && !this.formatISO8601 && !this.formatUnixTime) {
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

        /* JADX WARN: Failed to find 'out' block for switch in B:48:0x007d. Please report as an issue. */
        public void setDateFormat(String str) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            if (str != null && str.isEmpty()) {
                str = null;
            }
            boolean z7 = false;
            if (str != null) {
                z3 = true;
                switch (str) {
                    case "yyyy-MM-dd HH:mm":
                        this.yyyyMMddhhmm16 = true;
                        z = false;
                        z2 = false;
                        z3 = false;
                        z4 = false;
                        z5 = z4;
                        break;
                    case "millis":
                        z2 = false;
                        z4 = false;
                        z5 = false;
                        z = true;
                        z3 = z5;
                        break;
                    case "yyyyMMddHHmmssSSSZ":
                        z6 = true;
                        this.formatyyyyMMddhhmmss19 = true;
                        z5 = z6;
                        z2 = true;
                        z4 = true;
                        z = false;
                        z3 = z;
                        break;
                    case "unixtime":
                        z = false;
                        z2 = false;
                        z4 = false;
                        z5 = false;
                        z7 = true;
                        z3 = z5;
                        break;
                    case "yyyy-MM-dd":
                        this.formatyyyyMMdd8 = true;
                        z = false;
                        z4 = false;
                        z5 = false;
                        z2 = true;
                        z3 = z5;
                        break;
                    case "yyyy-MM-dd HH:mm:ss":
                    case "yyyy-MM-ddTHH:mm:ss":
                        z6 = false;
                        this.formatyyyyMMddhhmmss19 = true;
                        z5 = z6;
                        z2 = true;
                        z4 = true;
                        z = false;
                        z3 = z;
                        break;
                    case "yyyy-MM-dd'T'HH:mm:ss":
                        this.formatyyyyMMddhhmmssT19 = true;
                        z = false;
                        z5 = false;
                        z2 = true;
                        z4 = true;
                        z3 = z5;
                        break;
                    case "iso8601":
                        z = false;
                        z2 = false;
                        z4 = false;
                        z5 = z4;
                        break;
                    default:
                        boolean z8 = str.indexOf(100) != -1;
                        if (str.indexOf(72) == -1 && str.indexOf(104) == -1 && str.indexOf(75) == -1 && str.indexOf(107) == -1) {
                            z3 = false;
                        }
                        z5 = false;
                        z2 = z8;
                        z4 = z3;
                        z = false;
                        z3 = z;
                        break;
                }
            } else {
                z = false;
                z2 = false;
                z3 = false;
                z4 = false;
                z5 = z4;
            }
            String str2 = this.dateFormat;
            if (str2 != null && !str2.equals(str)) {
                this.dateFormatter = null;
            }
            this.dateFormat = str;
            this.formatUnixTime = z7;
            this.formatMillis = z;
            this.formatISO8601 = z3;
            this.formatHasDay = z2;
            this.formatHasHour = z4;
            this.useSimpleFormatter = z5;
        }

        public ZoneId getZoneId() {
            if (this.zoneId == null) {
                this.zoneId = ZoneId.DEFAULT_ZONE_ID;
            }
            return this.zoneId;
        }

        public long getFeatures() {
            return this.features;
        }

        public Locale getLocale() {
            return this.locale;
        }

        public TimeZone getTimeZone() {
            if (this.timeZone == null) {
                this.timeZone = ZoneId.DEFAULT_TIME_ZONE;
            }
            return this.timeZone;
        }

        public void config(Feature... featureArr) {
            for (Feature feature : featureArr) {
                this.features |= feature.mask;
            }
        }

        public boolean isEnabled(Feature feature) {
            return (this.features & feature.mask) != 0;
        }
    }

    public enum Feature {
        FieldBased(1),
        IgnoreNoneSerializable(2),
        ErrorOnNoneSerializable(4),
        SupportArrayToBean(8),
        InitStringFieldAsEmpty(16),
        SupportAutoType(32),
        SupportSmartMatch(64),
        UseNativeObject(128),
        SupportClassForName(256),
        IgnoreSetNullValue(512),
        UseDefaultConstructorAsPossible(1024),
        UseBigDecimalForFloats(2048),
        UseBigDecimalForDoubles(4096),
        ErrorOnEnumNotMatch(8192),
        TrimString(16384),
        ErrorOnNotSupportAutoType(32768),
        DuplicateKeyValueAsArray(65536),
        AllowUnQuotedFieldNames(131072),
        NonStringKeyAsString(262144),
        Base64StringAsByteArray(524288),
        IgnoreCheckClose(1048576),
        ErrorOnNullForPrimitives(2097152),
        NullOnError(4194304),
        IgnoreAutoTypeNotMatch(C4422c.f10208x),
        NonZeroNumberCastToBooleanAsTrue(C4422c.f10209y),
        IgnoreNullPropertyValue(C4422c.f10210z),
        ErrorOnUnknownProperties(C4422c.f10182A);

        public final long mask;

        Feature(long j) {
            this.mask = j;
        }

        /* JADX INFO: renamed from: of */
        public static long m1913of(Feature[] featureArr) {
            long j = 0;
            if (featureArr == null) {
                return 0L;
            }
            for (Feature feature : featureArr) {
                j |= feature.mask;
            }
            return j;
        }
    }

    public static class ResolveTask {
        public final FieldReader fieldReader;
        public final Object name;
        public final Object object;
        public final JSONPath reference;

        public ResolveTask(FieldReader fieldReader, Object obj, Object obj2, JSONPath jSONPath) {
            this.fieldReader = fieldReader;
            this.object = obj;
            this.name = obj2;
            this.reference = jSONPath;
        }

        public String toString() {
            return this.reference.toString();
        }
    }

    public SavePoint mark() {
        return new SavePoint(this.offset, this.f4403ch);
    }

    public void reset(SavePoint savePoint) {
        this.offset = savePoint.offset;
        this.f4403ch = (char) savePoint.current;
    }

    public final JSONException notSupportName() {
        return new JSONException(info("not support unquoted name"));
    }

    public final JSONException valueError() {
        return new JSONException(info("illegal value"));
    }

    public final JSONException error(int i, int i2) {
        throw new JSONException("error, offset " + i + ", char " + ((char) i2));
    }

    public static JSONException syntaxError(int i) {
        return new JSONException("syntax error, expect ',', but '" + ((char) i) + DXBindingXConstant.SINGLE_QUOTE);
    }

    public static JSONException syntaxError(int i, int i2) {
        return new JSONException("syntax error, offset " + i + ", char " + ((char) i2));
    }

    public static JSONException numberError(int i, int i2) {
        return new JSONException("illegal number, offset " + i + ", char " + ((char) i2));
    }

    public JSONException numberError() {
        return new JSONException("illegal number, offset " + this.offset + ", char " + this.f4403ch);
    }

    public final String info() {
        return info(null);
    }

    public String info(String str) {
        if (str == null || str.isEmpty()) {
            return "offset " + this.offset;
        }
        return str + ", offset " + this.offset;
    }

    public static class SavePoint {
        public final int current;
        public final int offset;

        public SavePoint(int i, int i2) {
            this.offset = i;
            this.current = i2;
        }
    }

    public static final class BigIntegerCreator implements BiFunction<Integer, int[], BigInteger> {
        public static final BiFunction<Integer, int[], BigInteger> BIG_INTEGER_CREATOR = new BigIntegerCreator();

        /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
        @Override // com.alibaba.fastjson2.function.BiFunction
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public BigInteger apply(Integer num, int[] iArr) {
            int length;
            int iIntValue = num.intValue();
            if (iArr.length == 0) {
                length = 0;
            } else {
                length = ((iArr.length - 1) << 5) + (32 - Integer.numberOfLeadingZeros(iArr[0]));
                if (iIntValue < 0) {
                    boolean z = Integer.bitCount(iArr[0]) == 1;
                    for (int i = 1; i < iArr.length && z; i++) {
                        z = iArr[i] == 0;
                    }
                    if (z) {
                        length--;
                    }
                }
            }
            int i2 = length / 8;
            byte[] bArr = new byte[i2 + 1];
            int i3 = 0;
            int i4 = 0;
            int i5 = 4;
            while (i2 >= 0) {
                if (i5 == 4) {
                    int i6 = i4 + 1;
                    if (i4 >= 0) {
                        if (i4 >= iArr.length) {
                            i3 = iIntValue < 0 ? -1 : 0;
                        } else {
                            i3 = iArr[(iArr.length - i4) - 1];
                            if (iIntValue < 0) {
                                int length2 = iArr.length;
                                int i7 = length2 - 1;
                                while (i7 >= 0 && iArr[i7] == 0) {
                                    i7--;
                                }
                                i3 = i4 <= (length2 - i7) - 1 ? -i3 : ~i3;
                            }
                        }
                        i4 = i6;
                        i5 = 1;
                    }
                } else {
                    i3 >>>= 8;
                    i5++;
                }
                bArr[i2] = (byte) i3;
                i2--;
            }
            return new BigInteger(bArr);
        }
    }

    public ObjectReader getObjectReaderAutoType(long j, Class cls, long j2) {
        Class<?> clsApply;
        ObjectReader objectReaderAutoType = this.context.getObjectReaderAutoType(j);
        if (objectReaderAutoType != null) {
            return objectReaderAutoType;
        }
        String string = getString();
        AutoTypeBeforeHandler autoTypeBeforeHandler = this.context.autoTypeBeforeHandler;
        if (autoTypeBeforeHandler != null && (clsApply = autoTypeBeforeHandler.apply(string, (Class<?>) cls, j2)) != null) {
            return this.context.provider.getObjectReader(clsApply, (j2 & Feature.FieldBased.mask) != 0);
        }
        Context context = this.context;
        return context.provider.getObjectReader(string, cls, j2 | context.features);
    }

    public final String readStringNotMatch() {
        char c = this.f4403ch;
        if (c != '+' && c != '-') {
            if (c == '[') {
                return toString(readArray());
            }
            if (c != 'f') {
                if (c == 'n') {
                    readNull();
                    return null;
                }
                if (c != 't') {
                    if (c == '{') {
                        return toString(readObject());
                    }
                    switch (c) {
                        case '0':
                        case '1':
                        case '2':
                        case '3':
                        case '4':
                        case '5':
                        case '6':
                        case '7':
                        case '8':
                        case '9':
                            break;
                        default:
                            throw new JSONException(info("illegal input : " + this.f4403ch));
                    }
                }
            }
            boolean boolValue = readBoolValue();
            this.boolValue = boolValue;
            return boolValue ? "true" : "false";
        }
        readNumber0();
        return getNumber().toString();
    }
}
