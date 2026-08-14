package com.byazt.p823zt;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.byazt.p395gq.C8046dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.component.sdk.annotation.RequiresApi;

/* JADX INFO: renamed from: com.byazt.zt.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_IS_AUDIO_EFFECT_ENABLED, 63})
public class C11192a {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007e A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0083 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0088 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008d A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.renderscript.BaseObj] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.renderscript.BaseObj, android.renderscript.ScriptIntrinsicBlur] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.renderscript.Allocation] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [android.renderscript.Allocation] */
    @RequiresApi(api = 17)
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m54927vf(Context context, Bitmap bitmap, int i) {
        RenderScript renderScriptCreate;
        Allocation allocationCreateFromBitmap;
        ?? Create;
        ?? CreateFromBitmap;
        try {
            C8046dt.m36050vf();
            if (bitmap != null && !bitmap.isRecycled()) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.round(bitmap.getWidth() * 0.2f), Math.round(bitmap.getHeight() * 0.2f), false);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap);
                renderScriptCreate = RenderScript.create(context);
                if (renderScriptCreate == null) {
                    if (renderScriptCreate != null) {
                        renderScriptCreate.destroy();
                    }
                    return null;
                }
                try {
                    Create = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                    try {
                        allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateScaledBitmap);
                        try {
                            CreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
                            try {
                                Create.setRadius(i);
                                Create.setInput(allocationCreateFromBitmap);
                                Create.forEach(CreateFromBitmap);
                                CreateFromBitmap.copyTo(bitmapCreateBitmap);
                                if (allocationCreateFromBitmap != null) {
                                    allocationCreateFromBitmap.destroy();
                                }
                                CreateFromBitmap.destroy();
                                Create.destroy();
                                renderScriptCreate.destroy();
                                return bitmapCreateBitmap;
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    C8826qa.m41139vf(th);
                                    return null;
                                } finally {
                                    if (allocationCreateFromBitmap != null) {
                                        allocationCreateFromBitmap.destroy();
                                    }
                                    if (CreateFromBitmap != 0) {
                                        CreateFromBitmap.destroy();
                                    }
                                    if (Create != 0) {
                                        Create.destroy();
                                    }
                                    if (renderScriptCreate != null) {
                                        renderScriptCreate.destroy();
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            CreateFromBitmap = 0;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        allocationCreateFromBitmap = null;
                        CreateFromBitmap = 0;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    allocationCreateFromBitmap = null;
                    Create = allocationCreateFromBitmap;
                    CreateFromBitmap = Create;
                    C8826qa.m41139vf(th);
                    return null;
                }
            }
            return null;
        } catch (Throwable th5) {
            th = th5;
            renderScriptCreate = null;
            allocationCreateFromBitmap = null;
        }
    }
}
