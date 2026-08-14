package com.alibaba.idst.nui;

import com.alibaba.idst.nui.Constants;

/* JADX INFO: loaded from: classes2.dex */
public interface INativeStreamInputTtsCallback {
    void onStreamInputTtsDataCallback(byte[] data);

    void onStreamInputTtsEventCallback(StreamInputTtsEvent event, String task_id, String session_id, int ret_code, String error_msg, String timestamp, String all_response);

    default void onStreamInputTtsLogTrackCallback(Constants.LogLevel level, String log) {
    }

    public enum StreamInputTtsEvent {
        STREAM_INPUT_TTS_EVENT_SYNTHESIS_STARTED(0),
        STREAM_INPUT_TTS_EVENT_SENTENCE_BEGIN(1),
        STREAM_INPUT_TTS_EVENT_SENTENCE_SYNTHESIS(2),
        STREAM_INPUT_TTS_EVENT_SENTENCE_END(3),
        STREAM_INPUT_TTS_EVENT_SYNTHESIS_COMPLETE(4),
        STREAM_INPUT_TTS_EVENT_TASK_FAILED(5);

        private int code;

        public int getCode() {
            return this.code;
        }

        StreamInputTtsEvent(int k) {
            this.code = k;
        }

        public static StreamInputTtsEvent fromInt(int k) {
            if (k == 0) {
                return STREAM_INPUT_TTS_EVENT_SYNTHESIS_STARTED;
            }
            if (k == 1) {
                return STREAM_INPUT_TTS_EVENT_SENTENCE_BEGIN;
            }
            if (k == 2) {
                return STREAM_INPUT_TTS_EVENT_SENTENCE_SYNTHESIS;
            }
            if (k == 3) {
                return STREAM_INPUT_TTS_EVENT_SENTENCE_END;
            }
            if (k == 4) {
                return STREAM_INPUT_TTS_EVENT_SYNTHESIS_COMPLETE;
            }
            if (k == 5) {
                return STREAM_INPUT_TTS_EVENT_TASK_FAILED;
            }
            return STREAM_INPUT_TTS_EVENT_TASK_FAILED;
        }
    }
}
