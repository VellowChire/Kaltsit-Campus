package android.taobao.windvane.jsbridge.api;

import android.taobao.windvane.cache.WVCacheManager;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVFile extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("read".equals(str)) {
            read(str2, wVCallBackContext);
            return true;
        }
        if (!"write".equals(str)) {
            return false;
        }
        write(str2, wVCallBackContext);
        return true;
    }

    public final void read(String str, WVCallBackContext wVCallBackContext) {
        String strOptString;
        String strOptString2;
        String str2;
        if (TextUtils.isEmpty(str)) {
            strOptString = "";
            strOptString2 = "";
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                strOptString = jSONObject.optString("fileName");
                strOptString2 = jSONObject.optString("share", "false");
                if (strOptString == null || strOptString.contains(File.separator)) {
                    throw new Exception();
                }
            } catch (Exception unused) {
                wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
                return;
            }
        }
        String cacheDir = WVCacheManager.getInstance().getCacheDir(false);
        if (cacheDir == null) {
            WVResult wVResult = new WVResult();
            wVResult.addData("error", "GET_DIR_FAILED");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (!"true".equalsIgnoreCase(strOptString2)) {
            String host = WVUtils.getHost(this.mWebView.getUrl());
            str2 = (cacheDir + File.separator) + host;
        } else {
            str2 = (cacheDir + File.separator) + "wvShareFiles";
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(str2 + File.separator + strOptString));
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            String str3 = new String(bArr, "UTF-8");
            fileInputStream.close();
            WVResult wVResult2 = new WVResult();
            wVResult2.addData("data", str3);
            wVCallBackContext.success(wVResult2);
        } catch (FileNotFoundException unused2) {
            WVResult wVResult3 = new WVResult();
            wVResult3.addData("error", "FILE_NOT_FOUND");
            wVCallBackContext.error(wVResult3);
        } catch (Exception e) {
            WVResult wVResult4 = new WVResult();
            wVResult4.addData("error", "READ_FILE_FAILED");
            wVCallBackContext.error(wVResult4);
            e.printStackTrace();
        }
    }

    public final void write(String str, WVCallBackContext wVCallBackContext) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String str2;
        if (TextUtils.isEmpty(str)) {
            strOptString = "";
            strOptString4 = "";
            strOptString2 = strOptString4;
            strOptString3 = strOptString2;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                strOptString = jSONObject.optString(Constants.KEY_MODE, "write");
                strOptString2 = jSONObject.optString("data");
                strOptString3 = jSONObject.optString("fileName");
                strOptString4 = jSONObject.optString("share", "false");
                if (strOptString == null || strOptString3 == null || strOptString3.contains(File.separator)) {
                    throw new Exception();
                }
            } catch (Exception unused) {
                WVResult wVResult = new WVResult();
                wVResult.addData("error", "PARAMS_ERROR");
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        String cacheDir = WVCacheManager.getInstance().getCacheDir(false);
        if (cacheDir == null) {
            WVResult wVResult2 = new WVResult();
            wVResult2.addData("error", "GET_DIR_FAILED");
            wVCallBackContext.error(wVResult2);
            return;
        }
        if (!"true".equalsIgnoreCase(strOptString4)) {
            String host = WVUtils.getHost(this.mWebView.getUrl());
            str2 = (cacheDir + File.separator) + host;
        } else {
            str2 = (cacheDir + File.separator) + "wvShareFiles";
        }
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str2 + File.separator + strOptString3);
        if (file2.exists()) {
            if ("write".equalsIgnoreCase(strOptString)) {
                WVResult wVResult3 = new WVResult();
                wVResult3.addData("error", "FILE_EXIST");
                wVCallBackContext.error(wVResult3);
                return;
            }
        } else {
            try {
                file2.createNewFile();
            } catch (IOException unused2) {
                WVResult wVResult4 = new WVResult();
                wVResult4.addData("error", "MAKE_FILE_FAILED");
                wVCallBackContext.error(wVResult4);
                return;
            }
        }
        try {
            boolean zEqualsIgnoreCase = "append".equalsIgnoreCase(strOptString);
            if (!canWriteFile(file2.length(), strOptString2, zEqualsIgnoreCase)) {
                WVResult wVResult5 = new WVResult();
                wVResult5.addData("error", "FILE_TOO_LARGE");
                wVCallBackContext.error(wVResult5);
            } else {
                FileOutputStream fileOutputStream = new FileOutputStream(file2, zEqualsIgnoreCase);
                fileOutputStream.write(strOptString2.getBytes());
                fileOutputStream.close();
                wVCallBackContext.success();
            }
        } catch (Exception e) {
            WVResult wVResult6 = new WVResult();
            wVResult6.addData("error", "WRITE_FILE_FAILED");
            wVCallBackContext.error(wVResult6);
            e.printStackTrace();
        }
    }

    public final boolean canWriteFile(long j, String str, boolean z) {
        long length;
        if (z) {
            length = j + ((long) str.length());
        } else {
            length = str.length();
        }
        return length <= 5242880;
    }
}
