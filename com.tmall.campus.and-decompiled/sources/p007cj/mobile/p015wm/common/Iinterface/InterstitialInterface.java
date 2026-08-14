package p007cj.mobile.p015wm.common.Iinterface;

import android.content.Context;
import java.util.Map;
import p007cj.mobile.p015wm.common.Ibase.IBaseInterface;

/* JADX INFO: loaded from: classes.dex */
public interface InterstitialInterface extends IBaseInterface<InterstitialInterface> {
    void close();

    void destroy();

    Map getAdInfo();

    @Override // p007cj.mobile.p015wm.common.Ibase.IBaseInterface
    boolean isReady();

    void load();

    void show(Context context);
}
