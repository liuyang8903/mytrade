package defpackage;

import android.graphics.RectF;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class e4 implements w70 {
    private final w70 a;
    private final float b;

    public e4(float f, w70 w70Var) {
        while (w70Var instanceof e4) {
            w70Var = ((e4) w70Var).a;
            f += ((e4) w70Var).b;
        }
        this.a = w70Var;
        this.b = f;
    }

    @Override // defpackage.w70
    public float a(RectF rectF) {
        return Math.max(0.0f, this.a.a(rectF) + this.b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e4)) {
            return false;
        }
        e4 e4Var = (e4) obj;
        return this.a.equals(e4Var.a) && this.b == e4Var.b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b)});
    }
}
