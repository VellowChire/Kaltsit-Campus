package com.taobao.android.weex.ext;

import android.view.View;
import androidx.annotation.MainThread;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexValueImpl;
import com.taobao.android.weex.instance.WeexMUSInstance;
import com.taobao.android.weex_framework.MUSInstance;
import com.taobao.android.weex_framework.MUSMonitorInfo;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.p1469ui.IMUSRenderManager;
import com.taobao.android.weex_framework.p1469ui.MUSViewManager;
import com.taobao.android.weex_framework.util.MUSThreadUtil;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexUIKitExtendImpl implements WeexInstanceUIKitExt {
    private final WeexInstanceImpl mInstance;
    private final MUSMonitor mMonitor;
    private final MUSMonitorInfo mMonitorInfo;
    private final Map<String, Set<MUSInstance.NativeEventCallback>> mNativeEventObservers;
    private final Map<String, String> mNativeState;
    private final Map<String, Set<MUSInstance.OnNativeStateChangeListener>> mNativeStateObservers;
    private IMUSRenderManager mRenderManager;
    private View mView;

    public WeexUIKitExtendImpl(WeexInstanceImpl weexInstanceImpl) {
        MUSMonitorInfo mUSMonitorInfo = new MUSMonitorInfo();
        this.mMonitorInfo = mUSMonitorInfo;
        this.mMonitor = new MUSMonitor(mUSMonitorInfo);
        this.mNativeState = new HashMap();
        this.mNativeEventObservers = new HashMap();
        this.mNativeStateObservers = new HashMap();
        this.mInstance = weexInstanceImpl;
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUIKitExt
    public void addInstanceEnv(String str, String str2) {
        ((WeexMUSInstance) this.mInstance).updateInstanceEnv(str, WeexValueImpl.ofString(str2));
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUIKitExt
    public void updateNativeState(String str, String str2) {
        this.mNativeState.put(str, str2);
        notifyNativeStateChange(str, str2);
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUIKitExt
    public String getNativeState(String str) {
        return this.mNativeState.get(str);
    }

    private void notifyNativeStateChange(String str, String str2) {
        Set<MUSInstance.OnNativeStateChangeListener> set = this.mNativeStateObservers.get(str);
        if (set == null || set.isEmpty()) {
            return;
        }
        Iterator<MUSInstance.OnNativeStateChangeListener> it = set.iterator();
        while (it.hasNext()) {
            it.next().onNativeStateChange(str, str2);
        }
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUIKitExt
    @MainThread
    public void registerNativeStateListener(String str, MUSInstance.OnNativeStateChangeListener onNativeStateChangeListener) {
        if (!MUSThreadUtil.isMainThread()) {
            throw new RuntimeException("please register native state listener in main thread");
        }
        Set<MUSInstance.OnNativeStateChangeListener> hashSet = this.mNativeStateObservers.get(str);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.mNativeStateObservers.put(str, hashSet);
        }
        hashSet.add(onNativeStateChangeListener);
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUIKitExt
    @MainThread
    public void unregisterNativeStateListener(String str, MUSInstance.OnNativeStateChangeListener onNativeStateChangeListener) {
        if (!MUSThreadUtil.isMainThread()) {
            throw new RuntimeException("please unregister native state listener in main thread");
        }
        Set<MUSInstance.OnNativeStateChangeListener> set = this.mNativeStateObservers.get(str);
        if (set == null || set.isEmpty()) {
            return;
        }
        set.remove(onNativeStateChangeListener);
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUIKitExt
    public void registerNativeEventCallback(String str, MUSInstance.NativeEventCallback nativeEventCallback) {
        if (!MUSThreadUtil.isMainThread()) {
            throw new RuntimeException("please register native state listener in main thread");
        }
        Set<MUSInstance.NativeEventCallback> hashSet = this.mNativeEventObservers.get(str);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.mNativeEventObservers.put(str, hashSet);
        }
        hashSet.add(nativeEventCallback);
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUIKitExt
    public void removeNativeEventCallback(String str, MUSInstance.NativeEventCallback nativeEventCallback) {
        if (!MUSThreadUtil.isMainThread()) {
            throw new RuntimeException("please unregister native state listener in main thread");
        }
        Set<MUSInstance.NativeEventCallback> set = this.mNativeEventObservers.get(str);
        if (set == null || set.isEmpty()) {
            return;
        }
        set.remove(nativeEventCallback);
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUIKitExt
    public void fireNativeEvent(String str, String str2) {
        if (!MUSThreadUtil.isMainThread()) {
            throw new RuntimeException("please fireNativeEvent on mainThread");
        }
        Set<MUSInstance.NativeEventCallback> set = this.mNativeEventObservers.get(str);
        if (set == null || set.isEmpty()) {
            return;
        }
        Iterator<MUSInstance.NativeEventCallback> it = set.iterator();
        while (it.hasNext()) {
            it.next().onNativeEvent(str, str2);
        }
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUIKitExt
    public void setMonitorDetailTime(String str, long j) {
        this.mMonitor.setDetailTime(str, j);
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUIKitExt
    public void setMonitorDetailDims(String str, String str2) {
        this.mMonitor.setDetailDims(str, str2);
    }

    public void onDestroy(boolean z, boolean z2) {
        this.mMonitor.report(z, z2);
    }

    public void monitorCommitTime(int i, String str, long j) {
        this.mMonitor.commitTime(i, str, j);
    }

    public void monitorUpdateDim(String str, String str2) {
        this.mMonitor.commitDim(str, str2);
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUIKitExt
    public MUSMonitorInfo getMonitorInfo() {
        return this.mMonitorInfo;
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUIKitExt
    public MUSMonitor getMonitor() {
        return this.mMonitor;
    }

    public void createView() {
        this.mView = MUSViewManager.getInstance().createMUSView(this.mInstance.getAdapterMUSInstance());
    }

    public View getView() {
        return this.mView;
    }

    public void setRenderManager(IMUSRenderManager iMUSRenderManager) {
        this.mRenderManager = iMUSRenderManager;
    }

    public IMUSRenderManager getRenderManager() {
        return this.mRenderManager;
    }
}
