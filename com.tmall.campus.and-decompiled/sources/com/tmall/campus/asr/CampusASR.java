package com.tmall.campus.asr;

import com.taobao.android.weex_framework.common.MUSConfig;
import com.tmall.campus.asr.nui.ASRResultCallback;
import com.tmall.campus.asr.nui.CampusASRResult;
import com.tmall.campus.asr.nui.NUISDKManager;
import com.tmall.campus.asr.record.VoiceRecorder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: CampusASR.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bJ\u0016\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\bJ\n\u0010\u0010\u001a\u0004\u0018\u00010\fH\u0002J\u000e\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/asr/CampusASR;", "", "()V", MUSConfig.INSTANCE, "Lcom/tmall/campus/asr/nui/NUISDKManager;", "recorder", "Lcom/tmall/campus/asr/record/VoiceRecorder;", "cancelRecord", "", "release", "startFileTransfer", FileProvider.ATTR_PATH, "", "callback", "Lcom/tmall/campus/asr/nui/ASRResultCallback;", "startRecord", "stopRecord", "stopRecordNTransfer", "campus_asr_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CampusASR {

    @NotNull
    public final NUISDKManager instance = new NUISDKManager();

    @NotNull
    public final VoiceRecorder recorder = new VoiceRecorder();

    public final void startRecord() {
        this.recorder.startRecording();
    }

    public final void stopRecordNTransfer(@NotNull ASRResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strStopRecord = stopRecord();
        if (strStopRecord == null || strStopRecord.length() == 0) {
            callback.onResult(CampusASRResult.INSTANCE.createFail());
        } else {
            startFileTransfer(strStopRecord, callback);
        }
    }

    public final String stopRecord() {
        return this.recorder.stopRecording();
    }

    public final void cancelRecord() {
        this.recorder.cancelRecording();
    }

    public final void startFileTransfer(@NotNull String path, @NotNull ASRResultCallback callback) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.instance.startTranscriber(path, callback);
    }

    public final void release() {
        this.instance.release();
    }
}
