package com.taobao.monitor.adapter;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.taobao.login4android.broadcast.LoginBroadcastHelper;
import com.taobao.login4android.session.SessionManager;
import com.taobao.monitor.adapter.common.TBAPMConstants;
import com.taobao.monitor.adapter.init.ApmConfigChangeHelper;
import com.taobao.monitor.impl.data.battery.BatteryCanary;
import com.taobao.monitor.procedure.Header;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class TBAPMAdapterLauncherPart2 implements Serializable {
    private static boolean init = false;

    public void init(Application application, HashMap<String, Object> map) {
        if (init) {
            return;
        }
        init = true;
        initLogin(application);
        configOrange();
        initBatteryCanary(application);
    }

    private void configOrange() {
        if (TBAPMConstants.needOrange) {
            OrangeConfig.getInstance().registerListener(new String[]{"applicationmonitor"}, new OConfigListener() { // from class: com.taobao.monitor.adapter.TBAPMAdapterLauncherPart2.1
                @Override // com.taobao.orange.OConfigListener
                public void onConfigUpdate(String str, Map<String, String> map) {
                    ApmConfigChangeHelper.updateConfig(OrangeConfig.getInstance().getConfigs("applicationmonitor"));
                }
            }, true);
        }
    }

    private void initLogin(Context context) {
        if (TBAPMConstants.init && TBAPMConstants.needApmAutoWrapLoginInfo) {
            final SessionManager sessionManager = SessionManager.getInstance(context);
            Header.userNick = sessionManager.getNick();
            Header.userId = sessionManager.getUserId();
            LoginBroadcastHelper.registerLoginReceiver(context, new BroadcastReceiver() { // from class: com.taobao.monitor.adapter.TBAPMAdapterLauncherPart2.2
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    Header.userNick = sessionManager.getNick();
                    Header.userId = sessionManager.getUserId();
                }
            });
        }
    }

    private static void initBatteryCanary(Application application) {
        BatteryCanary.init(application);
    }
}
