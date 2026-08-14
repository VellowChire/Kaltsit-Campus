package anetwork.channel.cache;

import anet.channel.util.HttpHelper;
import anetwork.channel.cache.Cache;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes.dex */
public class CacheHelper {
    public static final TimeZone GMT = TimeZone.getTimeZone("GMT");
    public static final ThreadLocal<SimpleDateFormat> threadLocal = new ThreadLocal<>();

    public static String toGMTDate(long j) {
        return getDateFormat().format(new Date(j));
    }

    public static long parseGMTDate(String str) {
        if (str.length() == 0) {
            return 0L;
        }
        try {
            ParsePosition parsePosition = new ParsePosition(0);
            Date date = getDateFormat().parse(str, parsePosition);
            if (parsePosition.getIndex() == str.length()) {
                return date.getTime();
            }
        } catch (Exception unused) {
        }
        return 0L;
    }

    public static Cache.Entry parseCacheHeaders(Map<String, List<String>> map) {
        long j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String singleHeaderFieldByKey = HttpHelper.getSingleHeaderFieldByKey(map, "Cache-Control");
        int i = 0;
        if (singleHeaderFieldByKey != null) {
            String[] strArrSplit = singleHeaderFieldByKey.toLowerCase().split(SymbolExpUtil.SYMBOL_COMMA);
            j = 0;
            while (true) {
                if (i >= strArrSplit.length) {
                    break;
                }
                String strTrim = strArrSplit[i].trim();
                if (strTrim.equals("no-store")) {
                    return null;
                }
                if (strTrim.equals(HttpHeaderConstant.NO_CACHE)) {
                    j = 0;
                    break;
                }
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused) {
                    }
                }
                i++;
            }
            i = 1;
        } else {
            j = 0;
        }
        String singleHeaderFieldByKey2 = HttpHelper.getSingleHeaderFieldByKey(map, "Date");
        long gMTDate = singleHeaderFieldByKey2 != null ? parseGMTDate(singleHeaderFieldByKey2) : 0L;
        String singleHeaderFieldByKey3 = HttpHelper.getSingleHeaderFieldByKey(map, "Expires");
        long gMTDate2 = singleHeaderFieldByKey3 != null ? parseGMTDate(singleHeaderFieldByKey3) : 0L;
        String singleHeaderFieldByKey4 = HttpHelper.getSingleHeaderFieldByKey(map, "Last-Modified");
        long gMTDate3 = singleHeaderFieldByKey4 != null ? parseGMTDate(singleHeaderFieldByKey4) : 0L;
        String singleHeaderFieldByKey5 = HttpHelper.getSingleHeaderFieldByKey(map, "ETag");
        if (i != 0) {
            jCurrentTimeMillis += j * 1000;
        } else if (gMTDate > 0 && gMTDate2 >= gMTDate) {
            jCurrentTimeMillis += gMTDate2 - gMTDate;
        } else if (gMTDate3 <= 0) {
            jCurrentTimeMillis = 0;
        }
        if (jCurrentTimeMillis == 0 && singleHeaderFieldByKey5 == null) {
            return null;
        }
        Cache.Entry entry = new Cache.Entry();
        entry.etag = singleHeaderFieldByKey5;
        entry.ttl = jCurrentTimeMillis;
        entry.serverDate = gMTDate;
        entry.lastModified = gMTDate3;
        entry.responseHeaders = map;
        return entry;
    }

    public static SimpleDateFormat getDateFormat() {
        ThreadLocal<SimpleDateFormat> threadLocal2 = threadLocal;
        SimpleDateFormat simpleDateFormat = threadLocal2.get();
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat2.setTimeZone(GMT);
        threadLocal2.set(simpleDateFormat2);
        return simpleDateFormat2;
    }
}
