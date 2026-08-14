package com.bykv.p828vk.component.ttvideo.log;

import android.content.Context;
import android.provider.Settings;
import com.bykv.p828vk.component.ttvideo.utils.TTVideoEngineLog;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bykv.vk.component.ttvideo.log.e */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC11343e {
    instance;


    /* JADX INFO: renamed from: a */
    private VideoEventEngineUploader f51857a;

    /* JADX INFO: renamed from: b */
    private Context f51858b;

    /* JADX INFO: renamed from: a */
    private void m55265a(JSONObject jSONObject) {
        if (((TTVideoEngineLog.LogNotifyLevel >> 2) & 1) == 1 || ((TTVideoEngineLog.LogTurnOn >> 2) & 1) == 1) {
            TTVideoEngineLog.m55290i("VideoEventManager", jSONObject.toString());
        }
        if (((TTVideoEngineLog.LogTurnOn >> 1) & 1) == 1) {
            Context context = this.f51858b;
            String string = context != null ? Settings.Global.getString(context.getContentResolver(), "engine.debug") : "";
            if (string != null) {
                for (String str : string.split(SymbolExpUtil.SYMBOL_COMMA, -1)) {
                    if (jSONObject.opt(str) != null) {
                        TTVideoEngineLog.m55290i("VideoEventManager", str + SymbolExpUtil.SYMBOL_COLON + jSONObject.opt(str));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m55266a(Context context) {
        this.f51858b = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m55267a(VideoEventEngineUploader videoEventEngineUploader) {
        this.f51857a = videoEventEngineUploader;
    }

    /* JADX INFO: renamed from: a */
    public void m55268a(boolean z, JSONObject jSONObject) {
        synchronized (EnumC11343e.class) {
            try {
                if (jSONObject == null) {
                    return;
                }
                m55265a(jSONObject);
                VideoEventEngineUploader videoEventEngineUploader = this.f51857a;
                if (videoEventEngineUploader != null) {
                    videoEventEngineUploader.onEvent("video_playq", jSONObject);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
