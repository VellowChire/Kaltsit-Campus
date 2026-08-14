package com.taobao.phenix.intf.event;

import android.util.Pair;
import com.taobao.phenix.intf.PhenixCreator;

/* JADX INFO: loaded from: classes6.dex */
public interface IRetryHandlerOnFailure {
    Pair<String, String> getDefaultRetryUrlPair();

    String getRetryUrl(PhenixCreator phenixCreator, Throwable th);
}
