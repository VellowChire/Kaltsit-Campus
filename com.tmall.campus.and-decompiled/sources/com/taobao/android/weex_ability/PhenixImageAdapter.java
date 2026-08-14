package com.taobao.android.weex_ability;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.LruCache;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.taobao.android.weex_framework.adapter.IMUSImageAdapter;
import com.taobao.android.weex_framework.adapter.MUSImageQuality;
import com.taobao.android.weex_framework.util.RunnableEx;
import com.taobao.phenix.animate.AnimatedImageDrawable;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.intf.PhenixCreator;
import com.taobao.phenix.intf.PhenixTicket;
import com.taobao.phenix.intf.event.FailPhenixEvent;
import com.taobao.phenix.intf.event.IPhenixListener;
import com.taobao.phenix.intf.event.SuccPhenixEvent;
import com.taobao.tao.image.ImageStrategyConfig;
import com.taobao.tao.util.ImageStrategyDecider;
import com.taobao.tao.util.TaobaoImageUrlStrategy;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes6.dex */
public class PhenixImageAdapter implements IMUSImageAdapter {
    private static final String BASE_64 = "base64,";
    private static final String BASE_64_PREFIX = "data:image/";
    private static final int BIZ_ID = 8900;

    /* JADX INFO: renamed from: H */
    private static final Handler f71270H = new Handler(Looper.getMainLooper());
    private static final String KEY_BIZ_ID = "bundle_biz_code";
    private LruCache<String, SoftReference<Drawable>> drawableCache = new LruCache<>(50);

    @Nullable
    private ImageStrategyConfig highConfig;
    private ImageStrategyConfig lowConfig;
    private ImageStrategyConfig normalConfig;

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap base64ToBitmap(String str) {
        byte[] bArrDecode = Base64.decode(str, 0);
        return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
    }

    @Override // com.taobao.android.weex_framework.adapter.IMUSImageAdapter
    public void onLoadImage(Context context, String str, IMUSImageAdapter.ImageTarget imageTarget, MUSImageQuality mUSImageQuality) {
        String str2;
        Drawable drawable;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String string = mUSImageQuality == null ? "auto" : mUSImageQuality.toString();
        if (imageTarget == null) {
            str2 = "";
        } else {
            str2 = "w" + imageTarget.getWidth() + IAdInterListener.AdReqParam.HEIGHT + imageTarget.getHeight();
        }
        String str3 = str + "q" + string + str2;
        SoftReference<Drawable> softReference = this.drawableCache.get(str3);
        if (softReference != null) {
            drawable = softReference.get();
            if (drawable == null) {
                this.drawableCache.remove(str3);
            }
        } else {
            drawable = null;
        }
        if (drawable == null) {
            AsyncTask.THREAD_POOL_EXECUTOR.execute(new Task(str, imageTarget, mUSImageQuality, str3));
        } else {
            imageTarget.setImage(drawable);
        }
    }

    private ImageStrategyConfig getConfig(MUSImageQuality mUSImageQuality) {
        if (mUSImageQuality == null || mUSImageQuality == MUSImageQuality.HIGH || mUSImageQuality == MUSImageQuality.AUTO) {
            if (this.highConfig == null) {
                this.highConfig = buildConfig(TaobaoImageUrlStrategy.ImageQuality.q90);
            }
            return this.highConfig;
        }
        if (mUSImageQuality == MUSImageQuality.NORMAL) {
            if (this.normalConfig == null) {
                this.normalConfig = buildConfig(TaobaoImageUrlStrategy.ImageQuality.q75);
            }
            return this.normalConfig;
        }
        if (this.lowConfig == null) {
            this.lowConfig = buildConfig(TaobaoImageUrlStrategy.ImageQuality.q50);
        }
        return this.lowConfig;
    }

    private ImageStrategyConfig buildConfig(@NonNull TaobaoImageUrlStrategy.ImageQuality imageQuality) {
        ImageStrategyConfig.Builder builderNewBuilderWithName = ImageStrategyConfig.newBuilderWithName("muise", BIZ_ID);
        builderNewBuilderWithName.setFinalImageQuality(imageQuality);
        return builderNewBuilderWithName.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String decideUrl(int i, int i2, String str, MUSImageQuality mUSImageQuality) {
        ImageStrategyConfig config;
        return (mUSImageQuality == MUSImageQuality.ORIGINAL || (config = getConfig(mUSImageQuality)) == null) ? str : ImageStrategyDecider.decideUrl(str, Integer.valueOf(i), Integer.valueOf(i2), config);
    }

    @Override // com.taobao.android.weex_framework.adapter.IMUSImageAdapter
    public void onReleaseImage(Drawable drawable, IMUSImageAdapter.ImageTarget imageTarget) {
        if (drawable instanceof AnimatedImageDrawable) {
            ((AnimatedImageDrawable) drawable).stop();
        }
    }

    @Override // com.taobao.android.weex_framework.adapter.IMUSImageAdapter
    public void onCancelImage(String str, IMUSImageAdapter.ImageTarget imageTarget) {
        if (imageTarget.getTag() instanceof Task) {
            ((Task) imageTarget.getTag()).cancel();
        }
        imageTarget.setTag(null);
    }

    public final class Task extends RunnableEx {
        private volatile boolean cancelled;
        private final String key;
        private MUSImageQuality quality;
        private volatile IMUSImageAdapter.ImageTarget target;
        private volatile PhenixTicket ticket;
        private String url;

        private Task(String str, IMUSImageAdapter.ImageTarget imageTarget, MUSImageQuality mUSImageQuality, String str2) {
            this.url = str;
            this.target = imageTarget;
            this.quality = mUSImageQuality;
            this.key = str2;
            imageTarget.setTag(this);
        }

        private void loadBase64() {
            int iIndexOf = this.url.indexOf(PhenixImageAdapter.BASE_64);
            if (iIndexOf < 0) {
                return;
            }
            final Bitmap bitmapBase64ToBitmap = PhenixImageAdapter.base64ToBitmap(this.url.substring(iIndexOf + 7));
            if (this.cancelled) {
                return;
            }
            PhenixImageAdapter.f71270H.post(new RunnableEx() { // from class: com.taobao.android.weex_ability.PhenixImageAdapter.Task.1
                @Override // com.taobao.android.weex_framework.util.RunnableEx
                public void safeRun() {
                    IMUSImageAdapter.ImageTarget imageTarget = Task.this.target;
                    if (imageTarget == null || Task.this.cancelled || Task.this.target.getTag() != Task.this) {
                        return;
                    }
                    imageTarget.setImage(new BitmapDrawable(bitmapBase64ToBitmap));
                }
            });
        }

        private void loadNetworkPic() {
            IMUSImageAdapter.ImageTarget imageTarget = this.target;
            if (this.cancelled || imageTarget == null) {
                return;
            }
            PhenixCreator phenixCreatorFailListener = Phenix.instance().load((imageTarget.getWidth() <= 0 || imageTarget.getHeight() <= 0) ? this.url : PhenixImageAdapter.this.decideUrl(imageTarget.getWidth(), imageTarget.getHeight(), this.url, this.quality)).releasableDrawable(true).scaleFromLarge(true).addLoaderExtra(PhenixImageAdapter.KEY_BIZ_ID, String.valueOf(PhenixImageAdapter.BIZ_ID)).preloadWithSmall(false).succListener(new IPhenixListener<SuccPhenixEvent>() { // from class: com.taobao.android.weex_ability.PhenixImageAdapter.Task.3
                @Override // com.taobao.phenix.intf.event.IPhenixListener
                public boolean onHappen(final SuccPhenixEvent succPhenixEvent) {
                    PhenixImageAdapter.f71270H.post(new RunnableEx() { // from class: com.taobao.android.weex_ability.PhenixImageAdapter.Task.3.1
                        @Override // com.taobao.android.weex_framework.util.RunnableEx
                        public void safeRun() {
                            IMUSImageAdapter.ImageTarget imageTarget2;
                            if (Task.this.cancelled || (imageTarget2 = Task.this.target) == null || imageTarget2.getTag() != Task.this) {
                                return;
                            }
                            if (!(succPhenixEvent.getDrawable() instanceof AnimatedImageDrawable)) {
                                PhenixImageAdapter.this.drawableCache.put(Task.this.key, new SoftReference(succPhenixEvent.getDrawable()));
                            }
                            imageTarget2.setImage(succPhenixEvent.getDrawable());
                            if (succPhenixEvent.getDrawable() instanceof AnimatedImageDrawable) {
                                ((AnimatedImageDrawable) succPhenixEvent.getDrawable()).start();
                            }
                        }
                    });
                    return true;
                }
            }).failListener(new IPhenixListener<FailPhenixEvent>() { // from class: com.taobao.android.weex_ability.PhenixImageAdapter.Task.2
                @Override // com.taobao.phenix.intf.event.IPhenixListener
                public boolean onHappen(FailPhenixEvent failPhenixEvent) {
                    PhenixImageAdapter.f71270H.post(new RunnableEx() { // from class: com.taobao.android.weex_ability.PhenixImageAdapter.Task.2.1
                        @Override // com.taobao.android.weex_framework.util.RunnableEx
                        public void safeRun() throws Exception {
                            IMUSImageAdapter.ImageTarget imageTarget2;
                            if (Task.this.cancelled || (imageTarget2 = Task.this.target) == null || imageTarget2.getTag() != Task.this) {
                                return;
                            }
                            imageTarget2.loadImageFail();
                        }
                    });
                    return true;
                }
            });
            if (imageTarget.getWidth() > 0 && imageTarget.getHeight() > 0) {
                phenixCreatorFailListener.limitSize(null, imageTarget.getWidth(), imageTarget.getHeight());
            }
            this.ticket = phenixCreatorFailListener.fetch();
        }

        @Override // com.taobao.android.weex_framework.util.RunnableEx
        public void safeRun() {
            if (this.cancelled || this.target == null) {
                return;
            }
            if (this.url.startsWith(PhenixImageAdapter.BASE_64_PREFIX)) {
                loadBase64();
            } else {
                loadNetworkPic();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @MainThread
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            if (this.ticket != null) {
                this.ticket.cancel();
                this.ticket = null;
            }
            this.target = null;
        }
    }
}
