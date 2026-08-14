package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.codec.DateTimeCodec;
import com.alibaba.fastjson2.time.DateTimeFormatter;
import com.alibaba.fastjson2.time.LocalDateTime;
import com.alibaba.fastjson2.time.ZonedDateTime;
import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectReaderImplDate extends DateTimeCodec implements ObjectReader {
    public static final ObjectReaderImplDate INSTANCE = new ObjectReaderImplDate(null, null);

    /* JADX INFO: renamed from: of */
    public static ObjectReaderImplDate m1918of(String str, Locale locale) {
        if (str == null) {
            return INSTANCE;
        }
        return new ObjectReaderImplDate(str, locale);
    }

    public ObjectReaderImplDate(String str, Locale locale) {
        super(str, locale);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Class getObjectClass() {
        return Date.class;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        if (jSONReader.isInt()) {
            long int64Value = jSONReader.readInt64Value();
            if (this.formatUnixTime) {
                int64Value *= 1000;
            }
            return new Date(int64Value);
        }
        if (jSONReader.readIfNull()) {
            return null;
        }
        return readDate(jSONReader);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        if (jSONReader.isInt() && this.format == null) {
            long int64Value = jSONReader.readInt64Value();
            if (this.formatUnixTime) {
                int64Value *= 1000;
            }
            return new Date(int64Value);
        }
        if (jSONReader.readIfNull()) {
            return null;
        }
        return readDate(jSONReader);
    }

    public final Object readDate(JSONReader jSONReader) {
        long int64Value;
        ZonedDateTime zonedDateTime;
        LocalDateTime localDateTime;
        long j;
        int i;
        long millis19;
        if (this.useSimpleFormatter) {
            String string = jSONReader.readString();
            try {
                return new SimpleDateFormat(this.format).parse(string);
            } catch (ParseException e) {
                throw new JSONException(jSONReader.info("parse error : " + string), e);
            }
        }
        if (jSONReader.nextIfNullOrEmptyString()) {
            return null;
        }
        if (this.formatUnixTime || this.formatMillis) {
            int64Value = jSONReader.readInt64Value();
            if (this.formatUnixTime) {
                int64Value *= 1000;
            }
        } else if (this.format != null) {
            if (this.yyyyMMddhhmmss19) {
                if (jSONReader.isSupportSmartMatch()) {
                    millis19 = jSONReader.readMillisFromString();
                } else {
                    millis19 = jSONReader.readMillis19();
                }
                if (millis19 != 0 || !jSONReader.wasNull()) {
                    return new Date(millis19);
                }
                zonedDateTime = jSONReader.readZonedDateTime();
            } else {
                DateTimeFormatter dateFormatter = getDateFormatter(jSONReader.getLocale());
                if (dateFormatter != null) {
                    if (jSONReader.jsonb && !jSONReader.isString()) {
                        return jSONReader.readDate();
                    }
                    String string2 = jSONReader.readString();
                    if (string2.isEmpty() || "null".equals(string2)) {
                        return null;
                    }
                    if (!this.formatHasHour) {
                        if (!this.formatHasDay) {
                            return dateFormatter.parseDate(string2, jSONReader.getZoneId());
                        }
                        if (string2.length() == 19 && jSONReader.isEnabled(JSONReader.Feature.SupportSmartMatch)) {
                            localDateTime = DateUtils.parseLocalDateTime(string2, 0, string2.length());
                        } else {
                            if (this.format.indexOf(45) != -1 && string2.indexOf(45) == -1 && TypeUtils.isInteger(string2)) {
                                return new Date(Long.parseLong(string2));
                            }
                            return dateFormatter.parseDate(string2, jSONReader.getZoneId());
                        }
                    } else if (string2.length() == 19 && (this.yyyyMMddhhmm16 || jSONReader.isEnabled(JSONReader.Feature.SupportSmartMatch))) {
                        localDateTime = DateUtils.parseLocalDateTime(string2, 0, this.yyyyMMddhhmm16 ? 16 : 19);
                    } else {
                        try {
                            return new SimpleDateFormat(this.format).parse(string2);
                        } catch (ParseException e2) {
                            throw new JSONException("parse format '" + this.format + DXBindingXConstant.SINGLE_QUOTE, e2);
                        }
                    }
                    zonedDateTime = ZonedDateTime.m1934of(localDateTime, jSONReader.context.getZoneId());
                } else {
                    zonedDateTime = jSONReader.readZonedDateTime();
                }
            }
            if (zonedDateTime == null) {
                return null;
            }
            long epochSecond = zonedDateTime.toEpochSecond();
            int i2 = zonedDateTime.dateTime.time.nano;
            if (epochSecond < 0 && i2 > 0) {
                j = (epochSecond + 1) * 1000;
                i = (i2 / 1000000) - 1000;
            } else {
                j = epochSecond * 1000;
                i = i2 / 1000000;
            }
            int64Value = j + ((long) i);
        } else if (jSONReader.isTypeRedirect() && jSONReader.nextIfMatchIdent(Typography.quote, 'v', 'a', 'l', Typography.quote)) {
            jSONReader.nextIfMatch(':');
            long int64Value2 = jSONReader.readInt64Value();
            jSONReader.nextIfObjectEnd();
            jSONReader.setTypeRedirect(false);
            if (int64Value2 == 0 && jSONReader.wasNull()) {
                return null;
            }
            int64Value = int64Value2;
        } else {
            return jSONReader.readDate();
        }
        return new Date(int64Value);
    }
}
