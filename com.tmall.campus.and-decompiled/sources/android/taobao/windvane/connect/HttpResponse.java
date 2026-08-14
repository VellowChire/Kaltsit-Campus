package android.taobao.windvane.connect;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class HttpResponse {
    public int httpCode = 0;
    public String errorMsg = null;
    public Map<String, String> headers = new HashMap();
    public byte[] data = null;

    public boolean isSuccess() {
        return this.httpCode == 200;
    }

    public void setHttpCode(int i) {
        this.httpCode = i;
    }

    public void addHeader(String str, String str2) {
        this.headers.put(str, str2);
    }

    public byte[] getData() {
        return this.data;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }
}
