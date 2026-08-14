package com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h;

import android.text.TextUtils;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.d */
/* JADX INFO: loaded from: classes7.dex */
class C23365d {

    /* JADX INFO: renamed from: a */
    private static final Pattern f73191a = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");

    /* JADX INFO: renamed from: b */
    private static final Pattern f73192b = Pattern.compile("GET /(.*) HTTP");

    /* JADX INFO: renamed from: c */
    public final String f73193c;

    /* JADX INFO: renamed from: d */
    public final long f73194d;

    /* JADX INFO: renamed from: e */
    public final boolean f73195e;

    public C23365d(String str) {
        C23373l.m80458a(str);
        long jM80397a = m80397a(str);
        this.f73194d = Math.max(0L, jM80397a);
        this.f73195e = jM80397a >= 0;
        this.f73193c = m80399b(str);
    }

    /* JADX INFO: renamed from: a */
    private long m80397a(String str) {
        Matcher matcher = f73191a.matcher(str);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return -1L;
    }

    /* JADX INFO: renamed from: a */
    public static C23365d m80398a(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (TextUtils.isEmpty(line)) {
                return new C23365d(sb.toString());
            }
            sb.append(line);
            sb.append('\n');
        }
    }

    /* JADX INFO: renamed from: b */
    private String m80399b(String str) {
        Matcher matcher = f73192b.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("Invalid request `" + str + "`: url not found!");
    }

    public String toString() {
        return "GetRequest{rangeOffset=" + this.f73194d + ", partial=" + this.f73195e + ", uri='" + this.f73193c + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
