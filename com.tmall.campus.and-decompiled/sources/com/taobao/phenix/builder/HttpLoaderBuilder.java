package com.taobao.phenix.builder;

import com.taobao.phenix.loader.network.DefaultHttpLoader;
import com.taobao.phenix.loader.network.HttpLoader;
import com.taobao.tcommon.core.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public class HttpLoaderBuilder {
    public Integer mConnectTimeout;
    public boolean mHaveBuilt;
    public HttpLoader mHttpLoader;
    public Integer mReadTimeout;

    public HttpLoaderBuilder with(HttpLoader httpLoader) {
        Preconditions.checkState(!this.mHaveBuilt, "HttpLoaderBuilder has been built, not allow with() now");
        this.mHttpLoader = httpLoader;
        return this;
    }

    public synchronized HttpLoader build() {
        if (this.mHaveBuilt) {
            return this.mHttpLoader;
        }
        this.mHaveBuilt = true;
        if (this.mHttpLoader == null) {
            this.mHttpLoader = new DefaultHttpLoader();
        }
        HttpLoader httpLoader = this.mHttpLoader;
        Integer num = this.mConnectTimeout;
        httpLoader.connectTimeout(num != null ? num.intValue() : 15000);
        HttpLoader httpLoader2 = this.mHttpLoader;
        Integer num2 = this.mReadTimeout;
        httpLoader2.readTimeout(num2 != null ? num2.intValue() : 10000);
        return this.mHttpLoader;
    }
}
