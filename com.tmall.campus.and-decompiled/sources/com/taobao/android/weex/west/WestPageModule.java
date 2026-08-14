package com.taobao.android.weex.west;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexAdapterFactory;
import com.taobao.android.weex.WeexCallback;
import com.taobao.android.weex.WeexMethod;
import com.taobao.android.weex.WeexModule;
import com.taobao.android.weex.WeexModuleInterface;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.util.WeexUtils;
import com.taobao.android.weex_framework.adapter.IMUSHttpAdapter;
import com.taobao.android.weex_framework.common.MUSRequest;
import com.taobao.android.weex_framework.common.MUSResponse;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.MUSSizeUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class WestPageModule implements WeexModule {
    public static final String NAME = "WestPage";
    private WestPageActivity mWestActivity;

    @Override // com.taobao.android.weex.WeexModule
    public void onJSThreadDestroy() {
    }

    @Override // com.taobao.android.weex.WeexModule
    public void onMainThreadDestroy() {
    }

    @Override // com.taobao.android.weex.WeexModule
    public void onInit(String str, WeexModuleInterface weexModuleInterface) {
        Context context = weexModuleInterface.getInstance().getContext();
        WeexUtils.ASSERT(context instanceof WestPageActivity);
        this.mWestActivity = (WestPageActivity) context;
    }

    @WeexMethod(uiThread = true)
    public void setupTestInstance(JSONObject jSONObject, WeexCallback weexCallback, WeexCallback weexCallback2) {
        if (this.mWestActivity.setupTestInstance(jSONObject)) {
            if (weexCallback != null) {
                weexCallback.invoke(new Object[0]);
            }
        } else if (weexCallback2 != null) {
            weexCallback2.invoke(new Object[0]);
        }
    }

    @WeexMethod(uiThread = true)
    public void setBackgroundText(String str) {
        this.mWestActivity.setBackgroundText(str);
    }

    @WeexMethod(uiThread = false)
    public void postMessageToClient(JSONObject jSONObject) {
        this.mWestActivity.postMessageToClient(jSONObject);
    }

    @WeexMethod(uiThread = false)
    public void postMessageToDriver(JSONObject jSONObject) {
        this.mWestActivity.postMessageToDriver(jSONObject);
    }

    @WeexMethod(uiThread = true)
    public void takeScreenShot(JSONObject jSONObject, WeexCallback weexCallback, WeexCallback weexCallback2) {
        File file = new File(getWestreportDir(), jSONObject.getString("fileName"));
        this.mWestActivity.takeScreenShot(file.getAbsolutePath(), weexCallback, weexCallback2);
        MUSLog.m78525e("[West]", "screenshot: " + file.getAbsolutePath());
    }

    @WeexMethod(uiThread = true)
    public void clickAt(JSONObject jSONObject, WeexCallback weexCallback, WeexCallback weexCallback2) {
        float fDpToPX = MUSSizeUtil.dpToPX(this.mWestActivity, jSONObject.getFloat("x").floatValue());
        float fDpToPX2 = MUSSizeUtil.dpToPX(this.mWestActivity, jSONObject.getFloat("y").floatValue());
        if (this.mWestActivity.clickAt(fDpToPX, fDpToPX2)) {
            if (weexCallback != null) {
                weexCallback.invoke(new Object[0]);
            }
        } else if (weexCallback2 != null) {
            weexCallback2.invoke(new Object[0]);
        }
        MUSLog.m78525e("[West]", "click at: " + jSONObject.toJSONString() + "pixel" + fDpToPX + SymbolExpUtil.SYMBOL_COLON + fDpToPX2);
    }

    @WeexMethod(uiThread = false)
    public void download(JSONObject jSONObject, final WeexCallback weexCallback) {
        String string = jSONObject.getString("url");
        IMUSHttpAdapter httpAdapter = WeexAdapterFactory.getHttpAdapter();
        MUSRequest mUSRequest = new MUSRequest();
        mUSRequest.method = "GET";
        mUSRequest.url = string;
        mUSRequest.disableZCache = true;
        httpAdapter.sendRequest(mUSRequest, new IMUSHttpAdapter.HttpRequestListener() { // from class: com.taobao.android.weex.west.WestPageModule.1
            @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
            public void onHeadersReceived(int i, Map<String, List<String>> map) {
            }

            @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
            public void onHttpResponseProgress(int i) {
            }

            @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
            public void onHttpStart() {
            }

            @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
            public void onHttpUploadProgress(int i) {
            }

            @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
            public void onHttpFinish(MUSResponse mUSResponse) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("statusCode", (Object) mUSResponse.statusCode);
                jSONObject2.put("data", (Object) mUSResponse.originalData);
                weexCallback.invoke(jSONObject2);
            }
        });
    }

    private File getWestreportDir() {
        return new File(this.mWestActivity.getCacheDir(), "westreport");
    }

    public boolean deleteDirectory(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                deleteDirectory(file2);
            }
        }
        return file.delete();
    }

    @WeexMethod(uiThread = false)
    public boolean makeTmpDir() {
        try {
            File cacheDir = this.mWestActivity.getCacheDir();
            File file = new File(cacheDir, "westreport");
            MUSLog.m78525e("[West]", "ResultDir: " + file.getAbsolutePath());
            if (file.exists()) {
                deleteDirectory(file);
                file = new File(cacheDir, "westreport");
                MUSLog.m78525e("[West]", "delete dir: " + file.getAbsolutePath());
            }
            file.mkdir();
            return true;
        } catch (Exception e) {
            MUSLog.m78528e(e);
            return false;
        }
    }

    @WeexMethod(uiThread = false)
    public String getTmpDirPath() {
        try {
            return getWestreportDir().getAbsolutePath();
        } catch (Exception e) {
            MUSLog.m78528e(e);
            return null;
        }
    }

    @WeexMethod(uiThread = false)
    public boolean writeFileString(String str, String str2) {
        try {
            File file = new File(getWestreportDir(), str);
            MUSLog.m78525e("[West]", "write file: " + file.getAbsolutePath());
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream);
            outputStreamWriter.write(str2);
            outputStreamWriter.close();
            fileOutputStream.close();
            return true;
        } catch (Exception e) {
            MUSLog.m78528e(e);
            return false;
        }
    }

    @WeexMethod(uiThread = false)
    public boolean writeFileBuffer(String str, WeexValue weexValue) {
        try {
            byte[] arrayBuffer = weexValue.getArrayBuffer();
            File file = new File(getWestreportDir(), str);
            MUSLog.m78525e("[West]", "write file: " + file.getAbsolutePath());
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(arrayBuffer);
            fileOutputStream.close();
            return true;
        } catch (Exception e) {
            MUSLog.m78528e(e);
            return false;
        }
    }

    @WeexMethod(uiThread = false)
    public boolean makeZip(String str) throws Throwable {
        ZipOutputStream zipOutputStream;
        Throwable th;
        try {
            File westreportDir = getWestreportDir();
            File[] fileArrListFiles = westreportDir.listFiles();
            File file = new File(westreportDir, str);
            MUSLog.m78525e("[West]", "report zip file: " + file.getAbsolutePath());
            try {
                zipOutputStream = new ZipOutputStream(new FileOutputStream(file));
                try {
                    byte[] bArr = new byte[4096];
                    for (File file2 : fileArrListFiles) {
                        FileInputStream fileInputStream = new FileInputStream(file2);
                        zipOutputStream.putNextEntry(new ZipEntry(file2.getName()));
                        while (true) {
                            int i = fileInputStream.read(bArr);
                            if (i > 0) {
                                zipOutputStream.write(bArr, 0, i);
                            }
                        }
                        fileInputStream.close();
                        zipOutputStream.closeEntry();
                    }
                    zipOutputStream.close();
                    zipOutputStream.close();
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    if (zipOutputStream == null) {
                        throw th;
                    }
                    zipOutputStream.close();
                    throw th;
                }
            } catch (Throwable th3) {
                zipOutputStream = null;
                th = th3;
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
            return false;
        }
    }

    @WeexMethod(uiThread = false)
    public boolean uploadFile(String str, String str2) {
        try {
            File file = new File(getWestreportDir(), str);
            try {
                MUSLog.m78525e("[West]", "uploadFile file: " + file.getAbsolutePath() + ", ret: " + MultipartUtility.uploadFileToServer(str2, new String[]{file.getAbsolutePath()}, str));
                return true;
            } catch (Exception e) {
                MUSLog.m78526e("[West]", "uploadFile file: " + file.getAbsolutePath() + "failed", e);
                return false;
            }
        } catch (Exception e2) {
            MUSLog.m78528e(e2);
            return false;
        }
    }
}
