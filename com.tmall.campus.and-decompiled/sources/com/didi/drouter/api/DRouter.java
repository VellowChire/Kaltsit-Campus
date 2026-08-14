package com.didi.drouter.api;

import android.app.Application;
import androidx.annotation.NonNull;
import com.didi.drouter.router.Request;
import com.didi.drouter.service.ServiceLoader;
import com.didi.drouter.store.RouterStore;
import com.didi.drouter.utils.SystemUtil;

/* JADX INFO: loaded from: classes4.dex */
public class DRouter {
    public static Application getContext() {
        return SystemUtil.getApplication();
    }

    public static void init(Application application) {
        SystemUtil.setApplication(application);
        RouterStore.checkAndLoad("host", true);
    }

    @NonNull
    public static Request build(String uri) {
        return Request.build(uri);
    }

    @NonNull
    public static <T> ServiceLoader<T> build(Class<T> function) {
        return ServiceLoader.build(function);
    }
}
