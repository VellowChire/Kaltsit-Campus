package com.taobao.android.weex.module;

import android.content.Intent;
import androidx.annotation.MainThread;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexActivityLifecycleListener;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexModuleInterface;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexModuleInterfaceImpl implements WeexModuleInterface {
    private WeexInstance instance;
    public ConcurrentLinkedQueue<WeexActivityLifecycleListener> mLifecycleListeners = new ConcurrentLinkedQueue<>();

    public static void preloadClass() {
    }

    public WeexModuleInterfaceImpl(WeexInstance weexInstance) {
        this.instance = weexInstance;
    }

    @Override // com.taobao.android.weex.WeexModuleInterface
    public WeexInstance getInstance() {
        return this.instance;
    }

    @Override // com.taobao.android.weex.WeexModuleInterface
    public void addActivityLifecycleListener(WeexActivityLifecycleListener weexActivityLifecycleListener) {
        this.mLifecycleListeners.add(weexActivityLifecycleListener);
    }

    @Override // com.taobao.android.weex.WeexModuleInterface
    public void removeActivityLifecycleListener(WeexActivityLifecycleListener weexActivityLifecycleListener) {
        this.mLifecycleListeners.remove(weexActivityLifecycleListener);
    }

    @MainThread
    public void onActivityStart() {
        Iterator<WeexActivityLifecycleListener> it = this.mLifecycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onActivityStart();
        }
    }

    @MainThread
    public void onActivityResume() {
        Iterator<WeexActivityLifecycleListener> it = this.mLifecycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onActivityResume();
        }
    }

    @MainThread
    public void onActivityPause() {
        Iterator<WeexActivityLifecycleListener> it = this.mLifecycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onActivityPause();
        }
    }

    @MainThread
    public void onActivityStop() {
        Iterator<WeexActivityLifecycleListener> it = this.mLifecycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onActivityStop();
        }
    }

    @MainThread
    public void onActivityResult(int i, int i2, Intent intent) {
        Iterator<WeexActivityLifecycleListener> it = this.mLifecycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onActivityResult(i, i2, intent);
        }
    }
}
