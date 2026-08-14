package com.taobao.android.riverlogger;

import android.text.TextUtils;
import android.util.Log;
import com.taobao.android.riverlogger.internal.RVLUtils;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLog;
import com.taobao.tao.log.TTraceLog;

/* JADX INFO: loaded from: classes6.dex */
class RVLDefaultLog implements RVLLogInterface {
    public static final RVLDefaultLog instance = new RVLDefaultLog();
    private RVLLevel _logLevel = RVLLevel.Info;
    private final boolean _supportTLog;
    private final boolean _supportTrace;

    public RVLDefaultLog() {
        boolean z = false;
        try {
            if (TTraceLog.class.getMethod("event", LogLevel.class, String.class, String.class, String.class, String.class, Long.TYPE, String.class, String.class, String.class, Integer.TYPE, String.class, String.class) != null) {
                z = true;
            }
        } catch (NoClassDefFoundError | NoSuchMethodException unused) {
        }
        this._supportTrace = z;
        this._supportTLog = true;
    }

    @Override // com.taobao.android.riverlogger.RVLLogInterface
    public RVLLevel logLevel() {
        return this._logLevel;
    }

    public void setLogLevel(RVLLevel rVLLevel) {
        this._logLevel = rVLLevel;
        RVLLog.logLevelUpdated();
    }

    @Override // com.taobao.android.riverlogger.RVLLogInterface
    public void log(RVLInfo rVLInfo) {
        if (rVLInfo.level.value <= this._logLevel.value || RVLUtils.isDebuggable()) {
            if (this._supportTrace && !TextUtils.isEmpty(rVLInfo.event)) {
                LogLevel tLogLevel = getTLogLevel(rVLInfo.level);
                String str = rVLInfo.traceId;
                String str2 = rVLInfo.parentId;
                String str3 = rVLInfo.module;
                TTraceLog.event(tLogLevel, str, str2, str3, str3, rVLInfo.timestamp, rVLInfo.event, rVLInfo.errorCode, rVLInfo.errorMsg, 0, RVLUtils.RVLModuleName, rVLInfo.ext);
                return;
            }
            if (this._supportTLog) {
                int i = C201121.$SwitchMap$com$taobao$android$riverlogger$RVLLevel[rVLInfo.level.ordinal()];
                if (i == 1 || i == 2 || i == 3) {
                    String str4 = rVLInfo.module;
                    TLog.loge(str4, str4, rVLInfo.getMessage());
                    return;
                } else if (i == 4) {
                    String str5 = rVLInfo.module;
                    TLog.logd(str5, str5, rVLInfo.getMessage());
                    return;
                } else {
                    String str6 = rVLInfo.module;
                    TLog.logv(str6, str6, rVLInfo.getMessage());
                    return;
                }
            }
            if (RVLUtils.isDebuggable()) {
                int i2 = C201121.$SwitchMap$com$taobao$android$riverlogger$RVLLevel[rVLInfo.level.ordinal()];
                if (i2 == 1) {
                    Log.e(rVLInfo.module, rVLInfo.getMessage());
                    return;
                }
                if (i2 == 2) {
                    Log.w(rVLInfo.module, rVLInfo.getMessage());
                    return;
                }
                if (i2 == 3) {
                    Log.i(rVLInfo.module, rVLInfo.getMessage());
                } else if (i2 == 4) {
                    Log.d(rVLInfo.module, rVLInfo.getMessage());
                } else {
                    Log.v(rVLInfo.module, rVLInfo.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.taobao.android.riverlogger.RVLDefaultLog$1 */
    public static /* synthetic */ class C201121 {
        static final /* synthetic */ int[] $SwitchMap$com$taobao$android$riverlogger$RVLLevel;

        static {
            int[] iArr = new int[RVLLevel.values().length];
            $SwitchMap$com$taobao$android$riverlogger$RVLLevel = iArr;
            try {
                iArr[RVLLevel.Error.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$android$riverlogger$RVLLevel[RVLLevel.Warn.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$taobao$android$riverlogger$RVLLevel[RVLLevel.Info.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$taobao$android$riverlogger$RVLLevel[RVLLevel.Debug.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private LogLevel getTLogLevel(RVLLevel rVLLevel) {
        int i = C201121.$SwitchMap$com$taobao$android$riverlogger$RVLLevel[rVLLevel.ordinal()];
        if (i == 1) {
            return LogLevel.E;
        }
        if (i == 2) {
            return LogLevel.W;
        }
        if (i == 3) {
            return LogLevel.I;
        }
        if (i == 4) {
            return LogLevel.D;
        }
        return LogLevel.V;
    }
}
