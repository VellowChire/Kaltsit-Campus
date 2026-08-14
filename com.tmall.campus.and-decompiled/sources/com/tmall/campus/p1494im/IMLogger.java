package com.tmall.campus.p1494im;

import com.alibaba.dingpaas.base.DPSLogHandler;
import com.alibaba.dingpaas.base.DPSLogLevel;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.taobao.tao.log.TLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IMLogger.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/im/IMLogger;", "Lcom/alibaba/dingpaas/base/DPSLogHandler;", "Lcom/alibaba/dingpaas/base/DPSLogLevel;", DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, "", "message", "", "onLog", "(Lcom/alibaba/dingpaas/base/DPSLogLevel;Ljava/lang/String;)V", "d", "(Ljava/lang/String;)V", "<init>", "()V", "campus_im_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class IMLogger implements DPSLogHandler {

    @NotNull
    public static final IMLogger INSTANCE = new IMLogger();

    /* JADX INFO: compiled from: IMLogger.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DPSLogLevel.values().length];
            try {
                iArr[DPSLogLevel.DPS_LOG_LEVEL_INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DPSLogLevel.DPS_LOG_LEVEL_DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DPSLogLevel.DPS_LOG_LEVEL_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DPSLogLevel.DPS_LOG_LEVEL_WARNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.alibaba.dingpaas.base.DPSLogHandler
    public void onLog(@Nullable DPSLogLevel level, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        int i = level == null ? -1 : WhenMappings.$EnumSwitchMapping$0[level.ordinal()];
        if (i == 1) {
            TLog.loge("IM", "IMSDKLogger", message);
            return;
        }
        if (i == 2) {
            TLog.loge("IM", "IMSDKLogger", message);
            return;
        }
        if (i == 3) {
            TLog.loge("IM", "IMSDKLogger", message);
        } else if (i == 4) {
            TLog.loge("IM", "IMSDKLogger", message);
        } else {
            TLog.loge("IM", "IMSDKLogger", message);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m78656d(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        TLog.logd("IM", "IMLogger", message);
    }
}
