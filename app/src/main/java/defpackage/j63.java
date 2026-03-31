package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.emoji2.text.e;
import androidx.emoji2.text.m;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class j63 extends zj0 {
    private static Paint s;
    private TextPaint r;

    public j63(m mVar) {
        super(mVar);
    }

    private TextPaint c(CharSequence charSequence, int i, int i2, Paint paint) {
        if (!(charSequence instanceof Spanned)) {
            if (paint instanceof TextPaint) {
                return (TextPaint) paint;
            }
            return null;
        }
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr.length != 0) {
            if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                TextPaint textPaint = this.r;
                if (textPaint == null) {
                    textPaint = new TextPaint();
                    this.r = textPaint;
                }
                textPaint.set(paint);
                for (CharacterStyle characterStyle : characterStyleArr) {
                    characterStyle.updateDrawState(textPaint);
                }
                return textPaint;
            }
        }
        if (paint instanceof TextPaint) {
            return (TextPaint) paint;
        }
        return null;
    }

    private static Paint e() {
        if (s == null) {
            TextPaint textPaint = new TextPaint();
            s = textPaint;
            textPaint.setColor(e.c().d());
            s.setStyle(Paint.Style.FILL);
        }
        return s;
    }

    void d(Canvas canvas, TextPaint textPaint, float f, float f2, float f3, float f4) {
        int color = textPaint.getColor();
        Paint.Style style = textPaint.getStyle();
        textPaint.setColor(textPaint.bgColor);
        textPaint.setStyle(Paint.Style.FILL);
        canvas.drawRect(f, f3, f2, f4, textPaint);
        textPaint.setStyle(style);
        textPaint.setColor(color);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint c = c(charSequence, i, i2, paint);
        if (c != null && c.bgColor != 0) {
            d(canvas, c, f, f + b(), i3, i5);
        }
        Paint paint2 = c;
        if (e.c().j()) {
            canvas.drawRect(f, i3, f + b(), i5, e());
        }
        m a = a();
        float f2 = i4;
        if (paint2 == null) {
            paint2 = paint;
        }
        a.a(canvas, f, f2, paint2);
    }
}
