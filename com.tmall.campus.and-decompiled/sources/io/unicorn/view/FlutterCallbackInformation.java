package io.unicorn.view;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import io.unicorn.embedding.engine.FlutterJNI;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public final class FlutterCallbackInformation {
    public final String callbackClassName;
    public final String callbackLibraryPath;
    public final String callbackName;

    @NonNull
    public static FlutterCallbackInformation lookupCallbackInformation(long j) {
        return FlutterJNI.nativeLookupCallbackInformation(j);
    }

    private FlutterCallbackInformation(String str, String str2, String str3) {
        this.callbackName = str;
        this.callbackClassName = str2;
        this.callbackLibraryPath = str3;
    }
}
