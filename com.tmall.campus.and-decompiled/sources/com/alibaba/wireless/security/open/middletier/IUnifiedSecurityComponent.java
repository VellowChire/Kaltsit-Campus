package com.alibaba.wireless.security.open.middletier;

import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.alibaba.wireless.security.open.IComponent;
import com.alibaba.wireless.security.open.SecException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
@InterfacePluginInfo(pluginName = "middletier")
public interface IUnifiedSecurityComponent extends IComponent {
    public static final int ENV_DAILY = 2;
    public static final int ENV_ONLINE = 0;
    public static final int ENV_PRE = 1;

    HashMap<String, String> getSecurityFactors(HashMap<String, Object> map) throws SecException;

    void init(HashMap<String, Object> map) throws SecException;
}
