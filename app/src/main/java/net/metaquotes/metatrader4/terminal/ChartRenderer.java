package net.metaquotes.metatrader4.terminal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.DisplayMetrics;
import defpackage.u33;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.Journal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChartRenderer implements GLSurfaceView.Renderer {
    private int f;
    private float a = 1.0f;
    private int b = 0;
    private int c = 0;
    private int d = 0;
    private final int e = 64;
    private a g = null;
    private volatile Context h = null;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class a {
        public final String a;
        public final ByteBuffer b;
        public final int c;
        public final int d;
        public final byte[] e;
        public final int f;
        public final int g;
        public final float h;

        public a(String str, ByteBuffer byteBuffer, int i, int i2, byte[] bArr, int i3, int i4, float f) {
            this.a = str;
            this.b = byteBuffer;
            this.c = i;
            this.d = i2;
            this.e = bArr;
            this.f = i3;
            this.g = i4;
            this.h = f;
        }

        public void a() {
            ChartRenderer.this.setAlphabet(this.a, this.b, this.e, this.c, this.d, this.f, this.g, this.h);
        }
    }

    protected ChartRenderer(Context context) {
        g(context);
        j();
    }

    private void b(float f) {
        Bitmap bitmap;
        float f2;
        a aVar = this.g;
        if (aVar != null) {
            aVar.a();
            return;
        }
        byte[] bArr = new byte[75];
        int[] iArr = {0, 0};
        this.a = f;
        Paint d = d();
        float descent = (int) ((-d.ascent()) + d.descent());
        d.setTypeface(Typeface.DEFAULT);
        d.setColor(-1);
        for (int i = 0; i < 75; i++) {
            bArr[i] = (byte) (d.measureText(" $#%()+,-./0123456789:ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz°", i, r8) + 1.0f);
        }
        if (!e(descent, bArr, iArr)) {
            return;
        }
        Journal.add("GL", "Texture size: " + iArr[0] + "x" + iArr[1]);
        try {
            Bitmap createBitmap = Bitmap.createBitmap(iArr[0], iArr[1], Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawARGB(0, 0, 0, 0);
            float ascent = d.ascent();
            int i2 = 0;
            float f3 = 2.0f;
            while (i2 < 75) {
                if (bArr[i2] + f3 > iArr[0]) {
                    ascent -= descent;
                    f2 = 2.0f;
                } else {
                    f2 = f3;
                }
                int i3 = i2 + 1;
                Paint paint = d;
                canvas.drawText(" $#%()+,-./0123456789:ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz°", i2, i3, f2, -ascent, paint);
                f3 = f2 + bArr[i2];
                i2 = i3;
                d = paint;
            }
            try {
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect(createBitmap.getWidth() * createBitmap.getHeight() * 4);
                createBitmap.copyPixelsToBuffer(allocateDirect);
                createBitmap.recycle();
                if (this.g == null) {
                    bitmap = createBitmap;
                    try {
                        this.g = new a(" $#%()+,-./0123456789:ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz°", allocateDirect, createBitmap.getWidth(), createBitmap.getHeight(), bArr, (int) descent, (int) (-ascent), f);
                    } catch (OutOfMemoryError unused) {
                        bitmap.recycle();
                        return;
                    }
                } else {
                    bitmap = createBitmap;
                }
                this.g.a();
            } catch (OutOfMemoryError unused2) {
                bitmap = createBitmap;
            }
        } catch (OutOfMemoryError unused3) {
            Journal.add("GL", "Create alphabet failed");
        }
    }

    private Bitmap c(int i, int i2) {
        int b = 1 << (u33.b(i2) + 1);
        if (b > i2) {
            i2 = b;
        }
        int b2 = 1 << (u33.b(i) + 1);
        if (b2 > i) {
            i = b2;
        }
        try {
            return Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    private native boolean drawFrame();

    private boolean e(float f, byte[] bArr, int[] iArr) {
        boolean z;
        int i = this.d;
        if (i < 64) {
            return false;
        }
        boolean z2 = true;
        int log = ((int) ((Math.log(i) - Math.log(64.0d)) / Math.log(2.0d))) + 1;
        float[] fArr = new float[log];
        float[] fArr2 = new float[log];
        for (int i2 = 0; i2 < log; i2++) {
            float pow = (float) Math.pow(2.0d, (Math.log(64.0d) / Math.log(2.0d)) + i2);
            fArr2[i2] = pow;
            fArr[i2] = pow;
        }
        float f2 = 0.0f;
        for (byte b : bArr) {
            f2 += b * f;
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < log && i4 < log) {
            float f3 = fArr[i3];
            if (fArr2[i3] * f3 >= f2) {
                float f4 = fArr2[i4] - 2.0f;
                float f5 = f3 - f;
                int length = bArr.length;
                int i5 = 0;
                while (true) {
                    z = z2;
                    if (i5 >= length) {
                        break;
                    }
                    float f6 = bArr[i5];
                    f4 -= f6;
                    if (f4 < 0.0f) {
                        f4 = (fArr2[i4] - f6) - 2.0f;
                        f5 -= f;
                        if (f5 < 0.0f) {
                            break;
                        }
                    }
                    i5++;
                    z2 = z ? 1 : 0;
                }
                if (f5 > 0.0f && f4 > 0.0f) {
                    iArr[0] = (int) fArr2[i4];
                    iArr[z ? 1 : 0] = (int) fArr[i3];
                    return z;
                }
            } else {
                z = z2;
            }
            if (i4 < i3) {
                i4++;
            } else {
                i3++;
            }
            z2 = z;
        }
        iArr[z2 ? 1 : 0] = 0;
        iArr[0] = 0;
        return false;
    }

    private void f() {
        Bitmap decodeResource;
        if (this.h == null || (decodeResource = BitmapFactory.decodeResource(this.h.getResources(), R.drawable.ic_background_charts)) == null) {
            return;
        }
        int width = decodeResource.getWidth();
        int height = decodeResource.getHeight();
        Bitmap c = c(decodeResource.getWidth(), decodeResource.getHeight());
        if (c == null) {
            decodeResource.recycle();
            return;
        }
        int width2 = c.getWidth();
        int height2 = c.getHeight();
        new Canvas(c).drawBitmap(decodeResource, (width2 - width) / 2, (height2 - height) / 2, new Paint());
        decodeResource.recycle();
        try {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(width2 * height2 * 4);
            allocateDirect.order(ByteOrder.nativeOrder());
            c.copyPixelsToBuffer(allocateDirect);
            c.recycle();
            setBanner(allocateDirect, width2, height2);
        } catch (OutOfMemoryError unused) {
            c.recycle();
        }
    }

    private native void onSurfaceCreated(int i);

    private native void resize(int i, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public native void setAlphabet(String str, Object obj, byte[] bArr, int i, int i2, int i3, int i4, float f);

    private native void setBanner(Object obj, int i, int i2);

    public Paint d() {
        float f = this.a * 12.0f;
        Paint paint = new Paint();
        paint.setTextSize(f);
        paint.setTypeface(Typeface.DEFAULT);
        paint.setColor(-1);
        paint.setAntiAlias(true);
        return paint;
    }

    public void g(Context context) {
        this.h = context;
    }

    public void h(int i) {
        this.f = i;
    }

    public void i() {
        int i;
        int i2 = this.b;
        if (i2 == 0 || (i = this.c) == 0) {
            return;
        }
        resize(i2, i);
    }

    public void j() {
        DisplayMetrics displayMetrics;
        try {
            if (this.h == null) {
                return;
            }
            Resources resources = this.h.getResources();
            if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                b(displayMetrics.density);
            }
            f();
        } catch (NullPointerException unused) {
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        drawFrame();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        this.b = i;
        this.c = i2;
        resize(i, i2);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        IntBuffer allocate = IntBuffer.allocate(1);
        GLES20.glGetIntegerv(3379, allocate);
        this.d = allocate.get(0);
        onSurfaceCreated(this.f);
        j();
    }

    public native void shutdownGl();
}
