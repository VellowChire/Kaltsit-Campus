package com.taobao.accs.data;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.IAgooAppReceiver;
import com.taobao.accs.IAppReceiver;
import com.taobao.accs.IAppReceiverV1;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.dispatch.IntentDispatch;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AccsHandler;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.JsonUtility;
import com.taobao.accs.utl.NoTraceTriggerHelper;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.aranger.exception.IPCException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.Config;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class MsgDistribute {
    private static final String KEY_ROUTING_ACK = "routingAck";
    private static final String KEY_ROUTING_MSG = "routingMsg";
    private static final long MIN_SPACE = 5242880;
    private static final String TAG = "MsgDistribute";
    private static volatile MsgDistribute instance;
    private static Set<String> mRoutingDataIds;

    public static MsgDistribute getInstance() {
        if (instance == null) {
            synchronized (MsgDistribute.class) {
                try {
                    if (instance == null) {
                        instance = new MsgDistribute();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public static void distribMessage(final Context context, final Intent intent) {
        try {
            String stringExtra = intent.getStringExtra("dataId");
            String stringExtra2 = intent.getStringExtra(Constants.KEY_SERVICE_ID);
            if (ALog.isPrintLog(ALog.Level.D) || Constants.IMPAAS.equals(stringExtra2)) {
                ALog.m78456e(TAG, "distribMessage", "dataId", stringExtra);
            }
            ThreadPoolExecutorFactory.getScheduledExecutor().execute(new Runnable() { // from class: com.taobao.accs.data.MsgDistribute.1
                @Override // java.lang.Runnable
                public void run() {
                    MsgDistribute.getInstance().distribute(context, intent);
                }
            });
        } catch (Throwable th) {
            ALog.m78455e(TAG, "distribMessage", th, new Object[0]);
            UTMini.getInstance().commitEvent(66001, "MsgToBuss8", "distribMessage" + th.toString(), 221);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0096  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void distribute(Context context, Intent intent) {
        String str;
        String str2;
        Object obj;
        String str3;
        int i;
        Object obj2;
        String stringExtra;
        int intExtra;
        String stringExtra2;
        String stringExtra3;
        String str4;
        System.currentTimeMillis();
        String stringExtra4 = intent.getStringExtra("dataId");
        String stringExtra5 = intent.getStringExtra(Constants.KEY_SERVICE_ID);
        String action = intent.getAction();
        int i2 = 0;
        if (TextUtils.isEmpty(action)) {
            ALog.m78456e(TAG, "action null", new Object[0]);
            UTMini.getInstance().commitEvent(66001, "MsgToBuss9", "action null", 221);
            return;
        }
        try {
            if (!TextUtils.equals(action, Constants.ACTION_RECEIVE)) {
                str = stringExtra4;
                str2 = "accs";
                obj = Constants.KEY_SERVICE_ID;
                String str5 = TAG;
                try {
                    ALog.m78456e(str5, "distribMessage action error", new Object[0]);
                    UTMini.getInstance().commitEvent(66001, "MsgToBuss10", action, 221);
                    return;
                } catch (Throwable th) {
                    th = th;
                    i2 = 0;
                    str3 = str5;
                }
            } else {
                try {
                    int intExtra2 = intent.getIntExtra("command", -1);
                    try {
                        stringExtra = intent.getStringExtra(Constants.KEY_USER_ID);
                        intExtra = intent.getIntExtra("errorCode", 0);
                        stringExtra2 = intent.getStringExtra("appKey");
                        stringExtra3 = intent.getStringExtra(Constants.KEY_CONFIG_TAG);
                        if (intent.getPackage() == null) {
                            try {
                                intent.setPackage(context.getPackageName());
                            } catch (Throwable th2) {
                                th = th2;
                                i2 = intExtra2;
                                str = stringExtra4;
                                str2 = "accs";
                                obj = Constants.KEY_SERVICE_ID;
                                str3 = TAG;
                                ALog.m78455e(str3, "distribMessage", th, "dataId", str, obj, stringExtra5);
                                AppMonitorAdapter.commitAlarmFail(str2, BaseMonitor.ALARM_POINT_REQ_ERROR, stringExtra5, "1", "distribute error " + i2 + UtilityImpl.getStackMsg(th));
                            }
                        }
                        str2 = "accs";
                    } catch (Throwable th3) {
                        th = th3;
                        i = intExtra2;
                        str = stringExtra4;
                        str2 = "accs";
                        obj = Constants.KEY_SERVICE_ID;
                    }
                    if (!"accs".equals(stringExtra5)) {
                        try {
                            if (Constants.IMPAAS.equals(stringExtra5)) {
                                try {
                                    ALog.m78456e(TAG, "distribute start", "appkey", stringExtra2, WeexContainerFragment.KEY_CONFIG, stringExtra3);
                                } catch (Throwable th4) {
                                    th = th4;
                                    i = intExtra2;
                                    obj = Constants.KEY_SERVICE_ID;
                                    str = stringExtra4;
                                    obj2 = TAG;
                                    i2 = i;
                                    str3 = obj2;
                                    ALog.m78455e(str3, "distribMessage", th, "dataId", str, obj, stringExtra5);
                                    AppMonitorAdapter.commitAlarmFail(str2, BaseMonitor.ALARM_POINT_REQ_ERROR, stringExtra5, "1", "distribute error " + i2 + UtilityImpl.getStackMsg(th));
                                }
                            } else {
                                ALog.m78454d(TAG, "distribute start", "appkey", stringExtra2, WeexContainerFragment.KEY_CONFIG, stringExtra3);
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (handleRoutingMsgAck(context, intent, stringExtra4, stringExtra5)) {
                                return;
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            if (intExtra2 < 0) {
                                ALog.m78456e(TAG, "command error:" + intExtra2, Constants.KEY_SERVICE_ID, stringExtra5);
                                return;
                            }
                            long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                            long jCurrentTimeMillis5 = System.currentTimeMillis();
                            if (checkSpace(intExtra2, stringExtra5, stringExtra4)) {
                                return;
                            }
                            long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis5;
                            long jCurrentTimeMillis7 = System.currentTimeMillis();
                            i = intExtra2;
                            try {
                                if (handleRoutingMsg(context, intent, stringExtra4, stringExtra5, stringExtra3)) {
                                    return;
                                }
                                long jCurrentTimeMillis8 = System.currentTimeMillis() - jCurrentTimeMillis7;
                                long jCurrentTimeMillis9 = System.currentTimeMillis();
                                Map<String, IAppReceiver> appReceiver = GlobalClientInfo.getInstance(context).getAppReceiver();
                                IAppReceiver iAppReceiver = null;
                                if (TextUtils.isEmpty(stringExtra3) || appReceiver == null) {
                                    str4 = stringExtra3;
                                } else {
                                    str4 = stringExtra3;
                                    try {
                                        iAppReceiver = appReceiver.get(str4);
                                    } catch (Throwable th5) {
                                        th = th5;
                                        obj = Constants.KEY_SERVICE_ID;
                                        str = stringExtra4;
                                        i2 = i;
                                        str3 = TAG;
                                        ALog.m78455e(str3, "distribMessage", th, "dataId", str, obj, stringExtra5);
                                        AppMonitorAdapter.commitAlarmFail(str2, BaseMonitor.ALARM_POINT_REQ_ERROR, stringExtra5, "1", "distribute error " + i2 + UtilityImpl.getStackMsg(th));
                                    }
                                }
                                IAppReceiver iAppReceiver2 = iAppReceiver;
                                String str6 = str4;
                                if (handleMsgInChannelProcess(context, stringExtra5, stringExtra4, intent, iAppReceiver2)) {
                                    return;
                                }
                                long jCurrentTimeMillis10 = System.currentTimeMillis() - jCurrentTimeMillis9;
                                long jCurrentTimeMillis11 = System.currentTimeMillis();
                                stringExtra5 = stringExtra4;
                                obj = Constants.KEY_SERVICE_ID;
                                IAppReceiver iAppReceiver3 = iAppReceiver2;
                                str = stringExtra4;
                                try {
                                    handleControlMsg(context, intent, str6, stringExtra2, i, stringExtra, stringExtra5, stringExtra5, iAppReceiver3, intExtra);
                                    long jCurrentTimeMillis12 = System.currentTimeMillis() - jCurrentTimeMillis11;
                                    try {
                                        if (!TextUtils.isEmpty(stringExtra5)) {
                                            if (ALog.isPrintLog(ALog.Level.D)) {
                                                stringExtra5 = stringExtra5;
                                            } else {
                                                stringExtra5 = stringExtra5;
                                                try {
                                                    if (!Constants.IMPAAS.equals(stringExtra5)) {
                                                        handleBusinessMsg(context, iAppReceiver2, intent, stringExtra5, str, i, intExtra);
                                                        return;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                }
                                            }
                                            ALog.m78456e(TAG, "handleBusinessMsg start", "dataId", str, obj, stringExtra5, "command", Integer.valueOf(i), "t1", Long.valueOf(jCurrentTimeMillis2), "t2", Long.valueOf(jCurrentTimeMillis4), "t3", Long.valueOf(jCurrentTimeMillis6), "t4", Long.valueOf(jCurrentTimeMillis8), "t5", Long.valueOf(jCurrentTimeMillis10), "t6", Long.valueOf(jCurrentTimeMillis12));
                                            handleBusinessMsg(context, iAppReceiver2, intent, stringExtra5, str, i, intExtra);
                                            return;
                                        }
                                        handBroadCastMsg(context, appReceiver, intent, i, intExtra);
                                        return;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        obj2 = iAppReceiver3;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    stringExtra5 = stringExtra5;
                                }
                                obj2 = TAG;
                            } catch (Throwable th9) {
                                th = th9;
                                obj = Constants.KEY_SERVICE_ID;
                                str = stringExtra4;
                                obj2 = TAG;
                            }
                            i2 = i;
                            str3 = obj2;
                        } catch (Throwable th10) {
                            th = th10;
                            i2 = intExtra2;
                            obj = Constants.KEY_SERVICE_ID;
                            str = stringExtra4;
                            str3 = TAG;
                            ALog.m78455e(str3, "distribMessage", th, "dataId", str, obj, stringExtra5);
                            AppMonitorAdapter.commitAlarmFail(str2, BaseMonitor.ALARM_POINT_REQ_ERROR, stringExtra5, "1", "distribute error " + i2 + UtilityImpl.getStackMsg(th));
                        }
                    }
                } catch (Throwable th11) {
                    th = th11;
                    str = stringExtra4;
                    str2 = "accs";
                    obj = Constants.KEY_SERVICE_ID;
                    str3 = TAG;
                    i2 = 0;
                }
            }
        } catch (Throwable th12) {
            th = th12;
        }
        ALog.m78455e(str3, "distribMessage", th, "dataId", str, obj, stringExtra5);
        AppMonitorAdapter.commitAlarmFail(str2, BaseMonitor.ALARM_POINT_REQ_ERROR, stringExtra5, "1", "distribute error " + i2 + UtilityImpl.getStackMsg(th));
    }

    public boolean checkSpace(int i, String str, String str2) {
        if (i != 100 && !GlobalClientInfo.AGOO_SERVICE_ID.equals(str)) {
            long usableSpace = UtilityImpl.getUsableSpace();
            if (usableSpace != -1 && usableSpace <= MIN_SPACE) {
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "space low");
                ALog.m78456e(TAG, "user space low, don't distribute", "size", Long.valueOf(usableSpace), Constants.KEY_SERVICE_ID, str);
                return true;
            }
        }
        return false;
    }

    public boolean handleMsgInChannelProcess(Context context, String str, String str2, Intent intent, IAppReceiver iAppReceiver) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            String service = GlobalClientInfo.getInstance(context).getService(intent.getStringExtra(Constants.KEY_CONFIG_TAG), str);
            if (TextUtils.isEmpty(service) && iAppReceiver != null) {
                service = iAppReceiver.getService(str);
            }
            if (TextUtils.isEmpty(service)) {
                service = GlobalClientInfo.getInstance(context).getService(str);
            }
            if (!TextUtils.isEmpty(service) || UtilityImpl.isMainProcess(context)) {
                return false;
            }
            if ("accs".equals(str) || Constants.IMPAAS.equals(str)) {
                ALog.m78456e(TAG, "start MsgDistributeService", "dataId", str2);
            } else {
                ALog.m78457i(TAG, "start MsgDistributeService", "dataId", str2);
            }
            intent.setClassName(intent.getPackage(), getMsgDistributeService(context));
            IntentDispatch.dispatchIntent(context, intent);
            return true;
        } catch (Throwable th) {
            ALog.m78455e(TAG, "handleMsgInChannelProcess", th, new Object[0]);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x015f A[Catch: IPCException -> 0x0152, TryCatch #8 {IPCException -> 0x0152, blocks: (B:65:0x012a, B:80:0x0157, B:82:0x015f, B:83:0x0163, B:75:0x014c), top: B:112:0x012a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void handleControlMsg(Context context, Intent intent, String str, String str2, int i, String str3, String str4, String str5, IAppReceiver iAppReceiver, int i2) {
        String str6;
        String string;
        if (ALog.isPrintLog(ALog.Level.D)) {
            Object[] objArr = new Object[12];
            objArr[0] = Constants.KEY_CONFIG_TAG;
            objArr[1] = str;
            objArr[2] = "dataId";
            objArr[3] = str5;
            objArr[4] = Constants.KEY_SERVICE_ID;
            objArr[5] = str4;
            objArr[6] = "command";
            objArr[7] = Integer.valueOf(i);
            objArr[8] = "errorCode";
            objArr[9] = Integer.valueOf(i2);
            objArr[10] = "appReceiver";
            objArr[11] = iAppReceiver == null ? null : iAppReceiver.getClass().getName();
            ALog.m78454d(TAG, "handleControlMsg", objArr);
        }
        if (iAppReceiver != null) {
            if (i == 1) {
                try {
                    if (iAppReceiver instanceof IAppReceiverV1) {
                        ((IAppReceiverV1) iAppReceiver).onBindApp(i2, Config.getDeviceToken(context));
                    } else {
                        iAppReceiver.onBindApp(i2);
                    }
                } catch (IPCException e) {
                    ALog.m78455e(TAG, "handleControlMsg onBindApp", e, new Object[0]);
                }
            } else if (i == 2) {
                if (i2 == 200) {
                    UtilityImpl.disableService(context);
                }
                try {
                    iAppReceiver.onUnbindApp(i2);
                } catch (IPCException e2) {
                    ALog.m78455e(TAG, "handleControlMsg onUnbindApp", e2, new Object[0]);
                }
            } else if (i == 3) {
                try {
                    iAppReceiver.onBindUser(str3, i2);
                } catch (IPCException e3) {
                    ALog.m78455e(TAG, "handleControlMsg onBindUser", e3, new Object[0]);
                }
            } else if (i == 4) {
                try {
                    iAppReceiver.onUnbindUser(i2);
                } catch (IPCException e4) {
                    ALog.m78455e(TAG, "handleControlMsg onUnbindUser", e4, new Object[0]);
                }
            } else if (i != 100) {
                if (i == 101 && TextUtils.isEmpty(str4)) {
                    ALog.m78454d(TAG, "handleControlMsg serviceId isEmpty", new Object[0]);
                    byte[] byteArrayExtra = intent.getByteArrayExtra("data");
                    if (byteArrayExtra != null) {
                        try {
                            iAppReceiver.onData(str3, str5, byteArrayExtra);
                        } catch (IPCException e5) {
                            ALog.m78455e(TAG, "handleControlMsg onData", e5, new Object[0]);
                        }
                    }
                }
            } else if (TextUtils.isEmpty(str4)) {
                try {
                    iAppReceiver.onSendData(str5, i2);
                } catch (IPCException e6) {
                    ALog.m78455e(TAG, "handleControlMsg onSendData", e6, new Object[0]);
                }
            }
        }
        if (i != 1 || GlobalClientInfo.mAgooAppReceiver == null || str2 == null || !str2.equals(Config.getAgooAppKey(context))) {
            if (iAppReceiver != null || i == 100 || i == 104 || i == 103) {
                return;
            }
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str4, "1", "appReceiver null return");
            UTMini.getInstance().commitEvent(66001, "MsgToBuss7", "commandId=" + i, "serviceId=" + str4 + " errorCode=" + i2 + " dataId=" + str5, 221);
            return;
        }
        ALog.m78454d(TAG, "handleControlMsg agoo receiver onBindApp", new Object[0]);
        try {
            if (intent.getByteArrayExtra("data") != null) {
                try {
                    str6 = null;
                    try {
                        string = JsonUtility.getString(new JSONObject(new String(intent.getByteArrayExtra("data"))), "deviceToken", null);
                    } catch (Throwable th) {
                        th = th;
                        ALog.m78455e(TAG, "handleControlMsg onBindApp", th, new Object[0]);
                        string = str6;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    str6 = null;
                }
                IAgooAppReceiver iAgooAppReceiver = GlobalClientInfo.mAgooAppReceiver;
                if (OrangeAdapter.isRegIdSwitchEnableAndValid(context)) {
                    string = Config.getDeviceToken(context);
                }
                iAgooAppReceiver.onBindApp(i2, string);
            }
            str6 = null;
            string = str6;
            IAgooAppReceiver iAgooAppReceiver2 = GlobalClientInfo.mAgooAppReceiver;
            if (OrangeAdapter.isRegIdSwitchEnableAndValid(context)) {
            }
            iAgooAppReceiver2.onBindApp(i2, string);
        } catch (IPCException e7) {
            ALog.m78455e(TAG, "handleControlMsg onBindApp", e7, new Object[0]);
        }
    }

    public void handleBusinessMsg(Context context, IAppReceiver iAppReceiver, Intent intent, String str, String str2, int i, int i2) {
        if (ALog.isPrintLog(ALog.Level.D) || Constants.IMPAAS.equals(str)) {
            ALog.m78456e(TAG, "handleBusinessMsg start", "dataId", str2, Constants.KEY_SERVICE_ID, str, "command", Integer.valueOf(i));
        }
        if (handleAgooTrigger(context, str, intent)) {
            return;
        }
        String service = GlobalClientInfo.getInstance(context).getService(intent.getStringExtra(Constants.KEY_CONFIG_TAG), str);
        if (TextUtils.isEmpty(service) && iAppReceiver != null) {
            try {
                service = iAppReceiver.getService(str);
            } catch (IPCException e) {
                ALog.m78455e(TAG, "handleBusinessMsg onBindApp", e, new Object[0]);
            }
        }
        if (TextUtils.isEmpty(service)) {
            service = GlobalClientInfo.getInstance(context).getService(str);
        }
        if (!TextUtils.isEmpty(service)) {
            if (ALog.isPrintLog(ALog.Level.D) || Constants.IMPAAS.equals(str)) {
                ALog.m78456e(TAG, "handleBusinessMsg to start service", "className", service);
            }
            intent.setClassName(context, service);
            IntentDispatch.dispatchIntent(context, intent);
        } else {
            AccsDataListener listener = GlobalClientInfo.getInstance(context).getListener(str);
            if (listener != null) {
                if (ALog.isPrintLog(ALog.Level.D) || Constants.IMPAAS.equals(str)) {
                    ALog.m78456e(TAG, "handleBusinessMsg getListener not null", new Object[0]);
                }
                AccsHandler.onReceiveData(context, intent, listener);
            } else {
                ALog.m78456e(TAG, "handleBusinessMsg getListener also null", new Object[0]);
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "service is null");
            }
        }
        UTMini.getInstance().commitEvent(66001, "MsgToBuss", "commandId=" + i, "serviceId=" + str + " errorCode=" + i2 + " dataId=" + str2, 221);
        StringBuilder sb = new StringBuilder();
        sb.append("2commandId=");
        sb.append(i);
        sb.append("serviceId=");
        sb.append(str);
        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_TO_BUSS, sb.toString(), 0.0d);
    }

    private boolean handleAgooTrigger(Context context, String str, Intent intent) {
        JSONArray jSONArray;
        if (!str.equals("agooControl")) {
            return false;
        }
        try {
            byte[] byteArrayExtra = intent.getByteArrayExtra("data");
            if (byteArrayExtra != null && byteArrayExtra.length != 0) {
                String str2 = new String(byteArrayExtra, SymbolExpUtil.CHARSET_UTF8);
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.m78457i(TAG, "handle agooControl message", "message", str2);
                }
                if (!TextUtils.isEmpty(str2)) {
                    JSONObject jSONObject = new JSONObject(str2);
                    boolean z = jSONObject.getBoolean(Constants.KEY_CONTROL);
                    OrangeAdapter.saveConfigToSP(context, Constants.KEY_CONTROL, z);
                    if (z && (jSONArray = jSONObject.getJSONArray(Constants.KEY_PACKAGES)) != null && jSONArray.length() != 0) {
                        for (int i = 0; i < jSONArray.length(); i++) {
                            NoTraceTriggerHelper.trigger(context, jSONArray.getString(i), 4);
                        }
                    }
                }
            }
        } catch (Exception e) {
            ALog.m78455e(TAG, "handleBusinessMsg process agooControl message error", e, new Object[0]);
        }
        return true;
    }

    public void handBroadCastMsg(Context context, Map<String, IAppReceiver> map, Intent intent, int i, int i2) {
        TaoBaseService.ConnectInfo connectInfo;
        ALog.m78456e(TAG, "handBroadCastMsg", "command", Integer.valueOf(i));
        HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry<String, IAppReceiver> entry : map.entrySet()) {
                Map<String, String> allService = GlobalClientInfo.getInstance(context).getAllService(entry.getKey());
                if (allService == null) {
                    try {
                        allService = entry.getValue().getAllServices();
                    } catch (IPCException e) {
                        ALog.m78455e(TAG, "handBroadCastMsg getAllServices", e, new Object[0]);
                    }
                }
                if (allService != null) {
                    map2.putAll(allService);
                }
            }
        }
        if (i != 103) {
            if (i == 104) {
                for (String str : map2.keySet()) {
                    String service = (String) map2.get(str);
                    if (TextUtils.isEmpty(service)) {
                        service = GlobalClientInfo.getInstance(context).getService(str);
                    }
                    if (!TextUtils.isEmpty(service)) {
                        intent.setClassName(context, service);
                        IntentDispatch.dispatchIntent(context, intent);
                    }
                }
                return;
            }
            ALog.m78460w(TAG, "handBroadCastMsg not handled command", new Object[0]);
            return;
        }
        for (String str2 : map2.keySet()) {
            if ("accs".equals(str2) || "windvane".equals(str2) || "motu-remote".equals(str2)) {
                String service2 = (String) map2.get(str2);
                if (TextUtils.isEmpty(service2)) {
                    service2 = GlobalClientInfo.getInstance(context).getService(str2);
                }
                if (!TextUtils.isEmpty(service2)) {
                    intent.setClassName(context, service2);
                    IntentDispatch.dispatchIntent(context, intent);
                }
            }
        }
        boolean booleanExtra = intent.getBooleanExtra(Constants.KEY_CONNECT_AVAILABLE, false);
        String stringExtra = intent.getStringExtra("host");
        String stringExtra2 = intent.getStringExtra(Constants.KEY_ERROR_DETAIL);
        boolean booleanExtra2 = intent.getBooleanExtra(Constants.KEY_TYPE_INAPP, false);
        boolean booleanExtra3 = intent.getBooleanExtra(Constants.KEY_CENTER_HOST, false);
        if (TextUtils.isEmpty(stringExtra)) {
            connectInfo = null;
        } else {
            if (booleanExtra) {
                connectInfo = new TaoBaseService.ConnectInfo(stringExtra, booleanExtra2, booleanExtra3);
            } else {
                connectInfo = new TaoBaseService.ConnectInfo(stringExtra, booleanExtra2, booleanExtra3, i2, stringExtra2);
            }
            connectInfo.connected = booleanExtra;
        }
        if (connectInfo != null) {
            ALog.m78454d(TAG, "handBroadCastMsg ACTION_CONNECT_INFO", connectInfo);
            Intent intent2 = new Intent(Constants.ACTION_CONNECT_INFO);
            intent2.setPackage(context.getPackageName());
            intent2.putExtra(Constants.KEY_CONNECT_INFO, connectInfo);
            context.sendBroadcast(intent2);
            return;
        }
        ALog.m78456e(TAG, "handBroadCastMsg connect info null, host empty", new Object[0]);
    }

    public String getChannelService(Context context) {
        return AdapterUtilityImpl.channelService;
    }

    public String getMsgDistributeService(Context context) {
        return AdapterUtilityImpl.msgService;
    }

    private boolean handleRoutingMsgAck(Context context, Intent intent, String str, String str2) {
        boolean z;
        boolean booleanExtra = intent.getBooleanExtra(KEY_ROUTING_ACK, false);
        boolean booleanExtra2 = intent.getBooleanExtra(KEY_ROUTING_MSG, false);
        if (booleanExtra) {
            ALog.m78456e(TAG, "recieve routiong ack", "dataId", str, Constants.KEY_SERVICE_ID, str2);
            Set<String> set = mRoutingDataIds;
            if (set != null) {
                set.remove(str);
            }
            AppMonitorAdapter.commitAlarmSuccess("accs", BaseMonitor.ALARM_MSG_ROUTING_RATE, "");
            z = true;
        } else {
            z = false;
        }
        if (booleanExtra2) {
            try {
                String stringExtra = intent.getStringExtra("packageName");
                ALog.m78456e(TAG, "send routiong ack", "dataId", str, "to pkg", stringExtra, Constants.KEY_SERVICE_ID, str2);
                Intent intent2 = new Intent(Constants.ACTION_COMMAND);
                intent2.putExtra("command", 106);
                intent2.setClassName(stringExtra, AdapterUtilityImpl.channelService);
                intent2.putExtra(KEY_ROUTING_ACK, true);
                intent2.putExtra("packageName", stringExtra);
                intent2.putExtra("dataId", str);
                IntentDispatch.dispatchIntent(context, intent2);
            } catch (Throwable th) {
                ALog.m78455e(TAG, "send routing ack", th, Constants.KEY_SERVICE_ID, str2);
            }
        }
        return z;
    }

    private boolean handleRoutingMsg(Context context, final Intent intent, final String str, final String str2, String str3) {
        AccsClientConfig configByTag = !TextUtils.isEmpty(str3) ? AccsClientConfig.getConfigByTag(str3) : null;
        if (context.getPackageName().equals(intent.getPackage())) {
            return false;
        }
        try {
            NoTraceTriggerHelper.trigger(context, intent.getPackage(), 6);
            if (configByTag != null && configByTag.isPullUpEnable()) {
                ALog.m78456e(TAG, "start MsgDistributeService", "receive pkg", context.getPackageName(), "target pkg", intent.getPackage(), Constants.KEY_SERVICE_ID, str2);
                intent.setClassName(intent.getPackage(), AdapterUtilityImpl.msgService);
                intent.putExtra(KEY_ROUTING_MSG, true);
                intent.putExtra("packageName", context.getPackageName());
                IntentDispatch.dispatchIntent(context, intent);
                if (mRoutingDataIds == null) {
                    mRoutingDataIds = new HashSet();
                }
                mRoutingDataIds.add(str);
                ThreadPoolExecutorFactory.schedule(new Runnable() { // from class: com.taobao.accs.data.MsgDistribute.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (MsgDistribute.mRoutingDataIds == null || !MsgDistribute.mRoutingDataIds.contains(str)) {
                            return;
                        }
                        ALog.m78456e(MsgDistribute.TAG, "routing msg time out, try election", "dataId", str, Constants.KEY_SERVICE_ID, str2);
                        MsgDistribute.mRoutingDataIds.remove(str);
                        AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_MSG_ROUTING_RATE, "", "timeout", "pkg:" + intent.getPackage());
                    }
                }, 10L, TimeUnit.SECONDS);
            }
        } catch (Throwable th) {
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_MSG_ROUTING_RATE, "", "exception", th.toString());
            ALog.m78455e(TAG, "routing msg error, try election", th, Constants.KEY_SERVICE_ID, str2, "dataId", str);
        }
        return true;
    }
}
