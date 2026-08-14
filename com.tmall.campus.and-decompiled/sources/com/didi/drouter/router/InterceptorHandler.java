package com.didi.drouter.router;

import androidx.annotation.NonNull;
import com.didi.drouter.router.IRouterInterceptor;
import com.didi.drouter.store.RouterMeta;
import com.didi.drouter.store.RouterStore;
import com.didi.drouter.utils.RouterLogger;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public class InterceptorHandler {

    public static class Default implements IRouterInterceptor.IInterceptor {
        @Override // com.didi.drouter.router.IRouterInterceptor.IInterceptor
        public void onContinue() {
        }

        @Override // com.didi.drouter.router.IRouterInterceptor.IInterceptor
        public void onInterrupt() {
        }
    }

    public static void handleGlobal(Request request, IRouterInterceptor.IInterceptor callback) {
        RouterLogger.getCoreLogger().m55696d(">> Enter request \"%s\" (global) interceptors", request.getNumber());
        handleNext(InterceptorLoader.loadGlobal(), request, callback);
    }

    public static void handleRelated(Request request, RouterMeta meta, IRouterInterceptor.IInterceptor callback) {
        RouterLogger.getCoreLogger().m55696d(">> Enter request \"%s\" (related) interceptors", request.getNumber());
        handleNext(InterceptorLoader.loadRelated(meta), request, callback);
    }

    public static void handleNext(@NonNull final Queue<IRouterInterceptor> interceptors, final Request request, final IRouterInterceptor.IInterceptor callback) {
        final IRouterInterceptor iRouterInterceptorPoll = interceptors.poll();
        if (iRouterInterceptorPoll == null) {
            RouterLogger.getCoreLogger().m55696d("<< Pass request \"%s\" interceptors", request.getNumber());
            callback.onContinue();
        } else {
            RouterMeta routerMeta = RouterStore.getInterceptors().get(iRouterInterceptorPoll.getClass());
            RouterLogger.getCoreLogger().m55696d("interceptor \"%s\" execute, for request \"%s\", global:%s, priority:%s", iRouterInterceptorPoll.getClass().getSimpleName(), request.getNumber(), Boolean.valueOf(routerMeta.isGlobal()), Integer.valueOf(routerMeta.getPriority()));
            request.interceptor = new IRouterInterceptor.IInterceptor() { // from class: com.didi.drouter.router.InterceptorHandler.1
                @Override // com.didi.drouter.router.IRouterInterceptor.IInterceptor
                public void onContinue() {
                    InterceptorHandler.handleNext(interceptors, request, callback);
                }

                @Override // com.didi.drouter.router.IRouterInterceptor.IInterceptor
                public void onInterrupt() {
                    RouterLogger.getCoreLogger().m55698w("request \"%s\" interrupt by \"%s\"", request.getNumber(), iRouterInterceptorPoll.getClass().getSimpleName());
                    callback.onInterrupt();
                }
            };
            iRouterInterceptorPoll.handle(request);
        }
    }
}
