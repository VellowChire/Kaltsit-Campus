package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.codec.DateTimeCodec;
import com.alibaba.fastjson2.time.DateTimeException;
import com.alibaba.fastjson2.time.DateTimeFormatter;
import com.alibaba.fastjson2.time.Instant;
import com.alibaba.fastjson2.time.LocalDateTime;
import com.alibaba.fastjson2.time.ZoneId;
import com.alibaba.fastjson2.time.ZonedDateTime;
import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.IOUtils;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectWriterImplDate extends DateTimeCodec implements ObjectWriter {
    public static final byte[] PREFIX_BYTES;
    public static final byte[] PREFIX_BYTES_SQL;
    public static final char[] PREFIX_CHARS_SQL;
    public static final ObjectWriterImplDate INSTANCE = new ObjectWriterImplDate(null, null);
    public static final char[] PREFIX_CHARS = "new Date(".toCharArray();

    static {
        Charset charset = StandardCharsets.UTF_8;
        PREFIX_BYTES = "new Date(".getBytes(charset);
        PREFIX_CHARS_SQL = "{\"@type\":\"java.sql.Date\",\"val\":".toCharArray();
        PREFIX_BYTES_SQL = "{\"@type\":\"java.sql.Date\",\"val\":".getBytes(charset);
    }

    public ObjectWriterImplDate(String str, Locale locale) {
        super(str, locale);
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void writeJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            jSONWriter.writeNull();
        } else {
            jSONWriter.writeMillis(((Date) obj).getTime());
        }
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        int shanghaiZoneOffsetTotalSeconds;
        String dateFormat;
        JSONWriter.Context context;
        DateTimeFormatter dateFormatter;
        int offsetTotalSeconds;
        long j2;
        byte[] bArr;
        char[] cArr;
        JSONWriter jSONWriter2 = jSONWriter;
        if (obj == null) {
            jSONWriter.writeNull();
            return;
        }
        JSONWriter.Context context2 = jSONWriter2.context;
        Date date = (Date) obj;
        long time = date.getTime();
        if (jSONWriter2.isWriteTypeInfo(obj, type)) {
            boolean z = jSONWriter2.utf16;
            char c = DinamicTokenizer.TokenRBR;
            if (z) {
                if ("java.sql.Date".equals(date.getClass().getName())) {
                    cArr = PREFIX_CHARS_SQL;
                } else {
                    cArr = PREFIX_CHARS;
                    c = ')';
                }
                jSONWriter2.writeRaw(cArr, 0, cArr.length);
            } else {
                if ("java.sql.Date".equals(date.getClass().getName())) {
                    bArr = PREFIX_BYTES_SQL;
                } else {
                    bArr = PREFIX_BYTES;
                    c = ')';
                }
                jSONWriter2.writeRaw(bArr);
            }
            jSONWriter2.writeInt64(time);
            jSONWriter2.writeRaw(c);
            return;
        }
        if (this.formatMillis || (this.format == null && context2.isDateFormatMillis())) {
            jSONWriter2.writeInt64(time);
            return;
        }
        if (this.formatUnixTime || (this.format == null && context2.isDateFormatUnixTime())) {
            jSONWriter2.writeInt64(time / 1000);
            return;
        }
        ZoneId zoneId = context2.getZoneId();
        ZoneId zoneId2 = ZoneId.SHANGHAI_ZONE_ID;
        if (zoneId2.equals(zoneId)) {
            shanghaiZoneOffsetTotalSeconds = DateUtils.getShanghaiZoneOffsetTotalSeconds(IOUtils.floorDiv(time, 1000L));
        } else {
            shanghaiZoneOffsetTotalSeconds = (zoneId == ZoneId.UTC || AtomString.ATOM_EXT_UTC.equals(zoneId.f4409id)) ? 0 : ZonedDateTime.ofInstant(Instant.ofEpochMilli(time), zoneId).offsetSeconds;
        }
        boolean z2 = this.formatISO8601 || context2.isDateFormatISO8601();
        if (z2) {
            dateFormat = null;
        } else {
            dateFormat = this.format;
            if (dateFormat == null) {
                dateFormat = context2.getDateFormat();
            }
        }
        if (dateFormat == null) {
            long jFloorDiv = IOUtils.floorDiv(time, 1000L);
            if (zoneId2.equals(zoneId)) {
                offsetTotalSeconds = DateUtils.getShanghaiZoneOffsetTotalSeconds(jFloorDiv);
            } else {
                offsetTotalSeconds = zoneId.getOffsetTotalSeconds(Instant.ofEpochMilli(time));
            }
            long j3 = ((long) offsetTotalSeconds) + jFloorDiv;
            long jFloorDiv2 = IOUtils.floorDiv(j3, 86400L);
            int iFloorMod = (int) IOUtils.floorMod(j3, 86400L);
            long j4 = jFloorDiv2 + 719468;
            if (j4 < 0) {
                long j5 = ((jFloorDiv2 + 719469) / 146097) - 1;
                j2 = j5 * 400;
                j4 += (-j5) * 146097;
            } else {
                j2 = 0;
            }
            long j6 = ((j4 * 400) + 591) / 146097;
            long j7 = j4 - ((((j6 * 365) + (j6 / 4)) - (j6 / 100)) + (j6 / 400));
            if (j7 < 0) {
                j6--;
                j7 = j4 - ((((365 * j6) + (j6 / 4)) - (j6 / 100)) + (j6 / 400));
            }
            int i = (int) j7;
            int i2 = ((i * 5) + 2) / 153;
            int i3 = ((i2 + 2) % 12) + 1;
            int i4 = (i - (((i2 * 306) + 5) / 10)) + 1;
            int i5 = shanghaiZoneOffsetTotalSeconds;
            int iCheckYear = LocalDateTime.checkYear(j6 + j2 + ((long) (i2 / 10)));
            long j8 = iFloorMod;
            if (j8 < 0 || j8 > 86399) {
                throw new DateTimeException("Invalid secondOfDay " + j8);
            }
            int i6 = (int) (j8 / 3600);
            context = context2;
            long j9 = j8 - ((long) (i6 * 3600));
            int i7 = (int) (j9 / 60);
            int i8 = (int) (j9 - ((long) (i7 * 60)));
            if (iCheckYear >= 0 && iCheckYear <= 9999) {
                int iFloorMod2 = (int) IOUtils.floorMod(time, 1000L);
                if (iFloorMod2 == 0 && !z2) {
                    if (i6 == 0 && i7 == 0 && i8 == 0 && "java.sql.Date".equals(date.getClass().getName())) {
                        jSONWriter.writeDateYYYMMDD10(iCheckYear, i3, i4);
                        return;
                    } else {
                        jSONWriter.writeDateTime19(iCheckYear, i3, i4, i6, i7, i8);
                        return;
                    }
                }
                jSONWriter.writeDateTimeISO8601(iCheckYear, i3, i4, i6, i7, i8, iFloorMod2, i5, z2);
                return;
            }
            jSONWriter2 = jSONWriter;
        } else {
            context = context2;
        }
        if (this.format != null) {
            dateFormatter = getDateFormatter();
        } else {
            dateFormatter = context.getDateFormatter();
        }
        jSONWriter2.writeString(dateFormatter.format(date));
    }
}
