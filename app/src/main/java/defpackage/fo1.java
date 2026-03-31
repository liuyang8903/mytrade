package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class fo1 extends dr0 {
    public fo1(int i) {
        super(i, null);
    }

    public final boolean h(float f) {
        i(this.b + 1);
        float[] fArr = this.a;
        int i = this.b;
        fArr[i] = f;
        this.b = i + 1;
        return true;
    }

    public final void i(int i) {
        float[] fArr = this.a;
        if (fArr.length < i) {
            float[] copyOf = Arrays.copyOf(fArr, Math.max(i, (fArr.length * 3) / 2));
            k61.d(copyOf, "copyOf(this, newSize)");
            this.a = copyOf;
        }
    }
}
