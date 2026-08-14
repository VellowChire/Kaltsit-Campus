package com.taobao.accs.utl;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.IACCSManager;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.p1451ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.utl.ALog;
import com.taobao.aranger.exception.IPCException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AccsHandler {
    public static final String TAG = "AccsHandler";
    private static Handler handler = new Handler(Looper.getMainLooper());

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0095 A[Catch: all -> 0x0055, Exception -> 0x0110, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x0110, blocks: (B:24:0x0095, B:37:0x0106, B:40:0x0117, B:41:0x0142, B:44:0x016b, B:45:0x0175, B:46:0x0186, B:48:0x0193, B:50:0x0199, B:51:0x01bb, B:53:0x01c1, B:58:0x01f9, B:57:0x01ef, B:59:0x0225, B:21:0x0064), top: B:79:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0292 A[Catch: all -> 0x0055, Exception -> 0x023b, TRY_LEAVE, TryCatch #3 {Exception -> 0x023b, blocks: (B:61:0x0236, B:64:0x023e, B:66:0x0252, B:67:0x0267, B:68:0x0278, B:69:0x0285, B:70:0x0292), top: B:85:0x0093 }] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v3, types: [int] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int onReceiveData(Context context, final Intent intent, final AccsDataListener accsDataListener) {
        ?? r7;
        ?? r8;
        String str;
        ?? r82;
        if (accsDataListener == null || context == null) {
            ALog.m78456e(TAG, "onReceiveData listener or context null", new Object[0]);
            return 2;
        }
        if (intent == null) {
            return 2;
        }
        try {
            try {
                final ?? intExtra = intent.getIntExtra("command", -1);
                final int intExtra2 = intent.getIntExtra("errorCode", 0);
                final String stringExtra = intent.getStringExtra(Constants.KEY_USER_ID);
                final String stringExtra2 = intent.getStringExtra("dataId");
                final String stringExtra3 = intent.getStringExtra(Constants.KEY_SERVICE_ID);
                if (!ALog.isPrintLog(ALog.Level.I)) {
                    try {
                        boolean zEquals = Constants.IMPAAS.equals(stringExtra3);
                        if (!zEquals) {
                            str = BaseMonitor.ALARM_POINT_REQ_ERROR;
                            r82 = zEquals;
                            if (intExtra <= 0) {
                            }
                            return 2;
                        }
                        String str2 = TAG;
                        str = BaseMonitor.ALARM_POINT_REQ_ERROR;
                        try {
                            ALog.m78456e(str2, "onReceiveData", "dataId", stringExtra2, Constants.KEY_SERVICE_ID, stringExtra3, "command", Integer.valueOf((int) intExtra), "className", accsDataListener.getClass().getName());
                            r82 = str2;
                            try {
                                if (intExtra <= 0) {
                                    intExtra = "1";
                                    r82 = str;
                                    ALog.m78460w(TAG, "onReceiveData command not handled", new Object[0]);
                                } else {
                                    UTMini.getInstance().commitEvent(66001, "MsgToBuss5", "commandId=" + intExtra, "serviceId=" + stringExtra3 + " dataId=" + stringExtra2, 221);
                                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_TO_BUSS, "3commandId=" + intExtra + "serviceId=" + stringExtra3, 0.0d);
                                    if (intExtra == 5) {
                                        intExtra = "1";
                                        r82 = str;
                                        exeCallback(stringExtra3, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                try {
                                                    accsDataListener.onBind(stringExtra3, intExtra2, AccsHandler.getExtraInfo(intent));
                                                } catch (IPCException e) {
                                                    ALog.m78455e(AccsHandler.TAG, "onReceiveData onBind", e, new Object[0]);
                                                }
                                            }
                                        });
                                    } else if (intExtra == 6) {
                                        intExtra = "1";
                                        r82 = str;
                                        exeCallback(stringExtra3, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                try {
                                                    accsDataListener.onUnbind(stringExtra3, intExtra2, AccsHandler.getExtraInfo(intent));
                                                } catch (IPCException e) {
                                                    ALog.m78455e(AccsHandler.TAG, "onReceiveData onUnbind", e, new Object[0]);
                                                }
                                            }
                                        });
                                    } else if (intExtra == 100) {
                                        Object obj = "1";
                                        String str3 = str;
                                        if (TextUtils.equals(Constants.SEND_TYPE_RES, intent.getStringExtra(Constants.KEY_SEND_TYPE))) {
                                            final byte[] byteArrayExtra = intent.getByteArrayExtra("data");
                                            exeCallback(stringExtra3, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.4
                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    try {
                                                        if (AccsHandler.isPrintLog(stringExtra3)) {
                                                            ALog.m78456e(AccsHandler.TAG, "onResponse start dataId:" + stringExtra2 + " serviceId:" + stringExtra3, new Object[0]);
                                                        }
                                                        accsDataListener.onResponse(stringExtra3, stringExtra2, intExtra2, byteArrayExtra, AccsHandler.getExtraInfo(intent));
                                                        if (AccsHandler.isPrintLog(stringExtra3)) {
                                                            ALog.m78456e(AccsHandler.TAG, "onResponse end dataId:" + stringExtra2, new Object[0]);
                                                        }
                                                    } catch (IPCException e) {
                                                        ALog.m78455e(AccsHandler.TAG, "onReceiveData onResponse", e, new Object[0]);
                                                    }
                                                }
                                            });
                                            intExtra = obj;
                                            r82 = str3;
                                        } else {
                                            exeCallback(stringExtra3, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.5
                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    try {
                                                        if (AccsHandler.isPrintLog(stringExtra3)) {
                                                            ALog.m78456e(AccsHandler.TAG, "onSendData start dataId:" + stringExtra2 + " serviceId:" + stringExtra3, new Object[0]);
                                                        }
                                                        accsDataListener.onSendData(stringExtra3, stringExtra2, intExtra2, AccsHandler.getExtraInfo(intent));
                                                        if (AccsHandler.isPrintLog(stringExtra3)) {
                                                            ALog.m78456e(AccsHandler.TAG, "onSendData end dataId:" + stringExtra2, new Object[0]);
                                                        }
                                                    } catch (IPCException e) {
                                                        ALog.m78455e(AccsHandler.TAG, "onReceiveData onSendData", e, new Object[0]);
                                                    }
                                                }
                                            });
                                            intExtra = obj;
                                            r82 = str3;
                                        }
                                    } else {
                                        if (intExtra != 101) {
                                            if (intExtra != 103) {
                                                if (intExtra != 104) {
                                                    ALog.m78460w(TAG, "onReceiveData command not handled", new Object[0]);
                                                    return 2;
                                                }
                                                final boolean booleanExtra = intent.getBooleanExtra(Constants.KEY_ANTI_BRUSH_RET, false);
                                                ALog.m78456e(TAG, "onReceiveData anti brush result:" + booleanExtra, new Object[0]);
                                                exeCallback(stringExtra3, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.6
                                                    @Override // java.lang.Runnable
                                                    public void run() {
                                                        try {
                                                            accsDataListener.onAntiBrush(booleanExtra, null);
                                                        } catch (IPCException e) {
                                                            ALog.m78455e(AccsHandler.TAG, "onReceiveData onAntiBrush", e, new Object[0]);
                                                        }
                                                    }
                                                });
                                                return 2;
                                            }
                                            boolean booleanExtra2 = intent.getBooleanExtra(Constants.KEY_CONNECT_AVAILABLE, false);
                                            final String stringExtra4 = intent.getStringExtra("host");
                                            final String stringExtra5 = intent.getStringExtra(Constants.KEY_ERROR_DETAIL);
                                            final boolean booleanExtra3 = intent.getBooleanExtra(Constants.KEY_TYPE_INAPP, false);
                                            final boolean booleanExtra4 = intent.getBooleanExtra(Constants.KEY_CENTER_HOST, false);
                                            if (TextUtils.isEmpty(stringExtra4)) {
                                                return 2;
                                            }
                                            if (booleanExtra2) {
                                                exeCallback(stringExtra3, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.7
                                                    @Override // java.lang.Runnable
                                                    public void run() {
                                                        try {
                                                            accsDataListener.onConnected(new TaoBaseService.ConnectInfo(stringExtra4, booleanExtra3, booleanExtra4));
                                                        } catch (IPCException e) {
                                                            ALog.m78455e(AccsHandler.TAG, "onReceiveData onConnected", e, new Object[0]);
                                                        }
                                                    }
                                                });
                                                return 2;
                                            }
                                            exeCallback(stringExtra3, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.8
                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    try {
                                                        accsDataListener.onDisconnected(new TaoBaseService.ConnectInfo(stringExtra4, booleanExtra3, booleanExtra4, intExtra2, stringExtra5));
                                                    } catch (IPCException e) {
                                                        ALog.m78455e(AccsHandler.TAG, "onReceiveData onDisconnected", e, new Object[0]);
                                                    }
                                                }
                                            });
                                            return 2;
                                        }
                                        final byte[] byteArrayExtra2 = intent.getByteArrayExtra("data");
                                        boolean booleanExtra5 = intent.getBooleanExtra(Constants.KEY_NEED_BUSINESS_ACK, false);
                                        if (byteArrayExtra2 != null) {
                                            if (isPrintLog(stringExtra3)) {
                                                ALog.m78456e(TAG, "onReceiveData COMMAND_RECEIVE_DATA onData dataId:" + stringExtra2 + " serviceId:" + stringExtra3, new Object[0]);
                                            }
                                            final TaoBaseService.ExtraInfo extraInfo = getExtraInfo(intent);
                                            if (booleanExtra5) {
                                                ALog.m78457i(TAG, "onReceiveData try to send biz ack dataId " + stringExtra2, new Object[0]);
                                                sendBusinessAck(context, intent, stringExtra2, extraInfo.oriExtHeader);
                                            }
                                            try {
                                                intent.getExtras().setClassLoader(NetPerformanceMonitor.class.getClassLoader());
                                            } catch (Exception e) {
                                                ALog.m78455e(TAG, "get NetPerformanceMonitor Error:", e, new Object[0]);
                                            }
                                            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_TO_BUSS_SUCCESS, "1commandId=101serviceId=" + stringExtra3, 0.0d);
                                            exeCallback(stringExtra3, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.3
                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    try {
                                                        if (AccsHandler.isPrintLog(stringExtra3)) {
                                                            ALog.m78456e(AccsHandler.TAG, "onData start", "dataId", stringExtra2, Constants.KEY_SERVICE_ID, stringExtra3, "command", Integer.valueOf(intExtra), "className", accsDataListener.getClass().getName());
                                                        }
                                                        accsDataListener.onData(stringExtra3, stringExtra, stringExtra2, byteArrayExtra2, extraInfo);
                                                        if (AccsHandler.isPrintLog(stringExtra3)) {
                                                            ALog.m78456e(AccsHandler.TAG, "onData end", "dataId", stringExtra2);
                                                        }
                                                    } catch (IPCException e2) {
                                                        ALog.m78455e(AccsHandler.TAG, "onReceiveData onData", e2, new Object[0]);
                                                    }
                                                }
                                            });
                                            return 2;
                                        }
                                        ALog.m78456e(TAG, "onReceiveData COMMAND_RECEIVE_DATA msg null", new Object[0]);
                                        String str4 = "1";
                                        String str5 = str;
                                        AppMonitorAdapter.commitAlarmFail("accs", str5, stringExtra3, str4, "COMMAND_RECEIVE_DATA msg null");
                                        intExtra = str4;
                                        r82 = str5;
                                    }
                                }
                                return 2;
                            } catch (Exception e2) {
                                e = e2;
                                r7 = intExtra;
                                r8 = r82;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            r7 = "1";
                            r8 = str;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        r8 = BaseMonitor.ALARM_POINT_REQ_ERROR;
                        r7 = "1";
                    }
                } else {
                    String str22 = TAG;
                    str = BaseMonitor.ALARM_POINT_REQ_ERROR;
                    ALog.m78456e(str22, "onReceiveData", "dataId", stringExtra2, Constants.KEY_SERVICE_ID, stringExtra3, "command", Integer.valueOf((int) intExtra), "className", accsDataListener.getClass().getName());
                    r82 = str22;
                    if (intExtra <= 0) {
                    }
                    return 2;
                }
            } catch (Exception e5) {
                e = e5;
                r7 = "1";
                r8 = BaseMonitor.ALARM_POINT_REQ_ERROR;
            }
            AppMonitorAdapter.commitAlarmFail("accs", r8, "", r7, "callback error" + e.toString());
            ALog.m78455e(TAG, "onReceiveData", e, new Object[0]);
            return 2;
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isPrintLog(String str) {
        return ALog.isPrintLog(ALog.Level.D) || Constants.IMPAAS.equals(str);
    }

    private static void exeCallback(String str, Runnable runnable) {
        if (Constants.IMPAAS.equals(str) || GlobalClientInfo.AGOO_SERVICE_ID.equals(str)) {
            ThreadPoolExecutorFactory.executeCallback(runnable);
        } else {
            handler.post(runnable);
        }
    }

    public static NetPerformanceMonitor getPref(Intent intent) {
        try {
            intent.getExtras().setClassLoader(NetPerformanceMonitor.class.getClassLoader());
            return (NetPerformanceMonitor) intent.getExtras().getSerializable("monitor");
        } catch (Exception e) {
            ALog.m78455e(TAG, "get NetPerformanceMonitor Error:", e, new Object[0]);
            return null;
        }
    }

    private static Map<TaoBaseService.ExtHeaderType, String> getExtHeader(Map<Integer, String> map) {
        HashMap map2 = null;
        if (map == null) {
            return null;
        }
        try {
            HashMap map3 = new HashMap();
            try {
                for (TaoBaseService.ExtHeaderType extHeaderType : TaoBaseService.ExtHeaderType.values()) {
                    String str = map.get(Integer.valueOf(extHeaderType.ordinal()));
                    if (!TextUtils.isEmpty(str)) {
                        map3.put(extHeaderType, str);
                    }
                }
                return map3;
            } catch (Exception e) {
                e = e;
                map2 = map3;
                ALog.m78455e(TAG, "getExtHeader", e, new Object[0]);
                return map2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TaoBaseService.ExtraInfo getExtraInfo(Intent intent) {
        TaoBaseService.ExtraInfo extraInfo = new TaoBaseService.ExtraInfo();
        try {
            HashMap map = (HashMap) intent.getSerializableExtra(TaoBaseService.ExtraInfo.EXT_HEADER);
            Map<TaoBaseService.ExtHeaderType, String> extHeader = getExtHeader(map);
            String stringExtra = intent.getStringExtra("packageName");
            String stringExtra2 = intent.getStringExtra("host");
            extraInfo.connType = intent.getIntExtra(Constants.KEY_CONN_TYPE, 0);
            extraInfo.extHeader = extHeader;
            extraInfo.oriExtHeader = map;
            extraInfo.fromPackage = stringExtra;
            extraInfo.fromHost = stringExtra2;
        } catch (Throwable th) {
            ALog.m78455e(TAG, "getExtraInfo", th, new Object[0]);
        }
        return extraInfo;
    }

    private static void sendBusinessAck(Context context, Intent intent, String str, Map<Integer, String> map) {
        try {
            ALog.m78457i(TAG, "sendBusinessAck", "dataId", str);
            if (intent != null) {
                String stringExtra = intent.getStringExtra("host");
                String stringExtra2 = intent.getStringExtra("source");
                String stringExtra3 = intent.getStringExtra("target");
                String stringExtra4 = intent.getStringExtra("appKey");
                String stringExtra5 = intent.getStringExtra(Constants.KEY_CONFIG_TAG);
                short shortExtra = intent.getShortExtra("flags", (short) 0);
                IACCSManager accsInstance = ACCSManager.getAccsInstance(context, stringExtra4, stringExtra5);
                if (accsInstance == null) {
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_BUSINESS_ACK_FAIL, "no acsmgr", 0.0d);
                } else {
                    accsInstance.sendBusinessAck(stringExtra3, stringExtra2, str, shortExtra, stringExtra, map);
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_BUSINESS_ACK_SUCC, "", 0.0d);
                }
            }
        } catch (Throwable th) {
            ALog.m78455e(TAG, "sendBusinessAck", th, new Object[0]);
            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_BUSINESS_ACK_FAIL, th.toString(), 0.0d);
        }
    }
}
