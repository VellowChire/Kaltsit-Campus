package com.taobao.update.datasource.slide;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.slide.api.SlideSubscriber;
import com.taobao.slide.model.ResultDO;
import com.taobao.update.datasource.IUpdater;
import com.taobao.update.datasource.UpdateConstant;
import com.taobao.update.datasource.UpdateDataSource;
import com.taobao.update.datasource.data.UpdateDataListener;
import com.taobao.update.datasource.logger.Log;
import com.taobao.update.datasource.logger.LoggerWrapper;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class SlideUpdater implements IUpdater {
    public Handler handler;
    public List<UpdateDataListener> mListeners = new ArrayList();
    public Map<String, ResultDO> mResultDos = new HashMap();
    public Log log = LoggerWrapper.getLog(SlideUpdater.class, (Log) null);

    public Map<String, ResultDO> getmResultDos() {
        return this.mResultDos;
    }

    public SlideUpdater(Handler handler) {
        this.handler = handler;
    }

    public void dispatchUpdate(String str, boolean z, String str2, String... strArr) {
        Iterator it = new ArrayList(this.mListeners).iterator();
        while (it.hasNext()) {
            ((UpdateDataListener) it.next()).onUpdate(str, null, z, str2, strArr);
        }
    }

    public void registerDataListener(UpdateDataListener updateDataListener) {
        synchronized (this.mListeners) {
            this.mListeners.add(updateDataListener);
        }
    }

    public class DefaultSlideSubscriber extends SlideSubscriber {
        public boolean background;

        public DefaultSlideSubscriber(@Nullable Handler handler, boolean z) {
            super(handler);
            this.background = z;
        }

        @Override // com.taobao.slide.api.SlideSubscriber
        public void onNotify(Map<String, ResultDO> map) {
            if (map == null || map.size() <= 0) {
                SlideUpdater.this.log.mo78623e("resultDOs size == 0");
                if (this.background) {
                    return;
                }
                SlideUpdater.this.toast("您使用的版本已是最新的了哦");
                return;
            }
            SlideUpdater.this.mResultDos = map;
            JSONObject peaExtra = null;
            for (Map.Entry<String, ResultDO> entry : map.entrySet()) {
                SlideUpdater.this.log.mo78623e(((Object) entry.getKey()) + SymbolExpUtil.SYMBOL_COLON + entry.getValue());
                if (entry.getValue() != null) {
                    ResultDO value = entry.getValue();
                    peaExtra = entry.getKey().equals(PodNameGetter.create(UpdateDataSource.sGroup).getPodName("main")) ? SlideUpdater.this.parsePeaExtra(value, peaExtra, "main") : SlideUpdater.this.parsePeaExtra(value, peaExtra, entry.getKey());
                }
            }
            if (peaExtra != null) {
                SlideUpdater.this.log.mo78623e("dispatch slide response:" + peaExtra.toJSONString());
                SlideUpdater.this.dispatchUpdate(UpdateConstant.SLIDE, this.background, peaExtra.toJSONString(), new String[0]);
                return;
            }
            if (this.background) {
                return;
            }
            SlideUpdater.this.toast("您使用的版本已是最新的了哦");
        }
    }

    public final JSONObject parsePeaExtra(ResultDO resultDO, JSONObject jSONObject, String str) {
        if (!TextUtils.isEmpty(resultDO.peaExtra)) {
            JSONObject object = null;
            try {
                JSONObject object2 = JSON.parseObject(resultDO.peaExtra);
                if (str.equals("main")) {
                    object = object2;
                } else if (object2.containsKey("url")) {
                    String string = object2.getString("url");
                    if (!TextUtils.isEmpty(string)) {
                        object = JSON.parseObject(downloadAndRead(string));
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            if (object != null && object.containsKey("data")) {
                JSONObject jSONObject2 = object.getJSONObject("data");
                if (jSONObject2 != null && jSONObject2.containsKey("hasUpdate") && jSONObject2.getBoolean("hasUpdate").booleanValue()) {
                    if (jSONObject == null) {
                        jSONObject = object.getJSONObject("data");
                    } else {
                        mergeJson(jSONObject, object.getJSONObject("data"));
                    }
                    this.log.mo78623e("merge slide response:" + jSONObject.toJSONString());
                } else {
                    this.log.mo78623e("no update slide response:" + jSONObject2.toJSONString());
                }
            }
        } else {
            this.log.mo78623e("peaExtra == null");
        }
        return jSONObject;
    }

    public final void mergeJson(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String str : jSONObject2.keySet()) {
            Object obj = jSONObject2.get(str);
            if (obj != null && (obj instanceof JSONObject)) {
                jSONObject.put(str, obj);
            }
        }
    }

    public final String downloadAndRead(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(3000);
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setReadTimeout(8000);
        return new String(readInputStream(httpURLConnection.getInputStream()));
    }

    public static byte[] readInputStream(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i = inputStream.read(bArr);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public final void toast(final String str) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.update.datasource.slide.SlideUpdater.1
            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(UpdateDataSource.getInstance().getApplication(), str, 1).show();
            }
        });
    }
}
