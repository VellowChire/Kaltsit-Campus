package com.taobao.android.dinamic.expression.parser;

import android.content.Context;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamic.Dinamic;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes6.dex */
public class AppStyleParserManager {
    private static final String FILE_PATh = "dinamic/dx_appstyle.json";
    private static volatile AppStyleParserManager instance;
    private JSONObject mConfigJson;
    private boolean mIsInit = false;

    private AppStyleParserManager() {
    }

    public static AppStyleParserManager getInstance() {
        if (instance == null) {
            synchronized (AppStyleParserManager.class) {
                try {
                    if (instance == null) {
                        instance = new AppStyleParserManager();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public JSONObject loadJsonObj() {
        JSONObject jSONObject = this.mConfigJson;
        if (jSONObject != null && this.mIsInit) {
            return jSONObject;
        }
        JSONObject object = JSON.parseObject(loadJson(Dinamic.getContext()));
        this.mConfigJson = object;
        this.mIsInit = true;
        return object;
    }

    private String loadJson(Context context) throws Throwable {
        InputStream inputStreamOpen;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            if (context == null) {
                return null;
            }
            try {
                inputStreamOpen = context.getAssets().open(FILE_PATh);
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStreamOpen));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                        } catch (IOException unused) {
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (inputStreamOpen != null) {
                            }
                            return sb.toString();
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException unused2) {
                                    throw th;
                                }
                            }
                            if (inputStreamOpen != null) {
                                inputStreamOpen.close();
                            }
                            throw th;
                        }
                    }
                    bufferedReader2.close();
                } catch (IOException unused3) {
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException unused4) {
                inputStreamOpen = null;
            } catch (Throwable th3) {
                th = th3;
                inputStreamOpen = null;
            }
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
        } catch (IOException unused5) {
        }
        return sb.toString();
    }
}
