package com.bykv.p828vk.component.ttvideo;

import com.bykv.p828vk.component.ttvideo.log.LiveError;
import com.bykv.p828vk.component.ttvideo.player.Keep;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public interface ILiveListener {

    @Keep
    public static class Stub implements ILiveListener {
        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onAbrSwitch(String str) {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onAudioRenderStall(int i) {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onCacheFileCompletion() {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onCompletion() {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onError(LiveError liveError) {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onFirstFrame(boolean z) {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onMonitorLog(JSONObject jSONObject, String str) {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onPrepared() {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onReportALog(int i, String str) {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onResolutionDegrade(String str) {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onSeiUpdate(String str) {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onStallEnd() {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onStallStart() {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onVideoRenderStall(int i) {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onVideoSizeChanged(int i, int i2) {
        }
    }

    void onAbrSwitch(String str);

    void onAudioRenderStall(int i);

    void onCacheFileCompletion();

    void onCompletion();

    void onError(LiveError liveError);

    void onFirstFrame(boolean z);

    void onMonitorLog(JSONObject jSONObject, String str);

    void onPrepared();

    void onReportALog(int i, String str);

    void onResolutionDegrade(String str);

    void onSeiUpdate(String str);

    void onStallEnd();

    void onStallStart();

    void onVideoRenderStall(int i);

    void onVideoSizeChanged(int i, int i2);
}
