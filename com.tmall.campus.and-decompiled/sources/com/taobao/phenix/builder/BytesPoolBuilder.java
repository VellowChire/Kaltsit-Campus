package com.taobao.phenix.builder;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import com.taobao.phenix.bytes.LinkedBytesPool;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.intf.Phenix;
import com.taobao.tcommon.core.BytesPool;

/* JADX INFO: loaded from: classes6.dex */
public class BytesPoolBuilder {
    public BytesPool mBytesPool;
    public ComponentCallbacks2 mComponentCallbacks;
    public boolean mHaveBuilt;
    public Integer mMaxSize;

    public synchronized BytesPool build() {
        if (this.mHaveBuilt) {
            return this.mBytesPool;
        }
        this.mHaveBuilt = true;
        BytesPool bytesPool = this.mBytesPool;
        if (bytesPool == null) {
            Integer num = this.mMaxSize;
            this.mBytesPool = new LinkedBytesPool(num != null ? num.intValue() : 1048576);
        } else {
            Integer num2 = this.mMaxSize;
            if (num2 != null) {
                bytesPool.resize(num2.intValue());
            }
        }
        return registerComponentCallbacks(this.mBytesPool);
    }

    public final BytesPool registerComponentCallbacks(final BytesPool bytesPool) {
        Context contextApplicationContext = Phenix.instance().applicationContext();
        if (contextApplicationContext != null) {
            ComponentCallbacks2 componentCallbacks2 = new ComponentCallbacks2() { // from class: com.taobao.phenix.builder.BytesPoolBuilder.1
                @Override // android.content.ComponentCallbacks
                public void onConfigurationChanged(Configuration configuration) {
                }

                @Override // android.content.ComponentCallbacks
                public void onLowMemory() {
                }

                @Override // android.content.ComponentCallbacks2
                public void onTrimMemory(int i) {
                    UnitedLog.m78568d("BytesPool", "ComponentCallbacks2 onTrimMemory, level=%d", Integer.valueOf(i));
                    if (i >= 60) {
                        bytesPool.clear();
                        UnitedLog.m78579w("BytesPool", "clear all at TRIM_MEMORY_MODERATE", new Object[0]);
                    }
                }
            };
            this.mComponentCallbacks = componentCallbacks2;
            contextApplicationContext.registerComponentCallbacks(componentCallbacks2);
        }
        return bytesPool;
    }

    public void finalize() {
        Context contextApplicationContext;
        ComponentCallbacks2 componentCallbacks2;
        try {
            super.finalize();
            contextApplicationContext = Phenix.instance().applicationContext();
            if (contextApplicationContext == null || (componentCallbacks2 = this.mComponentCallbacks) == null) {
                return;
            }
        } catch (Throwable unused) {
            contextApplicationContext = Phenix.instance().applicationContext();
            if (contextApplicationContext == null || (componentCallbacks2 = this.mComponentCallbacks) == null) {
                return;
            }
        }
        contextApplicationContext.unregisterComponentCallbacks(componentCallbacks2);
    }
}
