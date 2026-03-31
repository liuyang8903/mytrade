package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.microedition.khronos.opengles.GL10;
import net.metaquotes.metatrader4.terminal.ChartRenderer;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class sw0 extends TextureView implements qw0, TextureView.SurfaceTextureListener, Runnable {
    private final ChartRenderer m;
    private final rw0 n;
    private boolean o;
    private SurfaceTexture p;
    private int q;
    private int r;
    private final int[] s;
    private final AtomicInteger t;
    private final am2 u;
    private volatile boolean v;
    private volatile boolean w;
    private final AtomicBoolean x;
    private Thread y;

    public sw0(Context context, ChartRenderer chartRenderer) {
        super(context);
        this.n = new rw0();
        this.p = null;
        this.q = 0;
        this.r = 0;
        this.s = new int[]{0, 0};
        this.t = new AtomicInteger(0);
        this.u = new am2();
        this.v = false;
        this.w = false;
        this.x = new AtomicBoolean(false);
        this.m = chartRenderer;
        setSurfaceTextureListener(this);
    }

    private void d() {
        Thread thread = this.y;
        if (thread == null || !thread.isAlive()) {
            Thread thread2 = this.y;
            if (thread2 != null) {
                thread2.interrupt();
            }
            Thread thread3 = new Thread(this, "ChartRenderer");
            this.y = thread3;
            thread3.start();
        }
    }

    private void e(boolean z) {
        if (z || !this.x.get()) {
            this.t.incrementAndGet();
            this.u.b();
        }
    }

    @Override // defpackage.qw0
    public void a() {
        this.x.set(false);
        this.o = true;
        d();
    }

    @Override // defpackage.qw0
    public void b() {
        e(false);
    }

    @Override // defpackage.qw0
    public void c() {
        this.x.set(true);
    }

    @Override // android.view.TextureView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o = true;
        d();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        synchronized (this.u) {
            this.o = false;
            this.u.b();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        synchronized (this.u) {
            this.p = surfaceTexture;
            this.q = i;
            this.r = i2;
            this.v = true;
        }
        e(true);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        synchronized (this.u) {
            this.p = null;
            this.q = 0;
            this.r = 0;
            this.v = true;
            this.n.e();
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        synchronized (this.u) {
            try {
                SurfaceTexture surfaceTexture2 = this.p;
                if (surfaceTexture2 != null && !surfaceTexture2.equals(surfaceTexture)) {
                    this.p = surfaceTexture;
                    this.v = true;
                    this.n.e();
                }
                if (this.q != i || this.r != i2) {
                    this.q = i;
                    this.r = i2;
                    this.w = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        e(true);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        boolean c;
        GL10 gl10;
        boolean z2;
        int[] iArr;
        int i;
        this.n.j();
        this.t.set(1);
        SurfaceTexture surfaceTexture = null;
        GL10 gl102 = null;
        loop0: while (true) {
            boolean z3 = true;
            while (this.o) {
                try {
                    synchronized (this.u) {
                        try {
                            if (this.t.get() > 0) {
                                this.t.set(1);
                                if (z3) {
                                    this.n.b();
                                    z = true;
                                    z3 = false;
                                } else {
                                    z = false;
                                }
                                if (surfaceTexture != null && !this.v) {
                                    z2 = z;
                                    gl10 = gl102;
                                    c = true;
                                    if (surfaceTexture == null && c) {
                                        if (gl10 == null) {
                                            gl102 = this.n.h();
                                            if (gl102 == null) {
                                            }
                                        } else {
                                            gl102 = gl10;
                                        }
                                        if (this.n.l()) {
                                            if (z2) {
                                                this.m.onSurfaceCreated(gl102, null);
                                            }
                                            int[] iArr2 = this.s;
                                            iArr2[0] = this.q;
                                            iArr2[1] = this.r;
                                            if (this.n.i(iArr2) && ((i = (iArr = this.s)[0]) != this.q || iArr[1] != this.r)) {
                                                this.q = i;
                                                this.r = iArr[1];
                                                this.w = true;
                                            }
                                            if (this.w) {
                                                this.m.onSurfaceChanged(gl102, this.q, this.r);
                                            }
                                            this.m.onDrawFrame(gl102);
                                            int f = this.n.f();
                                            if (f != -1) {
                                                if (f == 12288) {
                                                    if (!this.w) {
                                                        this.t.decrementAndGet();
                                                    }
                                                    this.w = false;
                                                } else if (f != 12302) {
                                                    this.o = false;
                                                }
                                            }
                                        }
                                    } else {
                                        gl102 = gl10;
                                    }
                                }
                                surfaceTexture = this.p;
                                this.v = false;
                                c = this.n.c(surfaceTexture);
                                this.w = true;
                                gl10 = null;
                                z2 = true;
                                if (surfaceTexture == null) {
                                }
                                gl102 = gl10;
                            }
                            this.u.a();
                        } finally {
                        }
                    }
                    surfaceTexture = null;
                } catch (InterruptedException unused) {
                }
            }
            break loop0;
        }
        synchronized (this.u) {
            this.m.shutdownGl();
            this.n.k();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
