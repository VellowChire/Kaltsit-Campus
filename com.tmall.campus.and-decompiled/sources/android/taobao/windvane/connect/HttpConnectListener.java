package android.taobao.windvane.connect;

/* JADX INFO: loaded from: classes.dex */
public abstract class HttpConnectListener<T> {
    public abstract void onError(int i, String str);

    public abstract void onFinish(T t, int i);

    public void onProcess(int i) {
    }

    public void onStart() {
    }
}
