package com.taobao.android.riverlogger.inspector;

import com.taobao.android.riverlogger.RVLInfo;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLogInterface;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class ChannelLog implements RVLLogInterface {
    private static final String LogExtName = "ext";
    private static final String LogLevelName = "level";
    private static final String LogMethodName = "Dev.log";
    private static final String LogModuleName = "module";
    private static final String LogTimeName = "time";
    public static final ChannelLog instance = new ChannelLog();
    private static final AtomicBoolean clientRestarted = new AtomicBoolean(true);

    @Override // com.taobao.android.riverlogger.RVLLogInterface
    public RVLLevel logLevel() {
        if (ChannelManager.current() != null) {
            return RVLLevel.Verbose;
        }
        return RVLLevel.Off;
    }

    @Override // com.taobao.android.riverlogger.RVLLogInterface
    public void log(RVLInfo rVLInfo) {
        Channel channelCurrent = ChannelManager.current();
        if (channelCurrent == null) {
            return;
        }
        if (clientRestarted.compareAndSet(true, false)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("level", AtomString.ATOM_Error);
                jSONObject.put("module", "LOGGER/CLIENT_RESTART_MARK");
                jSONObject.put("time", System.currentTimeMillis());
            } catch (JSONException unused) {
            }
            channelCurrent.sendMessage(LogMethodName, (String) null, jSONObject, MessagePriority.Normal, (CommandCallback) null);
        }
        if (rVLInfo.isStructured) {
            channelCurrent.sendMessage(LogMethodName, (String) null, "{\"level\":\"" + rVLInfo.level.toString() + "\",\"module\":\"" + rVLInfo.module + "\"," + rVLInfo.getMessage().substring(1), MessagePriority.Low, (CommandCallback) null);
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("level", rVLInfo.level.toString());
            jSONObject2.put("module", rVLInfo.module);
            jSONObject2.put("time", System.currentTimeMillis());
            jSONObject2.put("ext", rVLInfo.getMessage());
        } catch (JSONException unused2) {
        }
        channelCurrent.sendMessage(LogMethodName, (String) null, jSONObject2, MessagePriority.Low, (CommandCallback) null);
    }
}
