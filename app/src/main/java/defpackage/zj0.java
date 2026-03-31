package defpackage;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.emoji2.text.m;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class zj0 extends ReplacementSpan {
    private final m n;
    private final Paint.FontMetricsInt m = new Paint.FontMetricsInt();
    private short o = -1;
    private short p = -1;
    private float q = 1.0f;

    zj0(m mVar) {
        b52.h(mVar, "rasterizer cannot be null");
        this.n = mVar;
    }

    public final m a() {
        return this.n;
    }

    final int b() {
        return this.o;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.m);
        Paint.FontMetricsInt fontMetricsInt2 = this.m;
        this.q = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.n.e();
        this.p = (short) (this.n.e() * this.q);
        short i3 = (short) (this.n.i() * this.q);
        this.o = i3;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.m;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return i3;
    }
}
