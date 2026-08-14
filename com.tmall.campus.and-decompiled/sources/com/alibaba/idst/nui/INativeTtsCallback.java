package com.alibaba.idst.nui;

import com.alibaba.idst.nui.Constants;

/* JADX INFO: loaded from: classes2.dex */
public interface INativeTtsCallback {
    void onTtsDataCallback(String info, int info_len, byte[] data);

    void onTtsEventCallback(TtsEvent event, String task_id, int ret_code);

    default void onTtsLogTrackCallback(Constants.LogLevel level, String log) {
    }

    void onTtsVolCallback(int vol);

    public enum TtsEvent {
        TTS_EVENT_START(0),
        TTS_EVENT_END(1),
        TTS_EVENT_CANCEL(2),
        TTS_EVENT_PAUSE(3),
        TTS_EVENT_RESUME(4),
        TTS_EVENT_ERROR(5);

        private int code;

        public int getCode() {
            return this.code;
        }

        TtsEvent(int k) {
            this.code = k;
        }

        public static TtsEvent fromInt(int k) {
            if (k == 0) {
                return TTS_EVENT_START;
            }
            if (k == 1) {
                return TTS_EVENT_END;
            }
            if (k == 2) {
                return TTS_EVENT_CANCEL;
            }
            if (k == 3) {
                return TTS_EVENT_PAUSE;
            }
            if (k == 4) {
                return TTS_EVENT_RESUME;
            }
            return TTS_EVENT_ERROR;
        }
    }

    public enum TtsCacheEvent {
        TTS_CACHE_EVENT_START(0),
        TTS_CACHE_EVENT_END(1),
        TTS_CACHE_EVENT_CANCEL(2),
        TTS_CACHE_EVENT_DELETE(3),
        TTS_CACHE_EVENT_ERROR(4);

        private int code;

        public int getCode() {
            return this.code;
        }

        TtsCacheEvent(int k) {
            this.code = k;
        }

        public static TtsCacheEvent fromInt(int k) {
            if (k == 0) {
                return TTS_CACHE_EVENT_START;
            }
            if (k == 1) {
                return TTS_CACHE_EVENT_END;
            }
            if (k == 2) {
                return TTS_CACHE_EVENT_CANCEL;
            }
            if (k == 3) {
                return TTS_CACHE_EVENT_DELETE;
            }
            return TTS_CACHE_EVENT_ERROR;
        }
    }

    public enum TtsFontEvent {
        TTS_FONT_EVENT_START(0),
        TTS_FONT_EVENT_END(1),
        TTS_FONT_EVENT_CANCEL(2),
        TTS_FONT_EVENT_PAUSE(3),
        TTS_FONT_EVENT_RESUME(4),
        TTS_FONT_EVENT_ERROR(5);

        private int code;

        public int getCode() {
            return this.code;
        }

        TtsFontEvent(int k) {
            this.code = k;
        }

        public static TtsFontEvent fromInt(int k) {
            if (k == 0) {
                return TTS_FONT_EVENT_START;
            }
            if (k == 1) {
                return TTS_FONT_EVENT_END;
            }
            if (k == 2) {
                return TTS_FONT_EVENT_CANCEL;
            }
            if (k == 3) {
                return TTS_FONT_EVENT_PAUSE;
            }
            if (k == 4) {
                return TTS_FONT_EVENT_RESUME;
            }
            return TTS_FONT_EVENT_ERROR;
        }
    }
}
