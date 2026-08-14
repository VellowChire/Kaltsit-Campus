package mtopsdk.mtop.util;

import android.text.TextUtils;
import com.network.diagnosis.INetworkDiagnosisCenter;
import com.network.diagnosis.NetworkDiagnosis;
import com.taobao.analysis.p1452v3.FalcoNetworkAbilitySpan;
import com.taobao.falco.FalcoTraceX;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class FullTraceHelper {
    private static final String MODULE = "mtop";
    private static final String TAG = "mtop.FullTraceHelper";
    private static boolean isAnalysisValid = true;

    public static void recordReqStart(MtopStatistics mtopStatistics, String str) {
        mtopStatistics.bizReqStart = System.currentTimeMillis();
        if (isAnalysisValid) {
            log(mtopStatistics.openTraceSpan, "bizReqStart", "api=" + str);
        }
    }

    public static void recordReqProcessStart(MtopStatistics mtopStatistics) {
        mtopStatistics.bizReqProcessStart = System.currentTimeMillis();
        if (isAnalysisValid) {
            log(mtopStatistics.openTraceSpan, "bizReqProcessStart");
        }
    }

    public static void recordReqSignStart(MtopStatistics mtopStatistics) {
        INetworkDiagnosisCenter iNetworkDiagnosisCenter;
        if (!isAnalysisValid || (iNetworkDiagnosisCenter = NetworkDiagnosis.get()) == null) {
            return;
        }
        iNetworkDiagnosisCenter.getMtopDetector();
        String str = mtopStatistics.falcoId;
        throw null;
    }

    public static void recordReqSignFinish(MtopStatistics mtopStatistics) {
        INetworkDiagnosisCenter iNetworkDiagnosisCenter;
        if (!isAnalysisValid || (iNetworkDiagnosisCenter = NetworkDiagnosis.get()) == null) {
            return;
        }
        iNetworkDiagnosisCenter.getMtopDetector();
        String str = mtopStatistics.falcoId;
        throw null;
    }

    public static void recordRspProcessStart(MtopStatistics mtopStatistics) {
        mtopStatistics.bizRspProcessStart = System.currentTimeMillis();
        if (isAnalysisValid) {
            log(mtopStatistics.openTraceSpan, "bizRspProcessStart");
        }
    }

    public static void recordRspCbDispatch(MtopStatistics mtopStatistics) {
        mtopStatistics.rspCbDispatch = System.currentTimeMillis();
        if (isAnalysisValid) {
            log(mtopStatistics.openTraceSpan, "bizRspCbDispatch");
        }
    }

    public static void recordRspCbStart(MtopStatistics mtopStatistics) {
        mtopStatistics.rspCbStart = System.currentTimeMillis();
        if (isAnalysisValid) {
            log(mtopStatistics.openTraceSpan, "bizRspCbStart");
        }
    }

    public static void recordRspCbEnd(MtopStatistics mtopStatistics) {
        mtopStatistics.rspCbEnd = System.currentTimeMillis();
        if (isAnalysisValid) {
            log(mtopStatistics.openTraceSpan, "bizRspCbEnd");
        }
    }

    public static void recordFinish(Object obj, String str) {
        if (isAnalysisValid) {
            log(obj, "bizFinish", str);
        }
    }

    private static void log(Object obj, String str) {
        log(obj, str, "");
    }

    private static void log(Object obj, String str, String str2) {
        if (obj != null) {
            try {
                if (obj instanceof FalcoNetworkAbilitySpan) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("module=");
                    sb.append("mtop");
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                    sb.append("stage=");
                    sb.append(str);
                    if (!TextUtils.isEmpty(str2)) {
                        sb.append(",content=");
                        sb.append(str2);
                    }
                    ((FalcoNetworkAbilitySpan) obj).releaseLog(sb.toString());
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void beginSection(String str, String str2) {
        if (isAnalysisValid) {
            FalcoTraceX.beginSection(str, str2);
        }
    }

    public static void endSection() {
        if (isAnalysisValid) {
            FalcoTraceX.endSection();
        }
    }

    public static void beginAsyncSection(String str, String str2, int i) {
        if (isAnalysisValid) {
            FalcoTraceX.beginAsyncSection(str, str2, i);
        }
    }

    public static void endAsyncSection(String str, String str2, int i) {
        if (isAnalysisValid) {
            FalcoTraceX.endAsyncSection(str, str2, i);
        }
    }
}
