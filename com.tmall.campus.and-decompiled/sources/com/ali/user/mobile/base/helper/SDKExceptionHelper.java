package com.ali.user.mobile.base.helper;

import android.text.TextUtils;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.security.biz.C2950R;
import com.ali.user.mobile.utils.MainThreadExecutor;
import com.taobao.login4android.utils.ToastUtil;

/* JADX INFO: loaded from: classes.dex */
public class SDKExceptionHelper {
    private static SDKExceptionHelper instance = new SDKExceptionHelper();

    private SDKExceptionHelper() {
    }

    public static SDKExceptionHelper getInstance() {
        return instance;
    }

    private void toast(final String str) {
        MainThreadExecutor.execute(new Runnable() { // from class: com.ali.user.mobile.base.helper.SDKExceptionHelper.1
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    ToastUtil.showToast(DataProviderFactory.getApplicationContext(), str, 0);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    public void rpcExceptionHandler(Throwable th) {
        th.printStackTrace();
        toast(DataProviderFactory.getApplicationContext().getString(C2950R.string.aliuser_network_error));
    }
}
