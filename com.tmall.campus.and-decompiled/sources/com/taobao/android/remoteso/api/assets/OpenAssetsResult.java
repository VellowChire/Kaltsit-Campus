package com.taobao.android.remoteso.api.assets;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.remoteso.api.RSoException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class OpenAssetsResult {

    @Nullable
    private final RSoException error;

    @Nullable
    private final InputStream inputStream;

    @NonNull
    private final String name;

    public OpenAssetsResult(@NonNull String str, @Nullable InputStream inputStream, @Nullable RSoException rSoException) {
        this.name = str;
        this.inputStream = inputStream;
        this.error = rSoException;
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    @Nullable
    public InputStream getInputStream() {
        return this.inputStream;
    }

    @Nullable
    public RSoException getError() {
        return this.error;
    }

    public String toString() {
        return "OpenAssetsResult{name='" + this.name + DinamicTokenizer.TokenSQ + ", inputStream=" + this.inputStream + ", error=" + this.error + DinamicTokenizer.TokenRBR;
    }
}
