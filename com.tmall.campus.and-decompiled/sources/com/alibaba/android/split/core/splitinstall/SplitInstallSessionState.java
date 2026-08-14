package com.alibaba.android.split.core.splitinstall;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SplitInstallSessionState {
    public abstract int sessionId();

    public abstract int status();

    public List<String> moduleNames() {
        return moduleNames() != null ? new ArrayList(moduleNames()) : new ArrayList();
    }
}
