package com.taobao.analysis.p1452v3;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoStageImpl implements FalcoStage {
    public long duration;
    public String errorCode;
    public long finishTime;
    public String name;
    public long startTime;
    public int type;

    public FalcoStageImpl(String str, int i) {
        this.name = str;
        this.type = i;
    }

    @Override // com.taobao.analysis.p1452v3.FalcoStage
    public void start(Long l) {
        this.startTime = checkTimeMicros(l);
    }

    @Override // com.taobao.analysis.p1452v3.FalcoStage
    public void finish(Long l) {
        finish(l, null);
    }

    public void finish(Long l, String str) {
        long jCheckTimeMicros = checkTimeMicros(l);
        this.finishTime = jCheckTimeMicros;
        long j = this.startTime;
        this.duration = jCheckTimeMicros - j > 0 ? jCheckTimeMicros - j : 0L;
        this.errorCode = str;
    }

    @Override // com.taobao.analysis.p1452v3.FalcoStage
    public String name() {
        return this.name;
    }

    public final long checkTimeMicros(Long l) {
        if (l != null && l.longValue() > 0) {
            return l.longValue();
        }
        return nowMicros();
    }

    public final long nowMicros() {
        return System.currentTimeMillis();
    }
}
