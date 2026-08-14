package p007cj.mobile;

import android.text.TextUtils;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class _dx {

    /* JADX INFO: renamed from: _d */
    public static final Pattern f775_d = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");

    /* JADX INFO: renamed from: _e */
    public static final Pattern f776_e = Pattern.compile("GET /(.*) HTTP");

    /* JADX INFO: renamed from: _a */
    public final String f777_a;

    /* JADX INFO: renamed from: _b */
    public final long f778_b;

    /* JADX INFO: renamed from: _c */
    public final boolean f779_c;

    public _dx(String str) {
        _hx.m760_a(str);
        long jM588_a = m588_a(str);
        this.f778_b = Math.max(0L, jM588_a);
        this.f779_c = jM588_a >= 0;
        this.f777_a = m590_b(str);
    }

    /* JADX INFO: renamed from: _a */
    public static long m588_a(String str) {
        Matcher matcher = f775_d.matcher(str);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return -1L;
    }

    /* JADX INFO: renamed from: _a */
    public static _dx m589_a(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (TextUtils.isEmpty(line)) {
                return new _dx(sb.toString());
            }
            sb.append(line);
            sb.append('\n');
        }
    }

    /* JADX INFO: renamed from: _b */
    public static String m590_b(String str) {
        Matcher matcher = f776_e.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("Invalid request `" + str + "`: url not found!");
    }

    public final String toString() {
        StringBuilder sbM779_a = _ib.m779_a("GetRequest{rangeOffset=");
        sbM779_a.append(this.f778_b);
        sbM779_a.append(", partial=");
        sbM779_a.append(this.f779_c);
        sbM779_a.append(", uri='");
        sbM779_a.append(this.f777_a);
        sbM779_a.append(DinamicTokenizer.TokenSQ);
        sbM779_a.append(DinamicTokenizer.TokenRBR);
        return sbM779_a.toString();
    }
}
