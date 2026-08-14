package com.alibaba.wireless.security.open.middletier;

import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.alibaba.wireless.security.open.IComponent;
import com.alibaba.wireless.security.open.SecException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
@InterfacePluginInfo(pluginName = "middletier")
public interface ISensorComponent extends IComponent {
    public static final int PROCESS_GET = 3;
    public static final int PROCESS_RESET = 4;
    public static final int PROCESS_START = 1;
    public static final int PROCESS_STOP = 2;

    void init(HashMap<String, Object> map) throws SecException;

    HashMap<String, Object> process(int i) throws SecException;
}
