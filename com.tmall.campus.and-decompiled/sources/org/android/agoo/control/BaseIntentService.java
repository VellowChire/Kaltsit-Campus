package org.android.agoo.control;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.AdapterGlobalClientInfo;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.p1451ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UTMini;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.Config;
import org.android.agoo.common.MsgDO;
import org.android.agoo.intent.IntentUtil;
import org.android.agoo.message.MessageService;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseIntentService extends Service {
    private static final String TAG = "BaseIntentService";
    private static boolean isBinded = false;
    private static final String msgStatus = "4";
    private AgooFactory agooFactory;
    private MessageService messageService;
    private NotifManager notifyManager;
    private Context mContext = null;
    private Messenger messenger = new Messenger(new Handler() { // from class: org.android.agoo.control.BaseIntentService.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message != null) {
                ALog.m78457i(BaseIntentService.TAG, "handleMessage on receive msg", "msg", message.toString());
                final Intent intent = (Intent) message.getData().getParcelable(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
                if (intent != null) {
                    ALog.m78457i(BaseIntentService.TAG, "handleMessage get intent success", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, intent.toString());
                    ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.agoo.control.BaseIntentService.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            BaseIntentService.this.onHandleIntent(intent);
                        }
                    });
                }
            }
        }
    });

    public abstract void onError(Context context, String str);

    public abstract void onMessage(Context context, Intent intent);

    public abstract void onRegistered(Context context, String str);

    public void onUserCommand(Context context, Intent intent) {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (!isBinded) {
            isBinded = true;
            getApplicationContext().bindService(new Intent(getApplication(), getClass()), new ServiceConnection() { // from class: org.android.agoo.control.BaseIntentService.2
                @Override // android.content.ServiceConnection
                public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                }

                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName componentName) {
                }
            }, 1);
        }
        return this.messenger.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.agoo.control.BaseIntentService.3
            @Override // java.lang.Runnable
            public void run() {
                AdapterGlobalClientInfo.mStartServiceTimes.incrementAndGet();
                BaseIntentService.this.notifyManager = new NotifManager();
                BaseIntentService.this.notifyManager.init(BaseIntentService.this.getApplicationContext());
                BaseIntentService.this.messageService = new MessageService();
                BaseIntentService.this.messageService.init(BaseIntentService.this.getApplicationContext());
                BaseIntentService.this.agooFactory = new AgooFactory();
                BaseIntentService.this.agooFactory.init(BaseIntentService.this.getApplicationContext(), BaseIntentService.this.notifyManager, BaseIntentService.this.messageService);
            }
        });
    }

    @Override // android.app.Service
    public int onStartCommand(final Intent intent, int i, int i2) {
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.agoo.control.BaseIntentService.4
            @Override // java.lang.Runnable
            public void run() {
                BaseIntentService.this.onHandleIntent(intent);
            }
        });
        return 2;
    }

    public void onHandleIntent(Intent intent) {
        this.mContext = getApplicationContext();
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        String agooCommand = IntentUtil.getAgooCommand(this.mContext);
        String thirdPushCommand = IntentUtil.getThirdPushCommand(this.mContext);
        ALog.m78457i(TAG, "onHandleIntent,action=" + action + ",agooCommand=" + agooCommand + ",mipushCommand=" + thirdPushCommand, new Object[0]);
        try {
            if (TextUtils.equals(action, agooCommand)) {
                String stringExtra = intent.getStringExtra("command");
                ALog.m78454d(TAG, "actionCommand --->[" + stringExtra + "]", new Object[0]);
                if (TextUtils.equals(stringExtra, AgooConstants.AGOO_COMMAND_MESSAGE_READED) || TextUtils.equals(stringExtra, AgooConstants.AGOO_COMMAND_MESSAGE_DELETED)) {
                    onUserCommand(this.mContext, intent);
                }
            } else if (TextUtils.equals(action, thirdPushCommand)) {
                String stringExtra2 = intent.getStringExtra("command");
                String stringExtra3 = intent.getStringExtra(AgooConstants.THIRD_PUSH_ID);
                if (TextUtils.equals(stringExtra2, AgooConstants.AGOO_COMMAND_MIPUSHID_REPORT)) {
                    this.notifyManager.reportThirdPushToken(stringExtra3, "MI_TOKEN", false);
                } else if (TextUtils.equals(stringExtra2, AgooConstants.AGOO_COMMAND_HUAWEIPUSHID_REPORT)) {
                    ALog.m78454d(TAG, "HW_TOKEN report begin..regid=" + stringExtra3, new Object[0]);
                    this.notifyManager.reportThirdPushToken(stringExtra3, "HW_TOKEN", false);
                } else if (TextUtils.equals(stringExtra2, AgooConstants.AGOO_COMMAND_GCMIPUSHID_REPORT)) {
                    ALog.m78457i(TAG, "GCM_TOKEN report begin..regid=" + stringExtra3, new Object[0]);
                    this.notifyManager.reportThirdPushToken(stringExtra3, AgooConstants.MESSAGE_SYSTEM_SOURCE_GCM, false);
                } else if (TextUtils.equals(stringExtra2, AgooConstants.AGOO_COMMAND_HONORPUSHID_REPORT)) {
                    ALog.m78457i(TAG, "HONOR_TOKEN report begin..regid=" + stringExtra3, new Object[0]);
                    this.notifyManager.reportThirdPushToken(stringExtra3, "HONOR_TOKEN", false);
                }
            } else if (action.equals(AgooConstants.INTENT_FROM_AGOO_MESSAGE)) {
                handleRemoteMessage(this.mContext, intent);
            } else if ("android.intent.action.PACKAGE_REMOVED".equals(action)) {
                handleRemovePackage(this.mContext, intent);
            } else if (TextUtils.equals(action, AgooConstants.INTENT_FROM_AGOO_REPORT) || TextUtils.equals(action, "android.net.conn.CONNECTIVITY_CHANGE") || TextUtils.equals(action, "android.intent.action.BOOT_COMPLETED") || TextUtils.equals(action, "android.intent.action.PACKAGE_ADDED") || TextUtils.equals(action, "android.intent.action.PACKAGE_REPLACED") || TextUtils.equals(action, "android.intent.action.USER_PRESENT") || TextUtils.equals(action, "android.intent.action.ACTION_POWER_CONNECTED") || TextUtils.equals(action, "android.intent.action.ACTION_POWER_DISCONNECTED")) {
                try {
                    ALog.m78457i(TAG, "is report cache msg,Config.isReportCacheMsg(mContext)=" + Config.isReportCacheMsg(this.mContext), new Object[0]);
                    if (Config.isReportCacheMsg(this.mContext) && AdapterUtilityImpl.isNetworkConnected(this.mContext)) {
                        Config.clearReportTimes(this.mContext);
                        this.agooFactory.reportCacheMsg();
                        this.messageService.deleteCacheMessage();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (ALog.isPrintLog(ALog.Level.I)) {
                        ALog.m78457i(TAG, "is clear all msg=" + Config.isClearTime(this.mContext, jCurrentTimeMillis), new Object[0]);
                    }
                    if (Config.isClearTime(this.mContext, jCurrentTimeMillis)) {
                        Config.setClearTimes(this.mContext, jCurrentTimeMillis);
                        this.messageService.deleteCacheMessage();
                    }
                } catch (Throwable th) {
                    ALog.m78455e(TAG, "reportCacheMsg", th, new Object[0]);
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    private final void handleRemovePackage(Context context, Intent intent) {
        if (intent == null || context == null) {
            return;
        }
        Uri data = intent.getData();
        String schemeSpecificPart = data != null ? data.getSchemeSpecificPart() : null;
        if (TextUtils.isEmpty(schemeSpecificPart)) {
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("android.intent.extra.REPLACING", false);
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.m78454d(TAG, "handleRemovePackage---->[replacing:" + booleanExtra + "],uninstallPack=" + schemeSpecificPart, new Object[0]);
        }
        if (booleanExtra) {
            return;
        }
        this.notifyManager.doUninstall(schemeSpecificPart, booleanExtra);
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0183 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cc A[Catch: all -> 0x010d, TryCatch #9 {all -> 0x010d, blocks: (B:34:0x00be, B:36:0x00cc, B:39:0x0114, B:41:0x0145, B:43:0x014f, B:45:0x0161, B:47:0x016b, B:50:0x017d, B:55:0x0195, B:53:0x018c, B:33:0x009f), top: B:144:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0145 A[Catch: all -> 0x010d, TryCatch #9 {all -> 0x010d, blocks: (B:34:0x00be, B:36:0x00cc, B:39:0x0114, B:41:0x0145, B:43:0x014f, B:45:0x0161, B:47:0x016b, B:50:0x017d, B:55:0x0195, B:53:0x018c, B:33:0x009f), top: B:144:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0195 A[Catch: all -> 0x010d, TRY_LEAVE, TryCatch #9 {all -> 0x010d, blocks: (B:34:0x00be, B:36:0x00cc, B:39:0x0114, B:41:0x0145, B:43:0x014f, B:45:0x0161, B:47:0x016b, B:50:0x017d, B:55:0x0195, B:53:0x018c, B:33:0x009f), top: B:144:0x009f }] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void handleRemoteMessage(Context context, Intent intent) {
        String str;
        String str2;
        String str3;
        TaoBaseService.ExtraInfo extraInfo;
        String stringExtra;
        String str4;
        String stringExtra2;
        String str5;
        CharSequence charSequence;
        int i;
        String stringExtra3;
        try {
            String stringExtra4 = intent.getStringExtra("id");
            String stringExtra5 = intent.getStringExtra(AgooConstants.MESSAGE_BODY);
            String stringExtra6 = intent.getStringExtra("type");
            String stringExtra7 = intent.getStringExtra(AgooConstants.MESSAGE_SOURCE);
            String stringExtra8 = intent.getStringExtra("report");
            String stringExtra9 = intent.getStringExtra(AgooConstants.MESSAGE_ENCRYPTED);
            String stringExtra10 = intent.getStringExtra(AgooConstants.MESSAGE_EXT);
            try {
                String stringExtra11 = intent.getStringExtra(AgooConstants.MESSAGE_ORI);
                try {
                    str3 = "messageId=";
                    try {
                        getTrace(context, intent.getLongExtra(AgooConstants.MESSAGE_TRACE, -1L));
                        Bundle bundleExtra = intent.getBundleExtra(AgooConstants.MESSAGE_AGOO_BUNDLE);
                        extraInfo = bundleExtra != null ? (TaoBaseService.ExtraInfo) bundleExtra.getSerializable(AgooConstants.MESSAGE_ACCS_EXTRA) : null;
                        try {
                            stringExtra = intent.getStringExtra("source");
                            try {
                                if (TextUtils.isEmpty(stringExtra)) {
                                    stringExtra = "oldsdk";
                                }
                                stringExtra2 = intent.getStringExtra(AgooConstants.MESSAGE_FROM_APPKEY);
                                str4 = TAG;
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    str4 = TAG;
                                    ALog.m78456e(str4, "_trace,t=" + th, new Object[0]);
                                    stringExtra2 = null;
                                    extraInfo = extraInfo;
                                } catch (Throwable th2) {
                                    th = th2;
                                    str = BaseMonitor.COUNT_AGOO_ARRIVE;
                                    str2 = "accs";
                                    AppMonitorAdapter.commitCount(str2, str, "arrive_exception" + th.toString(), 0.0d);
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            stringExtra = null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        extraInfo = null;
                        stringExtra = null;
                        str4 = TAG;
                        ALog.m78456e(str4, "_trace,t=" + th, new Object[0]);
                        stringExtra2 = null;
                        extraInfo = extraInfo;
                        if (ALog.isPrintLog(ALog.Level.I)) {
                        }
                        MsgDO msgDO = new MsgDO();
                        msgDO.msgIds = stringExtra4;
                        msgDO.extData = stringExtra10;
                        msgDO.messageSource = stringExtra7;
                        msgDO.msgStatus = "4";
                        msgDO.reportStr = stringExtra8;
                        msgDO.fromPkg = stringExtra;
                        msgDO.fromAppkey = stringExtra2;
                        msgDO.isStartProc = AdapterGlobalClientInfo.isFirstStartProc();
                        msgDO.notifyEnable = AdapterUtilityImpl.isNotificationEnabled(this.mContext);
                        msgDO.triggerType = OrangeAdapter.getADaemonTriggerType(this.mContext);
                        if (!TextUtils.isEmpty(stringExtra5)) {
                        }
                        if (!TextUtils.isEmpty(stringExtra5)) {
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    str3 = "messageId=";
                }
                if (ALog.isPrintLog(ALog.Level.I)) {
                    ALog.m78457i(str4, "handleRemoteMessage", "message", stringExtra5, "source", stringExtra7, RemoteMessageConst.MSGID, stringExtra4, "utdid", AdapterUtilityImpl.getDeviceId(context), "fromPkg", stringExtra, AgooConstants.MESSAGE_FROM_APPKEY, stringExtra2);
                }
                MsgDO msgDO2 = new MsgDO();
                msgDO2.msgIds = stringExtra4;
                msgDO2.extData = stringExtra10;
                msgDO2.messageSource = stringExtra7;
                msgDO2.msgStatus = "4";
                msgDO2.reportStr = stringExtra8;
                msgDO2.fromPkg = stringExtra;
                msgDO2.fromAppkey = stringExtra2;
                msgDO2.isStartProc = AdapterGlobalClientInfo.isFirstStartProc();
                msgDO2.notifyEnable = AdapterUtilityImpl.isNotificationEnabled(this.mContext);
                msgDO2.triggerType = OrangeAdapter.getADaemonTriggerType(this.mContext);
                if (!TextUtils.isEmpty(stringExtra5)) {
                    if (Integer.toString(4).equals(stringExtra9)) {
                        ALog.m78457i(str4, "message is encrypted, attemp to decrypt msg", new Object[0]);
                        stringExtra5 = AgooFactory.parseEncryptedMsg(stringExtra5);
                        if (TextUtils.isEmpty(stringExtra5)) {
                            msgDO2.errorCode = AgooConstants.REPORT_ENCRYPT_FAIL;
                            this.notifyManager.handlerACKMessage(msgDO2, extraInfo);
                            return;
                        }
                    } else {
                        ALog.m78456e(str4, "msg encrypted flag not exist~~", new Object[0]);
                        try {
                            msgDO2.errorCode = AgooConstants.REPORT_NOT_ENCRYPT;
                            this.notifyManager.report(msgDO2, extraInfo);
                            return;
                        } catch (Throwable unused) {
                            return;
                        }
                    }
                }
                if (!TextUtils.isEmpty(stringExtra5)) {
                    try {
                        msgDO2.errorCode = AgooConstants.REPORT_MESSAGE_NULL;
                        this.notifyManager.report(msgDO2, extraInfo);
                    } catch (Throwable unused2) {
                    }
                    ALog.m78456e(str4, "handleMessage--->[null]", new Object[0]);
                    return;
                }
                intent.putExtra(AgooConstants.MESSAGE_BODY, stringExtra5);
                try {
                    this.notifyManager.report(msgDO2, extraInfo);
                    this.messageService.addAccsMessage(stringExtra4, stringExtra11, "0");
                    UTMini uTMini = UTMini.getInstance();
                    String[] strArr = new String[2];
                    strArr[0] = null;
                    StringBuilder sb = new StringBuilder();
                    str5 = str3;
                    try {
                        sb.append(str5);
                        sb.append(msgDO2.msgIds);
                        strArr[1] = sb.toString();
                        uTMini.commitEvent(UTMini.EVENTID_AGOO, UTMini.PAGE_AGOO, BaseMonitor.COUNT_AGOO_ARRIVE_ID, (Object) null, (Object) null, strArr);
                        str = BaseMonitor.COUNT_AGOO_ARRIVE;
                        str2 = "accs";
                        try {
                            AppMonitorAdapter.commitCount(str2, str, "arrive", 0.0d);
                        } catch (Throwable th6) {
                            th = th6;
                            try {
                                ALog.m78456e(str4, "report message Throwable--->t=" + th.toString(), new Object[0]);
                            } catch (Throwable th7) {
                                th = th7;
                                AppMonitorAdapter.commitCount(str2, str, "arrive_exception" + th.toString(), 0.0d);
                                return;
                            }
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        str = BaseMonitor.COUNT_AGOO_ARRIVE;
                        str2 = "accs";
                    }
                } catch (Throwable th9) {
                    th = th9;
                    str = BaseMonitor.COUNT_AGOO_ARRIVE;
                    str2 = "accs";
                    str5 = str3;
                }
                if (this.messageService.hasMessageDuplicate(stringExtra4)) {
                    if (ALog.isPrintLog(ALog.Level.I)) {
                        ALog.m78457i(str4, "handleRemoteMessage hasMessageDuplicate,messageId=" + stringExtra4 + ",utdid=" + AdapterUtilityImpl.getDeviceId(context), new Object[0]);
                    }
                    AppMonitorAdapter.commitCount(str2, str, "arrive_dup", 0.0d);
                    return;
                }
                if (ALog.isPrintLog(ALog.Level.I)) {
                    ALog.m78457i(str4, "handleMessage--->[" + stringExtra5 + "],[" + stringExtra7 + "]", new Object[0]);
                }
                try {
                    String stringExtra12 = intent.getStringExtra(AgooConstants.MESSAGE_DUPLICATE);
                    if (!TextUtils.isEmpty(stringExtra12)) {
                        charSequence = "1";
                        try {
                            if (TextUtils.equals(stringExtra12, charSequence) && this.messageService.hasMessageDuplicate(stringExtra4, stringExtra5.hashCode())) {
                                AppMonitorAdapter.commitCount(str2, str, "arrive_dupbody", 0.0d);
                                return;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            if (ALog.isPrintLog(ALog.Level.E)) {
                                ALog.m78456e(str4, "hasMessageDuplicate message,e=" + th.toString(), new Object[0]);
                            }
                        }
                    } else {
                        charSequence = "1";
                    }
                } catch (Throwable th11) {
                    th = th11;
                    charSequence = "1";
                }
                try {
                    i = Integer.parseInt(intent.getStringExtra(AgooConstants.MESSAGE_NOTIFICATION));
                } catch (Throwable unused3) {
                    i = -1;
                }
                String name = "";
                try {
                    stringExtra3 = intent.getStringExtra(AgooConstants.MESSAGE_HAS_TEST);
                    try {
                        if (!TextUtils.isEmpty(stringExtra3) && TextUtils.equals(stringExtra3, charSequence)) {
                            this.messageService.addMessage(stringExtra4, stringExtra5, stringExtra6, i);
                            AppMonitorAdapter.commitCount(str2, str, "arrive_test", 0.0d);
                            return;
                        } else {
                            stringExtra3 = stringExtra6;
                            name = getClass().getName();
                        }
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    stringExtra3 = stringExtra6;
                }
                this.messageService.addMessage(stringExtra4, stringExtra5, stringExtra3, i);
                UTMini.getInstance().commitEvent(UTMini.EVENTID_AGOO, UTMini.PAGE_AGOO, BaseMonitor.COUNT_AGOO_ARRIVE_REAL_ID, (Object) null, (Object) null, null, str5 + msgDO2.msgIds);
                AppMonitorAdapter.commitCount(str2, str, "arrive_real_" + name, 0.0d);
                try {
                    intent.getExtras().setClassLoader(NetPerformanceMonitor.class.getClassLoader());
                } catch (Exception e) {
                    ALog.m78455e(str4, "get NetPerformanceMonitor Error:", e, new Object[0]);
                }
                onMessage(context, intent);
            } catch (Throwable th12) {
                th = th12;
                str2 = "accs";
                str = BaseMonitor.COUNT_AGOO_ARRIVE;
            }
        } catch (Throwable th13) {
            th = th13;
            str = BaseMonitor.COUNT_AGOO_ARRIVE;
            str2 = "accs";
        }
    }

    private final String getTrace(Context context, long j) {
        String str = TextUtils.isEmpty(null) ? "unknow" : null;
        String str2 = TextUtils.isEmpty(null) ? "unknow" : null;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("appkey");
        stringBuffer.append("|");
        stringBuffer.append(j);
        stringBuffer.append("|");
        stringBuffer.append(System.currentTimeMillis());
        stringBuffer.append("|");
        stringBuffer.append(str);
        stringBuffer.append("|");
        stringBuffer.append(str2);
        return stringBuffer.toString();
    }

    public static final void runIntentInService(Context context, Intent intent, String str) {
        try {
            intent.setClassName(context, str);
            context.startService(intent);
        } catch (Throwable th) {
            ALog.m78459w(TAG, "runIntentInService", th, new Object[0]);
        }
    }
}
