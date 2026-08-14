package com.didi.drouter.router;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.activity.result.ActivityResultLauncher;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.didi.drouter.router.RouterCallback;
import com.didi.drouter.store.RouterMeta;
import com.didi.drouter.utils.RouterExecutor;
import com.didi.drouter.utils.RouterLogger;

/* JADX INFO: loaded from: classes4.dex */
public class RouterDispatcher {
    public static void start(Request request, RouterMeta meta, Result result, RouterCallback callback) {
        RouterLogger.getCoreLogger().m55696d("request \"%s\", class \"%s\" start execute", request.getNumber(), meta.getSimpleClassName());
        int routerType = meta.getRouterType();
        if (routerType == 1) {
            startActivity(request, meta, result, callback);
            return;
        }
        if (routerType == 2) {
            startFragment(request, meta, result);
        } else if (routerType == 3) {
            startView(request, meta, result);
        } else {
            if (routerType != 4) {
                return;
            }
            startHandler(request, meta, result, callback);
        }
    }

    public static void startActivity(Request request, RouterMeta meta, Result result, RouterCallback callback) {
        Context context = request.getContext();
        Intent intent = meta.getIntent();
        if (intent == null) {
            intent = new Intent();
            Class<?> routerClass = meta.getRouterClass();
            if (routerClass != null) {
                intent.setClass(context, routerClass);
            } else {
                intent.setClassName(context, meta.getActivityClassName());
            }
        }
        if (request.getExtra().containsKey("router_start_activity_flags")) {
            intent.setFlags(request.getInt("router_start_activity_flags"));
        }
        boolean z = context instanceof Activity;
        if (!z) {
            intent.addFlags(268435456);
        }
        intent.putExtra("router_start_activity_request_number", request.getNumber());
        intent.putExtras(request.getExtra());
        boolean zContainsKey = request.getExtra().containsKey("router_start_activity_request_code");
        int i = zContainsKey ? request.getInt("router_start_activity_request_code") : 1024;
        ActivityResultLauncher<Intent> activityResultLauncher = request.launcher;
        if (activityResultLauncher != null) {
            activityResultLauncher.launch(intent);
        } else if (z && (callback instanceof RouterCallback.ActivityCallback)) {
            ActivityCompat2.startActivityForResult((Activity) context, intent, i, (RouterCallback.ActivityCallback) callback);
        } else if (z && zContainsKey) {
            ActivityCompat.startActivityForResult((Activity) context, intent, i, intent.getBundleExtra("router_start_activity_options"));
        } else {
            ContextCompat.startActivity(context, intent, intent.getBundleExtra("router_start_activity_options"));
        }
        int[] intArray = request.getIntArray("router_start_activity_animation");
        if (z && intArray != null && intArray.length == 2) {
            ((Activity) context).overridePendingTransition(intArray[0], intArray[1]);
        }
        result.isActivityStarted = true;
        if (meta.isHold() && callback != null) {
            RouterLogger.getCoreLogger().m55698w("request \"%s\" will be hold", request.getNumber());
            Monitor.startMonitor(request, result);
        } else {
            ResultAgent.release(request, "complete");
        }
    }

    public static void startFragment(Request request, RouterMeta meta, Result result) {
        result.routerClass = meta.getRouterClass();
        if (request.getExtra().getBoolean("router_start_fragment_new_instance", true)) {
            Object objNewInstance = meta.getRouterProxy() != null ? meta.getRouterProxy().newInstance(null) : null;
            if (objNewInstance instanceof Fragment) {
                Fragment fragment = (Fragment) objNewInstance;
                result.fragment = fragment;
                fragment.setArguments(request.getExtra());
            }
        }
        ResultAgent.release(request, "complete");
    }

    public static void startView(Request request, RouterMeta meta, Result result) {
        result.routerClass = meta.getRouterClass();
        if (request.getExtra().getBoolean("router_start_view_new_instance", true)) {
            Object objNewInstance = meta.getRouterProxy() != null ? meta.getRouterProxy().newInstance(request.getContext()) : null;
            if (objNewInstance instanceof View) {
                View view = (View) objNewInstance;
                result.view = view;
                view.setTag(request.getExtra());
            }
        }
        ResultAgent.release(request, "complete");
    }

    public static void startHandler(final Request request, final RouterMeta meta, final Result result, final RouterCallback callback) {
        IRouterHandler dynamicHandler = meta.getDynamicHandler();
        if (dynamicHandler == null) {
            dynamicHandler = meta.getRouterProxy() != null ? (IRouterHandler) meta.getRouterProxy().newInstance(null) : null;
        }
        final IRouterHandler iRouterHandler = dynamicHandler;
        if (iRouterHandler != null) {
            RouterExecutor.execute(meta.getThread(), new Runnable() { // from class: com.didi.drouter.router.RouterDispatcher$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    RouterDispatcher.lambda$startHandler$0(meta, request, iRouterHandler, result, callback);
                }
            });
        } else {
            ResultAgent.release(request, "error");
        }
    }

    public static /* synthetic */ void lambda$startHandler$0(final RouterMeta meta, final Request request, final IRouterHandler finalHandler, final Result result, final RouterCallback callback) {
        if (meta.isHold()) {
            RouterLogger.getCoreLogger().m55698w("request \"%s\" will hold", request.getNumber());
        }
        finalHandler.handle(request, result);
        if (meta.isHold() && callback != null) {
            Monitor.startMonitor(request, result);
        } else {
            ResultAgent.release(request, "complete");
        }
    }
}
