package com.alibaba.wireless.security.open.simulatordetect;

import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.alibaba.wireless.security.open.IComponent;

/* JADX INFO: loaded from: classes2.dex */
@InterfacePluginInfo(pluginName = "securitybody")
public interface ISimulatorDetectComponent extends IComponent {
    boolean isSimulator();
}
