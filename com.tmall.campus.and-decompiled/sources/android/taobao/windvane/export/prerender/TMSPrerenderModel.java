package android.taobao.windvane.export.prerender;

import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p007cj.mobile.p015wm.common.utils.ErrorInfo;

/* JADX INFO: compiled from: TMSPrerenderModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0014J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001f"}, m86443d2 = {"Landroid/taobao/windvane/export/prerender/TMSPrerenderModel;", "Ljava/io/Serializable;", "()V", "autoStart", "", "getAutoStart", "()Z", "setAutoStart", "(Z)V", "enable", "getEnable", "setEnable", "shuffleTime", "", "getShuffleTime", "()I", "setShuffleTime", "(I)V", "tasks", "", "Landroid/taobao/windvane/export/prerender/TMSPrerenderTaskModel;", "getTasks", "()Ljava/util/List;", "setTasks", "(Ljava/util/List;)V", "isMatchCondition", "taskModel", "parseDate", "", MUSConstants.DATE, "", "windvane_core_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class TMSPrerenderModel implements Serializable {
    private boolean autoStart;
    private boolean enable;
    private int shuffleTime = ErrorInfo.Code.WM_900000;

    @NotNull
    private List<TMSPrerenderTaskModel> tasks = new ArrayList();

    public final boolean getEnable() {
        return this.enable;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final int getShuffleTime() {
        return this.shuffleTime;
    }

    public final void setShuffleTime(int i) {
        this.shuffleTime = i;
    }

    @NotNull
    public final List<TMSPrerenderTaskModel> getTasks() {
        return this.tasks;
    }

    public final void setTasks(@NotNull List<TMSPrerenderTaskModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.tasks = list;
    }

    public final boolean getAutoStart() {
        return this.autoStart;
    }

    public final void setAutoStart(boolean z) {
        this.autoStart = z;
    }

    public final boolean isMatchCondition(@NotNull TMSPrerenderTaskModel taskModel) {
        Intrinsics.checkNotNullParameter(taskModel, "taskModel");
        if (taskModel.getStartTime() != null && taskModel.getEndTime() != null && taskModel.getUrl() != null && taskModel.getSpmBVerifyValue() != null && taskModel.getDelayNextTime() != null) {
            try {
                String startTime = taskModel.getStartTime();
                Intrinsics.checkNotNull(startTime);
                long date = parseDate(startTime);
                String endTime = taskModel.getEndTime();
                Intrinsics.checkNotNull(endTime);
                long date2 = parseDate(endTime);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis < date || jCurrentTimeMillis > date2) {
                    RVLLog.build(RVLLevel.Error, "Themis/Performance/Prerender").event("timeNotMatch").append("url", taskModel.getUrl()).done();
                    return false;
                }
                int i = this.shuffleTime;
                if (i < 0) {
                    return false;
                }
                long j = jCurrentTimeMillis - date;
                if (j < i && new Random().nextInt(this.shuffleTime + 1) > j) {
                    RVLLog.build(RVLLevel.Error, "Themis/Performance/Prerender").event("由于打散逻辑，导致本次未创建成功").append("url", taskModel.getUrl()).done();
                    return false;
                }
                Intrinsics.checkNotNull(taskModel.getSpmBVerifyValue());
                return !r11.isEmpty();
            } catch (Exception e) {
                RVLLog.build(RVLLevel.Error, "Themis/Performance/Prerender").event("executionFailed").append("msg", e.getMessage()).done();
            }
        }
        return false;
    }

    private final long parseDate(String date) throws ParseException {
        Date date2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA).parse(date);
        if (date2 != null) {
            return date2.getTime();
        }
        return 0L;
    }
}
