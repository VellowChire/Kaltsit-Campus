package android.taobao.windvane.export.prerender;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSPrerenderModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u000f¨\u0006\""}, m86443d2 = {"Landroid/taobao/windvane/export/prerender/TMSPrerenderTaskModel;", "Ljava/io/Serializable;", "()V", "delayNextTime", "", "getDelayNextTime", "()Ljava/lang/Long;", "setDelayNextTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "endTime", "", "getEndTime", "()Ljava/lang/String;", "setEndTime", "(Ljava/lang/String;)V", "prerenderType", "", "getPrerenderType", "()I", "setPrerenderType", "(I)V", "spmBVerifyValue", "", "getSpmBVerifyValue", "()Ljava/util/List;", "setSpmBVerifyValue", "(Ljava/util/List;)V", "startTime", "getStartTime", "setStartTime", "url", "getUrl", "setUrl", "windvane_core_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class TMSPrerenderTaskModel implements Serializable {

    @Nullable
    private Long delayNextTime;

    @Nullable
    private String endTime;
    private int prerenderType = 1;

    @Nullable
    private List<String> spmBVerifyValue;

    @Nullable
    private String startTime;

    @Nullable
    private String url;

    @Nullable
    public final String getStartTime() {
        return this.startTime;
    }

    public final void setStartTime(@Nullable String str) {
        this.startTime = str;
    }

    @Nullable
    public final String getEndTime() {
        return this.endTime;
    }

    public final void setEndTime(@Nullable String str) {
        this.endTime = str;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public final void setUrl(@Nullable String str) {
        this.url = str;
    }

    @Nullable
    public final List<String> getSpmBVerifyValue() {
        return this.spmBVerifyValue;
    }

    public final void setSpmBVerifyValue(@Nullable List<String> list) {
        this.spmBVerifyValue = list;
    }

    @Nullable
    public final Long getDelayNextTime() {
        return this.delayNextTime;
    }

    public final void setDelayNextTime(@Nullable Long l) {
        this.delayNextTime = l;
    }

    public final int getPrerenderType() {
        return this.prerenderType;
    }

    public final void setPrerenderType(int i) {
        this.prerenderType = i;
    }
}
