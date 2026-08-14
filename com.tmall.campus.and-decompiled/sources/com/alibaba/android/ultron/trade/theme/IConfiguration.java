package com.alibaba.android.ultron.trade.theme;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface IConfiguration {
    String getConfigurationPath();

    Map<String, List<String>> getCustomKV();
}
