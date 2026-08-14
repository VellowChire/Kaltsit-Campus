package p007cj.mobile;

import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes.dex */
public final class _gw extends Exception {

    /* JADX INFO: renamed from: _a */
    public HttpURLConnection f1278_a;

    public _gw(String str) {
        super(str);
    }

    public _gw(String str, HttpURLConnection httpURLConnection) {
        super(str);
        this.f1278_a = httpURLConnection;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        StringBuilder sb = new StringBuilder(String.valueOf(super.getMessage()));
        try {
            if (this.f1278_a != null) {
                sb.append(' ');
                sb.append('[');
                sb.append(this.f1278_a.toString());
                sb.append(']');
            }
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return getMessage();
    }
}
