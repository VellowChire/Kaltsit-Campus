package com.didi.drouter.store;

import android.content.Context;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface IRouterProxy {

    public static class RemoteMethodMatchException extends Exception {
    }

    Object newInstance(Context context);
}
