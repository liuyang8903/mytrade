package defpackage;

import java.math.RoundingMode;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class mv3 extends qv3 {
    final hv3 f;
    final Character g;

    mv3(hv3 hv3Var, Character ch) {
        this.f = hv3Var;
        if (ch != null && hv3Var.b('=')) {
            throw new IllegalArgumentException(lt3.a("Padding character %s was already in alphabet", ch));
        }
        this.g = ch;
    }

    @Override // defpackage.qv3
    void a(Appendable appendable, byte[] bArr, int i, int i2) {
        int i3 = 0;
        it3.e(0, i2, bArr.length);
        while (i3 < i2) {
            e(appendable, bArr, i3, Math.min(this.f.f, i2 - i3));
            i3 += this.f.f;
        }
    }

    @Override // defpackage.qv3
    final int b(int i) {
        hv3 hv3Var = this.f;
        return hv3Var.e * tv3.a(i, hv3Var.f, RoundingMode.CEILING);
    }

    final void e(Appendable appendable, byte[] bArr, int i, int i2) {
        it3.e(i, i + i2, bArr.length);
        int i3 = 0;
        it3.c(i2 <= this.f.f);
        long j = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            j = (j | (bArr[i + i4] & 255)) << 8;
        }
        int i5 = ((i2 + 1) * 8) - this.f.d;
        while (i3 < i2 * 8) {
            hv3 hv3Var = this.f;
            appendable.append(hv3Var.a(hv3Var.c & ((int) (j >>> (i5 - i3)))));
            i3 += this.f.d;
        }
        if (this.g != null) {
            while (i3 < this.f.f * 8) {
                this.g.getClass();
                appendable.append('=');
                i3 += this.f.d;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mv3) {
            mv3 mv3Var = (mv3) obj;
            if (this.f.equals(mv3Var.f)) {
                Character ch = this.g;
                Character ch2 = mv3Var.g;
                if (ch == ch2) {
                    return true;
                }
                if (ch != null && ch.equals(ch2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f.hashCode();
        Character ch = this.g;
        return hashCode ^ (ch == null ? 0 : ch.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        sb.append(this.f);
        if (8 % this.f.d != 0) {
            if (this.g == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(this.g);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    mv3(String str, String str2, Character ch) {
        this(new hv3(str, str2.toCharArray()), ch);
    }
}
