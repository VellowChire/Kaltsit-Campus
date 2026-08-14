package com.alibaba.motu.crashreporter;

import android.content.Context;
import com.alibaba.motu.tbrest.SendService;
import com.alibaba.motu.tbrest.rest.RestUrlWrapper;
import com.alibaba.motu.tbrest.utils.Base64;
import com.alibaba.motu.tbrest.utils.GzipUtils;
import com.alibaba.motu.tbrest.utils.StringUtils;
import com.alibaba.p035ha.bizerrorreporter.BizErrorConstants;
import com.p1574uc.crashsdk.export.LogType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class SendManager {
    public Configuration mConfiguration;
    public Context mContext;
    public ReportBuilder mReportBuilder;
    public ReportSender mReportSender;
    public ReporterContext mReporterContext;
    public Map<String, CrashReport> mWaitingSend = new ConcurrentHashMap();
    public AtomicBoolean mSending = new AtomicBoolean(false);
    public Map<String, ICrashReportSendListener> sendListenerMap = new ConcurrentHashMap();

    public interface ReportSender {
        boolean sendReport(CrashReport crashReport);
    }

    public SendManager(Context context, ReporterContext reporterContext, Configuration configuration, ReportBuilder reportBuilder) {
        this.mContext = context;
        this.mReporterContext = reporterContext;
        this.mConfiguration = configuration;
        this.mReportBuilder = reportBuilder;
        this.mReportSender = new DefaultSender(context, reporterContext, configuration);
    }

    public void addListener(ICrashReportSendListener iCrashReportSendListener) {
        if (iCrashReportSendListener == null || !StringUtils.isNotBlank(iCrashReportSendListener.getName())) {
            return;
        }
        this.sendListenerMap.put(iCrashReportSendListener.getName(), iCrashReportSendListener);
    }

    public void removeListener(ICrashReportSendListener iCrashReportSendListener) {
        if (iCrashReportSendListener == null || !StringUtils.isNotBlank(iCrashReportSendListener.getName())) {
            return;
        }
        this.sendListenerMap.remove(iCrashReportSendListener.getName());
    }

    public void sendAllReport() {
        sendReports(this.mReportBuilder.listProcessCrashReport());
    }

    public void sendReport(CrashReport crashReport) {
        sendReports(new CrashReport[]{crashReport});
    }

    public void sendReports(CrashReport[] crashReportArr) {
        if (crashReportArr == null) {
            return;
        }
        for (CrashReport crashReport : crashReportArr) {
            if (crashReport != null && StringUtils.isNotBlank(crashReport.mReportPath)) {
                this.mWaitingSend.put(crashReport.mReportPath, crashReport);
            }
        }
        if (this.mWaitingSend.isEmpty() || !this.mSending.compareAndSet(false, true)) {
            return;
        }
        MotuCrashReporter.getInstance().asyncTaskThread.start(new Runnable() { // from class: com.alibaba.motu.crashreporter.SendManager.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Iterator<Map.Entry<String, CrashReport>> it = SendManager.this.mWaitingSend.entrySet().iterator();
                    if (it != null) {
                        while (it.hasNext()) {
                            Map.Entry<String, CrashReport> next = it.next();
                            if (next != null) {
                                try {
                                    CrashReport value = next.getValue();
                                    if (value != null) {
                                        if (StringUtils.isBlank(value.mReportPath) || StringUtils.isBlank(value.mReportName) || StringUtils.isBlank(value.mReportType)) {
                                            try {
                                                value.deleteReportFile();
                                            } catch (Exception e) {
                                                LogUtil.m1941e("remote invalid crash report.", e);
                                            }
                                        } else {
                                            try {
                                                if (value.isComplete()) {
                                                    value.extractPropertys();
                                                    Iterator<ICrashReportSendListener> it2 = SendManager.this.sendListenerMap.values().iterator();
                                                    while (it2.hasNext()) {
                                                        try {
                                                            it2.next().beforeSend(value);
                                                        } catch (Exception e2) {
                                                            LogUtil.m1941e("beforeSend", e2);
                                                        }
                                                    }
                                                    boolean zSendReport = SendManager.this.mReportSender.sendReport(value);
                                                    Iterator<ICrashReportSendListener> it3 = SendManager.this.sendListenerMap.values().iterator();
                                                    while (it3.hasNext()) {
                                                        try {
                                                            it3.next().afterSend(zSendReport, value);
                                                        } catch (Exception e3) {
                                                            LogUtil.m1941e("beforeSend", e3);
                                                        }
                                                    }
                                                    if (zSendReport) {
                                                        LogUtil.m1940e("sendSucc");
                                                        TLogAdapter.log("sendSucc", value.mReportFile);
                                                        value.deleteReportFile();
                                                    }
                                                } else if (!value.mCurrentTrigger) {
                                                    value.deleteReportFile();
                                                }
                                            } catch (Exception e4) {
                                                LogUtil.m1941e("send and del crash report.", e4);
                                            }
                                        }
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                } finally {
                    SendManager.this.mSending.set(false);
                }
            }
        });
    }

    public class DefaultSender implements ReportSender {
        public Configuration mConfiguration;
        public Context mContext;
        public ReporterContext mReporterContext;

        public DefaultSender(Context context, ReporterContext reporterContext, Configuration configuration) {
            this.mContext = context;
            this.mReporterContext = reporterContext;
            this.mConfiguration = configuration;
            if (configuration.getBoolean("Configuration.enableSecuritySDK", true)) {
                RestUrlWrapper.enableSecuritySDK();
                RestUrlWrapper.setContext(this.mContext);
            }
        }

        @Override // com.alibaba.motu.crashreporter.SendManager.ReportSender
        public boolean sendReport(CrashReport crashReport) {
            int i;
            String str;
            if (crashReport == null) {
                return true;
            }
            if (LogType.JAVA_TYPE.equals(crashReport.mReportType)) {
                i = 1;
            } else {
                if (!"native".equals(crashReport.mReportType) && !LogType.ANR_TYPE.equals(crashReport.mReportType)) {
                    LogUtil.m1942i(String.format("unsupport report type:%s path:%s", crashReport.mReportType, crashReport.mReportPath));
                    return true;
                }
                i = 61006;
            }
            crashReport.mPropertys.copyTo(new HashMap());
            String string = this.mConfiguration.getString("Configuration.adashxServerHost", "h-adashx.ut.taobao.com");
            String reportContent = crashReport.getReportContent();
            if (!Configuration.getInstance().getBoolean("Configuration.enableReportContentCompress", true)) {
                str = "MOTU_REPORTER_SDK_3.0.0_PRIVATE";
            } else {
                reportContent = Base64.encodeBase64String(GzipUtils.gzip(reportContent.getBytes()));
                str = BizErrorConstants.SEND_FLAG;
            }
            return SendService.getInstance().sendRequest(string, System.currentTimeMillis(), "-", i, str, reportContent, "-", null).booleanValue();
        }
    }
}
