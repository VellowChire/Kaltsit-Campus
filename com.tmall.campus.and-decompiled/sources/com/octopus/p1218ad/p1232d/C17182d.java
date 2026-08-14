package com.octopus.p1218ad.p1232d;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.octopus.p1218ad.utils.ThreadUtils;

/* JADX INFO: renamed from: com.octopus.ad.d.d */
/* JADX INFO: compiled from: BlurUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17182d {

    /* JADX INFO: renamed from: com.octopus.ad.d.d$a */
    /* JADX INFO: compiled from: BlurUtil.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo74516a(Bitmap bitmap);
    }

    /* JADX INFO: renamed from: a */
    public static void m74515a(final Context context, final Bitmap bitmap, final a aVar) {
        ThreadUtils.runOnThreadPool(new Runnable() { // from class: com.octopus.ad.d.d.1
            /* JADX WARN: Removed duplicated region for block: B:32:0x0079 A[Catch: Exception -> 0x0048, TRY_ENTER, TryCatch #10 {Exception -> 0x0048, blocks: (B:10:0x0044, B:14:0x004c, B:15:0x004f, B:32:0x0079, B:34:0x007e, B:36:0x0083, B:38:0x0088, B:44:0x0095, B:46:0x009a, B:48:0x009f, B:50:0x00a4), top: B:72:0x0005 }] */
            /* JADX WARN: Removed duplicated region for block: B:34:0x007e A[Catch: Exception -> 0x0048, TryCatch #10 {Exception -> 0x0048, blocks: (B:10:0x0044, B:14:0x004c, B:15:0x004f, B:32:0x0079, B:34:0x007e, B:36:0x0083, B:38:0x0088, B:44:0x0095, B:46:0x009a, B:48:0x009f, B:50:0x00a4), top: B:72:0x0005 }] */
            /* JADX WARN: Removed duplicated region for block: B:36:0x0083 A[Catch: Exception -> 0x0048, TryCatch #10 {Exception -> 0x0048, blocks: (B:10:0x0044, B:14:0x004c, B:15:0x004f, B:32:0x0079, B:34:0x007e, B:36:0x0083, B:38:0x0088, B:44:0x0095, B:46:0x009a, B:48:0x009f, B:50:0x00a4), top: B:72:0x0005 }] */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0088 A[Catch: Exception -> 0x0048, TRY_LEAVE, TryCatch #10 {Exception -> 0x0048, blocks: (B:10:0x0044, B:14:0x004c, B:15:0x004f, B:32:0x0079, B:34:0x007e, B:36:0x0083, B:38:0x0088, B:44:0x0095, B:46:0x009a, B:48:0x009f, B:50:0x00a4), top: B:72:0x0005 }] */
            /* JADX WARN: Removed duplicated region for block: B:44:0x0095 A[Catch: Exception -> 0x0048, TRY_ENTER, TryCatch #10 {Exception -> 0x0048, blocks: (B:10:0x0044, B:14:0x004c, B:15:0x004f, B:32:0x0079, B:34:0x007e, B:36:0x0083, B:38:0x0088, B:44:0x0095, B:46:0x009a, B:48:0x009f, B:50:0x00a4), top: B:72:0x0005 }] */
            /* JADX WARN: Removed duplicated region for block: B:46:0x009a A[Catch: Exception -> 0x0048, TryCatch #10 {Exception -> 0x0048, blocks: (B:10:0x0044, B:14:0x004c, B:15:0x004f, B:32:0x0079, B:34:0x007e, B:36:0x0083, B:38:0x0088, B:44:0x0095, B:46:0x009a, B:48:0x009f, B:50:0x00a4), top: B:72:0x0005 }] */
            /* JADX WARN: Removed duplicated region for block: B:48:0x009f A[Catch: Exception -> 0x0048, TryCatch #10 {Exception -> 0x0048, blocks: (B:10:0x0044, B:14:0x004c, B:15:0x004f, B:32:0x0079, B:34:0x007e, B:36:0x0083, B:38:0x0088, B:44:0x0095, B:46:0x009a, B:48:0x009f, B:50:0x00a4), top: B:72:0x0005 }] */
            /* JADX WARN: Removed duplicated region for block: B:50:0x00a4 A[Catch: Exception -> 0x0048, TRY_LEAVE, TryCatch #10 {Exception -> 0x0048, blocks: (B:10:0x0044, B:14:0x004c, B:15:0x004f, B:32:0x0079, B:34:0x007e, B:36:0x0083, B:38:0x0088, B:44:0x0095, B:46:0x009a, B:48:0x009f, B:50:0x00a4), top: B:72:0x0005 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                RenderScript renderScriptCreate;
                ScriptIntrinsicBlur scriptIntrinsicBlurCreate;
                Allocation allocationCreateFromBitmap;
                Allocation allocationCreateFromBitmap2;
                Bitmap bitmapCreateBitmap;
                try {
                    try {
                        try {
                            bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                            renderScriptCreate = RenderScript.create(context);
                        } catch (Throwable th) {
                            if (renderScriptCreate != null) {
                                try {
                                    renderScriptCreate.destroy();
                                } catch (Exception e) {
                                    C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                                    throw th;
                                }
                            }
                            if (allocationCreateFromBitmap != null) {
                                allocationCreateFromBitmap.destroy();
                            }
                            if (allocationCreateFromBitmap2 != null) {
                                allocationCreateFromBitmap2.destroy();
                            }
                            if (scriptIntrinsicBlurCreate != null) {
                                scriptIntrinsicBlurCreate.destroy();
                            }
                            throw th;
                        }
                    } catch (Exception unused) {
                        renderScriptCreate = null;
                        scriptIntrinsicBlurCreate = null;
                    } catch (Throwable unused2) {
                        renderScriptCreate = null;
                        scriptIntrinsicBlurCreate = null;
                    }
                    try {
                        scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                        try {
                            allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
                            try {
                                allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
                                try {
                                    scriptIntrinsicBlurCreate.setRadius(20.0f);
                                    scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                                    scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
                                    allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
                                    aVar.mo74516a(bitmapCreateBitmap);
                                    if (renderScriptCreate != null) {
                                        renderScriptCreate.destroy();
                                    }
                                    if (allocationCreateFromBitmap != null) {
                                        allocationCreateFromBitmap.destroy();
                                    }
                                    allocationCreateFromBitmap2.destroy();
                                    scriptIntrinsicBlurCreate.destroy();
                                } catch (Exception unused3) {
                                    aVar.mo74516a(null);
                                    if (renderScriptCreate != null) {
                                    }
                                    if (allocationCreateFromBitmap != null) {
                                    }
                                    if (allocationCreateFromBitmap2 != null) {
                                    }
                                    if (scriptIntrinsicBlurCreate != null) {
                                    }
                                } catch (Throwable unused4) {
                                    aVar.mo74516a(null);
                                    if (renderScriptCreate != null) {
                                    }
                                    if (allocationCreateFromBitmap != null) {
                                    }
                                    if (allocationCreateFromBitmap2 != null) {
                                    }
                                    if (scriptIntrinsicBlurCreate != null) {
                                    }
                                }
                            } catch (Exception unused5) {
                                allocationCreateFromBitmap2 = null;
                            } catch (Throwable unused6) {
                                allocationCreateFromBitmap2 = null;
                            }
                        } catch (Exception unused7) {
                            allocationCreateFromBitmap = null;
                            allocationCreateFromBitmap2 = allocationCreateFromBitmap;
                            aVar.mo74516a(null);
                            if (renderScriptCreate != null) {
                                renderScriptCreate.destroy();
                            }
                            if (allocationCreateFromBitmap != null) {
                                allocationCreateFromBitmap.destroy();
                            }
                            if (allocationCreateFromBitmap2 != null) {
                                allocationCreateFromBitmap2.destroy();
                            }
                            if (scriptIntrinsicBlurCreate != null) {
                                scriptIntrinsicBlurCreate.destroy();
                            }
                        } catch (Throwable unused8) {
                            allocationCreateFromBitmap = null;
                            allocationCreateFromBitmap2 = allocationCreateFromBitmap;
                            aVar.mo74516a(null);
                            if (renderScriptCreate != null) {
                                renderScriptCreate.destroy();
                            }
                            if (allocationCreateFromBitmap != null) {
                                allocationCreateFromBitmap.destroy();
                            }
                            if (allocationCreateFromBitmap2 != null) {
                                allocationCreateFromBitmap2.destroy();
                            }
                            if (scriptIntrinsicBlurCreate != null) {
                                scriptIntrinsicBlurCreate.destroy();
                            }
                        }
                    } catch (Exception unused9) {
                        scriptIntrinsicBlurCreate = null;
                        allocationCreateFromBitmap = scriptIntrinsicBlurCreate;
                        allocationCreateFromBitmap2 = allocationCreateFromBitmap;
                        aVar.mo74516a(null);
                        if (renderScriptCreate != null) {
                        }
                        if (allocationCreateFromBitmap != null) {
                        }
                        if (allocationCreateFromBitmap2 != null) {
                        }
                        if (scriptIntrinsicBlurCreate != null) {
                        }
                    } catch (Throwable unused10) {
                        scriptIntrinsicBlurCreate = null;
                        allocationCreateFromBitmap = scriptIntrinsicBlurCreate;
                        allocationCreateFromBitmap2 = allocationCreateFromBitmap;
                        aVar.mo74516a(null);
                        if (renderScriptCreate != null) {
                        }
                        if (allocationCreateFromBitmap != null) {
                        }
                        if (allocationCreateFromBitmap2 != null) {
                        }
                        if (scriptIntrinsicBlurCreate != null) {
                        }
                    }
                } catch (Exception e2) {
                    C17177f.m74450a("OctopusAd", "An Exception Caught", e2);
                }
            }
        });
    }
}
