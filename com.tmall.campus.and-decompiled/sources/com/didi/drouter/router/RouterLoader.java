package com.didi.drouter.router;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.didi.drouter.router.IRouterInterceptor;
import com.didi.drouter.store.RouterMeta;
import com.didi.drouter.store.RouterStore;
import com.didi.drouter.utils.RouterLogger;
import com.didi.drouter.utils.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class RouterLoader {
    public RouterCallback callback;
    public Request primaryRequest;

    @NonNull
    public static RouterLoader build(Request request, RouterCallback callback) {
        RouterLoader routerLoader = new RouterLoader();
        routerLoader.primaryRequest = request;
        routerLoader.callback = callback;
        return routerLoader;
    }

    public void start() {
        RouterLogger.getCoreLogger().m55696d("Request start -------------------------------------------------------------", new Object[0]);
        RouterLogger coreLogger = RouterLogger.getCoreLogger();
        Object[] objArr = new Object[3];
        objArr[0] = this.primaryRequest.getNumber();
        objArr[1] = this.primaryRequest.getUri();
        objArr[2] = Boolean.valueOf(this.callback != null);
        coreLogger.m55696d("primary request \"%s\", router uri \"%s\", need callback \"%s\"", objArr);
        this.primaryRequest.getClass();
        startLocal();
    }

    public final void startLocal() {
        InterceptorHandler.handleGlobal(this.primaryRequest, new IRouterInterceptor.IInterceptor() { // from class: com.didi.drouter.router.RouterLoader.1
            @Override // com.didi.drouter.router.IRouterInterceptor.IInterceptor
            public void onContinue() {
                RouterLoader.this.primaryRequest.canRedirect = false;
                TextUtils.appendExtra(RouterLoader.this.primaryRequest.getExtra(), TextUtils.getQuery(RouterLoader.this.primaryRequest.getUri()));
                Map mapMakeRequest = RouterLoader.this.makeRequest();
                if (mapMakeRequest.isEmpty()) {
                    RouterLogger.getCoreLogger().m55698w("warning: there is no request target match", new Object[0]);
                    new Result(RouterLoader.this.primaryRequest, Collections.singleton(RouterLoader.this.primaryRequest), 0, RouterLoader.this.callback);
                    ResultAgent.release(RouterLoader.this.primaryRequest, "not_found");
                    return;
                }
                final Result result = new Result(RouterLoader.this.primaryRequest, mapMakeRequest.keySet(), mapMakeRequest.size(), RouterLoader.this.callback);
                if (mapMakeRequest.size() > 1) {
                    RouterLogger.getCoreLogger().m55698w("warning: request match %s targets", Integer.valueOf(mapMakeRequest.size()));
                }
                final boolean[] zArr = {false};
                for (final Map.Entry entry : mapMakeRequest.entrySet()) {
                    if (zArr[0]) {
                        ResultAgent.release((Request) entry.getKey(), "stop_by_router_target");
                    } else {
                        InterceptorHandler.handleRelated((Request) entry.getKey(), (RouterMeta) entry.getValue(), new IRouterInterceptor.IInterceptor() { // from class: com.didi.drouter.router.RouterLoader.1.1
                            @Override // com.didi.drouter.router.IRouterInterceptor.IInterceptor
                            public void onContinue() {
                                ((Request) entry.getKey()).interceptor = new IRouterInterceptor.IInterceptor() { // from class: com.didi.drouter.router.RouterLoader.1.1.1
                                    @Override // com.didi.drouter.router.IRouterInterceptor.IInterceptor
                                    public void onContinue() {
                                    }

                                    @Override // com.didi.drouter.router.IRouterInterceptor.IInterceptor
                                    public void onInterrupt() {
                                        RouterLogger.getCoreLogger().m55698w("request \"%s\" stop all remains requests", ((Request) entry.getKey()).getNumber());
                                        zArr[0] = true;
                                    }
                                };
                                RouterDispatcher.start((Request) entry.getKey(), (RouterMeta) entry.getValue(), result, RouterLoader.this.callback);
                                ((Request) entry.getKey()).interceptor = null;
                            }

                            @Override // com.didi.drouter.router.IRouterInterceptor.IInterceptor
                            public void onInterrupt() {
                                ResultAgent.release((Request) entry.getKey(), "stop_by_interceptor");
                            }
                        });
                    }
                }
            }

            @Override // com.didi.drouter.router.IRouterInterceptor.IInterceptor
            public void onInterrupt() {
                new Result(RouterLoader.this.primaryRequest, Collections.singleton(RouterLoader.this.primaryRequest), 0, RouterLoader.this.callback);
                ResultAgent.release(RouterLoader.this.primaryRequest, "stop_by_interceptor");
            }
        });
    }

    @NonNull
    public final Map<Request, RouterMeta> makeRequest() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Parcelable parcelable = this.primaryRequest.getParcelable("router_start_activity_via_intent");
        if (parcelable instanceof Intent) {
            this.primaryRequest.getExtra().remove("router_start_activity_via_intent");
            Intent intent = (Intent) parcelable;
            RouterLogger.getCoreLogger().m55696d("request %s, intent \"%s\"", this.primaryRequest.getNumber(), intent);
            List<ResolveInfo> listQueryIntentActivities = this.primaryRequest.getContext().getPackageManager().queryIntentActivities(intent, 65536);
            if (!listQueryIntentActivities.isEmpty()) {
                this.primaryRequest.routerType = 1;
                RouterLogger.getCoreLogger().m55696d("request \"%s\" find target class \"%s\", type \"%s\"", this.primaryRequest.getNumber(), listQueryIntentActivities.get(0).activityInfo.name, Integer.valueOf(this.primaryRequest.routerType));
                linkedHashMap.put(this.primaryRequest, RouterMeta.build(1).assembleRouter(intent));
            }
        } else {
            List<RouterMeta> allRouterMetas = getAllRouterMetas();
            int i = 0;
            for (RouterMeta routerMeta : allRouterMetas) {
                if (!routerMeta.injectPlaceHolder(this.primaryRequest.getUri(), this.primaryRequest.extra)) {
                    RouterLogger.getCoreLogger().m55697e("inject placeholder key value to bundle error, class=%s, uri=%s", routerMeta.getSimpleClassName(), this.primaryRequest.getUri());
                } else {
                    int i2 = i + 1;
                    Request requestCreateBranchRequest = createBranchRequest(this.primaryRequest, allRouterMetas.size() > 1, routerMeta.getRouterType(), i);
                    RouterLogger.getCoreLogger().m55696d("request \"%s\" find target class \"%s\", type \"%s\", priority \"%s\"", requestCreateBranchRequest.getNumber(), routerMeta.getSimpleClassName(), Integer.valueOf(routerMeta.getRouterType()), Integer.valueOf(routerMeta.getPriority()));
                    linkedHashMap.put(requestCreateBranchRequest, routerMeta);
                    i = i2;
                }
            }
        }
        return linkedHashMap;
    }

    @NonNull
    public final List<RouterMeta> getAllRouterMetas() {
        ArrayList arrayList = new ArrayList();
        ArrayList<RouterMeta> arrayList2 = new ArrayList(RouterStore.getRouterMetas(this.primaryRequest.getUri()));
        String string = this.primaryRequest.getString("router_start_activity_with_default_scheme_host");
        if (!TextUtils.isEmpty(string) && this.primaryRequest.getUri().toString().startsWith(string)) {
            for (RouterMeta routerMeta : RouterStore.getRouterMetas(Uri.parse(this.primaryRequest.getUri().getPath()))) {
                if (routerMeta.getRouterType() == 1) {
                    arrayList2.add(routerMeta);
                }
            }
        }
        Collections.sort(arrayList2, new RouterComparator());
        SparseArray sparseArray = new SparseArray();
        for (RouterMeta routerMeta2 : arrayList2) {
            if (routerMeta2.getRouterType() == 1) {
                if (sparseArray.get(0) != null) {
                    RouterLogger.getCoreLogger().m55698w("warning: request match more than one activity and this \"%s\" will be ignored", routerMeta2.getSimpleClassName());
                } else {
                    sparseArray.put(0, routerMeta2);
                }
            } else if (routerMeta2.getRouterType() == 2) {
                if (sparseArray.get(1) != null) {
                    RouterLogger.getCoreLogger().m55698w("warning: request match more than one fragment and this \"%s\" will be ignored", routerMeta2.getSimpleClassName());
                } else {
                    sparseArray.put(1, routerMeta2);
                }
            } else if (routerMeta2.getRouterType() == 3) {
                if (sparseArray.get(2) != null) {
                    RouterLogger.getCoreLogger().m55698w("warning: request match more than one view and this \"%s\" will be ignored", routerMeta2.getSimpleClassName());
                } else {
                    sparseArray.put(2, routerMeta2);
                }
            } else if (routerMeta2.getRouterType() == 4) {
                arrayList.add(routerMeta2);
            }
        }
        if (sparseArray.get(0) != null) {
            arrayList.add(sparseArray.get(0));
        } else if (sparseArray.get(1) != null) {
            arrayList.add(sparseArray.get(1));
        } else if (sparseArray.get(2) != null) {
            arrayList.add(sparseArray.get(2));
        }
        return arrayList;
    }

    public static Request createBranchRequest(Request primaryRequest, boolean isBranch, int type, int branchIndex) {
        primaryRequest.routerType = isBranch ? -1 : type;
        if (!isBranch) {
            return primaryRequest;
        }
        Request requestBuild = Request.build(primaryRequest.getUri().toString());
        requestBuild.extra = primaryRequest.extra;
        requestBuild.addition = primaryRequest.addition;
        requestBuild.context = primaryRequest.context;
        requestBuild.lifecycle = primaryRequest.lifecycle;
        requestBuild.holdTimeout = primaryRequest.holdTimeout;
        requestBuild.serialNumber = primaryRequest.getNumber() + "_" + branchIndex;
        requestBuild.routerType = type;
        return requestBuild;
    }

    public static class RouterComparator implements Comparator<RouterMeta> {
        public RouterComparator() {
        }

        @Override // java.util.Comparator
        public int compare(RouterMeta o1, RouterMeta o2) {
            int priority = o2.getPriority() - o1.getPriority();
            if (priority == 0 && !o1.isRegexUri() && o2.isRegexUri()) {
                return -1;
            }
            if (priority == 0 && o1.isRegexUri() && !o2.isRegexUri()) {
                return 1;
            }
            return priority;
        }
    }
}
