package defpackage;

import android.graphics.Point;
import android.view.Display;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class eg0 {
    public static final eg0 a = new eg0();

    private eg0() {
    }

    public final void a(Display display, Point point) {
        k61.e(display, "display");
        k61.e(point, "point");
        display.getRealSize(point);
    }
}
