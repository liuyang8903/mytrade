package defpackage;

import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.transition.Transition;
import androidx.transition.y;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class d00 extends oz2 {
    private float b = 3.0f;

    private static float h(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }

    @Override // defpackage.ur2
    public long c(ViewGroup viewGroup, Transition transition, y yVar, y yVar2) {
        int i;
        int round;
        int i2;
        if (yVar == null && yVar2 == null) {
            return 0L;
        }
        if (yVar2 == null || e(yVar) == 0) {
            i = -1;
        } else {
            yVar = yVar2;
            i = 1;
        }
        int f = f(yVar);
        int g = g(yVar);
        Rect w = transition.w();
        if (w != null) {
            i2 = w.centerX();
            round = w.centerY();
        } else {
            viewGroup.getLocationOnScreen(new int[2]);
            int round2 = Math.round(r5[0] + (viewGroup.getWidth() / 2) + viewGroup.getTranslationX());
            round = Math.round(r5[1] + (viewGroup.getHeight() / 2) + viewGroup.getTranslationY());
            i2 = round2;
        }
        float h = h(f, g, i2, round) / h(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight());
        long v = transition.v();
        if (v < 0) {
            v = 300;
        }
        return Math.round(((v * i) / this.b) * h);
    }
}
