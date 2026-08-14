package com.taobao.tao.log.upload;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface TLogUploadDiagnoseListener {
    void onEvent(String sessionID, String stage, String event, Map<String, String> params);
}
