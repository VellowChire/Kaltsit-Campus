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
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectReaderImplCalendar extends DateTimeCodec implements ObjectReader {
    public static final ObjectReaderImplCalendar INSTANCE = new ObjectReaderImplCalendar(null, null);

    /* JADX INFO: renamed from: of */
    public static ObjectReaderImplCalendar m1917of(String str, Locale locale) {
        if (str == null) {
            return INSTANCE;
        }
        return new ObjectReaderImplCalendar(str, locale);
    }

    public ObjectReaderImplCalendar(String str, Locale locale) {
        super(str, locale);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Class getObjectClass() {
        return Calendar.class;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        if (jSONReader.isInt()) {
            long int64Value = jSONReader.readInt64Value();
            if (this.formatUnixTime) {
                int64Value *= 1000;
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(int64Value);
            return calendar;
        }
        if (jSONReader.readIfNull()) {
            return null;
        }
        long millisFromString = jSONReader.readMillisFromString();
        if (this.formatUnixTime) {
            millisFromString *= 1000;
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(millisFromString);
        return calendar2;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        long int64Value;
        ZonedDateTime zonedDateTime;
        LocalDateTime localDateTime;
        long j2;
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
                    Calendar calendar = Calendar.getInstance(jSONReader.context.getTimeZone());
                    calendar.setTimeInMillis(millis19);
                    return calendar;
                }
                zonedDateTime = jSONReader.readZonedDateTime();
            } else {
                DateTimeFormatter dateFormatter = getDateFormatter(jSONReader.getLocale());
                if (dateFormatter != null) {
                    if (jSONReader.jsonb && !jSONReader.isString()) {
                        return jSONReader.readCalendar();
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
                                long j3 = Long.parseLong(string2);
                                Calendar calendar2 = Calendar.getInstance(jSONReader.context.getTimeZone());
                                calendar2.setTimeInMillis(j3);
                                return calendar2;
                            }
                            Date date = dateFormatter.parseDate(string2, jSONReader.getZoneId());
                            Calendar calendar3 = Calendar.getInstance(jSONReader.context.getTimeZone());
                            calendar3.setTime(date);
                            return calendar3;
                        }
                    } else if (string2.length() == 19 && (this.yyyyMMddhhmm16 || jSONReader.isEnabled(JSONReader.Feature.SupportSmartMatch))) {
                        localDateTime = DateUtils.parseLocalDateTime(string2, 0, this.yyyyMMddhhmm16 ? 16 : 19);
                    } else {
                        try {
                            Date date2 = new SimpleDateFormat(this.format).parse(string2);
                            Calendar calendar4 = Calendar.getInstance(jSONReader.context.getTimeZone());
                            calendar4.setTime(date2);
                            return calendar4;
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
                j2 = (epochSecond + 1) * 1000;
                i = (i2 / 1000000) - 1000;
            } else {
                j2 = epochSecond * 1000;
                i = i2 / 1000000;
            }
            int64Value = j2 + ((long) i);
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
            return jSONReader.readCalendar();
        }
        Calendar calendar5 = Calendar.getInstance();
        calendar5.setTimeInMillis(int64Value);
        return calendar5;
    }
}
