package com.huawei.agconnect.config;

import android.content.Context;
import com.huawei.agconnect.config.p841a.C12443j;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LazyInputStream {
    private final Context mContext;
    private InputStream mInput;

    public LazyInputStream(Context context) {
        this.mContext = context;
    }

    public final void close() {
        C12443j.m56093a(this.mInput);
    }

    public abstract InputStream get(Context context);

    public InputStream loadInputStream() {
        if (this.mInput == null) {
            this.mInput = get(this.mContext);
        }
        return this.mInput;
    }
}
