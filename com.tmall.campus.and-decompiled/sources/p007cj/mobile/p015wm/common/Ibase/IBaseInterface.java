package p007cj.mobile.p015wm.common.Ibase;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public interface IBaseInterface<T> {
    String getCurrentVCode();

    int getECPM();

    String getRequestId();

    boolean isReady();

    void sendLossNotificationWithInfo(Bundle bundle);

    void sendWinNotificationWithInfo(Bundle bundle);

    void setImplement(T t);
}
