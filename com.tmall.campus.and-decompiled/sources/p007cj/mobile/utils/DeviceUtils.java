package p007cj.mobile.utils;

import android.content.Context;
import androidx.annotation.NonNull;
import p007cj.mobile.utils.OAIDOldHelper;

/* JADX INFO: loaded from: classes.dex */
public class DeviceUtils {
    public static void getOaid(final Context context) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.utils.DeviceUtils.1
            @Override // java.lang.Runnable
            public void run() {
                if (SPUtils.getString(context, "cj-oaid").equals("")) {
                    try {
                        Class.forName("com.bun.miitmdid.core.MdidSdkHelper");
                        Class.forName("com.bun.miitmdid.core.ErrorCode");
                        Class.forName("com.bun.miitmdid.interfaces.IIdentifierListener");
                        Class.forName("com.bun.miitmdid.interfaces.IdSupplier");
                        new OAIDOldHelper(new OAIDOldHelper.AppIdsUpdater() { // from class: cj.mobile.utils.DeviceUtils.1.1
                            @Override // cj.mobile.utils.OAIDOldHelper.AppIdsUpdater
                            public void OnError(@NonNull String str) {
                                LogUtils.logV("cj-oaid-error", str);
                            }

                            @Override // cj.mobile.utils.OAIDOldHelper.AppIdsUpdater
                            public void OnIdsAvalid(@NonNull String str) {
                                SPUtils.putString(context, "cj-oaid", str);
                                LogUtils.logV("cj-oaid-success", str);
                            }
                        }).getDeviceIds(context);
                    } catch (Exception e) {
                        LogUtils.logV("oaid-e", e.getLocalizedMessage());
                    }
                }
            }
        });
    }
}
