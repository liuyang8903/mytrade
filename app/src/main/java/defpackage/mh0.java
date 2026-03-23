package defpackage;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.emoji2.text.m;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class mh0 extends ReplacementSpan {
    private final m n;
    private final Paint.FontMetricsInt m = new Paint.FontMetricsInt();
    private short o = -1;
    private short p = -1;
    private float q = 1.0f;

    mh0(m mVar) {
        ow1.h(mVar, "rasterizer cannot be null");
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
