package com.didi.drouter.router;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.utils.RouterExecutor;
import com.didi.drouter.utils.RouterLogger;
import com.didi.drouter.utils.TextUtils;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class ResultAgent {
    public static final Map<String, Result> numberToResult = new ConcurrentHashMap();
    public final RouterCallback callback;

    @NonNull
    public Request primaryRequest;
    public final IRouterResult routerResult;
    public final Map<String, Request> branchRequestMap = new ConcurrentHashMap();
    public final Map<String, String> branchReasonMap = new ConcurrentHashMap();
    public final LifecycleObserver observer = new LifecycleEventObserver() { // from class: com.didi.drouter.router.ResultAgent.1
        @Override // androidx.lifecycle.LifecycleEventObserver
        public void onStateChanged(@NonNull LifecycleOwner source, @NonNull Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_DESTROY && ResultAgent.numberToResult.containsKey(ResultAgent.this.primaryRequest.getNumber())) {
                RouterLogger.getCoreLogger().m55698w("request \"%s\" lifecycleOwner destroy and complete", ResultAgent.this.primaryRequest.getNumber());
                ResultAgent.release(ResultAgent.this.primaryRequest, "request_cancel");
            }
        }
    };

    public ResultAgent(@NonNull final Request primaryRequest, @NonNull Collection<Request> branchRequests, @NonNull final Result result, RouterCallback callback) {
        numberToResult.put(primaryRequest.getNumber(), result);
        this.routerResult = (IRouterResult) DRouter.build(IRouterResult.class).getService(new Object[0]);
        this.primaryRequest = primaryRequest;
        this.callback = callback;
        for (Request request : branchRequests) {
            numberToResult.put(request.getNumber(), result);
            this.branchRequestMap.put(request.getNumber(), request);
        }
        if (primaryRequest.lifecycle != null) {
            RouterExecutor.main(new Runnable() { // from class: com.didi.drouter.router.ResultAgent$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$new$0(primaryRequest);
                }
            });
        }
    }

    public final /* synthetic */ void lambda$new$0(final Request primaryRequest) {
        primaryRequest.lifecycle.addObserver(this.observer);
    }

    @Nullable
    public static Result getResult(@Nullable String requestNumber) {
        if (TextUtils.isEmpty(requestNumber)) {
            return null;
        }
        return numberToResult.get(requestNumber);
    }

    public static synchronized void release(Request request, String reason) {
        if (request == null) {
            return;
        }
        try {
            String number = request.getNumber();
            Result result = getResult(number);
            if (result != null) {
                if (result.agent.primaryRequest.getNumber().equals(number)) {
                    if (result.agent.branchRequestMap.size() > 1) {
                        RouterLogger.getCoreLogger().m55698w("be careful, all request \"%s\" will be cleared", number);
                    }
                    for (String str : result.agent.branchRequestMap.keySet()) {
                        if (!result.agent.branchReasonMap.containsKey(str)) {
                            completeBranch(str, reason);
                        }
                    }
                } else {
                    completeBranch(number, reason);
                }
                if (result.agent.branchReasonMap.size() == result.agent.branchRequestMap.size()) {
                    completePrimary(result);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void completeBranch(String branchNumber, String reason) {
        try {
            Map<String, Result> map = numberToResult;
            Result result = map.get(branchNumber);
            if (result != null) {
                if ("timeout".equals(reason)) {
                    RouterLogger.getCoreLogger().m55698w("request \"%s\" time out and force-complete", branchNumber);
                }
                result.agent.branchReasonMap.put(branchNumber, reason);
                ResultAgent resultAgent = result.agent;
                resultAgent.throwState(resultAgent.branchRequestMap.get(branchNumber), reason);
                map.remove(branchNumber);
                RouterLogger.getCoreLogger().m55696d("==== request \"%s\" complete, reason \"%s\" ====", branchNumber, reason);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void completePrimary(@NonNull final Result result) {
        try {
            RouterLogger.getCoreLogger().m55696d("primary request \"%s\" complete, router uri \"%s\", all reason %s", result.agent.primaryRequest.getNumber(), result.agent.primaryRequest.getUri(), result.agent.branchReasonMap.toString());
            numberToResult.remove(result.agent.primaryRequest.getNumber());
            RouterCallback routerCallback = result.agent.callback;
            if (routerCallback != null) {
                routerCallback.onResult(result);
            }
            if (result.agent.primaryRequest.lifecycle != null) {
                RouterExecutor.main(new Runnable() { // from class: com.didi.drouter.router.ResultAgent$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ResultAgent.lambda$completePrimary$1(result);
                    }
                });
            }
            RouterLogger.getCoreLogger().m55696d("Request finish ------------------------------------------------------------", new Object[0]);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ void lambda$completePrimary$1(final Result result) {
        ResultAgent resultAgent = result.agent;
        resultAgent.primaryRequest.lifecycle.removeObserver(resultAgent.observer);
    }

    public final synchronized void throwState(Request request, String reason) {
        int i;
        try {
            if (this.routerResult != null && request != null) {
                if ("not_found".equals(reason)) {
                    i = 1;
                } else {
                    i = ("stop_by_interceptor".equals(reason) || "stop_by_router_target".equals(reason)) ? 2 : 0;
                }
                this.routerResult.onResult(request, i);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
