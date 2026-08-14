package com.octopus.p1218ad.internal.p1261d;

import android.text.TextUtils;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.octopus.ad.internal.d.e */
/* JADX INFO: compiled from: GetRequest.java */
/* JADX INFO: loaded from: classes6.dex */
class C17269e {

    /* JADX INFO: renamed from: d */
    private static final Pattern f63827d = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");

    /* JADX INFO: renamed from: e */
    private static final Pattern f63828e = Pattern.compile("GET /(.*) HTTP");

    /* JADX INFO: renamed from: a */
    public final String f63829a;

    /* JADX INFO: renamed from: b */
    public final long f63830b;

    /* JADX INFO: renamed from: c */
    public final boolean f63831c;

    public C17269e(String str) {
        C17278n.m75292a(str);
        long jM75231a = m75231a(str);
        this.f63830b = Math.max(0L, jM75231a);
        this.f63831c = jM75231a >= 0;
        this.f63829a = m75233b(str);
    }

    /* JADX INFO: renamed from: a */
    public static C17269e m75232a(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (!TextUtils.isEmpty(line)) {
                sb.append(line);
                sb.append('\n');
            } else {
                return new C17269e(sb.toString());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private long m75231a(String str) {
        Matcher matcher = f63827d.matcher(str);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return -1L;
    }

    /* JADX INFO: renamed from: b */
    private String m75233b(String str) {
        Matcher matcher = f63828e.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("Invalid request `" + str + "`: url not found!");
    }

    public String toString() {
        return "GetRequest{rangeOffset=" + this.f63830b + ", partial=" + this.f63831c + ", uri='" + this.f63829a + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
