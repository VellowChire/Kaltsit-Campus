package anet.channel.fulltrace;

import anet.channel.fulltrace.IFullTraceAnalysisV3;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AnalysisFactory {
    public static volatile IFullTraceAnalysis analysis = new AnalysisProxy(null);
    public static volatile IFullTraceAnalysisV3 analysisV3 = new AnalysisProxyV3(null);
    public static boolean analysisV2Enable = false;
    public static boolean analysisV3Enable = false;

    public static IFullTraceAnalysis getInstance() {
        return analysis;
    }

    public static void setInstance(IFullTraceAnalysis iFullTraceAnalysis) {
        analysis = new AnalysisProxy(iFullTraceAnalysis);
    }

    public static IFullTraceAnalysisV3 getV3Instance() {
        return analysisV3;
    }

    public static void setV3Instance(IFullTraceAnalysisV3 iFullTraceAnalysisV3) {
        analysisV3 = new AnalysisProxyV3(iFullTraceAnalysisV3);
    }

    public static class AnalysisProxy implements IFullTraceAnalysis {
        public IFullTraceAnalysis analysis;

        public AnalysisProxy(IFullTraceAnalysis iFullTraceAnalysis) {
            this.analysis = iFullTraceAnalysis;
            boolean unused = AnalysisFactory.analysisV2Enable = true;
        }

        @Override // anet.channel.fulltrace.IFullTraceAnalysis
        public String createRequest() {
            IFullTraceAnalysis iFullTraceAnalysis;
            String strCreateRequest;
            if (!AnalysisFactory.analysisV2Enable || (iFullTraceAnalysis = this.analysis) == null) {
                return null;
            }
            try {
                strCreateRequest = iFullTraceAnalysis.createRequest();
            } catch (Throwable th) {
                boolean unused = AnalysisFactory.analysisV2Enable = false;
                ALog.m355e("anet.AnalysisFactory", "createRequest fail.", null, th, new Object[0]);
                strCreateRequest = null;
            }
            ALog.m356e("anet.AnalysisFactory", "createRequest", null, "falcoId", strCreateRequest);
            return strCreateRequest;
        }

        @Override // anet.channel.fulltrace.IFullTraceAnalysis
        public void commitRequest(String str, RequestStatistic requestStatistic) {
            IFullTraceAnalysis iFullTraceAnalysis;
            if (AnalysisFactory.analysisV2Enable && (iFullTraceAnalysis = this.analysis) != null) {
                try {
                    iFullTraceAnalysis.commitRequest(str, requestStatistic);
                } catch (Throwable th) {
                    boolean unused = AnalysisFactory.analysisV2Enable = false;
                    ALog.m355e("anet.AnalysisFactory", "fulltrace commit fail.", null, th, new Object[0]);
                }
            }
        }

        @Override // anet.channel.fulltrace.IFullTraceAnalysis
        public SceneInfo getSceneInfo() {
            IFullTraceAnalysis iFullTraceAnalysis;
            if (!AnalysisFactory.analysisV2Enable || (iFullTraceAnalysis = this.analysis) == null) {
                return null;
            }
            try {
                return iFullTraceAnalysis.getSceneInfo();
            } catch (Throwable th) {
                boolean unused = AnalysisFactory.analysisV2Enable = false;
                ALog.m355e("anet.AnalysisFactory", "getSceneInfo fail", null, th, new Object[0]);
                return null;
            }
        }
    }

    public static class AnalysisProxyV3 implements IFullTraceAnalysisV3 {
        public IFullTraceAnalysisV3 analysis;

        public AnalysisProxyV3(IFullTraceAnalysisV3 iFullTraceAnalysisV3) {
            this.analysis = iFullTraceAnalysisV3;
            boolean unused = AnalysisFactory.analysisV3Enable = true;
        }

        @Override // anet.channel.fulltrace.IFullTraceAnalysisV3
        public IFullTraceAnalysisV3.ISpan createRequest(Map<String, String> map) {
            IFullTraceAnalysisV3 iFullTraceAnalysisV3;
            if (AnalysisFactory.analysisV3Enable && (iFullTraceAnalysisV3 = this.analysis) != null) {
                try {
                    return iFullTraceAnalysisV3.createRequest(map);
                } catch (Throwable unused) {
                    boolean unused2 = AnalysisFactory.analysisV3Enable = false;
                    ALog.m356e("anet.AnalysisFactory", "createRequest log fail.", null, new Object[0]);
                }
            }
            return null;
        }

        @Override // anet.channel.fulltrace.IFullTraceAnalysisV3
        public void finishRequest(IFullTraceAnalysisV3.ISpan iSpan, RequestStatistic requestStatistic) {
            IFullTraceAnalysisV3 iFullTraceAnalysisV3;
            if (AnalysisFactory.analysisV3Enable && (iFullTraceAnalysisV3 = this.analysis) != null) {
                try {
                    iFullTraceAnalysisV3.finishRequest(iSpan, requestStatistic);
                } catch (Throwable unused) {
                    boolean unused2 = AnalysisFactory.analysisV3Enable = false;
                    ALog.m356e("anet.AnalysisFactory", "finishRequest fail.", null, new Object[0]);
                }
            }
        }

        @Override // anet.channel.fulltrace.IFullTraceAnalysisV3
        public void log(IFullTraceAnalysisV3.ISpan iSpan, String str, String str2) {
            IFullTraceAnalysisV3 iFullTraceAnalysisV3;
            if (AnalysisFactory.analysisV3Enable && (iFullTraceAnalysisV3 = this.analysis) != null) {
                try {
                    iFullTraceAnalysisV3.log(iSpan, str, str2);
                } catch (Throwable unused) {
                    boolean unused2 = AnalysisFactory.analysisV3Enable = false;
                    ALog.m356e("anet.AnalysisFactory", "log fail.", null, new Object[0]);
                }
            }
        }

        @Override // anet.channel.fulltrace.IFullTraceAnalysisV3
        public void recordAppStatus(String str, String str2) {
            IFullTraceAnalysisV3 iFullTraceAnalysisV3;
            if (AnalysisFactory.analysisV3Enable && (iFullTraceAnalysisV3 = this.analysis) != null) {
                try {
                    iFullTraceAnalysisV3.recordAppStatus(str, str2);
                } catch (Throwable unused) {
                    boolean unused2 = AnalysisFactory.analysisV3Enable = false;
                    ALog.m356e("anet.AnalysisFactory", "recordAppStatus fail.", null, new Object[0]);
                }
            }
        }
    }
}
