package p007cj.mobile.p015wm.common.Iinterface;

import android.content.Context;
import java.util.Map;
import p007cj.mobile.p015wm.common.Ibase.IBaseInterface;

/* JADX INFO: loaded from: classes.dex */
public interface IRewordInterface extends IBaseInterface<IRewordInterface> {
    void destroy();

    Map getAdInfo();

    void load();

    void show(Context context);
}
