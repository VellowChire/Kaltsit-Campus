package com.alibaba.android.bindingx.plugin.android;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.bindingx.core.BindingXCore;
import com.alibaba.android.bindingx.core.IEventHandler;
import com.alibaba.android.bindingx.core.LogProxy;
import com.alibaba.android.bindingx.core.PlatformManager;
import com.alibaba.android.bindingx.core.internal.Utils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class NativeBindingX {
    public BindingXCore mBindingXCore;

    public static NativeBindingX create(@Nullable NativeViewFinder nativeViewFinder, @Nullable PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @Nullable INativeViewUpdater iNativeViewUpdater, @Nullable PlatformManager.IScrollFactory iScrollFactory) {
        return new NativeBindingX(nativeViewFinder, iDeviceResolutionTranslator, iNativeViewUpdater, iScrollFactory);
    }

    public NativeBindingX(@Nullable NativeViewFinder nativeViewFinder, @Nullable PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @Nullable INativeViewUpdater iNativeViewUpdater, @Nullable PlatformManager.IScrollFactory iScrollFactory) {
        PlatformManager.IViewUpdater viewUpdaterProxy;
        nativeViewFinder = nativeViewFinder == null ? new NativeViewFinder() { // from class: com.alibaba.android.bindingx.plugin.android.NativeBindingX.1
            @Override // com.alibaba.android.bindingx.plugin.android.NativeViewFinder
            public View findViewBy(View view, String str) {
                int identifier;
                if (view == null || TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    identifier = Integer.parseInt(str);
                } catch (Throwable unused) {
                    Context context = view.getContext();
                    identifier = context.getResources().getIdentifier(str, "id", context.getPackageName());
                }
                if (identifier > 0) {
                    return view.findViewById(identifier);
                }
                return null;
            }
        } : nativeViewFinder;
        iDeviceResolutionTranslator = iDeviceResolutionTranslator == null ? new PlatformManager.IDeviceResolutionTranslator() { // from class: com.alibaba.android.bindingx.plugin.android.NativeBindingX.2
            @Override // com.alibaba.android.bindingx.core.PlatformManager.IDeviceResolutionTranslator
            public double nativeToWeb(double d, Object... objArr) {
                return d;
            }

            @Override // com.alibaba.android.bindingx.core.PlatformManager.IDeviceResolutionTranslator
            public double webToNative(double d, Object... objArr) {
                return d;
            }
        } : iDeviceResolutionTranslator;
        if (iNativeViewUpdater == null) {
            viewUpdaterProxy = new PlatformManager.IViewUpdater() { // from class: com.alibaba.android.bindingx.plugin.android.NativeBindingX.3
                @Override // com.alibaba.android.bindingx.core.PlatformManager.IViewUpdater
                public void synchronouslyUpdateViewOnUIThread(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator2, @NonNull Map<String, Object> map, Object... objArr) {
                    NativeViewUpdateService.findUpdater(str).update(view, str, obj, iDeviceResolutionTranslator2, map);
                }
            };
        } else {
            viewUpdaterProxy = new ViewUpdaterProxy(iNativeViewUpdater);
        }
        BindingXCore bindingXCore = new BindingXCore(createPlatformManager(new ViewFinderProxy(nativeViewFinder), iDeviceResolutionTranslator, viewUpdaterProxy, iScrollFactory));
        this.mBindingXCore = bindingXCore;
        bindingXCore.registerEventHandler("scroll", new BindingXCore.ObjectCreator<IEventHandler, Context, PlatformManager>() { // from class: com.alibaba.android.bindingx.plugin.android.NativeBindingX.4
            @Override // com.alibaba.android.bindingx.core.BindingXCore.ObjectCreator
            public IEventHandler createWith(@NonNull Context context, @NonNull PlatformManager platformManager, Object... objArr) {
                return new BindingXScrollHandler(context, platformManager, objArr);
            }
        });
    }

    public Map<String, Object> bind(View view, Map<String, Object> map, final NativeCallback nativeCallback) {
        if (view == null) {
            LogProxy.m1875e("params invalid. view is null");
            return Collections.emptyMap();
        }
        if (map == null) {
            map = Collections.emptyMap();
        }
        String strDoBind = this.mBindingXCore.doBind(view.getContext(), null, map, new BindingXCore.JavaScriptCallback() { // from class: com.alibaba.android.bindingx.plugin.android.NativeBindingX.5
            @Override // com.alibaba.android.bindingx.core.BindingXCore.JavaScriptCallback
            public void callback(Object obj) {
                NativeCallback nativeCallback2 = nativeCallback;
                if (nativeCallback2 == null || !(obj instanceof Map)) {
                    return;
                }
                nativeCallback2.callback((Map) obj);
            }
        }, view);
        HashMap map2 = new HashMap(2);
        map2.put("token", strDoBind);
        map2.put("eventType", Utils.getStringValue(map, "eventType"));
        return map2;
    }

    public void unbind(Map<String, Object> map) {
        BindingXCore bindingXCore = this.mBindingXCore;
        if (bindingXCore != null) {
            bindingXCore.doUnbind(map);
        }
    }

    public void onDestroy() {
        BindingXCore bindingXCore = this.mBindingXCore;
        if (bindingXCore != null) {
            bindingXCore.doRelease();
            this.mBindingXCore = null;
            NativeViewUpdateService.clearCallbacks();
        }
    }

    public final PlatformManager createPlatformManager(@NonNull PlatformManager.IViewFinder iViewFinder, @NonNull PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull PlatformManager.IViewUpdater iViewUpdater, @Nullable PlatformManager.IScrollFactory iScrollFactory) {
        return new PlatformManager.Builder().withViewFinder(iViewFinder).withDeviceResolutionTranslator(iDeviceResolutionTranslator).withViewUpdater(iViewUpdater).withScrollFactory(iScrollFactory).build();
    }

    public static class ViewFinderProxy implements PlatformManager.IViewFinder {
        public NativeViewFinder mNativeViewFinder;

        public ViewFinderProxy(@NonNull NativeViewFinder nativeViewFinder) {
            this.mNativeViewFinder = nativeViewFinder;
        }

        @Override // com.alibaba.android.bindingx.core.PlatformManager.IViewFinder
        @Nullable
        public View findViewBy(String str, Object... objArr) {
            if (objArr == null || objArr.length <= 0) {
                return null;
            }
            Object obj = objArr[0];
            if (obj instanceof View) {
                return this.mNativeViewFinder.findViewBy((View) obj, str);
            }
            return null;
        }
    }

    public static class ViewUpdaterProxy implements PlatformManager.IViewUpdater {
        public INativeViewUpdater mNativeViewUpdater;

        public ViewUpdaterProxy(@NonNull INativeViewUpdater iNativeViewUpdater) {
            this.mNativeViewUpdater = iNativeViewUpdater;
        }

        @Override // com.alibaba.android.bindingx.core.PlatformManager.IViewUpdater
        public void synchronouslyUpdateViewOnUIThread(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull Map<String, Object> map, Object... objArr) {
            INativeViewUpdater iNativeViewUpdater = this.mNativeViewUpdater;
            if (iNativeViewUpdater != null) {
                iNativeViewUpdater.update(view, str, obj, iDeviceResolutionTranslator, map);
            }
        }
    }
}
