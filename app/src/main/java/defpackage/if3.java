package defpackage;

import java.math.RoundingMode;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class if3 extends mf3 {
    final df3 f;
    final Character g;

    if3(df3 df3Var, Character ch) {
        this.f = df3Var;
        if (ch != null && df3Var.b('=')) {
            throw new IllegalArgumentException(hd3.a("Padding character %s was already in alphabet", ch));
        }
        this.g = ch;
    }

    @Override // defpackage.mf3
    void a(Appendable appendable, byte[] bArr, int i, int i2) {
        int i3 = 0;
        ed3.e(0, i2, bArr.length);
        while (i3 < i2) {
            e(appendable, bArr, i3, Math.min(this.f.f, i2 - i3));
            i3 += this.f.f;
        }
    }

    @Override // defpackage.mf3
    final int b(int i) {
        df3 df3Var = this.f;
        return df3Var.e * pf3.a(i, df3Var.f, RoundingMode.CEILING);
    }

    final void e(Appendable appendable, byte[] bArr, int i, int i2) {
        ed3.e(i, i + i2, bArr.length);
        int i3 = 0;
        ed3.c(i2 <= this.f.f);
        long j = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            j = (j | (bArr[i + i4] & 255)) << 8;
        }
        int i5 = ((i2 + 1) * 8) - this.f.d;
        while (i3 < i2 * 8) {
            df3 df3Var = this.f;
            appendable.append(df3Var.a(df3Var.c & ((int) (j >>> (i5 - i3)))));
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
        if (obj instanceof if3) {
            if3 if3Var = (if3) obj;
            if (this.f.equals(if3Var.f)) {
                Character ch = this.g;
                Character ch2 = if3Var.g;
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

    if3(String str, String str2, Character ch) {
        this(new df3(str, str2.toCharArray()), ch);
    }
}
