package com.taobao.android.riverlogger.inspector;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface InspectorAgent {
    void connectionChanged(boolean z);

    Map<String, InspectorCommandHandler> getCommands();

    void sessionClosed(String str);

    void sessionOpened(String str);
}
