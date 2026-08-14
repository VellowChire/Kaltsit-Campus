package p007cj.mobile.utils;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface HttpCallback {
    void onError(IOException iOException);

    void onSuccess(String str);
}
