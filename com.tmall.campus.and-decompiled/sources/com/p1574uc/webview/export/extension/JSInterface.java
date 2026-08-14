package com.p1574uc.webview.export.extension;

import android.webkit.ValueCallback;
import com.p1574uc.webview.base.IExtender;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.base.annotations.Reflection;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public abstract class JSInterface implements IExtender {
    private AtomicBoolean mInited = new AtomicBoolean(false);
    private Object mJSInterfaceImpl;
    private JSRoute mLastJSRoute;
    private Object mLastJSRouteImpl;

    @Override // com.p1574uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        return null;
    }

    @Api
    public static boolean enableMultiRenderJsRoute() {
        try {
            Object objInvoke = Sdk2CoreHost.impl().invoke(7, new Object[0]);
            if (objInvoke != null) {
                return ((Boolean) objInvoke).booleanValue();
            }
        } catch (Exception e) {
            Log.m81518e("JSInterface", "enableMultiRenderJsRoute", e);
        }
        return false;
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public class JSRoute implements IExtender {
        private Object mJSRouteImpl;

        @Override // com.p1574uc.webview.base.IExtender
        public Object invoke(int i, Object[] objArr) {
            return null;
        }

        public JSRoute(Object obj) {
            this.mJSRouteImpl = obj;
        }

        public void send(Object[] objArr, ValueCallback<Boolean> valueCallback) {
            try {
                Sdk2CoreHost.impl().sendMessageToJS(this.mJSRouteImpl, objArr, valueCallback);
            } catch (Exception e) {
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(Boolean.FALSE);
                }
                Log.m81518e("JSInterface", "send", e);
            }
        }

        public IRouteID getID() {
            try {
                Object objInvoke = Sdk2CoreHost.impl().invoke(1, new Object[]{this.mJSRouteImpl});
                if (objInvoke instanceof IRouteID) {
                    return (IRouteID) objInvoke;
                }
                return null;
            } catch (Exception e) {
                Log.m81518e("JSInterface", "getJSRouteId", e);
                return null;
            }
        }
    }

    public String getUrl() {
        try {
            return Sdk2CoreHost.impl().getUrlFromJSInterface(getImpl());
        } catch (IllegalStateException e) {
            throw new RuntimeException(e);
        } catch (Exception e2) {
            Log.m81518e("JSInterface", "getUrl", e2);
            return null;
        }
    }

    public JSRoute getJSRoute() {
        try {
            Object jSRoute = Sdk2CoreHost.impl().getJSRoute(getImpl());
            if (jSRoute != this.mLastJSRouteImpl) {
                this.mLastJSRouteImpl = jSRoute;
                this.mLastJSRoute = new JSRoute(jSRoute);
            }
            return this.mLastJSRoute;
        } catch (IllegalStateException e) {
            throw new RuntimeException(e);
        } catch (Exception e2) {
            Log.m81518e("JSInterface", "getJSRoute", e2);
            return null;
        }
    }

    @Reflection
    public Object getImpl() {
        ensureInit();
        return this.mJSInterfaceImpl;
    }

    private void ensureInit() {
        if (this.mInited.get()) {
            return;
        }
        synchronized (this) {
            if (!this.mInited.get()) {
                try {
                    this.mJSInterfaceImpl = Sdk2CoreHost.impl().createJSInterface(this);
                } catch (Exception e) {
                    Log.m81518e("JSInterface", "JSInterface", e);
                }
                this.mInited.set(true);
            }
        }
    }
}
