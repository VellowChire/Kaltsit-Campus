package com.luck.picture.lib.interfaces;

import android.content.Context;
import androidx.annotation.Nullable;
import com.luck.picture.lib.config.SelectorConfig;
import com.luck.picture.lib.entity.LocalMedia;

/* JADX INFO: loaded from: classes5.dex */
public interface OnSelectLimitTipsListener {
    boolean onSelectLimitTips(Context context, @Nullable LocalMedia localMedia, SelectorConfig selectorConfig, int i);
}
