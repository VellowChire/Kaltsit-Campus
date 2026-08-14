package com.taobao.monitor.impl.trace;

import android.app.Activity;
import android.os.Bundle;
import android.os.Message;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.monitor.common.BundleMap;
import com.taobao.monitor.impl.common.ThreadSwitcher;
import com.taobao.monitor.logger.DataLoggerUtils;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ActivityLifeCycleDispatcher extends AbsDispatcher<IActivityLifeCycle> implements ThreadSwitcher.ThreadConversion {

    public interface IActivityLifeCycle {
        void onActivityCreated(Activity activity, Map<String, Object> map, long j);

        void onActivityDestroyed(Activity activity, long j);

        void onActivityPaused(Activity activity, long j);

        void onActivityResumed(Activity activity, long j);

        void onActivityStarted(Activity activity, long j);

        void onActivityStopped(Activity activity, long j);
    }

    public ActivityLifeCycleDispatcher() {
        ThreadSwitcher.instance().setConversion(this);
    }

    public void onActivityCreated(Activity activity, Map<String, Object> map, long j) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 130;
        messageObtain.obj = activity;
        Bundle bundleObtainBundle = ThreadSwitcher.instance().obtainBundle();
        bundleObtainBundle.putSerializable("params", new BundleMap(map));
        bundleObtainBundle.putLong("time", j);
        messageObtain.setData(bundleObtainBundle);
        ThreadSwitcher.instance().sendMessage(messageObtain);
    }

    public void onActivityStarted(Activity activity, long j) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 131;
        messageObtain.obj = activity;
        Bundle bundleObtainBundle = ThreadSwitcher.instance().obtainBundle();
        bundleObtainBundle.putLong("time", j);
        messageObtain.setData(bundleObtainBundle);
        ThreadSwitcher.instance().sendMessage(messageObtain);
    }

    public void onActivityResumed(Activity activity, long j) {
        Message messageObtain = Message.obtain();
        messageObtain.what = MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA;
        messageObtain.obj = activity;
        Bundle bundleObtainBundle = ThreadSwitcher.instance().obtainBundle();
        bundleObtainBundle.putLong("time", j);
        messageObtain.setData(bundleObtainBundle);
        ThreadSwitcher.instance().sendMessage(messageObtain);
    }

    public void onActivityPaused(Activity activity, long j) {
        Message messageObtain = Message.obtain();
        messageObtain.what = MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START;
        messageObtain.obj = activity;
        Bundle bundleObtainBundle = ThreadSwitcher.instance().obtainBundle();
        bundleObtainBundle.putLong("time", j);
        messageObtain.setData(bundleObtainBundle);
        ThreadSwitcher.instance().sendMessage(messageObtain);
    }

    public void onActivityStopped(Activity activity, long j) {
        Message messageObtain = Message.obtain();
        messageObtain.what = MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS;
        messageObtain.obj = activity;
        Bundle bundleObtainBundle = ThreadSwitcher.instance().obtainBundle();
        bundleObtainBundle.putLong("time", j);
        messageObtain.setData(bundleObtainBundle);
        ThreadSwitcher.instance().sendMessage(messageObtain);
    }

    public void onActivityDestroyed(Activity activity, long j) {
        Message messageObtain = Message.obtain();
        messageObtain.what = MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET;
        messageObtain.obj = activity;
        Bundle bundleObtainBundle = ThreadSwitcher.instance().obtainBundle();
        bundleObtainBundle.putLong("time", j);
        messageObtain.setData(bundleObtainBundle);
        ThreadSwitcher.instance().sendMessage(messageObtain);
    }

    @Override // com.taobao.monitor.impl.common.ThreadSwitcher.ThreadConversion
    public int[] whats() {
        return new int[]{130, 131, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START, MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET};
    }

    @Override // com.taobao.monitor.impl.common.ThreadSwitcher.ThreadConversion
    public void onThreadChanged(int i, Message message) {
        try {
            Bundle data = message.getData();
            switch (i) {
                case 130:
                    Iterator it = this.listeners.iterator();
                    while (it.hasNext()) {
                        ((IActivityLifeCycle) it.next()).onActivityCreated((Activity) message.obj, ((BundleMap) data.getSerializable("params")).getData(), data.getLong("time"));
                    }
                    break;
                case 131:
                    Iterator it2 = this.listeners.iterator();
                    while (it2.hasNext()) {
                        ((IActivityLifeCycle) it2.next()).onActivityStarted((Activity) message.obj, data.getLong("time"));
                    }
                    break;
                case MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA /* 132 */:
                    Iterator it3 = this.listeners.iterator();
                    while (it3.hasNext()) {
                        ((IActivityLifeCycle) it3.next()).onActivityResumed((Activity) message.obj, data.getLong("time"));
                    }
                    break;
                case MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START /* 133 */:
                    Iterator it4 = this.listeners.iterator();
                    while (it4.hasNext()) {
                        ((IActivityLifeCycle) it4.next()).onActivityPaused((Activity) message.obj, data.getLong("time"));
                    }
                    break;
                case MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS /* 134 */:
                    Iterator it5 = this.listeners.iterator();
                    while (it5.hasNext()) {
                        ((IActivityLifeCycle) it5.next()).onActivityStopped((Activity) message.obj, data.getLong("time"));
                    }
                    break;
                case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET /* 135 */:
                    Iterator it6 = this.listeners.iterator();
                    while (it6.hasNext()) {
                        ((IActivityLifeCycle) it6.next()).onActivityDestroyed((Activity) message.obj, data.getLong("time"));
                    }
                    break;
            }
        } catch (Exception e) {
            DataLoggerUtils.log("ActivityLifeCycleDispatcher", e);
        }
    }
}
