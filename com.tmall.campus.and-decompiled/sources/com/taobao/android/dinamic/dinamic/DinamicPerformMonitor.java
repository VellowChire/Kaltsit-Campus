package com.taobao.android.dinamic.dinamic;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamic.log.DinamicLog;
import com.taobao.android.dinamic.tempate.DTemplateManager;
import com.taobao.android.dinamic.tempate.DinamicTemplate;
import com.taobao.android.dinamic.view.DinamicError;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class DinamicPerformMonitor {
    private static final String PAGE = "Dinamic";
    private static final String TAG = "Dinamic_2";
    DinamicAppMonitor dinamicAppMonitor;

    public DinamicPerformMonitor(DinamicAppMonitor dinamicAppMonitor) {
        this.dinamicAppMonitor = dinamicAppMonitor;
    }

    public void trackCreateView(String str, DinamicTemplate dinamicTemplate, boolean z, DinamicError dinamicError, double d) {
        if (this.dinamicAppMonitor == null) {
            return;
        }
        StringBuilder sbCreateArg = createArg(dinamicTemplate);
        appendStr(sbCreateArg, "module", str);
        if (z) {
            this.dinamicAppMonitor.alarm_commitSuccess("Dinamic", "CreateView", sbCreateArg.toString());
            this.dinamicAppMonitor.counter_commit("Dinamic", "CreateView", sbCreateArg.toString(), d);
            DinamicLog.remoteLogi(TAG, TAG, buildRemoteLogContent(str, "trackCreateView", dinamicTemplate, null));
        } else {
            this.dinamicAppMonitor.alarm_commitFail("Dinamic", "CreateView", sbCreateArg.toString(), (dinamicError == null || dinamicError.isEmpty()) ? "" : dinamicError.getErrorMap().keySet().toString(), dinamicError == null ? "" : dinamicError.getAllErrorDescription());
            DinamicLog.remoteLoge(TAG, TAG, buildRemoteLogContent(str, "trackCreateView", dinamicTemplate, dinamicError != null ? dinamicError.getAllErrorDescription() : ""));
        }
    }

    private String buildRemoteLogContent(String str, String str2, DinamicTemplate dinamicTemplate, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        sb.append(str);
        sb.append("]:");
        sb.append(str2);
        sb.append("|");
        if (dinamicTemplate == null) {
            return sb.toString();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("template", (Object) dinamicTemplate.name);
        jSONObject.put("version", (Object) dinamicTemplate.version);
        if (str3 != null) {
            jSONObject.put("error", (Object) str3);
        }
        sb.append(jSONObject.toJSONString());
        return sb.toString();
    }

    public void trackBindData(String str, DinamicTemplate dinamicTemplate, boolean z, DinamicError dinamicError, double d) {
        if (this.dinamicAppMonitor == null) {
            return;
        }
        StringBuilder sbCreateArg = createArg(dinamicTemplate);
        appendStr(sbCreateArg, "module", str);
        if (z) {
            this.dinamicAppMonitor.alarm_commitSuccess("Dinamic", "BindData", sbCreateArg.toString());
            this.dinamicAppMonitor.counter_commit("Dinamic", "BindData", sbCreateArg.toString(), d);
            DinamicLog.remoteLogi(TAG, TAG, buildRemoteLogContent(str, "trackBindData", dinamicTemplate, null));
        } else {
            this.dinamicAppMonitor.alarm_commitFail("Dinamic", "BindData", sbCreateArg.toString(), (dinamicError == null || dinamicError.isEmpty()) ? "" : dinamicError.getErrorMap().keySet().toString(), dinamicError == null ? "" : dinamicError.getAllErrorDescription());
            DinamicLog.remoteLoge(TAG, TAG, buildRemoteLogContent(str, "trackBindData", dinamicTemplate, dinamicError != null ? dinamicError.getAllErrorDescription() : ""));
        }
    }

    public void trackHandleEvent(String str, String str2, double d) {
        if (this.dinamicAppMonitor == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        appendStr(sb, "identifier", str2);
        appendStr(sb, "module", str);
        this.dinamicAppMonitor.counter_commit("Dinamic", "HandleEvent", sb.toString(), d);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void trackFetchExactTemplate(String str, DTemplateManager.CacheStrategy cacheStrategy, DinamicTemplate dinamicTemplate, DinamicTemplate dinamicTemplate2, double d) {
        if (this.dinamicAppMonitor == null) {
            return;
        }
        StringBuilder sbCreateArg = createArg(dinamicTemplate2);
        appendStr(sbCreateArg, "originalTemplateVersion", dinamicTemplate.version);
        appendStr(sbCreateArg, "module", str);
        appendStr(sbCreateArg, "cacheStrategy", cacheStrategy.equals(DTemplateManager.CacheStrategy.STRATEGY_DEFAULT) ? "0" : "1");
        if (dinamicTemplate2 != null) {
            boolean z = !dinamicTemplate.isPreset() || dinamicTemplate2.isPreset();
            if ((dinamicTemplate.isPreset() || dinamicTemplate.version.equals(dinamicTemplate2.version)) && z) {
                this.dinamicAppMonitor.alarm_commitSuccess("Dinamic", "FetchExactTemplate", sbCreateArg.toString());
            } else {
                this.dinamicAppMonitor.alarm_commitFail("Dinamic", "FetchExactTemplate", sbCreateArg.toString(), null, null);
            }
        }
        this.dinamicAppMonitor.counter_commit("Dinamic", "FetchExactTemplate", sbCreateArg.toString(), d);
    }

    public void trackDownloadTemplate(String str, DinamicTemplate dinamicTemplate, boolean z, DinamicError dinamicError, double d) {
        if (this.dinamicAppMonitor == null) {
            return;
        }
        StringBuilder sbCreateArg = createArg(dinamicTemplate);
        appendStr(sbCreateArg, "module", str);
        if (z) {
            this.dinamicAppMonitor.alarm_commitSuccess("Dinamic", "DownloadTemplate", sbCreateArg.toString());
            this.dinamicAppMonitor.counter_commit("Dinamic", "DownloadTemplate", sbCreateArg.toString(), d);
            DinamicLog.remoteLogi(TAG, TAG, buildRemoteLogContent(str, "trackDownloadTemplate", dinamicTemplate, null));
        } else {
            this.dinamicAppMonitor.alarm_commitFail("Dinamic", "DownloadTemplate", sbCreateArg.toString(), (dinamicError == null || dinamicError.isEmpty()) ? "" : dinamicError.getErrorMap().keySet().toString(), dinamicError != null ? dinamicError.getAllErrorDescription() : "");
            DinamicLog.remoteLoge(TAG, TAG, buildRemoteLogContent(str, "trackDownloadTemplate", dinamicTemplate, "downloadError"));
        }
    }

    public void trackWriteTemplate(String str, DinamicTemplate dinamicTemplate, boolean z, DinamicError dinamicError, double d) {
        if (this.dinamicAppMonitor == null) {
            return;
        }
        StringBuilder sbCreateArg = createArg(dinamicTemplate);
        appendStr(sbCreateArg, "module", str);
        if (z) {
            this.dinamicAppMonitor.alarm_commitSuccess("Dinamic", "WriteTemplate", sbCreateArg.toString());
            this.dinamicAppMonitor.counter_commit("Dinamic", "WriteTemplate", sbCreateArg.toString(), d);
            DinamicLog.remoteLogi(TAG, TAG, buildRemoteLogContent(str, "trackWriteTemplate", dinamicTemplate, null));
        } else {
            this.dinamicAppMonitor.alarm_commitFail("Dinamic", "WriteTemplate", sbCreateArg.toString(), (dinamicError == null || dinamicError.isEmpty()) ? "" : dinamicError.getErrorMap().keySet().toString(), dinamicError != null ? dinamicError.getAllErrorDescription() : "");
            DinamicLog.remoteLoge(TAG, TAG, buildRemoteLogContent(str, "trackWriteTemplate", dinamicTemplate, "writeTemplateError"));
        }
    }

    public void trackReadTemplate(String str, DinamicTemplate dinamicTemplate, boolean z, DinamicError dinamicError, double d) {
        if (this.dinamicAppMonitor == null) {
            return;
        }
        StringBuilder sbCreateArg = createArg(dinamicTemplate);
        appendStr(sbCreateArg, "module", str);
        if (z) {
            this.dinamicAppMonitor.alarm_commitSuccess("Dinamic", "ReadTemplate", sbCreateArg.toString());
            this.dinamicAppMonitor.counter_commit("Dinamic", "ReadTemplate", sbCreateArg.toString(), d);
        } else {
            this.dinamicAppMonitor.alarm_commitFail("Dinamic", "ReadTemplate", sbCreateArg.toString(), (dinamicError == null || dinamicError.isEmpty()) ? "" : dinamicError.getErrorMap().keySet().toString(), dinamicError != null ? dinamicError.getAllErrorDescription() : "");
        }
    }

    private StringBuilder createArg(DinamicTemplate dinamicTemplate) {
        if (dinamicTemplate == null) {
            return new StringBuilder();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("templateName=");
        sb.append(dinamicTemplate.name);
        sb.append(",templateVersion=");
        sb.append(dinamicTemplate.version);
        return sb;
    }

    private StringBuilder appendStr(StringBuilder sb, String str, String str2) {
        if (sb == null) {
            sb = new StringBuilder();
        }
        if (sb.length() > 0) {
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
        }
        sb.append(str);
        sb.append("=");
        sb.append(str2);
        return sb;
    }
}
