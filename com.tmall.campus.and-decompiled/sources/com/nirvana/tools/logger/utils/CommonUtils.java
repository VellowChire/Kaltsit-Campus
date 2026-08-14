package com.nirvana.tools.logger.utils;

import com.ubixnow.ooooo.oOO000o;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes6.dex */
public class CommonUtils {
    public static String getLimitIntervalIndex(int i) {
        if (i == 0) {
            return getTodayData();
        }
        return getTodayData() + "-" + i + "-" + (Calendar.getInstance().get(11) / i);
    }

    public static String getTodayData() {
        return new SimpleDateFormat(oOO000o.OooO00o).format(new Date());
    }
}
