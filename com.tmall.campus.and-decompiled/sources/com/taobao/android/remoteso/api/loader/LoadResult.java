package com.taobao.android.remoteso.api.loader;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.remoteso.api.RSoException;

/* JADX INFO: loaded from: classes6.dex */
public class LoadResult {
    private static final String FROM_INIT = "init";
    public static final String LOAD_FROM_ALREADY_LOADED = "already_loaded";
    public static final String LOAD_FROM_DEFAULT = "default";
    public static final String LOAD_FROM_FALLBACK_SYS_LOAD = "fallback_sys_load";
    public static final String LOAD_FROM_PREFER_SYS_LOAD = "prefer_sys_load";
    public static final String LOAD_FROM_REMOTE_SO_LOAD = "remote_so_load";

    @Nullable
    private final RSoException exception;

    @NonNull
    private final String libName;

    @Nullable
    private String majorVersion = null;

    @Nullable
    private String minorVersion = null;

    @NonNull
    private String source = FROM_INIT;

    @NonNull
    private String loadFrom = "default";

    private LoadResult(@NonNull String str, @Nullable RSoException rSoException) {
        this.libName = str;
        this.exception = rSoException;
    }

    public static LoadResult success(@NonNull String str) {
        return new LoadResult(str, null);
    }

    public static LoadResult failure(@NonNull String str, int i) {
        return new LoadResult(str, RSoException.error(i));
    }

    public static LoadResult failure(@NonNull String str, @NonNull RSoException rSoException) {
        return new LoadResult(str, rSoException);
    }

    @NonNull
    public LoadResult withLoadFrom(@NonNull String str) {
        this.loadFrom = str;
        return this;
    }

    public LoadResult withSource(@NonNull String str) {
        this.source = str;
        return this;
    }

    public LoadResult withVersion(@Nullable String str, @Nullable String str2) {
        this.majorVersion = str;
        this.minorVersion = str2;
        return this;
    }

    @NonNull
    public String getLibName() {
        return this.libName;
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

    @NonNull
    public String getLoadFrom() {
        return this.loadFrom;
    }

    @Nullable
    public RSoException getException() {
        return this.exception;
    }

    public boolean isLoadSuccess() {
        return this.exception == null;
    }

    public String toString() {
        return "LoadResult{libName='" + this.libName + DinamicTokenizer.TokenSQ + ", majorVersion='" + this.majorVersion + DinamicTokenizer.TokenSQ + ", minorVersion='" + this.minorVersion + DinamicTokenizer.TokenSQ + ", from='" + this.source + DinamicTokenizer.TokenSQ + ", loadFrom='" + this.loadFrom + DinamicTokenizer.TokenSQ + ", exception=" + this.exception + DinamicTokenizer.TokenRBR;
    }
}
