package defpackage;

import android.content.Context;
import android.graphics.Color;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class pj0 {
    private static final int f = (int) Math.round(5.1000000000000005d);
    private final boolean a;
    private final int b;
    private final int c;
    private final int d;
    private final float e;

    public pj0(Context context) {
        this(ai1.b(context, m92.v, false), pi1.b(context, m92.u, 0), pi1.b(context, m92.t, 0), pi1.b(context, m92.p, 0), context.getResources().getDisplayMetrics().density);
    }

    private boolean f(int i) {
        return z20.k(i, 255) == this.d;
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
        int j = pi1.j(z20.k(i, 255), this.b, a);
        if (a > 0.0f && (i2 = this.c) != 0) {
            j = pi1.i(j, z20.k(i2, f));
        }
        return z20.k(j, alpha);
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

    public pj0(boolean z, int i, int i2, int i3, float f2) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f2;
    }
}
