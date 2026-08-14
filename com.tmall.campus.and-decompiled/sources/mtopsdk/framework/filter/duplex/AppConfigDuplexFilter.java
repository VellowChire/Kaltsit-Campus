package mtopsdk.framework.filter.duplex;

import java.io.File;
import java.net.URLDecoder;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.HeaderHandlerUtil;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.MtopUtils;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.config.AppConfigManager;
import mtopsdk.framework.domain.FilterResult;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.framework.filter.IAfterFilter;
import mtopsdk.framework.filter.IBeforeFilter;
import mtopsdk.mtop.cache.domain.AppConfigDo;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.global.MtopConfig;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopUnitStrategy;
import mtopsdk.mtop.util.MtopSDKThreadPoolExecutorFactory;
import mtopsdk.mtop.util.MtopStatistics;
import mtopsdk.mtop.xcommand.XcmdEventMgr;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class AppConfigDuplexFilter implements IBeforeFilter, IAfterFilter {
    private static final String TAG = "mtopsdk.AppConfigDuplexFilter";

    @Override // mtopsdk.framework.filter.IMtopFilter
    public String getName() {
        return TAG;
    }

    @Override // mtopsdk.framework.filter.IAfterFilter
    public String doAfter(MtopContext mtopContext) {
        long j;
        Map<String, List<String>> headerFields = mtopContext.mtopResponse.getHeaderFields();
        MtopConfig mtopConfig = mtopContext.mtopInstance.getMtopConfig();
        String singleHeaderFieldByKey = HeaderHandlerUtil.getSingleHeaderFieldByKey(headerFields, HttpHeaderConstant.X_COMMAND_ORANGE);
        if (StringUtils.isNotBlank(singleHeaderFieldByKey) && StringUtils.isNotBlank(singleHeaderFieldByKey)) {
            try {
                XcmdEventMgr.getInstance().onOrangeEvent(URLDecoder.decode(singleHeaderFieldByKey, SymbolExpUtil.CHARSET_UTF8));
            } catch (Exception e) {
                TBSdkLog.m86619w(TAG, mtopContext.seqNo, "parse XCommand header field x-orange-p error,xcmdOrange=" + singleHeaderFieldByKey, e);
            }
        }
        String singleHeaderFieldByKey2 = HeaderHandlerUtil.getSingleHeaderFieldByKey(headerFields, HttpHeaderConstant.X_APP_CONF_V);
        if (StringUtils.isBlank(singleHeaderFieldByKey2)) {
            return FilterResult.CONTINUE;
        }
        try {
            j = Long.parseLong(singleHeaderFieldByKey2);
        } catch (NumberFormatException e2) {
            TBSdkLog.m86612e(TAG, mtopContext.seqNo, "parse remoteAppConfigVersion error.appConfigVersion=" + singleHeaderFieldByKey2, e2);
            j = 0;
        }
        if (j > mtopConfig.xAppConfigVersion) {
            updateAppConf(j, mtopContext);
        }
        return FilterResult.CONTINUE;
    }

    private void updateAppConf(final long j, final MtopContext mtopContext) {
        final MtopConfig mtopConfig = mtopContext.mtopInstance.getMtopConfig();
        MtopSDKThreadPoolExecutorFactory.submit(new Runnable() { // from class: mtopsdk.framework.filter.duplex.AppConfigDuplexFilter.1
            @Override // java.lang.Runnable
            public void run() {
                String strOptString;
                synchronized (mtopConfig.lock) {
                    try {
                        if (j <= mtopConfig.xAppConfigVersion) {
                            return;
                        }
                        byte[] bytedata = mtopContext.mtopResponse.getBytedata();
                        if (bytedata == null) {
                            return;
                        }
                        try {
                            strOptString = new JSONObject(new String(bytedata, SymbolExpUtil.CHARSET_UTF8)).optString("appConf");
                            try {
                                appConfig = StringUtils.isNotBlank(strOptString) ? AppConfigManager.getInstance().parseAppConfig(strOptString, mtopContext.seqNo) : false;
                                if (appConfig) {
                                    mtopConfig.xAppConfigVersion = j;
                                    if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                                        StringBuilder sb = new StringBuilder(64);
                                        sb.append("[updateAppConf]update AppConf succeed!appConfVersion=");
                                        sb.append(j);
                                        sb.append(", appConf=");
                                        sb.append(strOptString);
                                        TBSdkLog.m86615i(AppConfigDuplexFilter.TAG, mtopContext.seqNo, sb.toString());
                                    }
                                }
                            } catch (Exception e) {
                                e = e;
                                TBSdkLog.m86612e(AppConfigDuplexFilter.TAG, mtopContext.seqNo, "[updateAppConf]parse and persist AppConf in data error", e);
                            }
                        } catch (Exception e2) {
                            e = e2;
                            strOptString = null;
                        }
                        if (appConfig) {
                            try {
                                MtopUtils.writeObject(new AppConfigDo(strOptString, j), new File(mtopConfig.context.getExternalFilesDir(null).getAbsoluteFile() + "/mtop"), "appConf");
                                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                                    TBSdkLog.m86615i(AppConfigDuplexFilter.TAG, mtopContext.seqNo, "[updateAppConf] store appConf succeed. appConfVersion=" + j);
                                }
                            } catch (Exception e3) {
                                TBSdkLog.m86612e(AppConfigDuplexFilter.TAG, mtopContext.seqNo, "[updateAppConf] store appConf error. appConfVersion=" + j, e3);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    @Override // mtopsdk.framework.filter.IBeforeFilter
    public String doBefore(MtopContext mtopContext) {
        EnvModeEnum envModeEnum;
        Mtop mtop = mtopContext.mtopInstance;
        MtopStatistics mtopStatistics = mtopContext.stats;
        MtopNetworkProp mtopNetworkProp = mtopContext.property;
        try {
            StringBuilder sb = new StringBuilder(64);
            sb.append(mtop.getMtopConfig().utdid);
            sb.append(System.currentTimeMillis());
            sb.append(new DecimalFormat("0000").format(mtopStatistics.intSeqNo % 10000));
            sb.append("1");
            sb.append(mtop.getMtopConfig().processId);
            String string = sb.toString();
            mtopNetworkProp.clientTraceId = string;
            mtopStatistics.clientTraceId = string;
        } catch (Exception e) {
            TBSdkLog.m86612e(TAG, mtopContext.seqNo, "generate client-trace-id failed.", e);
        }
        try {
            if (AppConfigManager.getInstance().isTradeUnitApi(mtopContext.mtopRequest.getKey()) && (envModeEnum = mtop.getMtopConfig().envMode) != null) {
                int i = C254582.$SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[envModeEnum.ordinal()];
                if (i == 1) {
                    mtopNetworkProp.customOnlineDomain = MtopUnitStrategy.TRADE_ONLINE_DOMAIN;
                    return FilterResult.CONTINUE;
                }
                if (i == 2) {
                    mtopNetworkProp.customPreDomain = MtopUnitStrategy.TRADE_PRE_DOMAIN;
                    return FilterResult.CONTINUE;
                }
                if (i == 3 || i == 4) {
                    mtopNetworkProp.customDailyDomain = MtopUnitStrategy.TRADE_DAILY_DOMAIN;
                    return FilterResult.CONTINUE;
                }
                return FilterResult.CONTINUE;
            }
            return FilterResult.CONTINUE;
        } catch (Exception e2) {
            TBSdkLog.m86612e(TAG, mtopContext.seqNo, "setCustomDomain for trade unit api error", e2);
            return FilterResult.CONTINUE;
        }
    }

    /* JADX INFO: renamed from: mtopsdk.framework.filter.duplex.AppConfigDuplexFilter$2 */
    public static /* synthetic */ class C254582 {
        static final /* synthetic */ int[] $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum;

        static {
            int[] iArr = new int[EnvModeEnum.values().length];
            $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum = iArr;
            try {
                iArr[EnvModeEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[EnvModeEnum.PREPARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[EnvModeEnum.TEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[EnvModeEnum.TEST_SANDBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }
}
