package com.taobao.android.remoteso.api.assets;

import androidx.annotation.NonNull;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes6.dex */
public class CheckAssetsResult {
    public static final int STATUS_NORMAL = 1;
    public static final int STATUS_REMOTE = 0;
    public static final int STATUS_UNKNOWN = 2;

    @NonNull
    private final String name;

    @AssetsStatus
    private final int status;

    public @interface AssetsStatus {
    }

    public CheckAssetsResult(@NonNull String str, @AssetsStatus int i) {
        this.name = str;
        this.status = i;
    }

    public boolean isRemote() {
        return this.status == 0;
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    public String toString() {
        return "CheckAssetsResult{name='" + this.name + DinamicTokenizer.TokenSQ + ", status=" + this.status + DinamicTokenizer.TokenRBR;
    }
}
