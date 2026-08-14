package com.tmall.campus.video;

import android.os.AsyncTask;
import com.tmall.campus.video.VideoController;

/* JADX INFO: loaded from: classes7.dex */
public class VideoCompress {

    public interface CompressListener {
        void onFail();

        void onProgress(float f);

        void onStart();

        void onSuccess();
    }

    public static VideoCompressTask compressVideoLow(String str, String str2, CompressListener compressListener) {
        VideoCompressTask videoCompressTask = new VideoCompressTask(compressListener, 3);
        videoCompressTask.execute(str, str2);
        return videoCompressTask;
    }

    public static class VideoCompressTask extends AsyncTask<String, Float, Boolean> {
        public final CompressListener mListener;
        public final int mQuality;

        public VideoCompressTask(CompressListener compressListener, int i) {
            this.mListener = compressListener;
            this.mQuality = i;
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            super.onPreExecute();
            CompressListener compressListener = this.mListener;
            if (compressListener != null) {
                compressListener.onStart();
            }
        }

        @Override // android.os.AsyncTask
        public Boolean doInBackground(String... strArr) {
            return Boolean.valueOf(VideoController.getInstance().convertVideo(strArr[0], strArr[1], this.mQuality, new VideoController.CompressProgressListener() { // from class: com.tmall.campus.video.VideoCompress$VideoCompressTask$$ExternalSyntheticLambda0
                @Override // com.tmall.campus.video.VideoController.CompressProgressListener
                public final void onProgress(float f) {
                    this.f$0.lambda$doInBackground$0(f);
                }
            }));
        }

        public final /* synthetic */ void lambda$doInBackground$0(float f) {
            publishProgress(Float.valueOf(f));
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(Float... fArr) {
            super.onProgressUpdate((Object[]) fArr);
            CompressListener compressListener = this.mListener;
            if (compressListener != null) {
                compressListener.onProgress(fArr[0].floatValue());
            }
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean bool) {
            super.onPostExecute(bool);
            if (this.mListener != null) {
                if (bool.booleanValue()) {
                    this.mListener.onSuccess();
                } else {
                    this.mListener.onFail();
                }
            }
        }
    }
}
