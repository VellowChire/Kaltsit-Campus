package com.taobao.android.remoteso.api.fetcher;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.remoteso.api.RSoException;

/* JADX INFO: loaded from: classes6.dex */
public class FetchResult {
    private static final String FROM_INIT = "init";

    @Nullable
    private final RSoException exception;

    @Nullable
    private final String libFullPath;

    @NonNull
    private final String libName;

    @Nullable
    private String majorVersion = null;

    @Nullable
    private String minorVersion = null;

    @NonNull
    private String source = FROM_INIT;

    private FetchResult(@NonNull String str, @Nullable String str2, @Nullable RSoException rSoException) {
        this.libName = str;
        this.libFullPath = str2;
        this.exception = rSoException;
    }

    public static FetchResult success(@NonNull String str, @NonNull String str2) {
        return new FetchResult(str, str2, null);
    }

    public static FetchResult failure(@NonNull String str, int i) {
        return new FetchResult(str, null, RSoException.error(i));
    }

    public static FetchResult failure(@NonNull String str, @NonNull RSoException rSoException) {
        return new FetchResult(str, null, rSoException);
    }

    public FetchResult withSource(@NonNull String str) {
        this.source = str;
        return this;
    }

    public FetchResult withVersion(@Nullable String str, @Nullable String str2) {
        this.majorVersion = str;
        this.minorVersion = str2;
        return this;
    }

    @NonNull
    public String getLibName() {
        return this.libName;
    }

    @Nullable
    public String getLibFullPath() {
        return this.libFullPath;
    }

    @Nullable
    public String getMajorVersion() {
        return this.majorVersion;
    }

    @Nullable
    public String getMinorVersion() {
        return this.minorVersion;
    }

    @NonNull
    public String getSource() {
        return this.source;
    }

    @Nullable
    public RSoException getException() {
        return this.exception;
    }

    public boolean isFetchSuccess() {
        String str = this.libFullPath;
        return str != null && str.length() > 0 && this.exception == null;
    }

    public String toString() {
        return "FetchResult{libName='" + this.libName + DinamicTokenizer.TokenSQ + ", libFullPath='" + this.libFullPath + DinamicTokenizer.TokenSQ + ", majorVersion='" + this.majorVersion + DinamicTokenizer.TokenSQ + ", minorVersion='" + this.minorVersion + DinamicTokenizer.TokenSQ + ", from='" + this.source + DinamicTokenizer.TokenSQ + ", exception=" + this.exception + DinamicTokenizer.TokenRBR;
    }
}
