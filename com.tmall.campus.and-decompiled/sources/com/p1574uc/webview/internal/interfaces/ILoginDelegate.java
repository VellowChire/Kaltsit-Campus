package com.p1574uc.webview.internal.interfaces;

import android.webkit.ValueCallback;
import com.p1574uc.webview.base.IExtender;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.export.extension.Sdk2CoreHost;
import java.util.HashMap;
import java.util.Vector;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class ILoginDelegate implements IExtender {
    @Override // com.p1574uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        return null;
    }

    public void onAddLogin(HashMap map) {
    }

    public void onRemoveLogin(HashMap map) {
    }

    public void onUpdateLogin(HashMap map) {
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static final class Instance {
        private static volatile ILoginDelegate sInstance;

        public static void set(ILoginDelegate iLoginDelegate) {
            try {
                Sdk2CoreHost.impl().setLoginDelegate(iLoginDelegate);
                sInstance = iLoginDelegate;
            } catch (Throwable th) {
                Log.m81522w("LoginDelegate", "set failed", th);
            }
        }

        public static ILoginDelegate get() {
            return sInstance;
        }
    }

    public void onGetLogins(HashMap map, ValueCallback<Vector<HashMap<String, String>>> valueCallback) {
        valueCallback.onReceiveValue(null);
    }
}
