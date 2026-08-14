package com.taobao.android.weex_framework;

import android.app.Activity;
import android.view.ViewGroup;
import com.alibaba.fastjson.JSONObject;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface IWeexVideoResolver {

    public interface IWeexMediaOptimizeDelegate {
        List<JSONObject> getWeexMediaList();

        long getWeexMediaListIdentifier();

        JSONObject getWeexPreDownloadConfiguration();

        JSONObject getWeexStreamOptimizeConfiguration();
    }

    public interface VideoInstanceProxy {
        void closeVideo();

        Object getVideoInstance();

        int getVideoState();

        ViewGroup getView();

        void pauseVideo();

        void playVideo();

        void setFrame(int i, int i2);

        void setPicViewClickListener(Object obj);

        void setVideoInstance(Object obj);

        void setVideoLifecycleListener(Object obj);
    }

    Result beginVideoTransition();

    void endVideoTransition(Result result);

    void removeMediaOptimizeDelegate(Activity activity);

    void setMediaOptimizeDelegate(IWeexMediaOptimizeDelegate iWeexMediaOptimizeDelegate, Activity activity);

    public static class Result {
        protected String mErrorMsg;
        protected boolean mSuccess;
        protected VideoInstanceProxy mVideoInstance;

        public VideoInstanceProxy getVideoInstance() {
            return this.mVideoInstance;
        }

        public boolean isSuccess() {
            return this.mSuccess;
        }

        public String getErrorMsg() {
            return this.mErrorMsg;
        }
    }
}
