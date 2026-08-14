package android.taobao.windvane.webview;

/* JADX INFO: loaded from: classes.dex */
public class CoreEventCallbackResult {
    public final String msg;
    public final int type;

    public CoreEventCallbackResult(int i, String str) {
        this.type = i;
        this.msg = str;
    }

    public static CoreEventCallbackResult result(int i, String str) {
        return new CoreEventCallbackResult(i, str);
    }
}
