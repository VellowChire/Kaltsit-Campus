package com.taobao.android;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.taobao.phenix.bitmap.BitmapProcessor;

/* JADX INFO: loaded from: classes6.dex */
class AliBitmapProcessorAdapter implements BitmapProcessor {
    private final AliBitmapProcessor mAliBitmapProcessor;

    public AliBitmapProcessorAdapter(AliBitmapProcessor aliBitmapProcessor) {
        this.mAliBitmapProcessor = aliBitmapProcessor;
    }

    @Override // com.taobao.phenix.bitmap.BitmapProcessor
    public String getId() {
        return this.mAliBitmapProcessor.getId();
    }

    @Override // com.taobao.phenix.bitmap.BitmapProcessor
    public Bitmap process(@NonNull String uri, @NonNull BitmapProcessor.BitmapSupplier bitmapSupplier, @NonNull Bitmap source) {
        return this.mAliBitmapProcessor.process(uri, new BitmapSupplierAdapter(bitmapSupplier), source);
    }
}
