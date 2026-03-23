package defpackage;

import android.content.Context;
import android.graphics.Color;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ch0 {
    private static final int f = (int) Math.round(5.1000000000000005d);
    private final boolean a;
    private final int b;
    private final int c;
    private final int d;
    private final float e;

    public ch0(Context context) {
        this(tc1.b(context, c02.B, false), gd1.b(context, c02.A, 0), gd1.b(context, c02.z, 0), gd1.b(context, c02.w, 0), context.getResources().getDisplayMetrics().density);
    }

    private boolean f(int i) {
        return z10.k(i, 255) == this.d;
    }

    public float a(float f2) {
        if (this.e <= 0.0f || f2 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f2 / r0)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i, float f2) {
        int i2;
        float a = a(f2);
        int alpha = Color.alpha(i);
        int k = gd1.k(z10.k(i, 255), this.b, a);
        if (a > 0.0f && (i2 = this.c) != 0) {
            k = gd1.j(k, z10.k(i2, f));
        }
        return z10.k(k, alpha);
    }

    public int c(int i, float f2) {
        return (this.a && f(i)) ? b(i, f2) : i;
    }

    public int d(float f2) {
        return c(this.d, f2);
    }

    public boolean e() {
        return this.a;
    }

    public ch0(boolean z, int i, int i2, int i3, float f2) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f2;
    }
}
