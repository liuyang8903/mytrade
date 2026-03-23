package defpackage;

import android.graphics.Point;
import android.view.Display;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class be0 {
    public static final be0 a = new be0();

    private be0() {
    }

    public final void a(Display display, Point point) {
        v11.e(display, "display");
        v11.e(point, "point");
        display.getRealSize(point);
    }
}
