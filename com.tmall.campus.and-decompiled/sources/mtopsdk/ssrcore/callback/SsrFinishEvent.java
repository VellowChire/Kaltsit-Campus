package mtopsdk.ssrcore.callback;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.mtop.SsrResponse;
import mtopsdk.mtop.common.MtopEvent;
import mtopsdk.ssrcore.MtopSsrStatistics;

/* JADX INFO: loaded from: classes8.dex */
public class SsrFinishEvent extends MtopEvent {
    public String seqNo;
    private SsrResponse ssrResponse;
    public MtopSsrStatistics statistics;

    public SsrFinishEvent(SsrResponse ssrResponse) {
        this.ssrResponse = ssrResponse;
    }

    public SsrResponse getSsrResponse() {
        return this.ssrResponse;
    }

    public String toString() {
        return "SsrFinishEvent{ssrResponse=" + this.ssrResponse + ", seqNo='" + this.seqNo + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
