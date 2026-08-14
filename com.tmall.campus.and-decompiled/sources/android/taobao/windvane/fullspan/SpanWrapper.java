package android.taobao.windvane.fullspan;

import com.taobao.analysis.p1452v3.FalcoSpan;
import com.taobao.analysis.p1452v3.FalcoStage;
import com.taobao.opentracing.api.SpanContext;

/* JADX INFO: loaded from: classes.dex */
public class SpanWrapper {
    public FalcoSpan falcoSpan;

    public SpanWrapper() {
    }

    public SpanWrapper(FalcoSpan falcoSpan) {
        this.falcoSpan = falcoSpan;
    }

    public void setFalcoSpan(FalcoSpan falcoSpan) {
        this.falcoSpan = falcoSpan;
    }

    public void setFalcoSpan(SpanWrapper spanWrapper) {
        if (spanWrapper != null) {
            this.falcoSpan = spanWrapper.falcoSpan;
        }
    }

    public void setFailStatus() {
        FalcoSpan falcoSpan = this.falcoSpan;
        if (falcoSpan != null) {
            FalcoSpan.ERROR_CODE.set(falcoSpan, "failed");
        }
    }

    public void finish() {
        FalcoSpan falcoSpan = this.falcoSpan;
        if (falcoSpan != null) {
            falcoSpan.finish();
        }
    }

    public void finish(String str) {
        FalcoSpan falcoSpan = this.falcoSpan;
        if (falcoSpan != null) {
            falcoSpan.finish(str);
        }
    }

    public void log(String str) {
        FalcoSpan falcoSpan = this.falcoSpan;
        if (falcoSpan != null) {
            falcoSpan.log(str);
        }
    }

    public void releaseLog(String str) {
        FalcoSpan falcoSpan = this.falcoSpan;
        if (falcoSpan != null) {
            falcoSpan.releaseLog(str);
        }
    }

    public void setCustomTag(String str, String str2) {
        FalcoSpan falcoSpan = this.falcoSpan;
        if (falcoSpan != null) {
            falcoSpan.setTag(str, str2);
            this.falcoSpan.log("{\"H5CustomProperty\":\"" + str + "\",\"value\":\"" + str2 + "\"}");
        }
    }

    public FalcoStage customStage(String str) {
        FalcoSpan falcoSpan = this.falcoSpan;
        if (falcoSpan != null) {
            return falcoSpan.customStage(str);
        }
        return null;
    }

    public SpanContext context() {
        FalcoSpan falcoSpan = this.falcoSpan;
        if (falcoSpan != null) {
            return falcoSpan.context();
        }
        return null;
    }
}
