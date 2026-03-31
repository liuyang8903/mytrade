package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ut2 {
    static final int o = 1;
    private CharSequence a;
    private final TextPaint b;
    private final int c;
    private int e;
    private boolean l;
    private vt2 n;
    private int d = 0;
    private Layout.Alignment f = Layout.Alignment.ALIGN_NORMAL;
    private int g = Integer.MAX_VALUE;
    private float h = 0.0f;
    private float i = 1.0f;
    private int j = o;
    private boolean k = true;
    private TextUtils.TruncateAt m = null;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a extends Exception {
    }

    private ut2(CharSequence charSequence, TextPaint textPaint, int i) {
        this.a = charSequence;
        this.b = textPaint;
        this.c = i;
        this.e = charSequence.length();
    }

    public static ut2 b(CharSequence charSequence, TextPaint textPaint, int i) {
        return new ut2(charSequence, textPaint, i);
    }

    public StaticLayout a() {
        if (this.a == null) {
            this.a = "";
        }
        int max = Math.max(0, this.c);
        CharSequence charSequence = this.a;
        if (this.g == 1) {
            charSequence = TextUtils.ellipsize(charSequence, this.b, max, this.m);
        }
        int min = Math.min(charSequence.length(), this.e);
        this.e = min;
        if (this.l && this.g == 1) {
            this.f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, this.d, min, this.b, max);
        obtain.setAlignment(this.f);
        obtain.setIncludePad(this.k);
        obtain.setTextDirection(this.l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.m;
        if (truncateAt != null) {
            obtain.setEllipsize(truncateAt);
        }
        obtain.setMaxLines(this.g);
        float f = this.h;
        if (f != 0.0f || this.i != 1.0f) {
            obtain.setLineSpacing(f, this.i);
        }
        if (this.g > 1) {
            obtain.setHyphenationFrequency(this.j);
        }
        vt2 vt2Var = this.n;
        if (vt2Var != null) {
            vt2Var.a(obtain);
        }
        return obtain.build();
    }

    public ut2 c(Layout.Alignment alignment) {
        this.f = alignment;
        return this;
    }

    public ut2 d(TextUtils.TruncateAt truncateAt) {
        this.m = truncateAt;
        return this;
    }

    public ut2 e(int i) {
        this.j = i;
        return this;
    }

    public ut2 f(boolean z) {
        this.k = z;
        return this;
    }

    public ut2 g(boolean z) {
        this.l = z;
        return this;
    }

    public ut2 h(float f, float f2) {
        this.h = f;
        this.i = f2;
        return this;
    }

    public ut2 i(int i) {
        this.g = i;
        return this;
    }

    public ut2 j(vt2 vt2Var) {
        this.n = vt2Var;
        return this;
    }
}
