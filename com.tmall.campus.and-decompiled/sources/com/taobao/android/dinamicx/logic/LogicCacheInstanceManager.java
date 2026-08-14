package com.taobao.android.dinamicx.logic;

import android.util.LruCache;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.weex_framework.MUSDKInstance;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes6.dex */
public class LogicCacheInstanceManager {
    public static int CONST_BIZ_TYPE_INDEX = 0;
    public static int CONST_ENGINE_ID_INDEX = 1;
    public static String CONST_SPLIT_SYMBOL = ",,";
    public static String ENGINE_ENGINE_ID = "engineId";
    public static String ENGINE_ID_DEFAULT = "2147483647";
    private static String LOG_TAG = "LogicCacheInstanceManager";
    private final Map<String, MUSInstanceLRUCache> map = new HashMap();
    private final Map<String, WeakReference<DinamicXEngine>> mReferenceMap = new HashMap();
    private final Set<String> mEngineIdSet = new CopyOnWriteArraySet();

    public static LogicCacheInstanceManager getInstance() {
        return Holder.INSTANCE;
    }

    public void put(String str, int i, MUSDKInstance mUSDKInstance) {
        MUSInstanceLRUCache mUSInstanceLRUCache = this.map.get(str);
        if (mUSInstanceLRUCache == null) {
            mUSInstanceLRUCache = new MUSInstanceLRUCache(15);
            this.map.put(str, mUSInstanceLRUCache);
        }
        mUSInstanceLRUCache.put(Integer.valueOf(i), mUSDKInstance);
    }

    @Nullable
    public MUSDKInstance get(String str, int i) {
        MUSInstanceLRUCache mUSInstanceLRUCache = this.map.get(str);
        if (mUSInstanceLRUCache != null) {
            return mUSInstanceLRUCache.get(Integer.valueOf(i));
        }
        return null;
    }

    public void remove(String str, int i) {
        MUSInstanceLRUCache mUSInstanceLRUCache = this.map.get(str);
        if (mUSInstanceLRUCache != null) {
            mUSInstanceLRUCache.remove(Integer.valueOf(i));
        }
    }

    private void destroyInternal(String str, String str2) {
        if (DinamicXEngine.isDebug()) {
            DXRemoteLog.remoteLoge("DinamicX", LOG_TAG, "destroyInternal bizType:" + str + " engineId:" + str2);
        }
        MUSInstanceLRUCache mUSInstanceLRUCache = this.map.get(str);
        if (mUSInstanceLRUCache != null) {
            ArrayList<Integer> arrayList = new ArrayList();
            for (MUSDKInstance mUSDKInstance : mUSInstanceLRUCache.snapshot().values()) {
                if (mUSDKInstance.getInstanceEnv(ENGINE_ENGINE_ID).equals(str2)) {
                    mUSDKInstance.destroy();
                    arrayList.add(Integer.valueOf(mUSDKInstance.getInstanceId()));
                } else if (!this.mEngineIdSet.contains(str2)) {
                    mUSDKInstance.destroy();
                    arrayList.add(Integer.valueOf(mUSDKInstance.getInstanceId()));
                }
            }
            for (Integer num : arrayList) {
                num.intValue();
                mUSInstanceLRUCache.remove(num);
            }
        }
    }

    public void destroy(String str, String str2) {
        removeEngineMap(str + CONST_SPLIT_SYMBOL + str2);
        removeEngineIdSet(str2);
        destroyInternal(str, str2);
    }

    public void addEngineWeakReference(String str, String str2, DinamicXEngine dinamicXEngine) {
        removeGCInstance();
        String str3 = str + CONST_SPLIT_SYMBOL + str2;
        WeakReference<DinamicXEngine> weakReference = this.mReferenceMap.get(str3);
        if (weakReference != null && weakReference.get() != null) {
            destroyInternal(str, str2);
        }
        if (DinamicXEngine.isDebug()) {
            String str4 = LOG_TAG;
            StringBuilder sb = new StringBuilder();
            sb.append("bizType:");
            sb.append(str);
            sb.append(" engineId:");
            sb.append(str2);
            sb.append(" engine == null:");
            sb.append(dinamicXEngine == null);
            DXRemoteLog.remoteLoge("DinamicX", str4, sb.toString());
        }
        this.mReferenceMap.put(str3, new WeakReference<>(dinamicXEngine));
        this.mEngineIdSet.add(str2);
    }

    private void removeGCInstance() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, WeakReference<DinamicXEngine>> entry : this.mReferenceMap.entrySet()) {
            if (entry.getValue() == null || entry.getValue().get() == null) {
                String[] strArrSplit = entry.getKey().split(CONST_SPLIT_SYMBOL);
                if (strArrSplit.length == 2) {
                    destroyInternal(strArrSplit[CONST_BIZ_TYPE_INDEX], strArrSplit[CONST_ENGINE_ID_INDEX]);
                    removeEngineIdSet(strArrSplit[CONST_ENGINE_ID_INDEX]);
                }
                arrayList.add(entry.getKey());
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            removeEngineMap((String) it.next());
        }
    }

    private void removeEngineMap(String str) {
        this.mReferenceMap.remove(str);
    }

    private void removeEngineIdSet(String str) {
        this.mEngineIdSet.remove(str);
    }

    public static class Holder {
        static LogicCacheInstanceManager INSTANCE = new LogicCacheInstanceManager();

        private Holder() {
        }
    }

    public static class MUSInstanceLRUCache extends LruCache<Integer, MUSDKInstance> {
        public MUSInstanceLRUCache(int i) {
            super(i);
        }

        @Override // android.util.LruCache
        public void entryRemoved(boolean z, Integer num, MUSDKInstance mUSDKInstance, MUSDKInstance mUSDKInstance2) {
            super.entryRemoved(z, num, mUSDKInstance, mUSDKInstance2);
            if (mUSDKInstance.isDestroyed()) {
                return;
            }
            mUSDKInstance.destroy();
        }
    }
}
