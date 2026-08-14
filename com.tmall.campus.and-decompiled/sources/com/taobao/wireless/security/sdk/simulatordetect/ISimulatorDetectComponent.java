package com.taobao.wireless.security.sdk.simulatordetect;

import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.taobao.wireless.security.sdk.IComponent;

/* JADX INFO: loaded from: classes7.dex */
@InterfacePluginInfo(pluginName = "securitybody")
public interface ISimulatorDetectComponent extends IComponent {
    boolean isSimulator();
}
