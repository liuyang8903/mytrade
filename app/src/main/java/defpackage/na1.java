package defpackage;

import android.graphics.Rect;
import android.util.Size;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class na1 {
    private final int d;
    private int c = 0;
    private final double e = 1.0d;
    private final double a = 0.5d;
    private final double b = 2.0d;

    public na1(int i) {
        this.d = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x010f A[LOOP:3: B:27:0x0109->B:29:0x010f, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.pa1 a(java.util.List r18, int r19) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.na1.a(java.util.List, int):pa1");
    }

    public Size b(Size size, int i) {
        int min = Math.min(Math.max(size.getWidth(), this.c), i);
        return new Size(min, (int) (min / f(size)));
    }

    public Size c(Size size, Size size2, Size size3, int i, int i2, List list) {
        ArrayList arrayList = new ArrayList();
        double f = f(size);
        int i3 = 0;
        if (f < 1.0d) {
            Size e = e(size2, size3, (int) Math.min(Math.max(Math.min(size2.getWidth(), size3.getWidth()) * 1.0d, i * 0.5f), i2 * 0.35f), arrayList, false);
            int max = (int) Math.max(Math.min(Math.max(e.getHeight() * f, size.getWidth()), i2 - e.getWidth()), i - e.getWidth());
            list.add(new Rect(0, 0, max - this.d, e.getHeight()));
            while (i3 < arrayList.size()) {
                Rect rect = (Rect) arrayList.get(i3);
                rect.left = max;
                rect.right += max;
                list.add(rect);
                i3++;
            }
            return new Size(max + e.getWidth(), e.getHeight());
        }
        int min = Math.min(Math.max(size.getWidth(), i), i2);
        Size e2 = e(size2, size3, min, arrayList, true);
        int i4 = (int) (min / f);
        list.add(new Rect(0, 0, min, i4));
        while (i3 < arrayList.size()) {
            Rect rect2 = (Rect) arrayList.get(i3);
            int i5 = this.d + i4;
            rect2.top = i5;
            rect2.bottom += i5;
            list.add(rect2);
            i3++;
        }
        return new Size(min, i4 + this.d + e2.getHeight());
    }

    public Size d(Size size, Size size2, int i, int i2, List list) {
        return e(size, size2, (int) Math.max(Math.min((size.getWidth() + size2.getWidth()) * 1.0d, i2), i), list, true);
    }

    public Size e(Size size, Size size2, int i, List list, boolean z) {
        double d;
        double d2;
        Rect rect;
        double f = f(size);
        double f2 = f(size2);
        if (z) {
            d = (i - this.d) / ((f2 / f) + 1.0d);
            d2 = (d * f2) / f;
        } else {
            d = i;
            d2 = d;
        }
        double d3 = d2 / f2;
        Rect rect2 = new Rect(0, 0, (int) d, (int) (d / f));
        if (z) {
            int max = Math.max(rect2.left, rect2.right) + this.d;
            rect = new Rect(max, 0, (int) (max + d2), (int) d3);
        } else {
            int max2 = Math.max(rect2.top, rect2.bottom) + this.d;
            rect = new Rect(0, max2, (int) d2, (int) (max2 + d3));
        }
        list.add(rect2);
        list.add(rect);
        Rect rect3 = new Rect(rect2);
        rect3.union(rect);
        return new Size(rect3.width(), rect3.height());
    }

    public double f(Size size) {
        return Math.min(Math.max((size.getWidth() * 1.0d) / size.getHeight(), this.a), this.b);
    }

    public List g(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = i; i3 < i + i2; i3++) {
            arrayList.add(Integer.valueOf(i3));
        }
        return arrayList;
    }
}
