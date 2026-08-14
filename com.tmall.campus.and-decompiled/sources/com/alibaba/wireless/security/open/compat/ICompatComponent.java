package com.alibaba.wireless.security.open.compat;

import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.alibaba.wireless.security.open.IComponent;
import com.alibaba.wireless.security.open.SecException;

/* JADX INFO: loaded from: classes2.dex */
@InterfacePluginInfo(pluginName = "main")
public interface ICompatComponent extends IComponent {
    String getCachedSecurityToken(int i) throws SecException;
}
