package com.taobao.android.weex_framework.module.builtin;

import android.app.Activity;
import android.content.Context;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.instance.WeexScriptOnlyInstance;
import com.taobao.android.weex.module.WeexInnerModule;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class WXWindowModule extends WeexInnerModule {
    private static final String LOG_TAG = "MUSWindowModel";
    public static final String[] METHODS = {"dispatchEvent", "addEventListener", "removeEventListener"};
    private static final WeakHashMap<Activity, WindowHolder> WINDOW_HOLDERS = new WeakHashMap<>();

    public static class WindowHolder {
        private final Map<String, Set<WeexInstance>> EVENT_MAP;
        private final Map<WeexInstance, Set<String>> INSTANCE_MAP;

        private WindowHolder() {
            this.EVENT_MAP = new HashMap();
            this.INSTANCE_MAP = new HashMap();
        }

        public synchronized void postEvent(WeexInstance weexInstance, String str, WeexValue weexValue) {
            Set<WeexInstance> set = this.EVENT_MAP.get(str);
            if (set == null) {
                return;
            }
            for (WeexInstance weexInstance2 : set) {
                if (weexInstance != weexInstance2) {
                    ((WeexScriptOnlyInstance) weexInstance2).legacyDispatchEvent(str, weexValue);
                }
            }
        }

        public synchronized void addEventListener(String str, WeexInstance weexInstance) {
            try {
                Set<WeexInstance> hashSet = this.EVENT_MAP.get(str);
                if (hashSet == null) {
                    hashSet = new HashSet<>();
                    this.EVENT_MAP.put(str, hashSet);
                }
                hashSet.add(weexInstance);
                Set<String> hashSet2 = this.INSTANCE_MAP.get(weexInstance);
                if (hashSet2 == null) {
                    hashSet2 = new HashSet<>();
                    this.INSTANCE_MAP.put(weexInstance, hashSet2);
                }
                hashSet2.add(str);
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized void removeEventListener(String str, WeexInstance weexInstance) {
            try {
                Set<WeexInstance> set = this.EVENT_MAP.get(str);
                if (set != null) {
                    set.remove(weexInstance);
                }
                Set<String> set2 = this.INSTANCE_MAP.get(weexInstance);
                if (set2 != null) {
                    set2.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized void destroy(WeexInstance weexInstance) {
            try {
                Set<String> set = this.INSTANCE_MAP.get(weexInstance);
                if (set != null) {
                    Iterator<String> it = set.iterator();
                    while (it.hasNext()) {
                        Set<WeexInstance> set2 = this.EVENT_MAP.get(it.next());
                        if (set2 != null) {
                            set2.remove(weexInstance);
                        }
                    }
                    this.INSTANCE_MAP.remove(weexInstance);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.taobao.android.weex.module.WeexInnerModule
    public WeexValue callModuleMethod(WeexInstanceImpl weexInstanceImpl, String str, String str2, WeexValue[] weexValueArr) throws Exception {
        str2.hashCode();
        switch (str2) {
            case "dispatchEvent":
                dispatchEvent(getArg(weexValueArr, 0).toStringValueOrNull(), getArg(weexValueArr, 1));
                break;
            case "addEventListener":
                addEventListener(getArg(weexValueArr, 0).toStringValueOrNull());
                break;
            case "removeEventListener":
                removeEventListener(getArg(weexValueArr, 0).toStringValueOrNull());
                break;
        }
        return null;
    }

    private void dispatchEvent(String str, WeexValue weexValue) {
        Context context = getWeexInstance().getContext();
        if (context instanceof Activity) {
            getWindowHolder((Activity) context).postEvent(getWeexInstance(), str, weexValue);
        }
    }

    private void addEventListener(String str) {
        Context context = getWeexInstance().getContext();
        if (context instanceof Activity) {
            getWindowHolder((Activity) context).addEventListener(str, getWeexInstance());
        }
    }

    private void removeEventListener(String str) {
        Context context = getWeexInstance().getContext();
        if (context instanceof Activity) {
            getWindowHolder((Activity) context).removeEventListener(str, getWeexInstance());
        }
    }

    @Override // com.taobao.android.weex.module.WeexInnerModule, com.taobao.android.weex.WeexModule
    public void onMainThreadDestroy() {
        super.onMainThreadDestroy();
        Context context = getWeexInstance().getContext();
        if (context instanceof Activity) {
            getWindowHolder((Activity) context).destroy(getWeexInstance());
        }
    }

    private static synchronized WindowHolder getWindowHolder(Activity activity) {
        WindowHolder windowHolder;
        WeakHashMap<Activity, WindowHolder> weakHashMap = WINDOW_HOLDERS;
        windowHolder = weakHashMap.get(activity);
        if (windowHolder == null) {
            windowHolder = new WindowHolder();
            weakHashMap.put(activity, windowHolder);
        }
        return windowHolder;
    }
}
