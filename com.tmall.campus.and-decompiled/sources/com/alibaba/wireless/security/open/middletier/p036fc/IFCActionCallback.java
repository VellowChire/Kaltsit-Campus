package com.alibaba.wireless.security.open.middletier.p036fc;

import com.alibaba.wireless.security.open.middletier.p036fc.FCAction;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public interface IFCActionCallback {
    void onAction(long j, FCAction.FCMainAction fCMainAction, long j2, HashMap map);

    void onPreAction(long j, boolean z);
}
