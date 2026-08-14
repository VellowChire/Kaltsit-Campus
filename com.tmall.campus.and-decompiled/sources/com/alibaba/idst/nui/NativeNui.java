package com.alibaba.idst.nui;

import android.util.Log;
import com.alibaba.idst.nui.Constants;
import com.alibaba.idst.nui.INativeStreamInputTtsCallback;
import com.alibaba.idst.nui.INativeTtsCallback;
import p007cj.mobile.p015wm.common.utils.ErrorInfo;

/* JADX INFO: loaded from: classes2.dex */
public class NativeNui implements AutoCloseable {
    private static final String TAG = "NativeNui_JAVA";
    private static NativeNui nui_ = null;
    private static boolean soLoadedInThisClassLoader = false;
    private INativeNuiCallback callback;
    private INativeFileTransCallback file_trans_callback;
    private long handle;
    private boolean mInit;
    private Constants.ModeType mModeType;
    private INativeStreamInputTtsCallback stream_input_tts_callback;
    private long stream_input_tts_handle;
    private INativeTtsCallback tts_callback;
    private long tts_handle;
    private long utils_handle;

    private native int native_cancel_dialog(long handle, boolean cancel);

    private native int native_file_trans_cancel(long handle, String task_id);

    private native int native_file_trans_query(long handle, String task_id);

    private native int native_file_trans_start(long handle, String param, byte[] task_id);

    private native long native_get_new_nui();

    private native long native_get_new_nui_tts();

    private native long native_get_new_stream_input_tts();

    private native long native_get_nui_utils();

    private native int native_get_num_of_chars(long handle, String text);

    private native String native_get_param(long handle, String param);

    private native String native_get_version(long handle);

    private native int native_init(long handle, String parameters, int log_level, boolean save_log);

    private native boolean native_monkey_test_start(String url, String key, String token, String workspace, String save, String ex, int num, int interval);

    private native boolean native_monkey_test_stop();

    private native String native_refresh_apikey(long handle, String apikey, String url);

    private native int native_release(long handle);

    private native int native_resume_dialog(long handle);

    private native int native_set_param(long handle, String param, String value);

    private native int native_set_params(long handle, String params);

    private native int native_start_dialog(long handle, int vad_mode, String dialog_params);

    private native int native_start_text_dialog(long handle, boolean new_dialog, String text, String context, String dialog_param);

    private native int native_stream_input_tts_async_play(long handle, String ticket, String parameters, String text, String session_id, int log_level, boolean save_log);

    private native int native_stream_input_tts_async_stop(long handle);

    private native int native_stream_input_tts_cancel(long handle);

    private native int native_stream_input_tts_play(long handle, String ticket, String parameters, String text, String session_id, int log_level, boolean save_log);

    private native int native_stream_input_tts_release(long handle);

    private native int native_stream_input_tts_send_text(long handle, String text);

    private native int native_stream_input_tts_start(long handle, String ticket, String parameters, String session_id, int log_level, boolean save_log);

    private native int native_stream_input_tts_stop(long handle);

    private native int native_tts_cancel(long handle, String taskid);

    private native String native_tts_get_param(long handle, String param);

    private native int native_tts_init(long handle, String params, int log_level, boolean save_log);

    private native int native_tts_pause(long handle);

    private native int native_tts_play(long handle, String priority, String taskid, String text);

    private native int native_tts_release(long handle);

    private native int native_tts_resume(long handle);

    private native int native_tts_set_param(long handle, String param, String value);

    private native int native_update_audio(long handle, byte[] data, int len, boolean first_pack);

    private native String native_utils_get_app_code(long handle);

    private native String native_utils_get_version(long handle);

    private native int native_utils_release(long handle);

    private native int native_vpr_delete_user(long handle, String service_id, String group_id, String user_id);

    private native int native_vpr_disable(long handle);

    private native int native_vpr_enable(long handle);

    private native int native_vpr_register_cancel(long handle);

    private native int native_vpr_register_user(long handle, String service_id, String group_id, String user_id);

    private native int native_vpr_update_user(long handle, String service_id, String group_id, String user_id);

    static {
        Log.i(TAG, "load library neonui");
        try {
            System.loadLibrary("neonuijni_public");
            soLoadedInThisClassLoader = true;
            Log.i(TAG, "load library succeeded");
        } catch (Throwable th) {
            soLoadedInThisClassLoader = false;
            Log.e(TAG, "load library failed, " + th);
        }
        Log.i(TAG, "load library done");
    }

    private synchronized void CheckHandle() {
        if (this.handle == 0) {
            this.handle = native_get_new_nui();
            Log.i(TAG, "check and new nui " + this.handle);
        }
    }

    private synchronized void CheckTtsHandle() {
        if (this.tts_handle == 0) {
            this.tts_handle = native_get_new_nui_tts();
            Log.i(TAG, "check and new tts " + this.tts_handle);
        }
    }

    private synchronized void CheckStreamInputTtsHandle() {
        if (this.stream_input_tts_handle == 0) {
            this.stream_input_tts_handle = native_get_new_stream_input_tts();
            Log.i(TAG, "check and new stream input tts " + this.stream_input_tts_handle);
        }
    }

    private synchronized void CheckUtilsHandle() {
        if (this.utils_handle == 0) {
            this.utils_handle = native_get_nui_utils();
            Log.i(TAG, "check and new nui utils " + this.utils_handle);
        }
    }

    public static synchronized NativeNui GetInstance() {
        try {
            if (nui_ == null) {
                nui_ = new NativeNui();
            }
        } catch (Throwable th) {
            throw th;
        }
        return nui_;
    }

    public NativeNui(Constants.ModeType mode_type) {
        this.mInit = false;
        this.mModeType = Constants.ModeType.MODE_DIALOG;
        this.handle = 0L;
        this.utils_handle = 0L;
        this.callback = null;
        this.file_trans_callback = null;
        this.tts_handle = 0L;
        this.stream_input_tts_handle = 0L;
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return;
        }
        if (mode_type == Constants.ModeType.MODE_TTS) {
            this.tts_handle = native_get_new_nui_tts();
            Log.i(TAG, "nui tts handle = " + this.tts_handle);
        } else if (mode_type == Constants.ModeType.MODE_STREAM_INPUT_TTS) {
            this.stream_input_tts_handle = native_get_new_stream_input_tts();
            Log.i(TAG, "stream input tts handle = " + this.stream_input_tts_handle);
        } else if (mode_type == Constants.ModeType.MODE_UTILS) {
            this.utils_handle = native_get_nui_utils();
            Log.i(TAG, "nui utils handle = " + this.utils_handle);
        } else {
            this.handle = native_get_new_nui();
            Log.i(TAG, "nui handle = " + this.handle);
        }
        this.mModeType = mode_type;
    }

    public NativeNui() {
        this.mInit = false;
        this.mModeType = Constants.ModeType.MODE_DIALOG;
        this.handle = 0L;
        this.utils_handle = 0L;
        this.callback = null;
        this.file_trans_callback = null;
        this.tts_handle = 0L;
        this.stream_input_tts_handle = 0L;
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return;
        }
        this.handle = native_get_new_nui();
        Log.i(TAG, "nui handle = " + this.handle);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        Log.i(TAG, "close ....");
        release();
    }

    public void finalize() {
        release();
    }

    public synchronized int initialize(final INativeNuiCallback callback, String parameters, final Constants.LogLevel level, final boolean save_log) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        this.callback = callback;
        CheckHandle();
        return native_init(this.handle, CommonUtils.fillHardwareInfo(parameters), Constants.LogLevel.toInt(level), save_log);
    }

    public synchronized int initialize(final INativeNuiCallback callback, String parameters, final Constants.LogLevel level) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        this.callback = callback;
        CheckHandle();
        return native_init(this.handle, parameters, Constants.LogLevel.toInt(level), false);
    }

    public synchronized int initialize(final INativeFileTransCallback callback, String parameters, final Constants.LogLevel level) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        this.file_trans_callback = callback;
        CheckHandle();
        return native_init(this.handle, parameters, Constants.LogLevel.toInt(level), false);
    }

    public synchronized int initialize(final INativeFileTransCallback callback, String parameters, final Constants.LogLevel level, final boolean save_log) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        this.file_trans_callback = callback;
        CheckHandle();
        return native_init(this.handle, parameters, Constants.LogLevel.toInt(level), save_log);
    }

    public synchronized int release() {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        if (this.handle != 0) {
            Log.i(TAG, "release NUI ->");
            native_release(this.handle);
            this.handle = 0L;
            this.callback = null;
            this.file_trans_callback = null;
        }
        if (this.utils_handle != 0) {
            Log.i(TAG, "release NUI utils ->");
            native_utils_release(this.utils_handle);
            this.utils_handle = 0L;
        }
        if (this.tts_handle != 0) {
            Log.i(TAG, "release NUI TTS ->");
            native_tts_release(this.tts_handle);
            this.tts_handle = 0L;
            this.tts_callback = null;
        }
        if (this.stream_input_tts_handle != 0) {
            Log.i(TAG, "release NUI StreamInputTTs ->");
            native_stream_input_tts_release(this.stream_input_tts_handle);
            this.stream_input_tts_handle = 0L;
            this.stream_input_tts_callback = null;
        }
        return 0;
    }

    public synchronized int startDialog(Constants.VadMode vad_mode, String dialog_params) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckHandle();
        return native_start_dialog(this.handle, vad_mode.getCode(), dialog_params);
    }

    public synchronized int cancelDialog() {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckHandle();
        return native_cancel_dialog(this.handle, true);
    }

    public synchronized int resumeDialog() {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckHandle();
        return native_resume_dialog(this.handle);
    }

    public synchronized int stopDialog() {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckHandle();
        return native_cancel_dialog(this.handle, false);
    }

    public synchronized int startText2Action(boolean new_dialog, String text, String context, String dialog_param) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        Log.i(TAG, "start Text2Action with text=" + text + " context=" + context + " dialog_param=" + dialog_param);
        CheckHandle();
        return native_start_text_dialog(this.handle, new_dialog, text, context, dialog_param);
    }

    public synchronized int setParams(String params) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        Log.i(TAG, "set param with " + params);
        CheckHandle();
        return native_set_params(this.handle, params);
    }

    public synchronized int setParam(String param, String value) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        Log.i(TAG, "set param with para " + param + " value " + value);
        CheckHandle();
        return native_set_param(this.handle, param, value);
    }

    public synchronized String getParam(String param) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return "";
        }
        Log.i(TAG, "get param " + param);
        CheckHandle();
        return native_get_param(this.handle, param);
    }

    public synchronized int updateAudio(byte[] data, int len, boolean first_pack) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckHandle();
        return native_update_audio(this.handle, data, len, first_pack);
    }

    public synchronized String getVersion() {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return "library is not loaded";
        }
        long j = this.utils_handle;
        if (j != 0) {
            return native_utils_get_version(j);
        }
        CheckHandle();
        return native_get_version(this.handle);
    }

    public synchronized String GetVersion() {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return "library is not loaded";
        }
        long j = this.utils_handle;
        if (j != 0) {
            return native_utils_get_version(j);
        }
        CheckHandle();
        return native_get_version(this.handle);
    }

    public synchronized int registeruserVpr(String service_id, String group_id, String user_id) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckHandle();
        return native_vpr_register_user(this.handle, service_id, group_id, user_id);
    }

    public synchronized int updateuserVpr(String service_id, String group_id, String user_id) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckHandle();
        return native_vpr_update_user(this.handle, service_id, group_id, user_id);
    }

    public synchronized int deleteuserVpr(String service_id, String group_id, String user_id) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckHandle();
        return native_vpr_delete_user(this.handle, service_id, group_id, user_id);
    }

    public synchronized int enableVpr() {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckHandle();
        return native_vpr_enable(this.handle);
    }

    public synchronized int disableVpr() {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckHandle();
        return native_vpr_disable(this.handle);
    }

    public synchronized int registercancelVpr() {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckHandle();
        return native_vpr_register_cancel(this.handle);
    }

    public synchronized int startFileTranscriber(String params, byte[] task_id) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckHandle();
        return native_file_trans_start(this.handle, params, task_id);
    }

    public synchronized int queryFileTranscriber(String task_id) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckHandle();
        return native_file_trans_query(this.handle, task_id);
    }

    public synchronized int cancelFileTranscriber(String task_id) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckHandle();
        return native_file_trans_cancel(this.handle, task_id);
    }

    private void onFileTransEventCallback_(int event, int resultCode, int arg2, AsrResult asrResult, byte[] taskId) {
        INativeFileTransCallback iNativeFileTransCallback = this.file_trans_callback;
        if (iNativeFileTransCallback != null) {
            iNativeFileTransCallback.onFileTransEventCallback(Constants.NuiEvent.values()[event], resultCode, arg2, asrResult, new String(taskId));
        } else {
            Log.e(TAG, "callback is null");
        }
    }

    private void onFileTransLogTrackCallback_(int level, String log) {
        INativeFileTransCallback iNativeFileTransCallback = this.file_trans_callback;
        if (iNativeFileTransCallback != null) {
            iNativeFileTransCallback.onFileTransLogTrackCallback(Constants.LogLevel.fromInt(level), log);
        }
    }

    private void onNuiEventCallback_(int event, int resultCode, int arg2, KwsResult kwsResult, AsrResult asrResult) {
        INativeNuiCallback iNativeNuiCallback = this.callback;
        if (iNativeNuiCallback != null) {
            iNativeNuiCallback.onNuiEventCallback(Constants.NuiEvent.values()[event], resultCode, arg2, kwsResult, asrResult);
        } else {
            Log.e(TAG, "callback is null");
        }
    }

    private int onNuiNeedAudioData_(byte[] buffer, int len) {
        INativeNuiCallback iNativeNuiCallback = this.callback;
        if (iNativeNuiCallback != null) {
            return iNativeNuiCallback.onNuiNeedAudioData(buffer, len);
        }
        return -1;
    }

    private void onNuiAudioStateChanged_(int state) {
        INativeNuiCallback iNativeNuiCallback = this.callback;
        if (iNativeNuiCallback != null) {
            iNativeNuiCallback.onNuiAudioStateChanged(Constants.AudioState.values()[state]);
        }
    }

    private void onNuiRMSChanged_(float value) {
        INativeNuiCallback iNativeNuiCallback = this.callback;
        if (iNativeNuiCallback != null) {
            iNativeNuiCallback.onNuiAudioRMSChanged(value);
        }
    }

    private void onNuiVprEventCallback_(int event) {
        INativeNuiCallback iNativeNuiCallback = this.callback;
        if (iNativeNuiCallback != null) {
            iNativeNuiCallback.onNuiVprEventCallback(Constants.NuiVprEvent.fromInt(event));
        }
    }

    private void onNuiAssistEventCallback_(int event, byte[] info, int info_len, byte[] data) {
        INativeNuiCallback iNativeNuiCallback = this.callback;
        if (iNativeNuiCallback != null) {
            iNativeNuiCallback.onNuiAssistEventCallback(Constants.NuiEvent.values()[event], new String(info), info_len, data);
        } else {
            Log.e(TAG, "callback is null");
        }
    }

    private void onNuiLogTrackCallback_(int level, String log) {
        INativeNuiCallback iNativeNuiCallback = this.callback;
        if (iNativeNuiCallback != null) {
            iNativeNuiCallback.onNuiLogTrackCallback(Constants.LogLevel.fromInt(level), log);
        }
    }

    public synchronized int tts_initialize(INativeTtsCallback callback, String ticket, final Constants.LogLevel level, boolean save_log) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        this.tts_callback = callback;
        CheckTtsHandle();
        Log.i(TAG, "tts-handle:" + this.tts_handle);
        return native_tts_init(this.tts_handle, CommonUtils.fillHardwareInfo(ticket), Constants.LogLevel.toInt(level), save_log);
    }

    public synchronized int tts_release() {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckTtsHandle();
        int iNative_tts_release = native_tts_release(this.tts_handle);
        this.tts_handle = 0L;
        this.tts_callback = null;
        return iNative_tts_release;
    }

    public synchronized int startTts(String priority, String taskid, String text) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckTtsHandle();
        return native_tts_play(this.tts_handle, priority, taskid, text);
    }

    public synchronized int cancelTts(String taskid) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckTtsHandle();
        return native_tts_cancel(this.tts_handle, taskid);
    }

    public synchronized int pauseTts() {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckTtsHandle();
        return native_tts_pause(this.tts_handle);
    }

    public synchronized int resumeTts() {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckTtsHandle();
        return native_tts_resume(this.tts_handle);
    }

    public synchronized int setparamTts(String param, String value) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        if (param == "apikey") {
            Log.d(TAG, "param:" + param + "; value: XXXXX");
        } else {
            Log.d(TAG, "param:" + param + "; value:" + value);
        }
        CheckTtsHandle();
        return native_tts_set_param(this.tts_handle, param, value);
    }

    public String getparamTts(String param) {
        Log.i(TAG, "param:" + param);
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return "library is not loaded";
        }
        CheckTtsHandle();
        return native_tts_get_param(this.tts_handle, param);
    }

    public int getUtf8CharsNum(String text) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return 0;
        }
        CheckTtsHandle();
        return native_get_num_of_chars(this.tts_handle, text);
    }

    private void onNuiTtsEventCallback_(int event, byte[] reserved, int ret_code) {
        INativeTtsCallback iNativeTtsCallback = this.tts_callback;
        if (iNativeTtsCallback != null) {
            iNativeTtsCallback.onTtsEventCallback(INativeTtsCallback.TtsEvent.fromInt(event), new String(reserved), ret_code);
        }
    }

    private void onNuiTtsDataCallback_(byte[] info, int info_len, byte[] data) {
        INativeTtsCallback iNativeTtsCallback = this.tts_callback;
        if (iNativeTtsCallback != null) {
            iNativeTtsCallback.onTtsDataCallback(new String(info), info_len, data);
        }
    }

    private void onNuiTtsVolCallback_(int vol) {
        INativeTtsCallback iNativeTtsCallback = this.tts_callback;
        if (iNativeTtsCallback != null) {
            iNativeTtsCallback.onTtsVolCallback(vol);
        }
    }

    private void onNuiTtsLogTrackCallback_(int level, String log) {
        INativeTtsCallback iNativeTtsCallback = this.tts_callback;
        if (iNativeTtsCallback != null) {
            iNativeTtsCallback.onTtsLogTrackCallback(Constants.LogLevel.fromInt(level), log);
        }
    }

    public synchronized int startStreamInputTts(INativeStreamInputTtsCallback callback, String ticket, String parameters, String session_id, int log_level, boolean save_log) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        this.stream_input_tts_callback = callback;
        CheckStreamInputTtsHandle();
        return native_stream_input_tts_start(this.stream_input_tts_handle, ticket, parameters, session_id, log_level, save_log);
    }

    public synchronized int playStreamInputTts(INativeStreamInputTtsCallback callback, String ticket, String parameters, String text, String session_id, int log_level, boolean save_log) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        this.stream_input_tts_callback = callback;
        CheckStreamInputTtsHandle();
        return native_stream_input_tts_play(this.stream_input_tts_handle, ticket, parameters, text, session_id, log_level, save_log);
    }

    public synchronized int asyncPlayStreamInputTts(INativeStreamInputTtsCallback callback, String ticket, String parameters, String text, String session_id, int log_level, boolean save_log) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        this.stream_input_tts_callback = callback;
        CheckStreamInputTtsHandle();
        return native_stream_input_tts_async_play(this.stream_input_tts_handle, ticket, parameters, text, session_id, log_level, save_log);
    }

    public synchronized int stopStreamInputTts() {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckStreamInputTtsHandle();
        return native_stream_input_tts_stop(this.stream_input_tts_handle);
    }

    public synchronized int asyncStopStreamInputTts() {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckStreamInputTtsHandle();
        return native_stream_input_tts_async_stop(this.stream_input_tts_handle);
    }

    public synchronized int cancelStreamInputTts() {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckStreamInputTtsHandle();
        int iNative_stream_input_tts_cancel = native_stream_input_tts_cancel(this.stream_input_tts_handle);
        this.stream_input_tts_callback = null;
        return iNative_stream_input_tts_cancel;
    }

    public synchronized int sendStreamInputTts(String text) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return ErrorInfo.Code.WM_999999;
        }
        CheckStreamInputTtsHandle();
        return native_stream_input_tts_send_text(this.stream_input_tts_handle, text);
    }

    private void onStreamInputTtsEventCallback_(int event, byte[] task_id, byte[] session_id, int ret_code, byte[] error_msg, byte[] timestamp, byte[] all_response) {
        INativeStreamInputTtsCallback iNativeStreamInputTtsCallback = this.stream_input_tts_callback;
        if (iNativeStreamInputTtsCallback != null) {
            iNativeStreamInputTtsCallback.onStreamInputTtsEventCallback(INativeStreamInputTtsCallback.StreamInputTtsEvent.fromInt(event), new String(task_id), new String(session_id), ret_code, new String(error_msg), new String(timestamp), new String(all_response));
        }
    }

    private void onStreamInputTtsDataCallback_(byte[] data) {
        INativeStreamInputTtsCallback iNativeStreamInputTtsCallback = this.stream_input_tts_callback;
        if (iNativeStreamInputTtsCallback != null) {
            iNativeStreamInputTtsCallback.onStreamInputTtsDataCallback(data);
        }
    }

    private void onStreamInputTtsLogTrackCallback_(int level, String log) {
        INativeStreamInputTtsCallback iNativeStreamInputTtsCallback = this.stream_input_tts_callback;
        if (iNativeStreamInputTtsCallback != null) {
            iNativeStreamInputTtsCallback.onStreamInputTtsLogTrackCallback(Constants.LogLevel.fromInt(level), log);
        }
    }

    public synchronized String refreshApiKey(String apikey, String url) {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return "library is not loaded";
        }
        CheckUtilsHandle();
        return native_refresh_apikey(this.utils_handle, apikey, url);
    }

    public synchronized String getAppCode() {
        if (!soLoadedInThisClassLoader) {
            Log.e(TAG, "library is not loaded");
            return "library is not loaded";
        }
        CheckUtilsHandle();
        return native_utils_get_app_code(this.utils_handle);
    }
}
