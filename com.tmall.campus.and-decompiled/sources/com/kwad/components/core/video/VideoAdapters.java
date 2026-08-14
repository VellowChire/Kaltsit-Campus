package com.kwad.components.core.video;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoAdapters {

    public enum AdaptType {
        PORTRAIT_VERTICAL,
        PORTRAIT_HORIZONTAL,
        LANDSCAPE_VERTICAL,
        LANDSCAPE_HORIZONTAL
    }

    /* JADX INFO: renamed from: com.kwad.components.core.video.VideoAdapters$a */
    public static abstract class AbstractC13991a implements InterfaceC14002c {
        /* JADX INFO: renamed from: a */
        public abstract void mo64791a(@NonNull AdaptType adaptType, @NonNull ViewGroup.LayoutParams layoutParams, @NonNull C13994d c13994d, @NonNull C13994d c13994d2);

        @Override // com.kwad.components.core.video.InterfaceC14002c
        /* JADX INFO: renamed from: a */
        public final void mo64790a(final View view, View view2, int i, int i2) {
            AdaptType adaptType;
            if (!m64789b(view, view2, i, i2)) {
                C14994c.m68247d("AbstractVideoViewAdapter", "adaptVideo checkArguments invalid");
                return;
            }
            C13994d c13994d = new C13994d(view2.getWidth(), view2.getHeight());
            C13994d c13994d2 = new C13994d(i, i2);
            boolean z = c13994d2.getRatio() >= 1.0f;
            boolean z2 = c13994d.getRatio() >= 1.0f;
            if (z2 && z) {
                adaptType = AdaptType.PORTRAIT_VERTICAL;
            } else if (z2) {
                adaptType = AdaptType.PORTRAIT_HORIZONTAL;
            } else if (z) {
                adaptType = AdaptType.LANDSCAPE_VERTICAL;
            } else {
                adaptType = AdaptType.LANDSCAPE_HORIZONTAL;
            }
            final ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            mo64791a(adaptType, layoutParams, c13994d, c13994d2);
            if (m64788F(view)) {
                view.post(new Runnable() { // from class: com.kwad.components.core.video.VideoAdapters.a.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        view.setLayoutParams(layoutParams);
                    }
                });
            } else {
                view.setLayoutParams(layoutParams);
            }
        }

        /* JADX INFO: renamed from: F */
        private static boolean m64788F(View view) {
            return view.isInLayout() || view.isLayoutRequested();
        }

        /* JADX INFO: renamed from: b */
        private static boolean m64789b(View view, View view2, int i, int i2) {
            if (view == null || i == 0 || i2 == 0 || view2 == null) {
                return false;
            }
            return (view2.getWidth() == 0 || view2.getHeight() == 0) ? false : true;
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.video.VideoAdapters$c */
    public static class C13993c extends AbstractC13991a {
        @Override // com.kwad.components.core.video.VideoAdapters.AbstractC13991a
        /* JADX INFO: renamed from: a */
        public final void mo64791a(@NonNull AdaptType adaptType, @NonNull ViewGroup.LayoutParams layoutParams, @NonNull C13994d c13994d, @NonNull C13994d c13994d2) {
            float fM64792xN;
            float fM64793xO;
            float fM64794xP = c13994d.m64794xP();
            float fM64794xP2 = c13994d2.m64794xP();
            int i = C139901.anJ[adaptType.ordinal()];
            if (i == 1 || i == 2) {
                if (fM64794xP >= fM64794xP2) {
                    fM64793xO = c13994d.m64793xO();
                    fM64792xN = fM64793xO * fM64794xP2;
                } else {
                    fM64792xN = c13994d.m64792xN();
                    fM64793xO = fM64792xN / fM64794xP2;
                }
            } else if (i == 3 || i == 4) {
                fM64792xN = c13994d.m64793xO();
                fM64793xO = fM64792xN / fM64794xP2;
            } else {
                fM64792xN = 0.0f;
                fM64793xO = -2.1474836E9f;
            }
            if (fM64793xO == -2.1474836E9f || fM64792xN == -2.1474836E9f) {
                return;
            }
            if (c13994d2.getHeight() > c13994d2.getWidth()) {
                layoutParams.width = (int) fM64793xO;
                layoutParams.height = (int) fM64792xN;
            } else {
                layoutParams.height = (int) fM64793xO;
                layoutParams.width = (int) fM64792xN;
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.video.VideoAdapters$1 */
    public static /* synthetic */ class C139901 {
        static final /* synthetic */ int[] anJ;

        static {
            int[] iArr = new int[AdaptType.values().length];
            anJ = iArr;
            try {
                iArr[AdaptType.PORTRAIT_VERTICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                anJ[AdaptType.LANDSCAPE_HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                anJ[AdaptType.PORTRAIT_HORIZONTAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                anJ[AdaptType.LANDSCAPE_VERTICAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.video.VideoAdapters$b */
    public static class C13992b extends AbstractC13991a {
        private float anM = 0.8f;
        private float anN = 0.9375f;
        private float anO = 1.1046f;

        @Override // com.kwad.components.core.video.VideoAdapters.AbstractC13991a
        /* JADX INFO: renamed from: a */
        public final void mo64791a(@NonNull AdaptType adaptType, @NonNull ViewGroup.LayoutParams layoutParams, @NonNull C13994d c13994d, @NonNull C13994d c13994d2) {
            float fM64793xO;
            float f;
            float fM64794xP = c13994d.m64794xP();
            float fM64794xP2 = c13994d2.m64794xP();
            float fM64793xO2 = c13994d.m64793xO();
            float fM64792xN = c13994d.m64792xN();
            C14994c.m68247d("FullHeightAdapter", "onAdaptVideo containerSize: " + fM64792xN + ", " + fM64793xO2);
            int i = C139901.anJ[adaptType.ordinal()];
            if (i == 1 || i == 2) {
                if (fM64794xP > fM64794xP2) {
                    float fM64792xN2 = c13994d.m64792xN();
                    float f2 = fM64792xN2 / fM64794xP2;
                    float f3 = fM64793xO2 / f2;
                    float f4 = this.anM;
                    if (f3 >= f4) {
                        f = fM64792xN2;
                        fM64793xO = f2;
                    } else {
                        fM64793xO = fM64793xO2 / f4;
                        f = fM64793xO * fM64794xP2;
                    }
                } else {
                    fM64793xO = c13994d.m64793xO();
                    f = fM64794xP2 * fM64793xO;
                    float f5 = fM64792xN / f;
                    float f6 = this.anN;
                    if (f5 < f6) {
                        f = fM64792xN / f6;
                        fM64793xO = f / fM64794xP2;
                    }
                }
            } else if (i == 3 || i == 4) {
                f = fM64793xO2 * this.anO;
                fM64793xO = f / fM64794xP2;
            } else {
                fM64793xO = -2.1474836E9f;
                f = -2.1474836E9f;
            }
            C14994c.m68247d("FullHeightAdapter", "onAdaptVideo result: " + f + ", " + fM64793xO);
            if (f == -2.1474836E9f || fM64793xO == -2.1474836E9f) {
                return;
            }
            if (c13994d2.getHeight() >= c13994d2.getWidth()) {
                layoutParams.width = (int) fM64793xO;
                layoutParams.height = (int) f;
            } else {
                layoutParams.height = (int) fM64793xO;
                layoutParams.width = (int) f;
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.video.VideoAdapters$d */
    public static class C13994d {
        float anP;
        float height;
        float width;

        public C13994d(float f, float f2) {
            this.anP = -1.0f;
            this.width = f;
            this.height = f2;
            if (f <= 0.0f || f2 <= 0.0f) {
                return;
            }
            this.anP = f2 / f;
        }

        private boolean isValid() {
            return this.width > 0.0f && this.height > 0.0f;
        }

        public final float getWidth() {
            return this.width;
        }

        public final float getHeight() {
            return this.height;
        }

        public final float getRatio() {
            return this.anP;
        }

        /* JADX INFO: renamed from: xN */
        public final float m64792xN() {
            if (isValid()) {
                return Math.max(this.width, this.height);
            }
            return -1.0f;
        }

        /* JADX INFO: renamed from: xO */
        public final float m64793xO() {
            if (isValid()) {
                return Math.min(this.width, this.height);
            }
            return -1.0f;
        }

        /* JADX INFO: renamed from: xP */
        public final float m64794xP() {
            if (!isValid()) {
                return -1.0f;
            }
            float f = this.height;
            float f2 = this.width;
            return f > f2 ? f / f2 : f2 / f;
        }

        public final String toString() {
            return "ViewSize{width=" + this.width + ", height=" + this.height + ", ratio=" + this.anP + DinamicTokenizer.TokenRBR;
        }
    }
}
