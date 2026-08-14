package com.taobao.tlog.adapter;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.upload.FileUploadManager;
import com.taobao.tao.log.upload.TLogUploadDiagnoseListener;
import com.taobao.tao.log.utils.TLogFileManager;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@Keep
public class TLogDiagnose extends WVApiPlugin {
    private static final String ACTION_GET_TLOG_LIST = "getTLogList";
    private static final String ACTION_GET_TLOG_LIST_DAY = "getTLogListByDay";
    private static final String ACTION_GET_TLOG_LIST_TIME = "getTLogListByTime";
    private static final String ACTION_IS_ENABLE = "isUploadEnable";
    private static final String ACTION_UPLOAD_TLOG = "uploadTLog";
    private static final String ACTION_UPLOAD_TLOG_TIME = "uploadTLogByTime";
    private static final String BRIDGE = "TLogDiagnoseBridge";
    private static final String ERROR_DATA_INVALID = "204";
    private static final String ERROR_EXEC = "100";
    private static final String ERROR_IS_DISABLE = "101";
    private static final String ERROR_NEED_BIZ_INFO = "202";
    private static final String ERROR_NEED_SESSION_ID = "203";
    private static final String ERROR_NO_TLOG_FILE = "201";
    private static final String ERROR_TIME_INVALID = "205";
    private static final String EVENT_UPLOAD_PROCESS = "uploadProcess";
    private static final String TAG = "TLogDiagnose";
    private static final String VER = "1";
    private String sessionID;

    public static void init() {
        try {
            Log.d(TAG, "init TLogDiagnoseBridge");
            WVPluginManager.registerPlugin(BRIDGE, TLogDiagnose.class);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onDestroy() {
        Log.d(TAG, MessageID.onDestroy);
        super.onDestroy();
        if (TextUtils.isEmpty(this.sessionID)) {
            return;
        }
        TLogEventHelper.clearUploadDiagnoseListener(this.sessionID);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        str.hashCode();
        switch (str) {
            case "getTLogListByTime":
                getTLogFileListByTime(str2, wVCallBackContext);
                return true;
            case "uploadTLog":
            case "uploadTLogByTime":
                uploadLogFile(str2, wVCallBackContext);
                return true;
            case "getTLogList":
                getTLogFileList(wVCallBackContext);
                return true;
            case "getTLogListByDay":
                getTLogFileListByDay(str2, wVCallBackContext);
                return true;
            case "isUploadEnable":
                isEnable(wVCallBackContext);
                return true;
            default:
                return false;
        }
    }

    private void isEnable(WVCallBackContext wVCallBackContext) {
        if (TLogInitializer.getInstance().isScanUploadEnable()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ver", "1");
            } catch (JSONException e) {
                e.printStackTrace();
            }
            wVCallBackContext.success(jSONObject.toString());
            return;
        }
        wVCallBackContext.error();
    }

    private void getTLogFileList(WVCallBackContext wVCallBackContext) {
        if (!TLogInitializer.getInstance().isScanUploadEnable()) {
            Log.e(TAG, "Scan Upload is disable");
            error(wVCallBackContext, "101");
        } else {
            Log.d(TAG, "getTLogFileList");
            sendTLogList(TLogFileManager.getAllLogs(), wVCallBackContext);
        }
    }

    private void getTLogFileListByDay(String str, WVCallBackContext wVCallBackContext) {
        if (!TLogInitializer.getInstance().isScanUploadEnable()) {
            Log.e(TAG, "Scan Upload is disable");
            error(wVCallBackContext, "101");
            return;
        }
        try {
            sendTLogList(TLogFileManager.getLogsByDate(new JSONObject(str).optString("days", "")), wVCallBackContext);
        } catch (JSONException e) {
            e.printStackTrace();
            error(wVCallBackContext, ERROR_DATA_INVALID);
        }
    }

    private void getTLogFileListByTime(String str, WVCallBackContext wVCallBackContext) {
        if (!TLogInitializer.getInstance().isScanUploadEnable()) {
            Log.e(TAG, "Scan Upload is disable");
            error(wVCallBackContext, "101");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("startTime", "");
            String strOptString2 = jSONObject.optString("endTime", "");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            long time = simpleDateFormat.parse(strOptString).getTime();
            long time2 = simpleDateFormat.parse(strOptString2).getTime();
            if (time2 < time) {
                error(wVCallBackContext, ERROR_TIME_INVALID);
            } else {
                sendTLogList(TLogFileManager.getLogsByTime(time, time2), wVCallBackContext);
            }
        } catch (Exception e) {
            e.printStackTrace();
            error(wVCallBackContext, ERROR_DATA_INVALID);
        }
    }

    private void sendTLogList(List<String> list, WVCallBackContext wVCallBackContext) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            JSONArray jSONArray = new JSONArray();
            int i = 0;
            for (String str : list) {
                File file = new File(str);
                if (file.exists()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("fileName", file.getName());
                    jSONObject.put("fileSize", file.length());
                    jSONObject.put("filePath", str);
                    jSONObject.put("lastModify", simpleDateFormat.format(Long.valueOf(file.lastModified())));
                    jSONArray.put(i, jSONObject);
                    i++;
                }
            }
            if (jSONArray.length() == 0) {
                Log.e(TAG, "TLog file is empty!");
                error(wVCallBackContext, ERROR_NO_TLOG_FILE);
            } else {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("ret", jSONArray);
                wVCallBackContext.success(jSONObject2.toString());
            }
        } catch (Exception e) {
            Log.e(TAG, "Get TLog file exception!");
            e.printStackTrace();
            error(wVCallBackContext, "100");
        }
    }

    private void uploadLogFile(String str, final WVCallBackContext wVCallBackContext) {
        String[] strArr;
        Log.d(TAG, "uploadLogFile");
        if (!TLogInitializer.getInstance().isScanUploadEnable()) {
            Log.e(TAG, "Scan Upload is disable");
            error(wVCallBackContext, "101");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("bizType", "");
            String strOptString2 = jSONObject.optString("bizCode", "");
            String strOptString3 = jSONObject.optString("startTime", "");
            String strOptString4 = jSONObject.optString("endTime", "");
            String strOptString5 = jSONObject.optString("days", "");
            String strOptString6 = jSONObject.optString(TLogEventConst.PARAM_SESSION_ID, "");
            this.sessionID = strOptString6;
            Log.d(TAG, String.format("sessionID=%s, bizType=%s, bizCode=%s, %s-%s", strOptString6, strOptString, strOptString2, strOptString3, strOptString4));
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                if (TextUtils.isEmpty(this.sessionID)) {
                    error(wVCallBackContext, ERROR_NEED_SESSION_ID);
                    return;
                }
                long time = -1;
                long time2 = -2;
                if (TextUtils.isEmpty(strOptString5)) {
                    try {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                        time = simpleDateFormat.parse(strOptString3).getTime();
                        time2 = simpleDateFormat.parse(strOptString4).getTime();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (time2 < time) {
                        error(wVCallBackContext, ERROR_TIME_INVALID);
                        return;
                    }
                    strArr = null;
                } else {
                    strArr = new String[]{strOptString5};
                }
                String[] strArr2 = strArr;
                HashMap map = new HashMap();
                try {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extraInfos");
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObjectOptJSONObject.getString(next));
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                TLogEventHelper.setUploadDiagnoseListener(this.sessionID, new TLogUploadDiagnoseListener() { // from class: com.taobao.tlog.adapter.TLogDiagnose$$ExternalSyntheticLambda0
                    @Override // com.taobao.tao.log.upload.TLogUploadDiagnoseListener
                    public final void onEvent(String str2, String str3, String str4, Map map2) {
                        this.f$0.lambda$uploadLogFile$0(wVCallBackContext, str2, str3, str4, map2);
                    }
                });
                FileUploadManager.uploadTLogFile(this.sessionID, strArr2, time, time2, strOptString, strOptString2, map, null);
                wVCallBackContext.success();
                return;
            }
            error(wVCallBackContext, ERROR_NEED_BIZ_INFO);
        } catch (Exception e3) {
            Log.d(TAG, "uploadLogFile exception");
            e3.printStackTrace();
            error(wVCallBackContext, "100");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$uploadLogFile$0(WVCallBackContext wVCallBackContext, String str, String str2, String str3, Map map) {
        if (TextUtils.isEmpty(str) || !str.equals(this.sessionID)) {
            return;
        }
        Log.d(TAG, String.format("UploadDiagnose: sessionID=%s, stage=%s, event=%s, data=%s", str, str2, str3, map));
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            jSONObject.put(TLogEventConst.PARAM_SESSION_ID, str);
            jSONObject.put(TLogEventConst.PARAM_UPLOAD_STAGE, str2);
            jSONObject.put("event", str3);
            wVCallBackContext.fireEvent(EVENT_UPLOAD_PROCESS, jSONObject.toString());
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "fireEvent exception!!");
        }
    }

    private void error(WVCallBackContext wVCallBackContext, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ret", str);
            wVCallBackContext.error(jSONObject.toString());
        } catch (JSONException e) {
            e.printStackTrace();
            wVCallBackContext.error();
        }
    }
}
