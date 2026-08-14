package com.taobao.android;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes6.dex */
public interface AliImageCreatorInterface {
    AliImageCreatorInterface error(int errorResId);

    AliImageCreatorInterface error(Drawable errorDrawable);

    AliImageCreatorInterface failListener(AliImageListener<AliImageFailEvent> listener);

    AliImageTicketInterface fetch();

    AliImageTicketInterface into(ImageView view);

    AliImageTicketInterface into(ImageView view, float scaleRatio);

    AliImageTicketInterface into(ImageView view, int defaultMaxWidth, int defaultMaxHeight);

    AliImageCreatorInterface placeholder(int placeholderResId);

    AliImageCreatorInterface placeholder(Drawable placeholderDrawable);

    AliImageCreatorInterface succListener(AliImageListener<AliImageSuccEvent> listener);
}
