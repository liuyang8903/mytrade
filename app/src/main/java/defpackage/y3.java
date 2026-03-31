package defpackage;

import android.graphics.RectF;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class y3 implements c90 {
    private final c90 a;
    private final float b;

    public y3(float f, c90 c90Var) {
        while (c90Var instanceof y3) {
            c90Var = ((y3) c90Var).a;
            f += ((y3) c90Var).b;
        }
        this.a = c90Var;
        this.b = f;
    }

    @Override // defpackage.c90
    public float a(RectF rectF) {
        return Math.max(0.0f, this.a.a(rectF) + this.b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y3)) {
            return false;
        }
        y3 y3Var = (y3) obj;
        return this.a.equals(y3Var.a) && this.b == y3Var.b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b)});
    }
}
