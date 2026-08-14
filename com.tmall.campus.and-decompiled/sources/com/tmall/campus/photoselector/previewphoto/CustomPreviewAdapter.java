package com.tmall.campus.photoselector.previewphoto;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.integration.webp.decoder.WebpDrawable;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.ImageViewState;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.luck.picture.lib.adapter.PicturePreviewAdapter;
import com.luck.picture.lib.adapter.holder.BasePreviewHolder;
import com.luck.picture.lib.adapter.holder.PreviewVideoHolder;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.photoview.OnSingleFlingListener;
import com.luck.picture.lib.photoview.OnViewTapListener;
import com.luck.picture.lib.utils.ActivityCompatHelper;
import com.tmall.campus.photoselector.R$id;
import com.tmall.campus.photoselector.R$layout;
import com.tmall.campus.photoselector.previewphoto.CustomPreviewVideoHolder;

/* JADX INFO: loaded from: classes7.dex */
public class CustomPreviewAdapter extends PicturePreviewAdapter {
    public CustomPreviewVideoHolder.OnSeekBarStateListener seekBarStateListener;

    public static boolean isLongHorizontalImage(int i, int i2) {
        return i > 0 && i2 > 0 && i > i2 * 3;
    }

    public static boolean isLongVerticalImage(int i, int i2) {
        return i > 0 && i2 > 0 && i2 > i * 3;
    }

    @Override // com.luck.picture.lib.adapter.PicturePreviewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public BasePreviewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new CustomPreviewImageHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ps_custom_preview_image, viewGroup, false));
        }
        if (i == 2) {
            CustomPreviewVideoHolder customPreviewVideoHolder = new CustomPreviewVideoHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ps_custom_preview_video, viewGroup, false));
            customPreviewVideoHolder.setOnSeekBarStateListener(this.seekBarStateListener);
            return customPreviewVideoHolder;
        }
        return super.onCreateViewHolder(viewGroup, i);
    }

    public void setDetailShowing(boolean z, int i) {
        BasePreviewHolder currentHolder = getCurrentHolder(i);
        if (currentHolder instanceof CustomPreviewVideoHolder) {
            ((CustomPreviewVideoHolder) currentHolder).setProgressHidden(z);
        }
    }

    public void setOnSeekBarStateListener(CustomPreviewVideoHolder.OnSeekBarStateListener onSeekBarStateListener) {
        this.seekBarStateListener = onSeekBarStateListener;
    }

    @Override // com.luck.picture.lib.adapter.PicturePreviewAdapter
    public void setVideoPlayButtonUI(int i) {
        BasePreviewHolder currentHolder = getCurrentHolder(i);
        if (currentHolder instanceof PreviewVideoHolder) {
            PreviewVideoHolder previewVideoHolder = (PreviewVideoHolder) currentHolder;
            if (previewVideoHolder.isPlaying()) {
                return;
            }
            previewVideoHolder.ivPlayButton.setVisibility(0);
            return;
        }
        if (currentHolder instanceof CustomPreviewVideoHolder) {
            CustomPreviewVideoHolder customPreviewVideoHolder = (CustomPreviewVideoHolder) currentHolder;
            if (customPreviewVideoHolder.isPlaying()) {
                return;
            }
            customPreviewVideoHolder.ivPlayButton.setVisibility(0);
        }
    }

    @Override // com.luck.picture.lib.adapter.PicturePreviewAdapter
    public void startAutoVideoPlay(int i) {
        BasePreviewHolder currentHolder = getCurrentHolder(i);
        if (currentHolder instanceof PreviewVideoHolder) {
            ((PreviewVideoHolder) currentHolder).startPlay();
        } else if (currentHolder instanceof CustomPreviewVideoHolder) {
            ((CustomPreviewVideoHolder) currentHolder).startPlay();
        }
    }

    public static class CustomPreviewImageHolder extends BasePreviewHolder {
        public SubsamplingScaleImageView subsamplingScaleImageView;

        public CustomPreviewImageHolder(@NonNull View view) {
            super(view);
        }

        @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
        public void bindData(LocalMedia localMedia, int i) {
            super.bindData(localMedia, i);
            this.coverImageView.setOnSingleFlingListener(new OnSingleFlingListener() { // from class: com.tmall.campus.photoselector.previewphoto.CustomPreviewAdapter.CustomPreviewImageHolder.1
                @Override // com.luck.picture.lib.photoview.OnSingleFlingListener
                public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    if (Math.abs(motionEvent.getY() - motionEvent2.getY()) <= 100.0f || Math.abs(f2) <= ViewConfiguration.getMinimumFlingVelocity()) {
                        return false;
                    }
                    if (((BasePreviewHolder) CustomPreviewImageHolder.this).mPreviewEventListener == null) {
                        return true;
                    }
                    ((BasePreviewHolder) CustomPreviewImageHolder.this).mPreviewEventListener.onBackPressed();
                    return true;
                }
            });
        }

        @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
        public void findViews(View view) {
            this.subsamplingScaleImageView = (SubsamplingScaleImageView) view.findViewById(R$id.big_preview_image);
        }

        @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
        public void loadImage(LocalMedia localMedia, int i, int i2) {
            if (ActivityCompatHelper.assertValidRequest(this.itemView.getContext())) {
                Glide.with(this.itemView.getContext()).asDrawable().load(localMedia.getAvailablePath()).thumbnail(Glide.with(this.itemView.getContext()).load(localMedia.getCustomData())).into(new CustomTarget<Drawable>() { // from class: com.tmall.campus.photoselector.previewphoto.CustomPreviewAdapter.CustomPreviewImageHolder.2
                    @Override // com.bumptech.glide.request.target.Target
                    public void onLoadCleared(@Nullable Drawable drawable) {
                    }

                    @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                    public void onLoadFailed(@Nullable Drawable drawable) {
                    }

                    @Override // com.bumptech.glide.request.target.Target
                    public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                        onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                        if ((drawable instanceof GifDrawable) || (drawable instanceof WebpDrawable)) {
                            CustomPreviewImageHolder.this.subsamplingScaleImageView.setVisibility(8);
                            CustomPreviewImageHolder.this.coverImageView.setImageDrawable(drawable);
                            if (drawable instanceof Animatable) {
                                ((Animatable) drawable).start();
                                return;
                            }
                            return;
                        }
                        if (drawable instanceof BitmapDrawable) {
                            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                            if (CustomPreviewAdapter.isLongHorizontalImage(bitmap.getWidth(), bitmap.getHeight())) {
                                CustomPreviewImageHolder.this.subsamplingScaleImageView.setVisibility(0);
                                CustomPreviewImageHolder.this.subsamplingScaleImageView.setImage(ImageSource.cachedBitmap(bitmap));
                            } else {
                                if (CustomPreviewAdapter.isLongVerticalImage(bitmap.getWidth(), bitmap.getHeight())) {
                                    try {
                                        CustomPreviewImageHolder.this.subsamplingScaleImageView.setVisibility(0);
                                        CustomPreviewImageHolder.this.subsamplingScaleImageView.setImage(ImageSource.cachedBitmap(bitmap), new ImageViewState(Math.max(((BasePreviewHolder) CustomPreviewImageHolder.this).screenWidth / bitmap.getWidth(), ((BasePreviewHolder) CustomPreviewImageHolder.this).screenHeight / bitmap.getHeight()), new PointF(0.0f, 0.0f), 0));
                                        return;
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                        return;
                                    }
                                }
                                CustomPreviewImageHolder.this.subsamplingScaleImageView.setVisibility(8);
                                CustomPreviewImageHolder.this.coverImageView.setImageDrawable(drawable);
                            }
                        }
                    }
                });
            }
        }

        @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
        public void onClickBackPressed() {
            this.subsamplingScaleImageView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.photoselector.previewphoto.CustomPreviewAdapter.CustomPreviewImageHolder.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (((BasePreviewHolder) CustomPreviewImageHolder.this).mPreviewEventListener != null) {
                        ((BasePreviewHolder) CustomPreviewImageHolder.this).mPreviewEventListener.onBackPressed();
                    }
                }
            });
            this.coverImageView.setOnViewTapListener(new OnViewTapListener() { // from class: com.tmall.campus.photoselector.previewphoto.CustomPreviewAdapter.CustomPreviewImageHolder.4
                @Override // com.luck.picture.lib.photoview.OnViewTapListener
                public void onViewTap(View view, float f, float f2) {
                    if (((BasePreviewHolder) CustomPreviewImageHolder.this).mPreviewEventListener != null) {
                        ((BasePreviewHolder) CustomPreviewImageHolder.this).mPreviewEventListener.onBackPressed();
                    }
                }
            });
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.photoselector.previewphoto.CustomPreviewAdapter.CustomPreviewImageHolder.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (((BasePreviewHolder) CustomPreviewImageHolder.this).mPreviewEventListener != null) {
                        ((BasePreviewHolder) CustomPreviewImageHolder.this).mPreviewEventListener.onBackPressed();
                    }
                }
            });
        }

        @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
        public void onLongPressDownload(final LocalMedia localMedia) {
            this.subsamplingScaleImageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tmall.campus.photoselector.previewphoto.CustomPreviewAdapter.CustomPreviewImageHolder.6
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    if (((BasePreviewHolder) CustomPreviewImageHolder.this).mPreviewEventListener == null) {
                        return false;
                    }
                    ((BasePreviewHolder) CustomPreviewImageHolder.this).mPreviewEventListener.onLongPressDownload(localMedia);
                    return false;
                }
            });
            this.coverImageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tmall.campus.photoselector.previewphoto.CustomPreviewAdapter.CustomPreviewImageHolder.7
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    if (((BasePreviewHolder) CustomPreviewImageHolder.this).mPreviewEventListener == null) {
                        return false;
                    }
                    ((BasePreviewHolder) CustomPreviewImageHolder.this).mPreviewEventListener.onLongPressDownload(localMedia);
                    return false;
                }
            });
        }
    }
}
