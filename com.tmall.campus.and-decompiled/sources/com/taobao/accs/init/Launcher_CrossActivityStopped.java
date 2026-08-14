package com.taobao.accs.init;

import android.app.Application;
import android.content.ComponentName;
import android.text.TextUtils;
import anet.channel.util.AppLifecycle;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.AccsException;
import com.taobao.accs.AccsIPCProvider;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.aranger.ARanger;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class Launcher_CrossActivityStopped implements Serializable {
    public void init(Application application, HashMap<String, Object> map) {
        try {
            ALog.m78456e("Launcher_CrossActivityStopped", "onStopped", new Object[0]);
            AppLifecycle.onBackground();
            if (!TextUtils.isEmpty(Launcher_InitAccs.mAppkey) && Launcher_InitAccs.mContext != null) {
                if (Launcher_InitAccs.mIsInited) {
                    if (OrangeAdapter.isChannelModeEnable() && !ARanger.isConnect(new ComponentName(Launcher_InitAccs.mContext, (Class<?>) AccsIPCProvider.class))) {
                        return;
                    }
                    ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.init.Launcher_CrossActivityStopped.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ACCSClient.getAccsClient().bindApp(Launcher_InitAccs.mTtid, Launcher_InitAccs.mAppReceiver);
                            } catch (AccsException e) {
                                ALog.m78455e("Launcher_CrossActivityStopped", "bindApp", e, new Object[0]);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            ALog.m78456e("Launcher_CrossActivityStopped", "params null!!!", "appkey", Launcher_InitAccs.mAppkey, AtomString.ATOM_EXT_context, Launcher_InitAccs.mContext);
        } catch (Throwable th) {
            ALog.m78455e("Launcher_CrossActivityStopped", "onStoped", th, new Object[0]);
            th.printStackTrace();
        }
    }
}
