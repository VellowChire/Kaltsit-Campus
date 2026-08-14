package com.alibaba.wireless.security.open.middletier.p036fc;

import android.content.Context;
import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.alibaba.wireless.security.open.IComponent;
import com.alibaba.wireless.security.open.SecException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
@InterfacePluginInfo(pluginName = "middletier")
public interface IFCComponent extends IComponent {
    public static final String KEY_BX_SLEEP = "bx-sleep";
    public static final String KEY_LOGIN_MODULE = "key_login_module";
    public static final String KEY_RESEND_DATA = "key-resend-data";

    public enum ResponseHeaderType {
        KVO,
        KVL
    }

    String getFCPluginVersion() throws SecException;

    boolean needFCProcessOrNot(int i, HashMap map, ResponseHeaderType responseHeaderType) throws SecException;

    boolean needFCProcessOrNotV2(int i, String str) throws SecException;

    void processFCContent(int i, HashMap map, IFCActionCallback iFCActionCallback, ResponseHeaderType responseHeaderType) throws SecException;

    void processFCContentV2(String str, IFCActionCallback iFCActionCallback) throws SecException;

    void setUp(Context context, HashMap map) throws SecException;
}
