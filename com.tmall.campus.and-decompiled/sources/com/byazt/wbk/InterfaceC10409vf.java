package com.byazt.wbk;

import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.wbk.vf */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC10409vf {
    Set<String> getAdnKeySet();

    Map<String, Map<String, Object>> getAdnStatusMap();

    boolean getAndUpdateInitStatus(String str);

    InterfaceC10408t getDexPluginStrategy(String str);
}
