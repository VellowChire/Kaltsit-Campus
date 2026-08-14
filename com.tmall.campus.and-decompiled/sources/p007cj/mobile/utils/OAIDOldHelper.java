package p007cj.mobile.utils;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bun.miitmdid.core.MdidSdkHelper;
import com.bun.miitmdid.interfaces.IIdentifierListener;
import com.bun.miitmdid.interfaces.IdSupplier;

/* JADX INFO: loaded from: classes.dex */
public class OAIDOldHelper implements IIdentifierListener {
    public AppIdsUpdater _listener;

    public interface AppIdsUpdater {
        void OnError(@NonNull String str);

        void OnIdsAvalid(@NonNull String str);
    }

    public OAIDOldHelper(AppIdsUpdater appIdsUpdater) {
        this._listener = appIdsUpdater;
    }

    private int CallFromReflect(Context context) {
        return MdidSdkHelper.InitSdk(context, true, this);
    }

    public void OnSupport(boolean z, IdSupplier idSupplier) {
        if (idSupplier == null) {
            return;
        }
        String str = idSupplier.getOAID();
        AppIdsUpdater appIdsUpdater = this._listener;
        if (appIdsUpdater != null) {
            appIdsUpdater.OnIdsAvalid(str);
        }
    }

    public void getDeviceIds(Context context) {
        System.currentTimeMillis();
        int iCallFromReflect = CallFromReflect(context);
        System.currentTimeMillis();
        if (iCallFromReflect == 1008612) {
            this._listener.OnError("不支持的设备");
            return;
        }
        if (iCallFromReflect == 1008613) {
            this._listener.OnError("加载配置文件出错");
            return;
        }
        if (iCallFromReflect == 1008611) {
            this._listener.OnError("不支持的设备厂商");
        } else if (iCallFromReflect != 1008614 && iCallFromReflect == 1008615) {
            this._listener.OnError("反射调用出错");
        }
    }
}
