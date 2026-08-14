package com.didi.drouter.store;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.didi.drouter.router.IRouterHandler;
import com.didi.drouter.router.IRouterInterceptor;
import com.didi.drouter.service.IFeatureMatcher;
import com.didi.drouter.utils.RouterLogger;
import com.didi.drouter.utils.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class RouterMeta {
    public static int ACTIVITY = 1;
    public static int INTERCEPTOR = 5;
    public static String PLACE_HOLDER_REGEX = "<[a-zA-Z_]+\\w*>";
    public static int SERVICE = 6;
    public static Pattern sHolderPattern = Pattern.compile("<[a-zA-Z_]+\\w*>");
    public String activityName;
    public int cache;
    public IRouterHandler dynamicHandler;
    public Object dynamicService;
    public boolean global;
    public Boolean[] hasPlaceholder = new Boolean[3];
    public boolean hold;

    @NonNull
    public String host;
    public Intent intent;

    @Nullable
    public String[] interceptorNames;

    @Nullable
    public Class<? extends IRouterInterceptor>[] interceptors;
    public boolean isDynamic;

    @NonNull
    public String path;
    public int priority;
    public Class<?> routerClass;
    public IRouterProxy routerProxy;
    public int routerType;

    @NonNull
    public String scheme;
    public String serviceAlias;
    public int thread;

    @Nullable
    public IFeatureMatcher getFeatureMatcher() {
        return null;
    }

    public RouterMeta(int routerType) {
        this.routerType = routerType;
    }

    public static RouterMeta build(int routerType) {
        return new RouterMeta(routerType);
    }

    public RouterMeta assembleRouter(String scheme, String host, String path, String routerClassName, IRouterProxy routerProxy, Class<? extends IRouterInterceptor>[] interceptors, String[] interceptorNames, int thread, int priority, boolean hold) {
        this.scheme = TextUtils.getNonNull(scheme);
        this.host = TextUtils.getNonNull(host);
        this.path = TextUtils.getNonNull(path);
        this.activityName = routerClassName;
        this.routerProxy = routerProxy;
        this.interceptors = interceptors;
        this.interceptorNames = interceptorNames;
        this.thread = thread;
        this.priority = priority;
        this.hold = hold;
        return this;
    }

    public RouterMeta assembleRouter(Intent intent) {
        this.intent = intent;
        return this;
    }

    public RouterMeta assembleService(Class<?> routerClass, IRouterProxy routerProxy, String alias, IFeatureMatcher<?> featureMatcher, int priority, int cache) {
        this.routerClass = routerClass;
        this.routerProxy = routerProxy;
        this.serviceAlias = alias;
        this.priority = priority;
        this.cache = cache;
        return this;
    }

    public RouterMeta assembleInterceptor(Class<? extends IRouterInterceptor> routerClass, IRouterProxy routerProxy, int priority, boolean global, int cache) {
        this.routerClass = routerClass;
        this.routerProxy = routerProxy;
        this.priority = priority;
        this.global = global;
        this.cache = cache;
        return this;
    }

    public int getRouterType() {
        return this.routerType;
    }

    public String getActivityClassName() {
        return this.activityName;
    }

    public Class<?> getRouterClass() {
        return this.routerClass;
    }

    @Nullable
    public IRouterProxy getRouterProxy() {
        return this.routerProxy;
    }

    public String getSimpleClassName() {
        String str = this.activityName;
        if (str != null) {
            return str.substring(str.lastIndexOf(".") + 1);
        }
        Class<?> cls = this.routerClass;
        if (cls != null) {
            return cls.getSimpleName();
        }
        IRouterHandler iRouterHandler = this.dynamicHandler;
        if (iRouterHandler != null) {
            return iRouterHandler.getClass().getName().substring(this.dynamicHandler.getClass().getName().lastIndexOf(".") + 1);
        }
        return null;
    }

    public Class<? extends IRouterInterceptor>[] getInterceptors() {
        return this.interceptors;
    }

    @Nullable
    public String[] getInterceptorNames() {
        return this.interceptorNames;
    }

    public int getThread() {
        return this.thread;
    }

    public boolean isHold() {
        return this.hold;
    }

    public Intent getIntent() {
        return this.intent;
    }

    public boolean isRegexMatch(Uri uri) {
        String nonNull = TextUtils.getNonNull(uri.getScheme());
        String nonNull2 = TextUtils.getNonNull(uri.getHost());
        String nonNull3 = TextUtils.getNonNull(uri.getPath());
        return nonNull != null && nonNull.matches(hasPlaceholder(0, this.scheme) ? this.scheme.replaceAll(PLACE_HOLDER_REGEX, "[^/]*") : this.scheme) && nonNull2 != null && nonNull2.matches(hasPlaceholder(1, this.host) ? this.host.replaceAll(PLACE_HOLDER_REGEX, "[^/]*") : this.host) && nonNull3 != null && nonNull3.matches(hasPlaceholder(2, this.path) ? this.path.replaceAll(PLACE_HOLDER_REGEX, "[^/]*") : this.path);
    }

    public boolean isRegexUri() {
        return TextUtils.isRegex(this.scheme) || TextUtils.isRegex(this.host) || TextUtils.isRegex(this.path);
    }

    public final boolean hasPlaceholder(int index, String annotation) {
        Boolean bool = this.hasPlaceholder[index];
        if (bool != null && !bool.booleanValue()) {
            return false;
        }
        Boolean[] boolArr = this.hasPlaceholder;
        boolean zFind = sHolderPattern.matcher(annotation).find();
        boolArr[index] = Boolean.valueOf(zFind);
        return zFind;
    }

    public boolean injectPlaceHolder(Uri uri, Bundle bundle) {
        return injectOne(0, this.scheme, uri.getScheme(), bundle) && injectOne(1, this.host, uri.getHost(), bundle) && injectOne(2, this.path, uri.getPath(), bundle);
    }

    public final boolean injectOne(int index, @NonNull String oriAnno, @Nullable String oriUri, Bundle bundle) {
        if (!hasPlaceholder(index, oriAnno) || oriUri == null) {
            return true;
        }
        Bundle bundle2 = new Bundle();
        String strSubstring = "@@" + oriAnno + "$$";
        String strSubstring2 = "@@" + oriUri + "$$";
        String[] strArrSplit = strSubstring.split(PLACE_HOLDER_REGEX);
        int i = 0;
        while (i < strArrSplit.length) {
            int i2 = i + 1;
            if (i2 < strArrSplit.length) {
                String str = strArrSplit[i];
                String strSubstring3 = strSubstring.substring(str.length());
                if (!strSubstring2.startsWith(str)) {
                    break;
                }
                String strSubstring4 = strSubstring2.substring(str.length());
                Matcher matcher = sHolderPattern.matcher(strSubstring3);
                String strGroup = matcher.find() ? matcher.group() : "";
                String strReplace = strGroup.replace("<", "").replace(">", "");
                int iIndexOf = strSubstring4.indexOf(strArrSplit[i2]);
                String strSubstring5 = strSubstring4.substring(0, iIndexOf);
                if (TextUtils.isEmpty(strReplace)) {
                    break;
                }
                bundle2.putString(strReplace, strSubstring5);
                strSubstring = strSubstring3.substring(strGroup.length());
                strSubstring2 = strSubstring4.substring(iIndexOf);
            } else if (strSubstring2.equals(strSubstring)) {
                RouterLogger.getCoreLogger().m55696d("inject <> success, annoPart=%s, uriPart=%s, result=%s", oriAnno, oriUri, bundle2);
                bundle.putAll(bundle2);
                return true;
            }
            i = i2;
        }
        RouterLogger.getCoreLogger().m55697e("inject place holder error, annoPart=%s, uriPart=%s", oriAnno, oriUri);
        return false;
    }

    public IRouterHandler getDynamicHandler() {
        return this.dynamicHandler;
    }

    public String getServiceAlias() {
        return this.serviceAlias;
    }

    public int getCache() {
        return this.cache;
    }

    public Object getDynamicService() {
        return this.dynamicService;
    }

    public boolean isGlobal() {
        return this.global;
    }

    public int getPriority() {
        return this.priority;
    }

    public boolean isDynamic() {
        return this.isDynamic;
    }
}
