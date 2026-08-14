package com.taobao.opentracing.impl;

import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class Utils {
    public static final AtomicInteger seqNo = new AtomicInteger(0);

    public static String traceId() {
        StringBuilder sb = new StringBuilder(8);
        long jCurrentTimeMillis = (System.currentTimeMillis() % 31622400000L) + 691200000;
        toBase58((seqNo.getAndIncrement() & Integer.MAX_VALUE) % 58, sb);
        toBase58(jCurrentTimeMillis, sb);
        sb.insert(0, "7");
        return sb.toString();
    }

    public static String urlEncode(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        boolean z = false;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '%') {
                sb.append("%25");
            } else if (cCharAt == ',') {
                sb.append("%2C");
            } else if (cCharAt == '=') {
                sb.append("%3D");
            } else if (cCharAt == '|') {
                sb.append("%7C");
            } else {
                sb.append(cCharAt);
            }
            z = true;
        }
        return z ? sb.toString() : str;
    }

    public static void toBase58(long j, StringBuilder sb) {
        do {
            long j2 = 58;
            sb.insert(0, "123456789ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz".charAt((int) (j % j2)));
            j /= j2;
        } while (j > 0);
    }
}
