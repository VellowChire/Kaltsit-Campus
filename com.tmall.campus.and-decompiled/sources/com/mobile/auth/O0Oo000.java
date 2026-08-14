package com.mobile.auth;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.PnsLoggerHandler;
import com.mobile.auth.gatewayauth.model.ConfigRule;
import com.mobile.auth.gatewayauth.model.DowngradeConfig;
import com.mobile.auth.gatewayauth.model.DowngradeInfoList;
import com.mobile.auth.gatewayauth.model.pns_vendor_query.LimitedInfo;
import com.mobile.auth.gatewayauth.model.pns_vendor_query.UploadRB;
import com.nirvana.tools.logger.ACMMonitor;
import com.nirvana.tools.logger.UaidTracker;
import com.nirvana.tools.logger.model.ACMLimitConfig;
import com.nirvana.tools.logger.model.ACMMonitorRecord;
import com.nirvana.tools.logger.utils.ConsoleLogUtils;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class O0Oo000 {
    private static volatile O0Oo000 O000000o;
    private ACMMonitor O00000Oo;
    private boolean O00000o;
    private boolean O00000o0;
    private OO00OOO O00000oO;
    private HandlerThread O00000oo;
    private Handler O0000O0o;
    private volatile PnsLoggerHandler O0000OOo;
    private List<ACMMonitorRecord> O0000Oo0;

    private O0Oo000() {
        this.O00000o0 = false;
        this.O00000o = false;
        this.O00000oo = null;
        this.O0000O0o = null;
        this.O0000Oo0 = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("PnsLoggerThread");
        this.O00000oo = handlerThread;
        handlerThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.mobile.auth.O0Oo000.1
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
            }
        });
        this.O00000oo.start();
        this.O0000O0o = new Handler(this.O00000oo.getLooper());
    }

    public O0Oo000(final Context context) {
        this();
        this.O0000O0o.post(new Runnable() { // from class: com.mobile.auth.O0Oo000.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    O0Oo000.O00000oO();
                    OO00Oo0 oO00Oo0 = new OO00Oo0();
                    O0Oo000.O000000o(O0Oo000.this, new OO00o00());
                    O0Oo000.O000000o(O0Oo000.this).O000000o(oO00Oo0);
                    O0Oo000.O000000o(O0Oo000.this, new ACMMonitor(context, O0Oo000.O000000o(O0Oo000.this)));
                    O0Oo000.O00000Oo(O0Oo000.this).setUploadType(1);
                    O0Oo000.O00000Oo(O0Oo000.this).setMaxUploadRetry(1L);
                    O0Oo000.O00000Oo(O0Oo000.this).setMaxUploadSize(100);
                    O0Oo000.O00000Oo(O0Oo000.this).setRetryCount(0);
                    ConsoleLogUtils.setLoggerEnable(true);
                } catch (Throwable th) {
                    try {
                        ExceptionProcessor.processException(th);
                    } catch (Throwable th2) {
                        ExceptionProcessor.processException(th2);
                    }
                }
            }
        });
    }

    public static O0Oo000 O000000o(Context context) {
        try {
            if (O000000o == null) {
                synchronized (O0Oo000.class) {
                    try {
                        if (O000000o == null && context != null) {
                            O000000o = new O0Oo000(context);
                        }
                    } finally {
                    }
                }
            }
            return O000000o;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static /* synthetic */ OO00OOO O000000o(O0Oo000 o0Oo000) {
        try {
            return o0Oo000.O00000oO;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static /* synthetic */ OO00OOO O000000o(O0Oo000 o0Oo000, OO00OOO oo00ooo) {
        try {
            o0Oo000.O00000oO = oo00ooo;
            return oo00ooo;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static /* synthetic */ ACMMonitor O000000o(O0Oo000 o0Oo000, ACMMonitor aCMMonitor) {
        try {
            o0Oo000.O00000Oo = aCMMonitor;
            return aCMMonitor;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static /* synthetic */ String O000000o(O0Oo000 o0Oo000, String[] strArr) {
        try {
            return o0Oo000.O00000oO(strArr);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static /* synthetic */ List O000000o(O0Oo000 o0Oo000, List list) {
        try {
            o0Oo000.O0000Oo0 = list;
            return list;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static /* synthetic */ boolean O000000o(O0Oo000 o0Oo000, boolean z) {
        try {
            o0Oo000.O00000o = z;
            return z;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    public static /* synthetic */ ACMMonitor O00000Oo(O0Oo000 o0Oo000) {
        try {
            return o0Oo000.O00000Oo;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static /* synthetic */ boolean O00000Oo(O0Oo000 o0Oo000, boolean z) {
        try {
            o0Oo000.O00000o0 = z;
            return z;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    public static /* synthetic */ boolean O00000o(O0Oo000 o0Oo000) {
        try {
            return o0Oo000.O00000o0;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    public static /* synthetic */ PnsLoggerHandler O00000o0(O0Oo000 o0Oo000) {
        try {
            return o0Oo000.O0000OOo;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    private String O00000oO(String... strArr) {
        if (strArr != null) {
            try {
                if (strArr.length != 0) {
                    if (strArr.length == 1) {
                        return strArr[0];
                    }
                    StringBuilder sb = new StringBuilder();
                    for (String str : strArr) {
                        sb.append(str);
                    }
                    return sb.toString();
                }
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                    return null;
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
        return null;
    }

    public static /* synthetic */ List O00000oO(O0Oo000 o0Oo000) {
        try {
            return o0Oo000.O0000Oo0;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static /* synthetic */ boolean O00000oO() {
        try {
            return O00000oo();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    private static boolean O00000oo() {
        try {
            int i = ACMMonitor.UPLOAD_TYPE_MANUAL;
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    public void O000000o() {
        try {
            this.O0000O0o.post(new Runnable() { // from class: com.mobile.auth.O0Oo000.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (O0Oo000.O00000o(O0Oo000.this) || O0Oo000.O00000Oo(O0Oo000.this) == null) {
                            return;
                        }
                        if (O0Oo000.O00000oO(O0Oo000.this) != null && O0Oo000.O00000oO(O0Oo000.this).size() > 0) {
                            O0Oo000.O00000Oo(O0Oo000.this).monitorRecords(O0Oo000.O00000oO(O0Oo000.this));
                            O0Oo000.O00000oO(O0Oo000.this).clear();
                            O0Oo000.this.O00000Oo("CacheMonitor:", "uploadMonitor and clear");
                        }
                        O0Oo000.O00000Oo(O0Oo000.this).uploadManual();
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O000000o(PnsLoggerHandler pnsLoggerHandler) {
        try {
            this.O0000OOo = pnsLoggerHandler;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O000000o(final ConfigRule configRule) {
        try {
            this.O0000O0o.post(new Runnable() { // from class: com.mobile.auth.O0Oo000.3
                @Override // java.lang.Runnable
                public void run() {
                    UaidTracker uaidTracker;
                    try {
                        ConfigRule configRule2 = configRule;
                        if (configRule2 != null && configRule2.getSls() != null) {
                            ACMLimitConfig aCMLimitConfigBuild = ACMLimitConfig.newACMLimitConfig().isLimited("true".equals(configRule.getSls().getIs_limited())).limitCount(configRule.getSls().getLimit_count()).limitHours(configRule.getSls().getLimit_time_hour()).build();
                            DowngradeInfoList downgradeInfoList = configRule.getDowngradeInfoList();
                            if (downgradeInfoList == null) {
                                O0Oo000.O000000o(O0Oo000.this, false);
                                if (O0Oo000.O00000Oo(O0Oo000.this) != null) {
                                    uaidTracker = UaidTracker.getInstance();
                                    uaidTracker.setEnable(false);
                                }
                            } else {
                                List<DowngradeConfig> downgradeInfo = downgradeInfoList.getDowngradeInfo();
                                if (downgradeInfo == null || downgradeInfo.isEmpty()) {
                                    O0Oo000.O000000o(O0Oo000.this, false);
                                    if (O0Oo000.O00000Oo(O0Oo000.this) != null) {
                                        uaidTracker = UaidTracker.getInstance();
                                        uaidTracker.setEnable(false);
                                    }
                                } else {
                                    O0Oo000.O000000o(O0Oo000.this, false);
                                    if (O0Oo000.O00000Oo(O0Oo000.this) != null) {
                                        UaidTracker.getInstance().setEnable(false);
                                    }
                                    for (DowngradeConfig downgradeConfig : downgradeInfo) {
                                        if ("is_network_test_opened".equals(downgradeConfig.getDowngrade_name()) && downgradeConfig.isDowngrade()) {
                                            O0Oo000.O000000o(O0Oo000.this, true);
                                        }
                                        if ("is_uaid_tracker_opened".equals(downgradeConfig.getDowngrade_name()) && downgradeConfig.isDowngrade() && O0Oo000.O00000Oo(O0Oo000.this) != null) {
                                            UaidTracker.getInstance().setEnable(true);
                                        }
                                    }
                                }
                            }
                            if (O0Oo000.O00000Oo(O0Oo000.this) != null) {
                                if ("true".equals(configRule.getIs_sls_demoted()) || "true".equals(configRule.getIs_demoted())) {
                                    O0Oo000.O00000Oo(O0Oo000.this, true);
                                } else {
                                    O0Oo000.O00000Oo(O0Oo000.this, false);
                                }
                                if (O0Oo000.O00000o(O0Oo000.this)) {
                                    O0Oo000.O00000Oo(O0Oo000.this).setUploadEnabled(false);
                                } else {
                                    O0Oo000.O00000Oo(O0Oo000.this).setUploadEnabled(true);
                                }
                                O0Oo000.O00000Oo(O0Oo000.this).setLimitConfig(aCMLimitConfigBuild);
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O000000o(final UploadRB uploadRB) {
        try {
            this.O0000O0o.post(new Runnable() { // from class: com.mobile.auth.O0Oo000.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        UploadRB uploadRB2 = uploadRB;
                        if (uploadRB2 == null || uploadRB2.getAlibaba_aliqin_psc_info_upload_response() == null || uploadRB.getAlibaba_aliqin_psc_info_upload_response().getResult() == null || uploadRB.getAlibaba_aliqin_psc_info_upload_response().getResult().getModule() == null || uploadRB.getAlibaba_aliqin_psc_info_upload_response().getResult().getModule().getLimited_info() == null || O0Oo000.O00000Oo(O0Oo000.this) == null) {
                            return;
                        }
                        LimitedInfo limited_info = uploadRB.getAlibaba_aliqin_psc_info_upload_response().getResult().getModule().getLimited_info();
                        O0Oo000.O00000Oo(O0Oo000.this).setLimitConfig(ACMLimitConfig.newACMLimitConfig().isLimited("true".equals(limited_info.getIs_limited())).limitCount(limited_info.getLimit_count()).limitHours(limited_info.getLimit_time_hour()).build());
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O000000o(final String str, final int i) {
        try {
            this.O0000O0o.post(new Runnable() { // from class: com.mobile.auth.O0Oo000.8
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        PnsLoggerHandler pnsLoggerHandlerO00000o0 = O0Oo000.O00000o0(O0Oo000.this);
                        if (pnsLoggerHandlerO00000o0 != null) {
                            pnsLoggerHandlerO00000o0.monitor(str);
                        }
                        O0Oo000.this.O00000Oo("CacheMonitor:", str, "\n Urgency ", String.valueOf(i));
                        if (O0Oo000.O00000o(O0Oo000.this) || O0Oo000.O00000Oo(O0Oo000.this) == null) {
                            return;
                        }
                        if (O0Oo000.O00000oO(O0Oo000.this) == null) {
                            O0Oo000.O000000o(O0Oo000.this, new ArrayList());
                        }
                        ACMMonitorRecord aCMMonitorRecord = new ACMMonitorRecord(i);
                        aCMMonitorRecord.setContent(str);
                        O0Oo000.O00000oO(O0Oo000.this).add(aCMMonitorRecord);
                        if (O0Oo000.O00000oO(O0Oo000.this).size() >= 5) {
                            O0Oo000.O00000Oo(O0Oo000.this).monitorRecords(O0Oo000.O00000oO(O0Oo000.this));
                            O0Oo000.O00000oO(O0Oo000.this).clear();
                            Log.d("CacheMonitor", "cache and clear");
                        }
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O000000o(final String... strArr) {
        try {
            this.O0000O0o.post(new Runnable() { // from class: com.mobile.auth.O0Oo000.10
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String strO000000o = O0Oo000.O000000o(O0Oo000.this, strArr);
                        PnsLoggerHandler pnsLoggerHandlerO00000o0 = O0Oo000.O00000o0(O0Oo000.this);
                        if (pnsLoggerHandlerO00000o0 != null) {
                            pnsLoggerHandlerO00000o0.info(strO000000o);
                        }
                        com.mobile.auth.gatewayauth.utils.O0000Oo.O00000o(strO000000o);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O00000Oo() {
        try {
            this.O0000O0o.post(new Runnable() { // from class: com.mobile.auth.O0Oo000.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (O0Oo000.O00000o(O0Oo000.this) || O0Oo000.O00000Oo(O0Oo000.this) == null) {
                            return;
                        }
                        if (O0Oo000.O00000oO(O0Oo000.this) != null && O0Oo000.O00000oO(O0Oo000.this).size() > 0) {
                            O0Oo000.O00000Oo(O0Oo000.this).monitorRecords(O0Oo000.O00000oO(O0Oo000.this));
                            O0Oo000.O00000oO(O0Oo000.this).clear();
                            O0Oo000.this.O00000Oo("CacheMonitor:", "uploadFailedMonitor and clear");
                        }
                        O0Oo000.O00000Oo(O0Oo000.this).uploadFailed();
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O00000Oo(final String... strArr) {
        try {
            this.O0000O0o.post(new Runnable() { // from class: com.mobile.auth.O0Oo000.11
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String strO000000o = O0Oo000.O000000o(O0Oo000.this, strArr);
                        PnsLoggerHandler pnsLoggerHandlerO00000o0 = O0Oo000.O00000o0(O0Oo000.this);
                        if (pnsLoggerHandlerO00000o0 != null) {
                            pnsLoggerHandlerO00000o0.debug(strO000000o);
                        }
                        com.mobile.auth.gatewayauth.utils.O0000Oo.O000000o(strO000000o);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O00000o() {
        try {
            this.O0000O0o.post(new Runnable() { // from class: com.mobile.auth.O0Oo000.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        O0Oo000.this.O00000Oo("deleteMonitor:", "delete unupload Monitor");
                        if (O0Oo000.O00000Oo(O0Oo000.this) != null) {
                            O0Oo000.O00000Oo(O0Oo000.this).deleteRecordsByFlag(-1);
                        }
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O00000o(final String... strArr) {
        try {
            this.O0000O0o.post(new Runnable() { // from class: com.mobile.auth.O0Oo000.13
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String strO000000o = O0Oo000.O000000o(O0Oo000.this, strArr);
                        PnsLoggerHandler pnsLoggerHandlerO00000o0 = O0Oo000.O00000o0(O0Oo000.this);
                        if (pnsLoggerHandlerO00000o0 != null) {
                            pnsLoggerHandlerO00000o0.error(strO000000o);
                        }
                        com.mobile.auth.gatewayauth.utils.O0000Oo.O00000o0(strO000000o);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O00000o0() {
        try {
            this.O0000O0o.post(new Runnable() { // from class: com.mobile.auth.O0Oo000.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        O0Oo000.this.O00000Oo("deleteMonitor:", "delete unupload Monitor");
                        if (O0Oo000.O00000Oo(O0Oo000.this) != null) {
                            O0Oo000.O00000Oo(O0Oo000.this).deleteRecordsByFlag(2);
                        }
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O00000o0(final String... strArr) {
        try {
            this.O0000O0o.post(new Runnable() { // from class: com.mobile.auth.O0Oo000.12
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String strO000000o = O0Oo000.O000000o(O0Oo000.this, strArr);
                        PnsLoggerHandler pnsLoggerHandlerO00000o0 = O0Oo000.O00000o0(O0Oo000.this);
                        if (pnsLoggerHandlerO00000o0 != null) {
                            pnsLoggerHandlerO00000o0.warning(strO000000o);
                        }
                        com.mobile.auth.gatewayauth.utils.O0000Oo.O00000Oo(strO000000o);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }
}
