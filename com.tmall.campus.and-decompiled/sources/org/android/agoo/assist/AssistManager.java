package org.android.agoo.assist;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.UtilityImpl;
import org.android.agoo.assist.common.PhoneType;
import org.android.agoo.assist.filter.Operator;
import org.android.agoo.assist.util.DeviceUtil;
import org.android.agoo.assist.util.OrangeUtil;
import org.android.agoo.control.AgooFactory;
import org.android.agoo.control.NotifManager;
import org.android.agoo.honor.HonorRegister;
import org.android.agoo.huawei.HuaWeiRegister;
import org.android.agoo.mezu.MeizuRegister;
import org.android.agoo.oppo.OppoRegister;
import org.android.agoo.vivo.VivoRegister;
import org.android.agoo.xiaomi.MiPushRegistar;

/* JADX INFO: loaded from: classes8.dex */
public class AssistManager {
    public static AgooFactory agooFactory;
    public static Context appContext;
    public static PhoneType phoneType;

    public static void init(final Context context, final AssistCallback assistCallback) {
        if (appContext == null) {
            Context applicationContext = context.getApplicationContext();
            appContext = applicationContext;
            Object[] objArr = new Object[2];
            objArr[0] = "AssistManager.appContext";
            objArr[1] = Boolean.valueOf(applicationContext == null);
            ALog.m78454d("AssistManager", "init", objArr);
            getPhoneType();
        }
        if (assistCallback == null) {
            ALog.m78456e("AssistManager", "init callback is null", new Object[0]);
            return;
        }
        debugLog();
        if (!UtilityImpl.isMainProcess(context)) {
            ALog.m78454d("AssistManager", "init only allowed in main process!!", new Object[0]);
        } else {
            ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.agoo.assist.AssistManager.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        OrangeUtil.registerListener();
                        Operator operator = AssistManager.phoneType.getOperator();
                        if (OrangeUtil.isAssistEnabled()) {
                            ALog.m78457i("AssistManager", "init#isAssistEnabled=true", new Object[0]);
                            operator.onRegister(assistCallback);
                        } else {
                            ALog.m78457i("AssistManager", "init#isAssistEnabled=false", new Object[0]);
                            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: org.android.agoo.assist.AssistManager.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        ApplicationInfo applicationInfo = AssistManager.appContext.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                                        String strReplace = applicationInfo.metaData.getString("org.android.agoo.xiaomi.app_id").replace("appid=", "");
                                        String strReplace2 = applicationInfo.metaData.getString("org.android.agoo.xiaomi.app_key").replace("appkey=", "");
                                        String strReplace3 = applicationInfo.metaData.getString("org.android.agoo.meizu.app_id").replace("appid=", "");
                                        String strReplace4 = applicationInfo.metaData.getString("org.android.agoo.meizu.app_key").replace("appkey=", "");
                                        String string = applicationInfo.metaData.getString("org.android.agoo.oppo.app_key");
                                        String string2 = applicationInfo.metaData.getString("org.android.agoo.oppo.app_secret");
                                        MiPushRegistar.register(AssistManager.appContext, strReplace, strReplace2);
                                        MeizuRegister.register(AssistManager.appContext, strReplace3, strReplace4);
                                        OppoRegister.register(AssistManager.appContext, string, string2);
                                        VivoRegister.register(AssistManager.appContext);
                                        HuaWeiRegister.register(AssistManager.appContext);
                                        HonorRegister.register(AssistManager.appContext);
                                    } catch (Throwable th) {
                                        ALog.m78455e("AssistManager", "old register err", th, new Object[0]);
                                    }
                                }
                            }, 20000L);
                        }
                        AssistManager.monitorRegister();
                    } catch (Throwable th) {
                        ALog.m78455e("AssistManager", "init err", th, new Object[0]);
                    }
                }
            });
        }
    }

    public static void reportToken(String str) {
        if (TextUtils.isEmpty(str)) {
            ALog.m78454d("AssistManager", "report empty token", new Object[0]);
            return;
        }
        if (phoneType != null) {
            NotifManager notifManager = new NotifManager();
            notifManager.init(appContext);
            if ("vivo".equals(phoneType.getMsgSource())) {
                notifManager.reportThirdPushToken(str, phoneType.getTokenType(), "1.1.5", true);
            } else {
                notifManager.reportThirdPushToken(str, phoneType.getTokenType());
            }
            if (OrangeUtil.isAssistEnabled()) {
                return;
            }
            phoneType.getOperator().onToken(str);
            return;
        }
        ALog.m78454d("AssistManager", "reportToken phoneType = null", new Object[0]);
    }

    public static void reportMessage(String str) {
        if (TextUtils.isEmpty(str)) {
            ALog.m78454d("AssistManager", "report message token", new Object[0]);
            return;
        }
        if (phoneType != null) {
            try {
                if (agooFactory == null) {
                    AgooFactory agooFactory2 = new AgooFactory();
                    agooFactory = agooFactory2;
                    agooFactory2.init(appContext, null, null);
                }
                agooFactory.msgRecevie(str.getBytes("UTF-8"), phoneType.getMsgSource(), null);
            } catch (Exception e) {
                ALog.m78455e("AssistManager", "reportMessage", e, new Object[0]);
            }
            if (OrangeUtil.isAssistEnabled()) {
                return;
            }
            phoneType.getOperator().onPayload(str);
            return;
        }
        ALog.m78454d("AssistManager", "reportMessage phoneType=null", new Object[0]);
    }

    public static synchronized void getPhoneType() {
        try {
        } catch (Exception e) {
            ALog.m78455e("AssistManager", "getPhoneType()", e, new Object[0]);
        }
        if (phoneType == null) {
            PhoneType phoneTypeCheckDevice = DeviceUtil.checkDevice(appContext);
            phoneType = phoneTypeCheckDevice;
            ALog.m78454d("AssistManager", "getPhoneType()", "PhoneType", phoneTypeCheckDevice.getTokenType());
        }
    }

    public static void debugLog() {
        if ((appContext.getApplicationInfo().flags & 2) != 0) {
            ALog.setPrintLog(true);
            ALog.setUseTlog(false);
            anet.channel.util.ALog.setUseTlog(false);
        }
    }

    public static void monitorRegister() {
        AppMonitorAdapter.commitCount("accs", "token_register", "", 0.0d);
    }
}
