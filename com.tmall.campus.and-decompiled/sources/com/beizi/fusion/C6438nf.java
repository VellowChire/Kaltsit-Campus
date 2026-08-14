package com.beizi.fusion;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.beizi.fusion.nf */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6438nf implements InterfaceC6546rc {

    /* JADX INFO: renamed from: a */
    private final Context f25431a;

    /* JADX INFO: renamed from: b */
    private String f25432b;

    /* JADX INFO: renamed from: c */
    private String f25433c;

    /* JADX INFO: renamed from: d */
    private InterfaceC6519qc f25434d;

    /* JADX INFO: renamed from: e */
    private int f25435e;

    /* JADX INFO: renamed from: g */
    private b f25437g;

    /* JADX INFO: renamed from: f */
    private boolean f25436f = true;

    /* JADX INFO: renamed from: h */
    private boolean f25438h = false;

    /* JADX INFO: renamed from: i */
    private boolean f25439i = false;

    /* JADX INFO: renamed from: com.beizi.fusion.nf$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f25440a;

        public a(ImageView imageView) {
            this.f25440a = imageView;
        }

        @Override // java.lang.Runnable
        public void run() {
            ObjectAnimator.ofFloat(this.f25440a, "alpha", 0.0f, 1.0f).start();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.nf$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b extends Handler {

        /* JADX INFO: renamed from: a */
        private ImageView f25442a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC6519qc f25443b;

        public /* synthetic */ b(ImageView imageView, InterfaceC6519qc interfaceC6519qc, a aVar) {
            this(imageView, interfaceC6519qc);
        }

        /* JADX INFO: renamed from: b */
        private void m23337b() {
            InterfaceC6519qc interfaceC6519qc = this.f25443b;
            if (interfaceC6519qc != null) {
                interfaceC6519qc.mo19797b();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m23338a(Object obj, int i) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            messageObtain.obj = obj;
            sendMessage(messageObtain);
        }

        /* JADX INFO: renamed from: c */
        public void m23339c() {
            sendEmptyMessage(3);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                ImageView imageView = this.f25442a;
                if (imageView != null) {
                    Object obj = message.obj;
                    if (obj instanceof Bitmap) {
                        imageView.setImageBitmap((Bitmap) obj);
                        m23337b();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i != 2) {
                if (i == 3) {
                    m23336a();
                }
            } else {
                ImageView imageView2 = this.f25442a;
                if (imageView2 != null) {
                    Object obj2 = message.obj;
                    if (obj2 instanceof Drawable) {
                        imageView2.setBackground((Drawable) obj2);
                    }
                }
                this.f25442a = null;
            }
        }

        private b(ImageView imageView, InterfaceC6519qc interfaceC6519qc) {
            super(Looper.getMainLooper());
            this.f25442a = imageView;
            this.f25443b = interfaceC6519qc;
        }

        /* JADX INFO: renamed from: a */
        private void m23336a() {
            InterfaceC6519qc interfaceC6519qc = this.f25443b;
            if (interfaceC6519qc != null) {
                interfaceC6519qc.mo19796a();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.nf$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements InterfaceC6490pb {
        private c() {
        }

        @Override // com.beizi.fusion.InterfaceC6490pb
        /* JADX INFO: renamed from: a */
        public void mo23341a(Bitmap bitmap) {
            if (C6438nf.this.f25437g != null) {
                C6438nf.this.f25437g.m23338a(bitmap, 1);
                if (C6438nf.this.f25438h) {
                    C6751x4.m25682a().m25687a(C6438nf.this.f25431a, bitmap, new d(C6438nf.this, null));
                }
            }
        }

        public /* synthetic */ c(C6438nf c6438nf, a aVar) {
            this();
        }

        @Override // com.beizi.fusion.InterfaceC6490pb
        /* JADX INFO: renamed from: a */
        public void mo23340a() {
            Bitmap bitmapM25686a = C6751x4.m25682a().m25686a(C6438nf.this.f25431a, C6438nf.this.f25433c, C6438nf.this.f25435e);
            if (bitmapM25686a != null) {
                if (C6438nf.this.f25437g != null) {
                    C6438nf.this.f25437g.m23338a(bitmapM25686a, 1);
                }
            } else if (C6438nf.this.f25437g != null) {
                C6438nf.this.f25437g.m23339c();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.nf$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements InterfaceC6490pb {
        private d() {
        }

        @Override // com.beizi.fusion.InterfaceC6490pb
        /* JADX INFO: renamed from: a */
        public void mo23340a() {
        }

        @Override // com.beizi.fusion.InterfaceC6490pb
        /* JADX INFO: renamed from: a */
        public void mo23341a(Bitmap bitmap) {
            C6438nf.this.f25437g.m23338a(new BitmapDrawable(C6438nf.this.f25431a.getResources(), bitmap), 2);
        }

        public /* synthetic */ d(C6438nf c6438nf, a aVar) {
            this();
        }
    }

    public C6438nf(Context context) {
        this.f25431a = context;
    }

    @Override // com.beizi.fusion.InterfaceC6546rc
    /* JADX INFO: renamed from: a */
    public InterfaceC6546rc mo23330a(String str) {
        this.f25433c = str;
        return this;
    }

    @Override // com.beizi.fusion.InterfaceC6546rc
    /* JADX INFO: renamed from: b */
    public InterfaceC6546rc mo23333b(String str) {
        this.f25432b = str;
        return this;
    }

    @Override // com.beizi.fusion.InterfaceC6546rc
    /* JADX INFO: renamed from: c */
    public InterfaceC6546rc mo23335c(boolean z) {
        this.f25439i = z;
        return this;
    }

    @Override // com.beizi.fusion.InterfaceC6546rc
    /* JADX INFO: renamed from: a */
    public InterfaceC6546rc mo23328a(int i) {
        this.f25435e = i;
        return this;
    }

    @Override // com.beizi.fusion.InterfaceC6546rc
    /* JADX INFO: renamed from: b */
    public InterfaceC6546rc mo23334b(boolean z) {
        this.f25436f = z;
        return this;
    }

    @Override // com.beizi.fusion.InterfaceC6546rc
    /* JADX INFO: renamed from: a */
    public InterfaceC6546rc mo23329a(InterfaceC6519qc interfaceC6519qc) {
        this.f25434d = interfaceC6519qc;
        return this;
    }

    @Override // com.beizi.fusion.InterfaceC6546rc
    /* JADX INFO: renamed from: a */
    public InterfaceC6546rc mo23331a(boolean z) {
        this.f25438h = z;
        return this;
    }

    @Override // com.beizi.fusion.InterfaceC6546rc
    /* JADX INFO: renamed from: a */
    public void mo23332a(ImageView imageView) {
        if (imageView != null) {
            if (this.f25439i) {
                imageView.post(new a(imageView));
            }
            a aVar = null;
            this.f25437g = new b(imageView, this.f25434d, aVar);
            C6751x4.m25682a().m25688a(this.f25431a, this.f25432b, this.f25436f, new c(this, aVar));
        }
    }
}
