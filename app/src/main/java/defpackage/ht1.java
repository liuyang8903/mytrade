package defpackage;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ht1 {
    private static final ThreadLocal a = new ThreadLocal();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a {
        static boolean a(Paint paint, String str) {
            return paint.hasGlyph(str);
        }
    }

    public static boolean a(Paint paint, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.a(paint, str);
        }
        int length = str.length();
        if (length == 1 && Character.isWhitespace(str.charAt(0))) {
            return true;
        }
        float measureText = paint.measureText("\udfffd");
        float measureText2 = paint.measureText("m");
        float measureText3 = paint.measureText(str);
        float f = 0.0f;
        if (measureText3 == 0.0f) {
            return false;
        }
        if (str.codePointCount(0, str.length()) > 1) {
            if (measureText3 > measureText2 * 2.0f) {
                return false;
            }
            int i = 0;
            while (i < length) {
                int charCount = Character.charCount(str.codePointAt(i)) + i;
                f += paint.measureText(str, i, charCount);
                i = charCount;
            }
            if (measureText3 >= f) {
                return false;
            }
        }
        if (measureText3 != measureText) {
            return true;
        }
        jt1 b = b();
        paint.getTextBounds("\udfffd", 0, 2, (Rect) b.a);
        paint.getTextBounds(str, 0, length, (Rect) b.b);
        return !((Rect) b.a).equals(b.b);
    }

    private static jt1 b() {
        ThreadLocal threadLocal = a;
        jt1 jt1Var = (jt1) threadLocal.get();
        if (jt1Var == null) {
            jt1 jt1Var2 = new jt1(new Rect(), new Rect());
            threadLocal.set(jt1Var2);
            return jt1Var2;
        }
        ((Rect) jt1Var.a).setEmpty();
        ((Rect) jt1Var.b).setEmpty();
        return jt1Var;
    }
}
