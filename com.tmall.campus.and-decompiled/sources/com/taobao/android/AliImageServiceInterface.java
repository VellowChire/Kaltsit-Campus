package com.taobao.android;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public interface AliImageServiceInterface {
    AliImageInterface getAliImageInterface(Context context);

    <T extends View & AliUrlImageViewInterface> T newUrlImageView(Context context);
}
