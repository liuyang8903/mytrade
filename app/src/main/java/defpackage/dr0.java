package defpackage;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class dr0 {
    public float[] a;
    public int b;

    public /* synthetic */ dr0(int i, qc0 qc0Var) {
        this(i);
    }

    public static /* synthetic */ String f(dr0 dr0Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i2 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i2 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence5 = charSequence4;
        CharSequence charSequence6 = charSequence3;
        return dr0Var.e(charSequence, charSequence2, charSequence6, i, charSequence5);
    }

    public final float a() {
        if (d()) {
            throw new NoSuchElementException("FloatList is empty.");
        }
        return this.a[0];
    }

    public final float b(int i) {
        if (i >= 0 && i < this.b) {
            return this.a[i];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Index ");
        sb.append(i);
        sb.append(" must be in 0..");
        sb.append(this.b - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final int c() {
        return this.b;
    }

    public final boolean d() {
        return this.b == 0;
    }

    public final String e(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4) {
        k61.e(charSequence, "separator");
        k61.e(charSequence2, "prefix");
        k61.e(charSequence3, "postfix");
        k61.e(charSequence4, "truncated");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        float[] fArr = this.a;
        int i2 = this.b;
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                sb.append(charSequence3);
                break;
            }
            float f = fArr[i3];
            if (i3 == i) {
                sb.append(charSequence4);
                break;
            }
            if (i3 != 0) {
                sb.append(charSequence);
            }
            sb.append(f);
            i3++;
        }
        String sb2 = sb.toString();
        k61.d(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof dr0) {
            dr0 dr0Var = (dr0) obj;
            int i = dr0Var.b;
            int i2 = this.b;
            if (i == i2) {
                float[] fArr = this.a;
                float[] fArr2 = dr0Var.a;
                e61 j = jc2.j(0, i2);
                int h = j.h();
                int i3 = j.i();
                if (h > i3) {
                    return true;
                }
                while (fArr[h] == fArr2[h]) {
                    if (h == i3) {
                        return true;
                    }
                    h++;
                }
                return false;
            }
        }
        return false;
    }

    public final float g() {
        if (d()) {
            throw new NoSuchElementException("FloatList is empty.");
        }
        return this.a[this.b - 1];
    }

    public int hashCode() {
        float[] fArr = this.a;
        int i = this.b;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += Float.floatToIntBits(fArr[i3]) * 31;
        }
        return i2;
    }

    public String toString() {
        return f(this, null, "[", "]", 0, null, 25, null);
    }

    private dr0(int i) {
        this.a = i == 0 ? kr0.a() : new float[i];
    }
}
