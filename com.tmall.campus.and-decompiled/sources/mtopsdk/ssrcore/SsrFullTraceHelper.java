package mtopsdk.ssrcore;

import android.text.TextUtils;
import com.network.diagnosis.INetworkDiagnosisCenter;
import com.network.diagnosis.NetworkDiagnosis;
import com.taobao.analysis.p1452v3.FalcoNetworkAbilitySpan;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class SsrFullTraceHelper {
    public static final String MODULE_SSR = "mtop_ssr";
    private static final String TAG = "ssr.SsrFullTraceHelper";
    private static boolean isAnalysisValid = true;

    public static void recordReqStart(MtopSsrStatistics mtopSsrStatistics, String str) {
        mtopSsrStatistics.bizReqStart = System.currentTimeMillis();
        if (isAnalysisValid) {
            log(mtopSsrStatistics.openTraceSpan, "bizReqStart", "api=" + str);
        }
    }

    public static void recordReqProcessStart(MtopSsrStatistics mtopSsrStatistics) {
        mtopSsrStatistics.bizReqProcessStart = System.currentTimeMillis();
        if (isAnalysisValid) {
            log(mtopSsrStatistics.openTraceSpan, "bizReqProcessStart");
        }
    }

    public static void recordReqSignStart(MtopSsrStatistics mtopSsrStatistics) {
        INetworkDiagnosisCenter iNetworkDiagnosisCenter;
        if (!isAnalysisValid || (iNetworkDiagnosisCenter = NetworkDiagnosis.get()) == null) {
            return;
        }
        iNetworkDiagnosisCenter.getMtopDetector();
        String str = mtopSsrStatistics.falcoId;
        throw null;
    }

    public static void recordReqSignFinish(MtopSsrStatistics mtopSsrStatistics) {
        INetworkDiagnosisCenter iNetworkDiagnosisCenter;
        if (!isAnalysisValid || (iNetworkDiagnosisCenter = NetworkDiagnosis.get()) == null) {
            return;
        }
        iNetworkDiagnosisCenter.getMtopDetector();
        String str = mtopSsrStatistics.falcoId;
        throw null;
    }

    public static void recordRspProcessStart(MtopSsrStatistics mtopSsrStatistics) {
        mtopSsrStatistics.bizRspProcessStart = System.currentTimeMillis();
        if (isAnalysisValid) {
            log(mtopSsrStatistics.openTraceSpan, "bizRspProcessStart");
        }
    }

    public static void recordRspCbDispatch(MtopSsrStatistics mtopSsrStatistics) {
        mtopSsrStatistics.rspCbDispatch = System.currentTimeMillis();
        if (isAnalysisValid) {
            log(mtopSsrStatistics.openTraceSpan, "bizRspCbDispatch");
        }
    }

    public static void recordRspCbStart(MtopSsrStatistics mtopSsrStatistics) {
        mtopSsrStatistics.rspCbStart = System.currentTimeMillis();
        if (isAnalysisValid) {
            log(mtopSsrStatistics.openTraceSpan, "bizRspCbStart");
        }
    }

    public static void recordRspCbEnd(MtopSsrStatistics mtopSsrStatistics) {
        mtopSsrStatistics.rspCbEnd = System.currentTimeMillis();
        if (isAnalysisValid) {
            log(mtopSsrStatistics.openTraceSpan, "bizRspCbEnd");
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
                    sb.append(MODULE_SSR);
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
}
