package com.taobao.themis.kernel.adapter;

import com.taobao.themis.kernel.basic.DefaultAdapterImpl;
import com.taobao.themis.kernel.basic.TMSAdapter;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@DefaultAdapterImpl("com.taobao.themis.inside.adapter.TMSOrangeImpl")
public interface IConfigAdapter extends TMSAdapter {
    String getConfigByGroupAndName(String str, String str2, String str3);

    String getConfigByGroupAndNameFromLocal(String str, String str2, String str3);

    Map<String, String> getConfigs(String str);

    String getCustomConfig(String str, String str2);
}
