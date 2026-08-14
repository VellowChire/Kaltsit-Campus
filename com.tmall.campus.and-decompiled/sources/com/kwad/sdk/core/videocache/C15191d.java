package com.kwad.sdk.core.videocache;

import android.text.TextUtils;
import com.kwad.sdk.utils.C15571az;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.kwad.sdk.core.videocache.d */
/* JADX INFO: loaded from: classes5.dex */
final class C15191d {
    private static final Pattern aZR = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");
    private static final Pattern aZS = Pattern.compile("GET /(.*) HTTP");
    public final long aZT;
    public final boolean aZU;
    public final String uri;

    private C15191d(String str) {
        C15571az.m71064hY(str);
        long jM69353fv = m69353fv(str);
        this.aZT = Math.max(0L, jM69353fv);
        this.aZU = jM69353fv >= 0;
        this.uri = m69354fw(str);
    }

    /* JADX INFO: renamed from: b */
    public static C15191d m69352b(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (!TextUtils.isEmpty(line)) {
                sb.append(line);
                sb.append('\n');
            } else {
                return new C15191d(sb.toString());
            }
        }
    }

    /* JADX INFO: renamed from: fv */
    private static long m69353fv(String str) {
        Matcher matcher = aZR.matcher(str);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return -1L;
    }

    /* JADX INFO: renamed from: fw */
    private static String m69354fw(String str) {
        Matcher matcher = aZS.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("Invalid request `" + str + "`: url not found!");
    }

    public final String toString() {
        return "GetRequest{rangeOffset=" + this.aZT + ", partial=" + this.aZU + ", uri='" + this.uri + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
