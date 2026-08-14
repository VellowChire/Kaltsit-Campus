package io.unicorn.adapter.muise;

import android.app.Activity;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.config.WeexUnicornConfig;
import com.taobao.android.weex.ext.WeexInstanceUnicornExt;
import com.taobao.android.weex.ext.WeexInstanceWidgetExt;
import com.taobao.android.weex.ext.WeexUnicornExtendImpl;
import com.taobao.android.weex.instance.WeexCanalMainInstance;
import com.taobao.android.weex.instance.WeexCanalSubInstance;
import com.taobao.android.weex_framework.p1469ui.IRenderCompController;
import com.taobao.android.weex_framework.p1469ui.IRenderComponent;
import com.taobao.android.weex_framework.p1469ui.ISplashView;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.RunnableEx;
import com.taobao.android.weex_framework.util.WeexConfigUtil;
import com.taobao.android.weex_framework.util.WeexTracing;
import io.unicorn.adapter.UnicornAdapterJNI;
import io.unicorn.embedding.android.RenderMode;
import io.unicorn.embedding.android.SplashScreen;
import io.unicorn.embedding.android.TransparencyMode;
import io.unicorn.embedding.android.UnicornComponent;
import io.unicorn.embedding.engine.FlutterEngine;
import io.unicorn.embedding.engine.FlutterEngineCache;
import io.unicorn.embedding.engine.FlutterJNI;
import io.unicorn.embedding.engine.FlutterShellArgs;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public class UnicornMuiseJNI {
    private static final String PREFIX_ENGINE_ID = "Weex_";

    private static native void nativeBindUnicornEngineId(long j, long j2);

    private static native void nativeDestroyRenderEngine(long j);

    private static native HashMap<String, String> nativeGetUnicornMuiseFirstScreenInfo(long j, boolean z);

    private static native void nativeInitAfterSDKLoad();

    public static void updateWidgetUnicornComponent(WeexInstanceImpl weexInstanceImpl, String str, double d, double d2, int i) {
    }

    public static int getUnicornAverageFPS(WeexInstanceImpl weexInstanceImpl) {
        WeexUnicornExtendImpl weexUnicornExtendImpl;
        IRenderComponent unicornRenderComp;
        if (weexInstanceImpl == null || (weexUnicornExtendImpl = (WeexUnicornExtendImpl) weexInstanceImpl.getExtend(WeexInstanceUnicornExt.class)) == null || (unicornRenderComp = weexUnicornExtendImpl.getUnicornRenderComp()) == null) {
            return 0;
        }
        return unicornRenderComp.getAverageFPS();
    }

    public static void createUnicornEngineGroup(WeexInstanceImpl weexInstanceImpl) {
        WeexCanalMainInstance weexCanalMainInstance = (WeexCanalMainInstance) weexInstanceImpl;
        weexCanalMainInstance.setEngineGroup(new WeexEngineGroup(weexInstanceImpl.getContext(), null, (String[]) weexCanalMainInstance.getUnicornConfigStrings().toArray(new String[0])));
    }

    @WorkerThread
    public static void createUnicornComponentController(final WeexInstanceImpl weexInstanceImpl, final long j) {
        WeexTracing.begin("createUnicornComponentController");
        ((WeexUnicornExtendImpl) weexInstanceImpl.getExtend(WeexInstanceUnicornExt.class)).bindRenderCompController(new IRenderCompController() { // from class: io.unicorn.adapter.muise.UnicornMuiseJNI.1
            @Override // com.taobao.android.weex_framework.p1469ui.IRenderCompController
            @NonNull
            @MainThread
            public void createDelayedRenderComponent(WeexInstanceImpl weexInstanceImpl2) {
                UnicornMuiseJNI.createUnicornComponent(weexInstanceImpl, j);
            }
        });
        WeexTracing.end("createUnicornComponentController");
    }

    public static void createUnicornComponent(WeexInstanceImpl weexInstanceImpl, long j) {
        String strCreateEngine;
        FlutterEngine flutterEngineCreateUnicornEngine;
        WeexTracing.begin("createUnicornComponent");
        int instanceId = weexInstanceImpl.getInstanceId();
        final WeexUnicornExtendImpl weexUnicornExtendImpl = (WeexUnicornExtendImpl) weexInstanceImpl.getExtend(WeexInstanceUnicornExt.class);
        boolean zIsEmbedChild = weexUnicornExtendImpl.isEmbedChild();
        ArrayList arrayList = new ArrayList(weexUnicornExtendImpl.getUnicornConfigs());
        Context context = weexInstanceImpl.getContext();
        if ((context instanceof Activity) && "com.unicorn.playground".equals(context.getPackageName())) {
            Activity activity = (Activity) context;
            if (activity.getIntent() != null) {
                arrayList.addAll(Arrays.asList(FlutterShellArgs.fromIntent(activity.getIntent()).toArray()));
            }
        }
        boolean z = weexInstanceImpl instanceof WeexCanalSubInstance;
        boolean z2 = false;
        if (z) {
            strCreateEngine = ((WeexCanalSubInstance) weexInstanceImpl).createEngine((String[]) arrayList.toArray(new String[0]));
        } else {
            strCreateEngine = PREFIX_ENGINE_ID + instanceId;
        }
        if (zIsEmbedChild) {
            bindUnicornEngineId(FlutterEngineCache.getInstance().get(PREFIX_ENGINE_ID + weexUnicornExtendImpl.getEmbedParent().getInstanceId()).getFlutterJNI().getUnicornEngineId(), j);
            WeexTracing.end("createUnicornComponent");
            return;
        }
        if (z || !WeexConfigUtil.enableEngineReuse() || context == null) {
            flutterEngineCreateUnicornEngine = null;
        } else {
            flutterEngineCreateUnicornEngine = FlutterEngineCache.getInstance().getRecoveredEngine();
            if (flutterEngineCreateUnicornEngine != null) {
                WeexTracing.begin("reuseUnicornEngine");
                flutterEngineCreateUnicornEngine.reattach(context, (String[]) arrayList.toArray(new String[0]));
                FlutterEngineCache.getInstance().put(strCreateEngine, flutterEngineCreateUnicornEngine);
                WeexTracing.end("reuseUnicornEngine");
            }
        }
        if (flutterEngineCreateUnicornEngine == null) {
            boolean z3 = arrayList.contains("--enable-async-shell-setup2=true") && !z;
            if (z3) {
                arrayList.add("--use-async-setup=true");
                flutterEngineCreateUnicornEngine = createUnicornEngineAsync(weexInstanceImpl, (String[]) arrayList.toArray(new String[0]), strCreateEngine, j, weexUnicornExtendImpl);
            } else {
                flutterEngineCreateUnicornEngine = createUnicornEngine(weexInstanceImpl, strCreateEngine, (String[]) arrayList.toArray(new String[0]));
            }
            z2 = z3;
        }
        flutterEngineCreateUnicornEngine.setCanBeCached(!z);
        flutterEngineCreateUnicornEngine.addEngineLifecycleListener(new FlutterEngine.EngineLifecycleListener() { // from class: io.unicorn.adapter.muise.UnicornMuiseJNI.2
            @Override // io.unicorn.embedding.engine.FlutterEngine.EngineLifecycleListener
            public void onPreEngineRestart() {
            }

            @Override // io.unicorn.embedding.engine.FlutterEngine.EngineLifecycleListener
            public void onEngineWillDestroy() {
                Map<Integer, WeexInstance> embedInstances = weexUnicornExtendImpl.getEmbedInstances();
                Iterator<Map.Entry<Integer, WeexInstance>> it = embedInstances.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().destroy();
                }
                embedInstances.clear();
            }
        });
        if (!z2) {
            bindUnicornComponentWithEngine(flutterEngineCreateUnicornEngine, strCreateEngine, weexInstanceImpl, j, weexUnicornExtendImpl);
        }
        WeexTracing.end("createUnicornComponent");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void bindUnicornComponentWithEngine(FlutterEngine flutterEngine, String str, WeexInstanceImpl weexInstanceImpl, long j, WeexUnicornExtendImpl weexUnicornExtendImpl) {
        WeexTracing.begin("bindUnicornComponentWithEngine");
        bindUnicornEngineId(flutterEngine.getFlutterJNI().getUnicornEngineId(), j);
        flutterEngine.getPlatformViewsController().setWeexInstance(weexInstanceImpl);
        UnicornComponent.CachedEngineComponentBuilder cachedEngineComponentBuilderDestroyEngineWithComponent = UnicornComponent.withCachedEngine(str).destroyEngineWithComponent(true);
        WeexUnicornConfig unicornConfig = weexInstanceImpl.getInstanceConfig().getUnicornConfig();
        if (unicornConfig == null) {
            unicornConfig = new WeexUnicornConfig();
        }
        RenderMode renderMode = RenderMode.surface;
        if (unicornConfig.getRenderMode() == WeexUnicornConfig.RenderMode.texture) {
            renderMode = RenderMode.texture;
        } else if (unicornConfig.getRenderMode() == WeexUnicornConfig.RenderMode.image) {
            renderMode = RenderMode.image;
        } else if (unicornConfig.getRenderMode() == WeexUnicornConfig.RenderMode.offscreen) {
            renderMode = RenderMode.offscreen;
        }
        cachedEngineComponentBuilderDestroyEngineWithComponent.renderMode(renderMode);
        if (unicornConfig.isTransparent()) {
            cachedEngineComponentBuilderDestroyEngineWithComponent.transparencyMode(TransparencyMode.transparent);
        }
        final ISplashView splashView = weexUnicornExtendImpl.getSplashView();
        if (splashView != null) {
            cachedEngineComponentBuilderDestroyEngineWithComponent.splash(new SplashScreen() { // from class: io.unicorn.adapter.muise.UnicornMuiseJNI.3
                @Override // io.unicorn.embedding.android.SplashScreen
                public boolean doesSplashViewRememberItsTransition() {
                    return false;
                }

                @Override // io.unicorn.embedding.android.SplashScreen
                public Bundle saveSplashScreenState() {
                    return null;
                }

                @Override // io.unicorn.embedding.android.SplashScreen
                @Nullable
                public View createSplashView(@NonNull Context context, @Nullable Bundle bundle) {
                    return splashView.createSplashView(context, bundle);
                }

                @Override // io.unicorn.embedding.android.SplashScreen
                public void transitionToFlutter(@NonNull Runnable runnable) {
                    splashView.transitionToFlutter(runnable);
                }
            });
        }
        UnicornComponent unicornComponentBuild = cachedEngineComponentBuilderDestroyEngineWithComponent.build(weexInstanceImpl.getContext());
        unicornComponentBuild.setRenderContextNativePtr(j);
        weexUnicornExtendImpl.bindRenderComponent(unicornComponentBuild);
        WeexTracing.end("bindUnicornComponentWithEngine");
    }

    public static void createEmbedUnicornComponent(WeexInstanceImpl weexInstanceImpl, String str, double d, double d2, int i) {
        if (weexInstanceImpl == null || weexInstanceImpl.isDestroyed()) {
            return;
        }
        WeexInstance weexInstanceCreateEmbedInstance = ((WeexUnicornExtendImpl) weexInstanceImpl.getExtend(WeexInstanceUnicornExt.class)).createEmbedInstance(weexInstanceImpl.getContext(), str, i, (float) d, (float) d2);
        weexInstanceCreateEmbedInstance.initWithURL(str);
        weexInstanceCreateEmbedInstance.render(null);
    }

    public static void createEmbedUnicornComponentAsync(final WeexInstanceImpl weexInstanceImpl, final String str, final double d, final double d2, final int i) {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new RunnableEx() { // from class: io.unicorn.adapter.muise.UnicornMuiseJNI.4
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                if (weexInstanceImpl == null) {
                    return;
                }
                WeexTracing.begin("createEmbedUnicornComponentAsync");
                synchronized (weexInstanceImpl) {
                    try {
                        if (weexInstanceImpl.isDestroyed()) {
                            WeexTracing.end("createEmbedUnicornComponentAsync");
                            return;
                        }
                        WeexInstance weexInstanceCreateEmbedInstanceAsync = ((WeexUnicornExtendImpl) weexInstanceImpl.getExtend(WeexInstanceUnicornExt.class)).createEmbedInstanceAsync(weexInstanceImpl.getContext(), str, i, (float) d, (float) d2);
                        weexInstanceCreateEmbedInstanceAsync.initWithURL(str);
                        weexInstanceCreateEmbedInstanceAsync.render(null);
                        WeexTracing.end("createEmbedUnicornComponentAsync");
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    public static void destroyEmbedUnicornComponent(WeexInstanceImpl weexInstanceImpl, int i) {
        destroyExternalUnicornComponent(weexInstanceImpl, i);
    }

    public static void updateEmbedUnicornComponent(WeexInstanceImpl weexInstanceImpl, String str, double d, double d2, int i) {
        destroyEmbedUnicornComponent(weexInstanceImpl, i);
        createEmbedUnicornComponent(weexInstanceImpl, str, d, d2, i);
    }

    public static void createWidgetUnicornComponent(WeexInstanceImpl weexInstanceImpl, double d, double d2, int i, HashMap<String, String> map) {
        ((WeexInstanceWidgetExt) weexInstanceImpl.getExtend(WeexInstanceWidgetExt.class)).createWidgetComponent(i, map);
    }

    public static void destroyWidgetUnicornComponent(WeexInstanceImpl weexInstanceImpl, int i) {
        destroyExternalUnicornComponent(weexInstanceImpl, i);
    }

    public static void destroyExternalUnicornComponent(WeexInstanceImpl weexInstanceImpl, int i) {
        if (weexInstanceImpl == null) {
            return;
        }
        ((WeexInstanceWidgetExt) weexInstanceImpl.getExtend(WeexInstanceWidgetExt.class)).destroyWidgetComponent(i);
        WeexUnicornExtendImpl weexUnicornExtendImpl = (WeexUnicornExtendImpl) weexInstanceImpl.getExtend(WeexInstanceUnicornExt.class);
        WeexInstance embedInstance = weexUnicornExtendImpl.getEmbedInstance(i);
        if (embedInstance == null) {
            return;
        }
        weexUnicornExtendImpl.removeEmbedInstance(i);
        embedInstance.destroy();
    }

    private static FlutterEngine createUnicornEngineAsync(final WeexInstanceImpl weexInstanceImpl, String[] strArr, final String str, final long j, final WeexUnicornExtendImpl weexUnicornExtendImpl) {
        WeexTracing.begin("createUnicornEngine");
        Context context = weexInstanceImpl.getContext();
        FlutterEngine flutterEngine = FlutterEngineCache.getInstance().get(str);
        if (flutterEngine == null && UnicornAdapterJNI.instance().libraryLoaded() && context != null) {
            final FlutterEngine flutterEngine2 = new FlutterEngine(context, true);
            MUSLog.m78524e("create engine async put engine with id:" + str);
            FlutterEngineCache.getInstance().put(str, flutterEngine2);
            flutterEngine2.addShellSetupListener(new FlutterJNI.ShellSetupListener() { // from class: io.unicorn.adapter.muise.UnicornMuiseJNI.5
                @Override // io.unicorn.embedding.engine.FlutterJNI.ShellSetupListener
                public void onReady() {
                    if (weexInstanceImpl.isDestroyed()) {
                        MUSLog.m78524e("shell async onReady return, isDestroyed");
                        flutterEngine2.destroy();
                        FlutterEngineCache.getInstance().remove(str);
                    } else {
                        MUSLog.m78524e("shell async onReady success");
                        UnicornMuiseJNI.bindUnicornComponentWithEngine(flutterEngine2, str, weexInstanceImpl, j, weexUnicornExtendImpl);
                    }
                }
            });
            flutterEngine2.asyncAttachToEngine(context, strArr);
            flutterEngine = flutterEngine2;
        }
        WeexTracing.end("createUnicornEngine");
        return flutterEngine;
    }

    private static FlutterEngine createUnicornEngine(WeexInstanceImpl weexInstanceImpl, String str, String[] strArr) {
        WeexTracing.begin("createUnicornEngine");
        Context context = weexInstanceImpl.getContext();
        FlutterEngine flutterEngine = FlutterEngineCache.getInstance().get(str);
        if (flutterEngine == null && UnicornAdapterJNI.instance().libraryLoaded() && context != null) {
            flutterEngine = new FlutterEngine(context, (String[]) null, strArr);
            FlutterEngineCache.getInstance().put(str, flutterEngine);
        }
        WeexTracing.end("createUnicornEngine");
        return flutterEngine;
    }

    public static void initAfterSDKLoad() {
        try {
            nativeInitAfterSDKLoad();
        } catch (Throwable th) {
            MUSLog.m78528e(th);
        }
    }

    private static void bindUnicornEngineId(long j, long j2) {
        if (j != 0) {
            nativeBindUnicornEngineId(j, j2);
        }
    }

    public static HashMap<String, String> getUnicornMuiseFirstScreenInfo(long j) {
        return nativeGetUnicornMuiseFirstScreenInfo(j, true);
    }

    public static HashMap<String, String> getPerformanceInfo(long j) {
        return nativeGetUnicornMuiseFirstScreenInfo(j, false);
    }

    public static void destroyRenderEngine(long j) {
        nativeDestroyRenderEngine(j);
    }
}
