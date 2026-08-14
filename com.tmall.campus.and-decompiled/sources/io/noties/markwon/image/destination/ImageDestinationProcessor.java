package io.noties.markwon.image.destination;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ImageDestinationProcessor {
    @NonNull
    public abstract String process(@NonNull String str);

    @NonNull
    public static ImageDestinationProcessor noOp() {
        return new NoOp();
    }

    public static class NoOp extends ImageDestinationProcessor {
        @Override // io.noties.markwon.image.destination.ImageDestinationProcessor
        @NonNull
        public String process(@NonNull String str) {
            return str;
        }

        private NoOp() {
        }
    }
}
