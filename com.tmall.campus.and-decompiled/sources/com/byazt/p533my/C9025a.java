package com.byazt.p533my;

import android.annotation.TargetApi;
import android.os.AsyncTask;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.my.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1396, 63})
public class C9025a {

    /* JADX INFO: renamed from: vf */
    public static final vf f40146vf = new a();

    /* JADX INFO: renamed from: com.byazt.my.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1396, 108})
    public static class vf {
        private vf() {
        }

        /* JADX INFO: renamed from: vf */
        public <T> void mo42344vf(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
            try {
                asyncTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, tArr);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.my.a$a */
    @TargetApi(11)
    @InterfaceC10114vf(m49241vf = {0, 1, 1396, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_OPENED_TIME})
    public static class a extends vf {
        private a() {
            super();
        }

        @Override // com.byazt.p533my.C9025a.vf
        /* JADX INFO: renamed from: vf */
        public <T> void mo42344vf(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
            try {
                asyncTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, tArr);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static <T> void m42343vf(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
        f40146vf.mo42344vf(asyncTask, tArr);
    }
}
