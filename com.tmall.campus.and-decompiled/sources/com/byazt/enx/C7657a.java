package com.byazt.enx;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import com.byazt.eyk.C7723a;
import com.byazt.p403ha.AbstractAsyncTaskC8096a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;

/* JADX INFO: renamed from: com.byazt.enx.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1345, 63})
public final class C7657a {

    /* JADX INFO: renamed from: com.byazt.enx.a$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        void mo33238vf(Bitmap bitmap);
    }

    /* JADX INFO: renamed from: vf */
    public static void m33237vf(long j, String str, a aVar) {
        new vf(aVar, j).m36354vf((Object[]) new String[]{str});
    }

    /* JADX INFO: renamed from: com.byazt.enx.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1345, 108})
    public static class vf extends AbstractAsyncTaskC8096a<String, Integer, Bitmap> {

        /* JADX INFO: renamed from: a */
        public long f32641a;

        /* JADX INFO: renamed from: vf */
        public a f32642vf;

        public vf(a aVar, long j) {
            this.f32642vf = aVar;
            this.f32641a = j;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(String... strArr) {
            Bitmap frameAtTime = null;
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                String str = strArr[0];
                if (str.startsWith("http")) {
                    mediaMetadataRetriever.setDataSource(str, new HashMap());
                } else {
                    mediaMetadataRetriever.setDataSource(str);
                }
                frameAtTime = mediaMetadataRetriever.getFrameAtTime(this.f32641a * 1000, 3);
                mediaMetadataRetriever.release();
                return frameAtTime;
            } catch (Throwable th) {
                C7723a.m33726t("MediaUtils", "MediaUtils doInBackground : ", th);
                return frameAtTime;
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            super.onPostExecute(bitmap);
            a aVar = this.f32642vf;
            if (aVar != null) {
                aVar.mo33238vf(bitmap);
            }
        }
    }
}
